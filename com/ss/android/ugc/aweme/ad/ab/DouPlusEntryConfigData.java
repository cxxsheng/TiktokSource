package com.ss.android.ugc.aweme.ad.ab;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes18.dex */
public final class DouPlusEntryConfigData {

    @SerializedName("xiaoDian_title")
    public String douShopTitle;

    @SerializedName("live_xiaoDian_entryPath")
    public String ecpPath;

    public final String getDouShopTitle() {
        return this.douShopTitle;
    }

    public final String getEcpPath() {
        return this.ecpPath;
    }

    public DouPlusEntryConfigData() {
        this(null, null);
    }

    public final void setDouShopTitle(String str) {
        this.douShopTitle = str;
    }

    public final void setEcpPath(String str) {
        this.ecpPath = str;
    }

    public DouPlusEntryConfigData(String str, String str2) {
        this.ecpPath = str;
        this.douShopTitle = str2;
    }
}
