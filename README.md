# CampaignBriefLab

Aplicación Java para generar un brief inicial de campaña de forma determinista y auditable.

## Problema

Marketing, diseño y ventas suelen empezar una campaña con información incompleta o dispersa.

## Implementación

- `CampaignBrief`: modelo de dominio inmutable.
- `toMarkdown()`: salida reutilizable en documentación.
- `Main`: entrada CLI para probar el flujo sin infraestructura.
- `index.html`: demo visual para revisión rápida.

## Uso

```bash
mvn compile exec:java -Dexec.args="Software contable Pymes Generar leads Demo gratis"
```

## Stack

Java 17 y Maven.

## Siguiente evolución

Agregar plantillas por industria, validación de campos y generación de variantes para pruebas A/B.