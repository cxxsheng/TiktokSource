package com.ss.android.ugc.aweme.playlet.tab.ug;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeDataParams {

    @SerializedName("drawerData")
    public FeDataParamsDrawData drawerData = new FeDataParamsDrawData();

    public final FeDataParamsDrawData getDrawerData() {
        return this.drawerData;
    }

    public final void setDrawerData(FeDataParamsDrawData feDataParamsDrawData) {
        Intrinsics.checkNotNullParameter(feDataParamsDrawData, "<set-?>");
        this.drawerData = feDataParamsDrawData;
    }
}
