package com.cam;

import org.teavm.interop.Export;

public class Template {

    public static final int OP_01 = 1;
    public static final int OP_02 = 2;

    public static void main(String[] args) {
        // Inicialización si fuera necesaria
    }

    @Export(name = "runFunction")
    public static String runFunction(int id, String valor) {
        switch (id) {
            case OP_01:
                return respuesta01(valor);
            case OP_02:
                return respuesta02();
            default:
                return "<span style='color:red'>OP_CODE no válido</span>";
        }
    }

    public static String respuesta01(String valor) {
        return "<div style='background:#e0f7fa; padding:10px; border-radius:5px;'>" +
                "<h3>¡Hola " + valor + "!</h3>" +
                "<p>Este HTML ha sido generado íntegramente en <b>Java</b> y enviado a través de Wasm.</p>" +
                "</div>";
    }
    public static String respuesta02() {
        return "<div style='background:#e0f7fa; padding:10px; border-radius:5px;'>" +
                "<h3>¡Hola Mundo!</h3>" +
                "<p>Este HTML ha sido generado íntegramente en <b>Java</b> y enviado a través de Wasm.</p>" +
                "</div>";
    }
}