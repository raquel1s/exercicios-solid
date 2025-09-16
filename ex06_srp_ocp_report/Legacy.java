class ReportData {
    public String title;
    public java.util.List<String> lines = new java.util.ArrayList<>();
}

interface ReportRenderer {
    byte[] render(ReportData data);
}

class PdfReportRenderer implements ReportRenderer{

    @Override
    public byte[] render(ReportData data) {
        return new byte[0];
    }
}

class CsvReportRenderer implements ReportRenderer {

    @Override
    public byte[] render(ReportData data) {
        return String.join("\n", data.lines).getBytes();
    }
}

class XlsReportRenderer implements  ReportRenderer {

    @Override
    public byte[] render(ReportData data) {
        return new byte[0];
    }
}

class ReportRendererFactory {
    public ReportRenderer getRenderer(String format){
        return switch (format) {
            case "PDF" -> new PdfReportRenderer();
            case "CSV" -> new CsvReportRenderer();
            case "XLS" -> new XlsReportRenderer();
            default -> throw new IllegalArgumentException("Unknown format: " + format);
        };
    }
}

class ReportService {
    byte[] generate(String format, ReportData data) {
        ReportRendererFactory rendererFactory = new ReportRendererFactory();
        ReportRenderer renderer = rendererFactory.getRenderer(format);
        return renderer.render(data);
    }
}

class Main6 {
    public static void main(String[] args) {
        ReportData data = new ReportData();
        data.title = "Relatório teste";
        data.lines.add("Linha 1");
        data.lines.add("Linha 2");

        ReportService service = new ReportService();
        System.out.println(new String(service.generate("CSV", data)));
        System.out.println(new String(service.generate("PDF", data)));
    }
}