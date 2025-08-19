package com.ss.android.ad.lynx.api.model;

/* loaded from: classes40.dex */
public final class TemplateDataInfo {
    public final int cacheSource;
    public boolean fromCache;
    public final int source;
    public final byte[] templateData;
    public String templateUrl;

    public final int getCacheSource() {
        return this.cacheSource;
    }

    public final boolean getFromCache() {
        return this.fromCache;
    }

    public final int getSource() {
        return this.source;
    }

    public final byte[] getTemplateData() {
        return this.templateData;
    }

    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    public final boolean isSuccess() {
        byte[] bArr = this.templateData;
        if (bArr == null || bArr.length == 0) {
            return false;
        }
        return true;
    }

    public final void setFromCache(boolean z) {
        this.fromCache = z;
    }

    public final void setTemplateUrl(String str) {
        this.templateUrl = str;
    }

    public TemplateDataInfo(byte[] bArr, String str, int i, int i2) {
        this.templateData = bArr;
        this.templateUrl = str;
        this.source = i;
        this.cacheSource = i2;
    }
}
