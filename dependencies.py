"""Fetch the two compile dependencies for Fabric 1.20.1. Requires Python 3."""
import hashlib
from pathlib import Path
from urllib.request import urlopen

deps = {
    "modmenu": ("mOgUt4GM/versions/lEkperf6/modmenu-7.2.2.jar",
                "a041b0f0305ffa5eb90120aa23768e1cfbb27583904b1751e3783c0f69382f1a"),
    "yacl": ("1eAoo2KR/versions/dvS5DjUA/yet_another_config_lib_v3-3.6.6%2B1.20.1-fabric.jar",
             "7a2389ca436ea8f7abee787d6373f9526deece5d06785f3623b7fe89bd9b31ac")
}
folder = Path(__file__).resolve().parent / "libs"
folder.mkdir(exist_ok=True)
for name, (url, expected) in deps.items():
    target = folder / (name + ".jar")
    if target.exists() and hashlib.sha256(target.read_bytes()).hexdigest() == expected:
        print(name, "verified")
        continue
    with urlopen("https://cdn.modrinth.com/data/" + url, timeout=45) as response:
        data = response.read()
    if hashlib.sha256(data).hexdigest() != expected:
        raise ValueError("Unexpected SHA-256 for " + name)
    target.write_bytes(data)
