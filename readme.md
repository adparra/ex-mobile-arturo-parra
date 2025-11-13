# SwagLabs Mobile Automation - Proyecto de Automatización

Proyecto de automatización de pruebas mobile para la aplicación SwagLabs utilizando Serenity BDD, Cucumber, y Appium.


## Prerequisitos

### Software Requerido

| Software | Versión Mínima | 
|----------|----------------|
| Java JDK | 11 o superior  | 
| Maven | 3.9.1          |
| Node.js | 20.19.5        | 
| Appium | 3.1.0          | 
| Android Studio | 2023.1+        |

---

## Preparación del Entorno

### Paso 1: Instalar Java JDK 11 (o superior)

### Paso 2: Instalar Maven (3.9.1)

### Paso 3: Instalar Android Studio y Android SDK

**Configuración en Android Studio:**

1. Selecciona **"Standard Installation"**
2. Acepta todas las licencias
3. Espera a que descargue el Android SDK
4. Ve a `Tools > SDK Manager`
5. En la pestaña **SDK Platforms**, marca:
   - Android 13.0 (API Level 33)
6. En la pestaña **SDK Tools**, marca:
   - Android SDK Build-Tools
   - Android Emulator
   - Android SDK Platform-Tools
   - Intel x86 Emulator Accelerator (HAXM)
7. Haz clic en **"Apply"** y espera la descarga

### Paso 4: Configurar Variables de Entorno Android

### Paso 5: Crear Android Virtual Device (AVD)

1. Abre Android Studio
2. Ve a `Tools > Device Manager`
3. Haz clic en `Create Device`
4. Selecciona `Pixel 6` → `Next`
5. Descarga la imagen del sistema `API 33 (Android 13.0)` --> `Next`
6. Configura:
   - **AVD Name:** `Pixel_6_API_33`
   - **Startup orientation:** Portrait
7. Haz clic en `Finish`
8. Inicia el emulador haciendo clic en el botón -->

### Paso 6: Instalar Node.js y NPM

### Paso 7: Instalar Appium

### Paso 8: Descargar e Instalar la APK de SwagLabs

```bash
# Crear directorio para la APK
mkdir -p ~/apps

# Descargar la APK
cd ~/apps
wget https://github.com/saucelabs/sample-app-mobile/releases/download/2.7.1/Android.SauceLabs.Mobile.Sample.app.2.7.1.apk

# Iniciar el emulador (si no está corriendo)
emulator -avd Pixel_6_API_33 &

# Esperar a que el emulador inicie completamente (verificar con adb)
adb wait-for-device

# Instalar la APK
adb install Android.SauceLabs.Mobile.Sample.app.2.7.1.apk

# Verificar que se instaló
adb shell pm list packages | grep swaglabs
```

### Paso 9: Iniciar Appium Server

```bash
# Terminal 1: Iniciar Appium en el puerto 4723 (por defecto)
appium

# Deberías ver algo como:
# [Appium] Welcome to Appium v2.5.1
# [Appium] Appium REST http interface listener started on 0.0.0.0:4723
```

## Cómo correr el proyecto

### Instalar Dependencias Maven

```bash
# Descargar todas las dependencias del proyecto
mvn clean install -DskipTests

# Este comando:
# - Descarga todas las dependencias especificadas en pom.xml
# - Compila el código fuente
# - Salta la ejecución de tests (solo instalación)
```

**Tiempo estimado:** 5-10 minutos (dependiendo de tu conexión)

---

## Configuración

### Ajustar la Ruta de la APK

Edita el archivo `src/test/resources/serenity.conf`:

```hocon
appium {
  # Ajusta esta ruta según la ubicación de tu APK
  app = "${user.dir}/src/test/resources/apps/Android.SauceLabs.Mobile.Sample.app.2.7.1.apk"
}
```

### Configurar el Dispositivo Virtual

Si usaste un nombre diferente para tu AVD, actualiza en `serenity.conf`:

```hocon
appium {
  deviceName = "TU_NOMBRE_DE_AVD"  # Ejemplo: Pixel_6_API_33
  platformVersion = "13.0"           # Versión de Android del emulador
}
```

---

## Ejecución de Pruebas

### Prerequisitos para Ejecutar

**Verificar antes de ejecutar:**

```bash
# 1. Verificar que el emulador esté corriendo
adb devices
# Deberías ver algo como:
# emulator-5554   device

# 2. Verificar que Appium esté corriendo
# En otra terminal, ejecutar:
appium
# Debe mostrar: Appium REST http interface listener started on 0.0.0.0:4723

# 3. Verificar que la APK esté instalada
adb shell pm list packages | grep swaglabs
# Debe mostrar: package:com.swaglabsmobileapp
```

### Ejecutar Todas las Pruebas

```bash
# Ejecutar todos los tests y generar reportes
mvn clean verify

# Este comando:
# 1. Limpia el proyecto (clean)
# 2. Ejecuta los tests de integración (verify)
# 3. Genera los reportes de Serenity
```

### Ejecutar por Tags Específicos

```bash
# Solo pruebas smoke
mvn clean verify -Dcucumber.filter.tags="@smoke"

# Solo pruebas de login exitoso
mvn clean verify -Dcucumber.filter.tags="@login_exitoso"

# Solo pruebas negativas
mvn clean verify -Dcucumber.filter.tags="@negative"
```
---

## Reportes

### Abrir el Reporte de Serenity

```bash
# Opción 1: Desde línea de comandos
xdg-open target/site/serenity/index.html

# Opción 2: Usando Firefox
firefox target/site/serenity/index.html

# Opción 3: Usando Chrome
google-chrome target/site/serenity/index.html

# Opción 4: Navegador por defecto
open target/site/serenity/index.html
```

---

## Notas Importantes

1. **Mantén Appium corriendo**: Antes de ejecutar las pruebas, asegúrate de que el servidor de Appium esté activo.

2. **Emulador debe estar iniciado**: El emulador Android debe estar completamente iniciado y visible en `adb devices`.

3. **Primera ejecución**: La primera vez que ejecutes los tests, Maven descargará todas las dependencias. Esto puede tomar varios minutos.

4. **Ruta de la APK**: Verifica que la ruta de la APK en `serenity.conf` sea correcta para tu sistema.
---
