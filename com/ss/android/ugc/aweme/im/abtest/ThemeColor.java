package com.ss.android.ugc.aweme.im.abtest;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes37.dex */
public final class ThemeColor {

    @SerializedName("config_type")
    public final Integer configType;

    /* renamed from: default, reason: not valid java name */
    @SerializedName("default")
    public final ColorUnit f40default;

    @SerializedName("im_message_ui_opt_v1")
    public final ColorUnit optionV1;

    public final ColorUnit getColorUnit() {
        return this.optionV1;
    }

    public final Integer getConfigType() {
        return this.configType;
    }

    public final ColorUnit getDefault() {
        return this.f40default;
    }

    public final ColorUnit getOptionV1() {
        return this.optionV1;
    }
}
