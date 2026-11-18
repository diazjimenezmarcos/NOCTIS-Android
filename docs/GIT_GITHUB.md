# Publicar NOCTIS 0.1 en GitHub

El proyecto incluye un repositorio Git local con seis commits y la etiqueta anotada `v0.1`.

## Comprobar el historial
```bash
git status
git log --oneline --decorate
git tag
```

## Crear un repositorio remoto
1. En GitHub crea un repositorio vacío llamado `noctis-app`.
2. No añadas README, .gitignore ni licencia: ya existen en este proyecto.
3. Copia la URL HTTPS o SSH del repositorio.

## Conectar y subir
Sustituye `TU_USUARIO` por tu usuario real:
```bash
git remote add origin https://github.com/TU_USUARIO/noctis-app.git
git push -u origin main
git push origin v0.1
```

## Comprobar
```bash
git remote -v
git status
git show v0.1
```

No compartas tokens, contraseñas ni claves privadas. No subas `local.properties` ni archivos `.jks` o `.keystore`.
