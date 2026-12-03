package com.inteleyenlab.campaign;

public final class Main {
    public static void main(String[] args) {
        var brief = new CampaignBrief(
            args.length > 0 ? args[0] : "Producto demo",
            args.length > 1 ? args[1] : "Pymes de Colombia",
            args.length > 2 ? args[2] : "Generar leads",
            args.length > 3 ? args[3] : "Demo o diagnóstico inicial"
        );
        System.out.println(brief.toMarkdown());
    }
}