# Radig Anti-AFK — Minecraft 26.4

Radig Anti-AFK es un mod **solo cliente** para Minecraft Java **26.4** y Java **25**. Esta rama incluye ediciones para Fabric (Loader 0.20.1+ y Fabric API 0.169.2+26.4) y Forge (67.0.0+).

## Funciones
- Acciones anti-AFK aleatorias: agacharse, saltar, caminar y girar suavemente.
- Intervalo configurable, opciones para activar/desactivar acciones, duración y ángulos.
- Regreso aproximado mediante movimiento inverso (no garantiza volver a la coordenada exacta).
- HUD con contador de tiempo para la próxima acción.
- Pantalla de opciones en dos páginas.
- Persistencia en `config/radigantiafk.json` e importación opcional de `radigantiafk-client.toml` si existe.

## Controles
- **F9**: activar/desactivar Anti-AFK.
- **F8**: abrir configuración.
- Son reasignables en Controles de Minecraft.

## Desarrollo
En una instalación de **JDK 25**, abrir el directorio del loader en VS Code y ejecutar:

Fabric:

```powershell
.\gradlew.bat clean build
.\gradlew.bat runClient
```

Forge:

```powershell
.\gradlew.bat -p forge clean build
.\gradlew.bat -p forge runClient
```

JAR Fabric: `build/libs/radigantiafk-fabric-mc26.4-1.0.0.jar`.
JAR Forge: `forge/build/libs/radigantiafk-forge-mc26.4-1.0.0.jar`.

## Notas
- No requiere instalarse en el servidor; solo se usa del lado cliente.
- Algunos servidores no permiten herramientas anti-AFK. Consulta sus reglas.
- Este mod no garantiza evitar el sistema AFK de todos los servidores.
- El ID `radigantiafk` se mantiene igual, pero los JAR de Forge y Fabric **no deben instalarse juntos**.

## Licencia
All Rights Reserved. Ver `LICENSE.txt`.
