
package com.mycompany.nequi;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReciboDigital {

    public static void generar(String usuario, String cuenta, String operacion, double monto, double saldoFinal) {
        try {
            // Crear carpeta 'recibos' si no existe
            File folder = new File("recibos");
            if (!folder.exists()) {
                folder.mkdir();
            }

            // Nombre del archivo PDF
            String nombreArchivo = "recibos/recibo_" + cuenta + ".pdf";

            // Crear PDF
            PdfWriter writer = new PdfWriter(nombreArchivo);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            // Fecha y hora actuales
            String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            // Agregar contenido al PDF
            document.add(new Paragraph("----- RECIBO DIGITAL -----"));
            document.add(new Paragraph("Fecha: " + fecha));
            document.add(new Paragraph("Usuario: " + usuario));
            document.add(new Paragraph("Cuenta: " + cuenta));
            document.add(new Paragraph("Operación: " + operacion));
            document.add(new Paragraph("Monto: $" + monto));
            document.add(new Paragraph("Saldo final: $" + saldoFinal));
            document.add(new Paragraph("--------------------------"));

            // Cerrar documento
            document.close();

            System.out.println("Recibo PDF generado: " + nombreArchivo);
        } catch (IOException e) {
            System.out.println("Error al generar el recibo PDF: " + e.getMessage());
        }
    }
}


