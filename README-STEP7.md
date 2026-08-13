# CruiseLine Microservices — Step 7: excursion-service (+ updated booking-service)

Owns shore excursions, excursion bookings, and manifests.

## Two things to install

1. **Replace** `booking-service` — it gains one more internal endpoint,
   `GET /api/bookings/internal/active` (used by excursion).
2. **Add** `excursion-service`.

Re-import both in STS.

## How it talks to other services

- Calls **booking-service** via Feign (`BookingClient.hasActiveBooking`) to
  confirm the passenger has a non-cancelled cabin booking on the voyage before
  they can book an excursion.
- Notifications via the reusable **NotificationGateway**.
- JWT forwarded on all calls.

## Run order

discovery → gateway → auth → voyage → booking → notification → excursion (8086)
(embarkation optional for this test.)

## Verified endpoints (paths & bodies checked against the code)

Base: `http://localhost:8081` (gateway), `Authorization: Bearer <admin token>`.

### Create an excursion (ADMIN or EXCURSION_COORDINATOR)
`POST /api/excursions`
```json
{
  "portOfCall": "Rome",
  "excursionName": "Colosseum & Ancient Rome Walking Tour",
  "category": "CULTURAL",
  "durationHours": 4.5,
  "price": 120.00,
  "maxCapacity": 20,
  "difficultyLevel": "MODERATE"
}
```
- `category`: CULTURAL, ADVENTURE, CULINARY, SCENIC, SHOPPING
- `difficultyLevel`: EASY, MODERATE, STRENUOUS
→ note the returned `excursionId`.

### List / get
- `GET /api/excursions` (optionally `?portOfCall=Rome`)
- `GET /api/excursions/{id}`

### Book an excursion (needs an active cabin booking on the voyage)
`POST /api/excursions/bookings`
```json
{ "excursionId": 1, "passengerId": 1, "voyageId": 1 }
```
- `passengerId` = the lead passenger's user id (e.g. `1`).
- Requires a non-cancelled cabin booking on `voyageId` (the cross-service check).
  If there's none → `400` "Passenger has no booking on this voyage…".
→ success `201`; a "You've booked the excursion…" notification is created.

### Cancel an excursion booking
`DELETE /api/excursions/bookings/{bookingId}`  (the excursion-booking id)

### A passenger's excursion bookings
`GET /api/excursions/bookings/passenger/1`

### Manifests (ADMIN / EXCURSION_COORDINATOR)
- Generate: `POST /api/excursions/manifests`
  ```json
  {
    "excursionId": 1,
    "voyageId": 1,
    "portDate": "2026-09-03",
    "meetingPoint": "Deck 3 Gangway",
    "departureTime": "08:30:00"
  }
  ```
  → note the returned manifest id.
- Finalise (notifies all booked passengers): `PATCH /api/excursions/manifests/{manifestId}/finalise`
- By voyage: `GET /api/excursions/manifests/voyage/1`

## Verify the cross-service behaviour

1. With an active cabin booking on voyage 1, booking an excursion succeeds and
   the excursion's `bookedCount` increments (fills to `SOLD_OUT` at capacity).
2. Try booking with a `passengerId` that has no cabin booking → `400`. That's
   the Feign call to booking-service's `/internal/active` enforcing the rule.
3. Finalising a manifest sends each booked passenger an EXCURSION notification —
   check `GET /api/notifications/me`.

## Ports / identity

- excursion-service: port **8086**, DB `cruiseline_excursion`, registers as
  **EXCURSION-SERVICE**.
