"""Recreate the original 1.0.0 release archive from the Gradle-built classes and resources."""
from pathlib import Path
import hashlib
import zipfile

root = Path(__file__).resolve().parent
filename = "ArmorHiderIrisSmooth-1.0.0-fabric-26.3.jar"
source = root / "build" / "libs" / filename
target = root / "build" / "original" / filename
target.parent.mkdir(parents=True, exist_ok=True)

# Match the timestamp, ordering and file modes from the original Python/Windows build.
def add(out, name, data, permissions):
    info = zipfile.ZipInfo(name, date_time=(2026, 12, 14, 21, 42, 40))
    info.create_system = 0
    info.external_attr = permissions << 16
    out.writestr(info, data, compress_type=zipfile.ZIP_DEFLATED)


with zipfile.ZipFile(source) as compiled, zipfile.ZipFile(target, "w") as release:
    add(release, "META-INF/MANIFEST.MF", b"Manifest-Version: 1.0\r\n\r\n", 0o600)
    contents = [n for n in compiled.namelist() if not n.endswith("/") and not n.startswith("META-INF/")]
    for name in sorted(contents, key=lambda n: (n.count("/"), n)):
        add(release, name, compiled.read(name), 0o100666)

print(target)
print("SHA-256", hashlib.sha256(target.read_bytes()).hexdigest())
