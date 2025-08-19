package com.ss.android.ugc.aweme.specialplus;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SpecialPlusTips {

    @SerializedName("try_tip")
    public String tryTip = "";

    public final String getTryTip() {
        return this.tryTip;
    }

    public final void setTryTip(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tryTip = str;
    }
}
