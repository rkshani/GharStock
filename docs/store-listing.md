# Ghar Stock — Play Store listing

Copy each field into Play Console exactly as written inside its box.
Only the text inside the box goes into that field — nothing else from this file.
Play Store does not render Markdown, so the description uses plain text only.

## App name (max 30 characters)
```
Ghar Stock: Pantry & Medicine
```

## Short description (max 80 characters)
```
Grocery lists, pantry stock, expiry tracking and family medicine doses. Offline.
```

## Full description (max 4000 characters)
```
Ghar Stock helps your family keep track of what is at home, what to buy, and which medicines to take, all in one simple app that works completely offline.

SHOPPING LISTS
• Make separate lists like Kiryana, Sabzi or Medical Store, and rename or delete them any time
• Add items with quantity, unit, category and price
• Units include kg, g, litre, ml, pieces, pack, dozen and box
• Tick items as you buy them, then move them to your home stock in one tap

HOME STOCK
• Keep track of groceries in the fridge, freezer, kitchen or store room
• Save the price, purchase date and expiry date of each item
• Search, filter by category or place, and sort by expiry date
• Expired items are shown in red, and items expiring within 3 days in orange
• Add a running-low item to a shopping list straight from the stock screen

YOUR OWN CATEGORIES AND PLACES
• Starts with ready categories like Grains, Dairy, Vegetables, Fruits, Spices, Snacks, Drinks and Cleaning
• Add, rename or delete categories and storage places to match your home

EXPIRY TRACKING
• The Home screen shows items and medicines that are expired or expire within 3 days

FAMILY MEDICINES
• Add family members with an optional relation, like Ammi, Abbu or Dada
• Add medicines for each family member with dose amount, pill count, expiry date and notes
• Flexible schedules: fixed times every day, every few hours, chosen days of the week, or a course for a set number of days
• Mark each dose as Taken or Skip from the Home screen
• The pill count goes down automatically when you mark a dose as taken
• A low pill warning appears when only 3 days of doses are left
• See the full dose history for every medicine

HOME DASHBOARD
• Today's medicines with quick Taken and Skip buttons
• Items expiring soon
• How many items are in stock and how many are still to buy

MONTHLY REPORT
• See how much you spent on groceries each month, broken down by category

BACKUP AND RESTORE
• Export all your data to a file and restore it on a new phone

PRIVATE BY DESIGN
• Works fully offline, with no internet permission, no account, no ads and no tracking
• All your data stays on your phone
```

---

The sections below are answers for Play Console forms. They are **not** part of any description.

## Store settings
- **App or game:** App
- **Category:** House & Home (alternative: Productivity)
- **Tags:** Home management, Shopping list, Medicine reminder (pick the closest ones Play Console offers)
- **Contact email:** rafiullah.into@gmail.com
- **Privacy policy URL:** the public page that shows the text of `docs/privacy-policy.md`.
  The app's drawer opens `https://sites.google.com/view/ghar-khata/home`
  (`PRIVACY_POLICY_URL` in `navigation/AppDrawer.kt`). Make sure that page shows the
  **Ghar Stock** policy and that Play Console uses the same URL.

## App content declarations
- **Ads:** No, the app does not contain ads
- **App access:** All functionality is available without special access (no login)
- **Content rating:** Everyone (questionnaire: no violence, no user-to-user content, no sharing of location, no purchases of digital goods yet)
- **Target audience:** 13 and over (the privacy policy says the app is not meant for children under 13). Not designed for children.
- **Health apps declaration:** Medication management / reminders (the app only records doses the user enters; it gives no medical advice and does not diagnose or treat)
- **Financial features:** None
- **Government app:** No
- **News app:** No

## Data safety answers
- Data collected: None
- Data shared: None
- The app does not use the internet. All data is stored on the device. Users can export a backup file to a location they choose.
- Users can delete their data by deleting records in the app, clearing app data, or uninstalling the app

## Permissions
The app asks for no permissions. It sends no notifications; all alerts are shown inside the app.

## Pricing
Free. No in-app purchases yet (see the next section).

---

## Planned: payments (not built yet)

Payment is **not in the app yet**. Do not mention it in the Play Store descriptions until it ships,
because Play only allows the listing to describe features the app actually has.

**Plan:** paid features will be sold through **Google Play Billing** (in-app purchase or subscription).
Google Play requires its own billing for digital features inside a Play app. Payments are handled by
Google Play; the app never sees card or bank details.

When the payment release is ready, update these before publishing it:

1. **App:** add the Play Billing library. This adds the `INTERNET` and
   `com.android.vending.BILLING` permissions, so the "no internet permission" claim is no longer true.
2. **Full description:** add a short section saying which features are free and which are paid, and change
   "with no internet permission" to say the internet is used only to buy and restore purchases through Google Play.
   All grocery, stock and medicine data still stays on the phone.
3. **Short description:** remove "Offline." if it is no longer accurate.
4. **Pricing:** Play Console marks the app as **Contains in-app purchases**; create the products or
   subscriptions in Monetize > Products.
5. **Data safety:** Financial info > **Purchase history** is collected (by Google Play, to process the payment
   and restore the purchase). Not shared, not used for ads. Data is encrypted in transit.
6. **Content rating:** answer **Yes** to "purchases of digital goods" and resubmit the questionnaire.
7. **Privacy policy:** the payment section in `docs/privacy-policy.md` already covers this. Remove the
   "not available yet" wording and update the effective date.
8. **Permissions section above:** replace it with the two new permissions and why they are needed.
