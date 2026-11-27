public class Service {
    private EmailService emailService = new EmailService();
    private RelatorioRepository repository = new RelatorioRepository();
    private PdfGenerator pdfGenerator = new PdfGenerator();

    public void enviarRelatorioCliente(Usuario user) {
        Relatorio relatorio = repository.consultar(user);
        PdfDoc documentoPdf = pdfGenerator.generate(relatorio);
        emailService.send(user.email, documentoPdf);
    }
}
