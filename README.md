# Nova Client (Fabric 1.20.1)

Cliente de utilidades **del lado del cliente** con ClickGUI, pensado para **singleplayer** y servers propios o de
amigos que estén de acuerdo. No incluye ningún método para evadir anticheats ni para saltarte permisos de un
server o las protecciones de terreno de otro jugador: en un server con anticheat los módulos de combate y
movimiento van a ser detectados, y nada de esto te deja tocar o entrar a algo que el server no te autoriza.

## Controles del ClickGUI

- **Right Shift**: abrir / cerrar (se puede cambiar en Controles de Minecraft).
- Pestañas a la izquierda (**Combat / Movement / Render / Player**) para cambiar de categoría.
- Buscador arriba: escribí el nombre de un módulo para filtrarlo entre todas las categorías.
- **Click izquierdo** sobre un módulo: activar / desactivar.
- **Click derecho** sobre un módulo: desplegar sus ajustes (sliders, casillas, listas).
- **Click medio** sobre un módulo: asignarle una tecla (ESC la borra).
- Dentro de un ajuste tipo lista: click izquierdo pasa a la siguiente opción, click derecho a la anterior.
- **Rueda del mouse**: scroll si hay más módulos de los que entran en pantalla.
- Arrastrá la barra morada de arriba ("NOVA") para mover toda la ventana.
- Todo se guarda en `config/nova.json` (teclas y ajustes).

## Módulos

### Combat
| Módulo | Qué hace |
|---|---|
| KillAura | Ataca a la entidad más cercana dentro del rango. |
| TriggerBot | Ataca solo cuando tu mira apunta a una entidad. |
| AutoTotem | Mantiene un tótem en la mano secundaria. |
| Hitbox | Agranda el área para apuntar a otras entidades. |
| AutoClicker | Mantiene el click izquierdo apretado al CPS elegido. |
| Criticals | Salta justo antes del golpe para ayudar al crítico (no lo garantiza). |
| AntiKnockback | Reduce el empuje que recibís al ser golpeado. |
| Aimbot | Gira la cámara hacia el enemigo más cercano (no ataca solo). |
| AutoArmor | Se pone la mejor armadura disponible en tu inventario. |
| AutoShield | Levanta el escudo cuando hay un enemigo cerca. |
| FastPlace | Coloca bloques en repetición mientras mantenés click derecho. |
| AutoPot | Bebe una poción de curación/regeneración del hotbar con poca vida. |
| Surround | Tapa los 4 costados a tu altura con bloques del hotbar (versión simple). |
| KeepSprint | El sprint no se corta al atacar. |

### Movement
| Módulo | Qué hace |
|---|---|
| Fly | Volás libremente: espacio sube, shift baja. |
| Speed | Te movés más rápido. |
| AutoSprint | Corrés automáticamente al avanzar. |
| NoFall | Evita el daño por caída. |
| WaterWalk | Caminás sobre el agua en vez de hundirte. |
| NoClip | Atravesás paredes al moverte. **No te deja interactuar** con lo que atravesás si el server no te deja. |

### Render
| Módulo | Qué hace |
|---|---|
| ESP | Marca entidades a través de paredes. Estilos combinables: Glow (contorno), Box (caja 3D), Tracers (líneas), Beacon/antena (línea vertical visible de lejos). |
| XRay | Oculta todo salvo las categorías de bloques que marques (minerales, cofres, spawners, nether). |
| Fullbright | Visión nocturna constante, solo en tu cliente. |
| Zoom | Acerca la vista (asignale una tecla). |
| Trails | Dibuja el camino reciente de enemigos (y animales/jugadores si los activás). |
| Finder | Busca un tipo de bloque en un radio y lo marca; el HUD muestra cuántos y a qué distancia está el más cercano. |

### Player
| Módulo | Qué hace |
|---|---|
| Creative | Ejecuta `/gamemode creative` (necesitás trucos activados u OP: ver más abajo). |
| AutoRespawn | Reaparece automáticamente al morir. |

## Lo que a propósito NO está (y por qué)

- **"Creative" sin permiso del server**: el modo de juego lo controla y valida el server, no el cliente. Por eso
  este módulo solo ejecuta el comando normal — si no tenés permiso para usarlo ahí, el server lo va a rechazar
  igual, y no existe una forma honesta de evitarlo sin explotar el server.
- **Un módulo de "admin"/OP**: acceso no autorizado a un server que no es tuyo. No va a estar en este proyecto.
- **Bypass de protecciones de terreno** (WorldGuard, GriefPrevention, Lands, Towny, etc.): esas protecciones
  existen para que nadie entre o toque sin permiso. La forma real de conseguir acceso a la base de un amigo es
  que te agregue como miembro/trusted en esa protección — ahí vas a poder interactuar normalmente, con o sin
  este cliente.

## Compilar

Necesitás un **JDK 21 o superior** y conexión a internet (Gradle baja el resto solo).

```
./gradlew build        (Linux / Mac)
gradlew.bat build      (Windows)
```

El `.jar` queda en `build/libs/nova-client-1.0.0.jar` (no el que dice `-sources`).

## Instalar con TLauncher

1. Instalá un perfil **Fabric para 1.20.1** desde TLauncher (o el instalador oficial de Fabric).
2. Copiá a la carpeta `mods` (`.minecraft/mods`): el jar de Nova Client y **Fabric API 0.92.x para 1.20.1**.
3. Abrí el juego con ese perfil y apretá Right Shift dentro de un mundo.

## Notas

- **Fly / Speed / NoClip en server propio**: poné `allow-flight=true` en `server.properties`.
- **XRay**: usa el renderer vanilla; con Sodium/OptiFine/shaders puede no andar igual.
- **Surround / Criticals**: son versiones simples, no siempre van a funcionar perfecto en todos los casos.
- Los módulos nuevos de render (ESP Box/Tracers/Beacon, Trails, Finder) usan una API de dibujo de Fabric que
  no pude verificar compilando contra Minecraft real en este entorno — son los que más chance tienen de dar un
  error de compilación. Si pasa, pasame el error completo (`gradlew build` lo muestra) y lo arreglo.
