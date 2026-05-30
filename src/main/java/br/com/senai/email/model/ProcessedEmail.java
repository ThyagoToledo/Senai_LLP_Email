package br.com.senai.email.model;

/**
 * Modelo que representa os detalhes e o rastreamento do processamento de um endereço de e-mail.
 */
public class ProcessedEmail {
    private final String originalEmail;
    private String localPart;
    private String domainPart;
    private String cleanLocalPart;
    private String finalEmail;
    private boolean unique;
    private String transformationLog;

    public ProcessedEmail(String originalEmail) {
        this.originalEmail = originalEmail;
        this.unique = false;
        this.transformationLog = "";
    }

    public String getOriginalEmail() {
        return originalEmail;
    }

    public String getLocalPart() {
        return localPart;
    }

    public void setLocalPart(String localPart) {
        this.localPart = localPart;
    }

    public String getDomainPart() {
        return domainPart;
    }

    public void setDomainPart(String domainPart) {
        this.domainPart = domainPart;
    }

    public String getCleanLocalPart() {
        return cleanLocalPart;
    }

    public void setCleanLocalPart(String cleanLocalPart) {
        this.cleanLocalPart = cleanLocalPart;
    }

    public String getFinalEmail() {
        return finalEmail;
    }

    public void setFinalEmail(String finalEmail) {
        this.finalEmail = finalEmail;
    }

    public boolean isUnique() {
        return unique;
    }

    public void setUnique(boolean unique) {
        this.unique = unique;
    }

    public String getTransformationLog() {
        return transformationLog;
    }

    public void setTransformationLog(String transformationLog) {
        this.transformationLog = transformationLog;
    }

    @Override
    public String toString() {
        return String.format("%s -> %s (%s)", originalEmail, finalEmail, unique ? "Único" : "Duplicado");
    }
}
