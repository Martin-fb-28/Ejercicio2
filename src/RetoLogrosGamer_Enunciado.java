import static java.lang.Math.max;

public class RetoLogrosGamer_Enunciado {
    public static void main(String[] args) {


        // ============================================================

        // RETO FINAL – Mini sistema de logros (multijuego)

        // ============================================================

        // OBJETIVO:

        // Implementa un sistema que, a partir de estadísticas de una partida,

        // calcule y muestre los LOGROS desbloqueados por el jugador.

        //

        // ------------------------------------------------------------


        // 1) DECLARA ESTAS VARIABLES DE ENTRADA (asigna valores fijos para probar):

        //    - String juego: "Fortnite", "LoL", "Minecraft", "Pokemon"

        //    - int kills

        //    - int muertes

        //    - int asistencias

        //    - int tiempoMin: minutos jugados

        //    - int objetivos: (torres destruidas, bosses, capturas, construcciones…)

        //    - boolean desconexion: true si el jugador se desconectó en mitad

        //    - int dañoHecho

        //    - int dañoRecibido

        //    - int oro: moneda conseguida

        String juego1 = "Fortnite";
        String juego2 = "Lol";
        String juego3 = "Minecraft";
        String juego4 = "Pokemon";


            int kills = 19;
            int muertes = 4;
            int asistencias = 2;
            int tiempomin = 40;
            int objetivos = 4;
            boolean desconexion = false;
            boolean hahabidoRQ = (desconexion == true && tiempomin < 5);
            int dañohecho = 2000;
            int dañorecibido = 230;
            int oro = 600;

        // ------------------------------------------------------------

        // 2) NORMAS GENERALES (usa if / else if / else y condiciones compuestas):

        //    -  Si desconexion es true y tiempoMin < 5 → imprimir:

        //         "Logro NEGATIVO: Rage Quit 😠"

        //      IMPORTANTE: si ocurre esto, NO concedas otros logros de "PRO"

        //      en la misma partida (prioridad negativa).

        hahabidoRQ = (desconexion == true && tiempomin < 5);
        if (hahabidoRQ == true) {
            System.out.println(" Logro negativo: Rage Quit ");
        } else if (hahabidoRQ == false) {
            System.out.println(" Puede recibir logros PRO ");
        }


        //    - Calcula KDA = (kills + asistencias) / max(1, muertes)

        //      (evita división por 0 usando Math.max).


        double kd = (kills + asistencias) / max(1, muertes);


        //    - Clasificación por KDA (elige SOLO UNA, la primera que cumpla):

        //        KDA ≥ 5          → "Jugador PRO"

        //        3 ≤ KDA < 5      → "Jugador BUENO"

        //        1 ≤ KDA < 3      → "Jugador NORMAL"

        //        KDA < 1          → "Jugador NOOB"


        if (kd >= 5) {
            System.out.println(" Jugador PRO ");
        } else if (kd >= 3 && kd < 5) {
            System.out.println(" Jugador BUENO ");
        } else if (kd >= 1 && kd < 3) {
            System.out.println(" Jugador NORMAL ");
        } else if (kd < 1) {
            System.out.println(" Jugador NOOB ");
        }


        //    - Logros básicos independientes (pueden acumularse):

        //        kills >= 10                    → "Logro: Cazador experto 🏹"

        //        muertes == 0 && kills >= 5     → "Logro: Intocable 👑"

        //        tiempoMin > 60                 → "Logro: Maratón gamer ⏱️"

        //        dañoHecho > dañoRecibido*2     → "Logro: Dominio total 💥"

        //        objetivos >= 3                 → "Logro: Objetivos de mapa 🎯"

        if (kills >= 10) {
            System.out.println(" Logro: Cazador Experto ");
        }
        if (muertes == 0 && kills >= 5) {
            System.out.println(" Logro: Intocable ");
        }
        if (tiempomin > 60) {
            System.out.println(" Logro: Maratón gamer ");
        }
        if (dañohecho > dañorecibido * 2) {
            System.out.println(" Logro: Dominio total ");
        }
        if (objetivos >= 3) {
            System.out.println(" Logro: Objetivos de mapa ");
        }


        // ------------------------------------------------------------

        // 3) REGLAS ESPECÍFICAS POR JUEGO (selecciona por valor de 'juego'):

        //    - Fortnite:

        //        si kills >= 15 && muertes <= 2 → "Victoria agresiva (Fortnite) 🔫"

        //        si oro >= 2000                 → "Ahorrista de V-Bucks (Fortnite) 💰"

        if (kills >= 15 && muertes <= 2) {
            System.out.println(" Victoria agresiva ");
        }
        if (oro >= 2000) {
            System.out.println(" Ahorrista de Vbucks ");
        }


        //    - LoL:

        //        si objetivos >= 2 && asistencias >= 10 → "Shotcaller (LoL) 🗣️"

        //        si dañoHecho >= 30000 && muertes <= 3  → "Carry principal (LoL) 🛡️"

        if (objetivos >= 2 && asistencias >= 10) {
            System.out.println(" Shotcaller ");
        }
        if (dañohecho >= 30000 && muertes <= 3) {
            System.out.println(" Carry principal ");
        }

        //    - Minecraft:

        //        si tiempoMin >= 45 && dañoRecibido == 0 → "Superviviente pacífico (MC) 🌿"

        //        si objetivos >= 5                        → "Constructor incansable (MC) 🧱"

        if (tiempomin >= 45 && dañorecibido == 0) {
            System.out.println(" Superviviente pacífico ");
        }
        if (objetivos >= 5) {
            System.out.println(" Constructor incansable ");
        }


        //    - Pokemon:

        //        si kills >= 6 && dañoRecibido <= 1000 → "Entrenador maestro (PKMN) 🧢"

        //        si asistencias >= 3                   → "Apoyo del equipo (PKMN) 🤝"

        if (kills >= 6 && dañorecibido <= 1000) {
            System.out.println(" Entrenador maestro ");
        }
        if (asistencias >= 3) {
            System.out.println(" Apoyo del equipo ");
        }

        // ------------------------------------------------------------

        // 4) PRIORIDADES Y EXCLUSIONES (orden y anidación de if):

        //    - Si se activa "Rage Quit 😠", NO mostrar "Jugador PRO".

        //    - Si muertes == 0 && kills == 0 && asistencias == 0 && tiempoMin < 2:

        //        imprimir "Partida inválida: AFK" y NO mostrar más logros.

        if (hahabidoRQ == true) {
            System.out.println("No Jugador pro");
        }
        if (muertes == 0 && kills == 0 && asistencias == 0 & tiempomin < 2) {
            System.out.println(" Partida inválida: AFK ");
        }

        // ------------------------------------------------------------

        // 5) SALIDA (impresiones sugeridas):

        //    - Resumen de entrada (todas las estadísticas)

        //    - KDA calculado

        //    - Rango por KDA (solo uno)

        //    - Lista de logros desbloqueados (varios posibles)

        //    - Mensajes de exclusión si corresponde (p. ej., Rage Quit / AFK)

        // kills = 19;
        // muertes = 4;
        // asistencias = 2;
        // tiempomin = 40;
        // objetivos = 4;
        // desconexion = false;
        // hahabidoRQ= no
        // dañohecho = 20
        // dañorecibido = 230;
        // oro = 600;
        // kd = 5,25
        // rango por kd = PLATINO
        // Logros desbloqueados = "Cazador experto", " Dominio total", " Objetivos del mapa"
        // Mensajes de exclusión = "Rage quit = False", "AFK = False".

        // 6) PRUEBAS RÁPIDAS (cambia las variables y ejecuta varias veces):

        //    CASO A: LoL, kills=12, muertes=2, asist=15, tiempo=38, obj=3, desc=false, dañoH=32000, dañoR=9000, oro=1500

            // Se obtienen los logros cazador experto, dominio total, objetivos de mapa, shotcaller, carry principal y apoyo del equipo

        //    CASO B: Fortnite, kills=16, muertes=2, asist=3, tiempo=25, obj=1, desc=false, dañoH=18000, dañoR=6000, oro=2300

            // Se obtienen los logros cazador experto, dominio total, victoria agresiva, ahorrista de vbucks y apoyo del equipo

        //    CASO C: Minecraft, kills=0, muertes=0, asist=0, tiempo=1, obj=0, desc=false, dañoH=0, dañoR=0, oro=0

            // Se obtienen los logros partida invalida : afk

        //    CASO D: Pokemon, kills=7, muertes=0, asist=4, tiempo=50, obj=2, desc=false, dañoH=5000, dañoR=800, oro=800

            // Se obtienen los logros intocable, dominio total, entrenador maestro y apoyo del equipo

        //    CASO E: (cualquier juego), desconexion=true, tiempoMin=3

            // No hay logros


        // ------------------------------------------------------------

        // 7) EXTENSIONES OPCIONALES (sube dificultad):

        //    - Suma un "score" total: +10 por logro normal, +20 por logros PRO.

        //    - Si score ≥ 40 y no hubo Rage Quit → "MVP de la jornada 🏆".

        //    - Si dañoRecibido == 0 y tiempoMin ≥ 30 → "Perfect Defense 🧱".

        //    - Si (juego == "LoL" || juego == "Fortnite") && (kills + asistencias) ≥ 25 → "Impacto masivo 🌪️".

        //    - Prioriza validaciones: AFK y Rage Quit antes que el resto.

        //    - Usa if anidados para practicar flujo de decisión.

        //

        // ------------------------------------------------------------

        // PISTAS TÉCNICAS:

        //    - Usa double para KDA (decimales).

        //    - Usa Math.max(1, muertes) para evitar dividir por cero.

        //    - Estructura tu código por bloques: validaciones iniciales → KDA → logros básicos → logros por juego → extras.

        //

        // ------------------------------------------------------------

        // IMPLEMENTACIÓN:

        //  - Escribe debajo tu solución con muchos if/else if/else.

        //  - No uses arrays ni bucles (opcional), céntrate en condiciones.

        //  - Ejecuta varias veces cambiando los valores de entrada.


        // ======= TU CÓDIGO AQUÍ =======


    }

}

