package com.ss.android.ugc.aweme.web.share.model;

/* loaded from: classes38.dex */
public class WebShareInfo {
    public String desc;
    public String image;
    public String imagePath;
    public String tips;
    public String title;
    public String url;
    public String urlV2;
    public String urlV2Version;

    public String getDesc() {
        return this.desc;
    }

    public String getImage() {
        return this.image;
    }

    public String getImagePath() {
        return this.imagePath;
    }

    public String getTips() {
        return this.tips;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUrlV2() {
        return this.urlV2;
    }

    public String getUrlV2Version() {
        return this.urlV2Version;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setImagePath(String str) {
        this.imagePath = str;
    }

    public void setTips(String str) {
        this.tips = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUrlV2(String str) {
        this.urlV2 = str;
    }

    public void setUrlV2Version(String str) {
        this.urlV2Version = str;
    }

    public WebShareInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.title = str;
        this.desc = str2;
        this.image = str3;
        this.url = str4;
        this.urlV2 = str5;
        this.urlV2Version = str6;
        this.tips = str7;
        this.imagePath = str8;
    }
}
