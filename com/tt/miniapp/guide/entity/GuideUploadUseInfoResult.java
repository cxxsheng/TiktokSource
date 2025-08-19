package com.tt.miniapp.guide.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes43.dex */
public final class GuideUploadUseInfoResult {

    @SerializedName("biz_extra")
    public String bizExtra;

    @SerializedName("component_toast")
    public GuideComponentToastInfo componentToast;

    public final String getBizExtra() {
        return this.bizExtra;
    }

    public final GuideComponentToastInfo getComponentToast() {
        return this.componentToast;
    }

    public final void setBizExtra(String str) {
        this.bizExtra = str;
    }

    public final void setComponentToast(GuideComponentToastInfo guideComponentToastInfo) {
        this.componentToast = guideComponentToastInfo;
    }
}
