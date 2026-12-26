# nanoMuse Personal — independent Android edition

This source tree builds a separate Android application (`app.nanomuse.personal`, displayed as
**nanoMuse Personal**). It preserves the existing Android UI, music/media implementation,
provider catalogue, model metadata asset, agent tools, memory, device permissions and Sentinel
approval flow.

## Independence policy

- No relay is configured by default. The app does not use the original project's hosted relay,
  account system, developer-funded allowance or credit pool.
- The original project's `nanomuse.cn` domain and all its subdomains are rejected as relay URLs,
  both when a relay is entered and when a stored relay URL is read.
- A user may optionally configure a relay they operate or trust. This is not required for direct
  provider use; a self-hosted relay is only needed for the relay-backed multi-device features.
- Upstream announcements, release checks and repository-star prompts are disabled. This build
  is updated by installing an APK produced from the user's own source tree.
- The first-run path configures a provider rather than asking the user to sign in to an upstream
  account.
- The upstream source/license attribution remains in About and in the repository. Those links
  are informational; they are not runtime service dependencies.

## No-credit model use

The original provider catalogue and bundled `models-dev-api.json` model metadata are preserved.
The Android app already supports OpenAI-compatible local endpoints such as Ollama, LM Studio and
vLLM, plus direct third-party providers.

- A local endpoint does not incur per-request API charges, but the inference server and model
  weights must be installed and running on a device or computer that the phone can reach.
- Hosted models listed with zero input/output pricing may still require a free provider account
  or API key, have rate limits, or change their free-tier terms. The catalogue is metadata, not a
  guarantee that a provider will serve a model for free forever.
- The app does not add or spend credits on the original developer's behalf. A user can still
  incur charges if they deliberately configure a paid third-party provider or a paid model.

There is no bundled on-device Android LLM runtime in this edition. A truly standalone, offline
phone-only model engine would be a separate engineering task and is not claimed here.

## Build

Use Android Studio with JDK 17, Android SDK compileSdk 36, NDK r28+, and CMake 3.22.1. Follow the
Android native dependency steps in [`android/BUILDING.md`](../android/BUILDING.md), then run from
`android/src/android`:

```bash
./gradlew :app:assembleDebug
```

The supplied source ZIP does not contain the `android/deps/proot` submodule contents, and this
execution environment has no Android SDK or downloadable Gradle distribution. Therefore this
source change has not been compiled into an APK here. Initialize/build the required native
submodule and build in Android Studio before installing it on a phone.
