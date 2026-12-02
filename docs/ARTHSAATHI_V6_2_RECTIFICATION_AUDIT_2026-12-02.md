# ArthSaathi V6.2 Rectification Audit — 2 December 2026

## Branch control
- Protected source: `arthsaathi-v6.2-locked-final-baseline` (not modified).
- Rectification working branch: `arthsaathi-v6.2-rectification-2026-12-02`.
- Working branch is based on `arthsaathi-recovery-v6.2-base-2026-10-23`, which is 32 commits ahead of the documented active architecture branch and contains the recovery UI acceptance test and later repayment/insurance/TTMM/logo changes.
- APK is not approved until this branch's exact commit passes CI and the resulting artifact is inspected.

## Source-confirmed findings
1. Login OTP is generated locally and displayed in the dialog as a demo code. This is not live SMS authentication. A real OTP provider and credentials are not present in the inspected flow.
2. Language selection only displays a toast; it does not switch application resources or translate screens.
3. Registration collects a name and mobile only. The home screen previously displayed the name but no user-selected profile photograph or editable profile screen.
4. Repayment screen contains a date text field and validates yyyy-MM-dd text; it does not invoke a calendar picker. User's required calendar interaction is not met.
5. Asset Vault's manual form does exist and document scanning is optional. However, the generic property form does not expose separate Plot No. and Khata No. fields.
6. Insurance screen has manual entry, but the policy type is a free-text field, not a dropdown of insurance categories. It also blocks saving unless four registered party profiles (insurer, policyholder, insured, nominee) are selected, even where the user needs to manually record available policy details.
7. The V6.2 master design and logo freeze documents already define the canonical logo, radiant-gold compass/A-gateway/journey-road/star mark, blue/gold wordmark, navy/blue/teal/gold palette, and tagline. Those are to be preserved, not redesigned.
8. The recovery branch workflow runs compile, unit tests, architecture/source checks and emulator UI acceptance. A passing compile alone is not sufficient for release.

## Changes made in this rectification branch
- Added `ProfileActivity`: edit account name, choose/persist a profile photograph using Android document picker, display registered mobile, save profile, and log out.
- Registered `ProfileActivity` in AndroidManifest.
- Added profile photograph and View/Edit Profile entry point to the V6.2 home header.
- Added this branch to the V6.2 build workflow push trigger so commits are subject to build and test gates.

## Remaining rectification queue
- Replace demo OTP with configured provider-backed OTP; do not call demo OTP production authentication.
- Implement real English/Hindi resource-based language switching.
- Render loan-wise monthly/demand-wise instalment schedule with paid/early/late/unpaid states; repayment date now uses Android DatePickerDialog.
- Validate and test Plot No., Khata No., area and address in property capture.
- Validate insurance-category dropdown and manual party/policy details in end-to-end tests; preserve consent/privacy rules.
- Review and test Protect, Grow, Legacy, Legal Assistance, MIS and Asset Vault crash paths.
- Verify actual assets/liabilities against source records, including empty-state handling.
- Run full UI acceptance, data-persistence and regression tests. Check APK produced from exact branch commit.

## Release gate
No APK may be described as rectified/release-ready unless the workflow succeeds, emulator acceptance succeeds, artifact is downloaded and inspected, and the artifact commit matches the rectification branch head. Any external OTP, Google Calendar or other provider integration that lacks credentials must be clearly marked as not live.

## CI observation
- The workflow file now includes the rectification branch in its push trigger. The available GitHub workflow-run lookup returned no run for the latest rectification commit at the time of this update; therefore build and emulator acceptance remain unverified, and no APK is being issued.
