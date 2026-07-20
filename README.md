# St. Stephen's School Financial Record System — Android App

A native Android app (Kotlin + Jetpack Compose + Room) that replicates the
St. Stephen's Nursery, Primary and Secondary School financial record workbook,
fully offline. All data is stored locally on the device — nothing leaves the phone.

## What it covers

| Original spreadsheet sheet | App screen |
|---|---|
| Dashboard | **Dashboard** tab — expected revenue, collections, outstanding, discounts, pupil counts, bus/activity breakdowns, per term, auto-calculated |
| Student Financial Record + Student Register | **Students** tab — add/search/filter pupils by class, tap into a pupil's First/Second/Third Term financial record |
| Fee Structure + First/Second/Third/New Intake Fee Breakdown | **Fee Setup** tab — per-class, per-term admission/admin/tuition/other-charges fees, plus bus fee by location |
| Discount Breakdown + Lists | **Lists** tab — manage discount types and their amounts (dropdown option lists for activity, payment method, etc. ship pre-loaded and match the original workbook) |
| Per-class sheets (Creche, Pre-Nursery, …, SS 3) | Replaced by the **Class filter** on the Students tab — no need for 17 duplicate sheets |

Each term stands alone, exactly like the original workbook — balances never carry over between terms.

Formulas replicated exactly:
- `Total Fee = Admission Fee + Administrative Fee + Termly Tuition + Bus Fee + Other Charges Fee + Activity Fee − Discount Amount`
- `Total Payment = First Payment + Second Payment + Third Payment`
- `Total Fee Paid = Total Payment + Bus Payment`
- `Outstanding Balance = Total Fee − Total Fee Paid`

## How to turn this into an installable APK (no computer needed after this)

1. Create a new **public or private GitHub repository** (e.g. `st-stephens-finance`).
2. Upload every file/folder in this project into that repository, keeping the folder structure exactly as-is (the `.github/workflows/build-apk.yml` file must end up at that same path in the repo).
3. Once pushed, go to the repo's **Actions** tab on GitHub. A workflow called **"Build APK"** will run automatically (it also runs any time you push a change, or you can click "Run workflow" manually).
4. Wait for the green checkmark (a few minutes).
5. Open the finished run, scroll to **Artifacts**, and download **`st-stephens-finance-debug-apk`** — it's a zip containing `app-debug.apk`.
6. Transfer that `.apk` file to an Android phone (via email, Google Drive, WhatsApp, USB, etc.), open it, and allow "install from unknown sources" if prompted. That's it — the app installs and runs fully offline.

You do not need Android Studio, a computer with Android tools, or any account other than GitHub.

## If you want to edit the app yourself later

- Open this folder in Android Studio (Giraffe or newer) — it will recognize it as a standard Gradle/Kotlin project.
- All screens are in `app/src/main/java/com/ststephens/finance/ui/`.
- All data models and the local database are in `app/src/main/java/com/ststephens/finance/data/`.
- Default fee amounts, classes, and dropdown lists are seeded in `AppDatabase.kt` — edit the `seed()` function there to change what a fresh install starts with (existing installs on phones won't be affected by changing the seed; only new installs get new seed data).

## Notes

- The Fee Setup and Lists screens let the school edit values `directly in the app` — no need to re-download the app when fees change each term.
- Currency is displayed as Naira (₦).
- Data lives in the app's private storage (Room/SQLite database). Uninstalling the app deletes its data, so consider periodically exporting a backup of the phone (a future version could add CSV export/import if needed).
