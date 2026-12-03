package com.inteleyenlab.campaign;

public record CampaignBrief(String product, String audience, String objective, String offer) {
    public String toMarkdown() {
        return """
        # Campaign brief
        - Producto: %s
        - Audiencia: %s
        - Objetivo: %s
        - Oferta: %s
        - Ángulo: resolver un problema concreto con una prueba simple y un siguiente paso claro.
        """.formatted(product, audience, objective, offer);
    }
}