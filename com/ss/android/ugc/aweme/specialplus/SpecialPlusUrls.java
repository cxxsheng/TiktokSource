package com.ss.android.ugc.aweme.specialplus;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SpecialPlusUrls {

    @SerializedName("open_url")
    public String openUrl = "";

    @SerializedName("web_url")
    public String webUrl = "";

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public final void setOpenUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.openUrl = str;
    }

    public final void setWebUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.webUrl = str;
    }
}
