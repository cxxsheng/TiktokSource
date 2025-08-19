package com.ss.android.ugc.aweme.openplatform.settings;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes37.dex */
public final class OpenPlatformAuthBackBean {

    @SerializedName("lynx")
    public final Integer lynx;

    /* renamed from: native, reason: not valid java name */
    @SerializedName("native")
    public final Integer f51native;

    public final Integer getLynx() {
        return this.lynx;
    }

    public final Integer getNative() {
        return this.f51native;
    }

    public OpenPlatformAuthBackBean() {
        this(0, 0);
    }

    public OpenPlatformAuthBackBean(Integer num, Integer num2) {
        this.lynx = num;
        this.f51native = num2;
    }
}
