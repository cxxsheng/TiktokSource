package com.bytedance.android.shopping.api.anchorv3;

import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ECLubanData implements Serializable {
    public final boolean isLuban;
    public final String pageId;
    public final String qianchuanAB;
    public final String sourceType;

    public final String getPageId() {
        return this.pageId;
    }

    public final String getQianchuanAB() {
        return this.qianchuanAB;
    }

    public final String getSourceType() {
        return this.sourceType;
    }

    public final boolean isLuban() {
        return this.isLuban;
    }

    public ECLubanData() {
        this(false, null, null, null);
    }

    public ECLubanData(boolean z, String str, String str2, String str3) {
        this.isLuban = z;
        this.pageId = str;
        this.sourceType = str2;
        this.qianchuanAB = str3;
    }
}
