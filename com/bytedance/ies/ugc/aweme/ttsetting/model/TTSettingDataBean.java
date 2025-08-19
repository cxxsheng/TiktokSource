package com.bytedance.ies.ugc.aweme.ttsetting.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class TTSettingDataBean {

    /* renamed from: app, reason: collision with root package name */
    public TTSettingDataAppBean f7810app;

    /* renamed from: default, reason: not valid java name */
    public TTSettingDataDefaultBean f19default;

    @SerializedName("settings_time")
    public Long settingTime;

    public final TTSettingDataAppBean getApp() {
        return this.f7810app;
    }

    public final TTSettingDataDefaultBean getDefault() {
        return this.f19default;
    }

    public final Long getSettingTime() {
        return this.settingTime;
    }

    public final void setApp(TTSettingDataAppBean tTSettingDataAppBean) {
        this.f7810app = tTSettingDataAppBean;
    }

    public final void setDefault(TTSettingDataDefaultBean tTSettingDataDefaultBean) {
        this.f19default = tTSettingDataDefaultBean;
    }

    public final void setSettingTime(Long l) {
        this.settingTime = l;
    }
}
