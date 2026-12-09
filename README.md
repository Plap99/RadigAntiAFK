# Radig Anti-AFK — Fabric 26.4

Edición Fabric **cliente** de Radig Anti-AFK para Minecraft Java **26.4**, Java **25**, Fabric Loader **0.20.1+** y **Fabric API 0.169.2+26.4**.

## Funciones
- Acciones anti-AFK aleatorias: agacharse, saltar, caminar y girar suavemente.
- Intervalo configurable, opciones para activar/desactivar acciones, duración y ángulos.
- Regreso aproximado mediante movimiento inverso (no garantiza volver a la coordenada exacta).
- HUD con contador de tiempo para la próxima acción.
- Pantalla de opciones en dos páginas.
- Persistencia en `config/radigantiafk.json` e importación opcional de `radigantiafk-client.toml` si existe.

## Controles
- **F9**: activar/desactivar Anti-AFK.
- **F8**: abrir configuración. En Forge era F7, pero aquí usamos F8 para evitar conflicto con RecordCraft.
- Son reasignables en Controles de Minecraft.

## Desarrollo
En una instalación de **JDK 25**, abrir este directorio en VS Code y ejecutar:

```powershell
.\gradlew.bat --version
.\gradlew.bat clean build
.\gradlew.bat runClient
```

El archivo de distribución esperado está en `build/libs/radigantiafk-fabric-mc26.4-1.0.0.jar`.

Validación local: `clean build` correcto; Minecraft 26.4 inició, cargó el mundo de prueba y permitió abrir y cerrar las dos páginas de ajustes con F8. F9 activó Anti-AFK y mostró su HUD. El perfil local de prueba conservaba una asignación antigua F7; al restablecerla, el F8 predeterminado funcionó.

## Notas
- No requiere instalarse en el servidor; solo se usa del lado cliente.
- Algunos servidores no permiten herramientas anti-AFK. Consulta sus reglas.
- Este mod no garantiza evitar el sistema AFK de todos los servidores.
- La rama Forge existente permanece intacta; esta rama contiene el port Fabric.
- El ID `radigantiafk` se mantiene igual, pero los JAR de Forge y Fabric **no deben instalarse juntos**.

## Licencia
All Rights Reserved. Ver `LICENSE.txt`.
