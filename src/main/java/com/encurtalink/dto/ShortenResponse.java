package com.encurtalink.dto;

public class ShortenResponse {
    private String shortCode;
    private String shortLink;

    public ShortenResponse() {}
    public ShortenResponse(String shortCode, String shortLink) {
        this.shortCode = shortCode;
        this.shortLink = shortLink;
    }
    public String getShortCode() { return shortCode; }
    public void setShortCode(String shortCode) { this.shortCode = shortCode; }
    public String getShortLink() { return shortLink; }
    public void setShortLink(String shortLink) { this.shortLink = shortLink; }
}
