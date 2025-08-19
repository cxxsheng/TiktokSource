package com.ss.android.ugc.aweme.playlet.tab.ug;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeData {

    @SerializedName("key")
    public String key = "lynx_feed_popup";

    @SerializedName("visible")
    public boolean visible = true;

    @SerializedName("params")
    public FeDataParams params = new FeDataParams();

    public final String getKey() {
        return this.key;
    }

    public final FeDataParams getParams() {
        return this.params;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final void setVisible(boolean z) {
        this.visible = z;
    }

    public final void setKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.key = str;
    }

    public final void setParams(FeDataParams feDataParams) {
        Intrinsics.checkNotNullParameter(feDataParams, "<set-?>");
        this.params = feDataParams;
    }
}
