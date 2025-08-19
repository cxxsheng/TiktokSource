package com.ss.android.ugc.aweme.qrcode;

import java.io.Serializable;

/* loaded from: classes38.dex */
public class QRCodeParams implements Serializable {
    public String describe;
    public String douyinId;
    public String enterFrom;
    public String enterMethod;
    public String hashTagName;
    public boolean isEnterprisePoi;
    public boolean isEnterpriseUser;
    public boolean isHashTag;
    public String objectId;
    public String title;
    public int type;
    public String webDes;
    public String webImage;
    public String webUrl;

    public QRCodeParams() {
    }

    public String getDouyinId() {
        return this.douyinId;
    }

    public String getWebDes() {
        return this.webDes;
    }

    public String getWebImage() {
        return this.webImage;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public void setDouyinId(String str) {
        this.douyinId = str;
    }

    public void setWebDes(String str) {
        this.webDes = str;
    }

    public void setWebImage(String str) {
        this.webImage = str;
    }

    public void setWebUrl(String str) {
        this.webUrl = str;
    }

    public QRCodeParams(int i, String str, String str2) {
        this.type = i;
        this.objectId = str;
        this.hashTagName = "";
        this.enterFrom = str2;
    }

    public QRCodeParams(int i, String str, String str2, String str3) {
        this.type = i;
        this.objectId = str;
        this.hashTagName = "";
        this.enterFrom = str2;
        this.enterMethod = str3;
    }

    public QRCodeParams(int i, String str, boolean z, String str2, String str3) {
        this.type = i;
        this.objectId = str;
        this.isHashTag = z;
        this.hashTagName = str2;
        this.enterFrom = str3;
    }
}
