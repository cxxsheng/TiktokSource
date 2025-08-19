package com.ss.android.ugc.aweme.specialplus;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SpecialPlusLabels {

    @SerializedName("effect_ids")
    public String[] effectIds = new String[0];

    @SerializedName("vids")
    public String[] vids = new String[0];

    public final String[] getEffectIds() {
        return this.effectIds;
    }

    public final String[] getVids() {
        return this.vids;
    }

    public final void setEffectIds(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.effectIds = strArr;
    }

    public final void setVids(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.vids = strArr;
    }
}
