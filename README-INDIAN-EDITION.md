# nanoMuse — Indian Edition 🇮🇳

A public mirror of [nanoMuse](https://github.com/nano-muse/nanoMuse) — an open-source personal agent that runs on every device you own — published under the **"Indian Edition"** label for this account.

> **GPL-3.0** — see [LICENSE](LICENSE). Original copyright belongs to the nanoMuse authors; see [NOTICE](NOTICE) and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).

## What's in here

| Path | What it is |
| --- | --- |
| `android/` | Android app + native deps (proot, ish-arm64, ffmpeg, rclone) |
| `nanomuse/` | Core Python agent: sandbox, background worker, phone operator, bridge, vault, calendar |
| `cloud/` | Cloud services and API |
| `site/` | Landing page and promo media |
| `docs/` | Documentation and localisations |
| `demo/` | Demo harnesses |

## Notes for this mirror

- `android/deps/proot` and `android/deps/ish` ship as **plain files** instead of git submodules, so a plain `git clone` gets everything without `--recursive`.
- No build artefacts of the original were included; build per `CONTRIBUTING.md`.

## License

GPL-3.0-only, inherited from upstream. Any fork of this mirror must stay GPL-3.0-only.