package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes9.dex */
public final class AdvancedCameraSetting {

    /* renamed from: default, reason: not valid java name */
    @SerializedName("default_setting")
    public String f34default;

    @SerializedName("desc")
    public String desc;

    @SerializedName("id")
    public String id;

    public final String getDefault() {
        return this.f34default;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getId() {
        return this.id;
    }

    public final void setDefault(String str) {
        this.f34default = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setId(String str) {
        this.id = str;
    }
}
