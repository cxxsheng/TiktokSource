package com.ss.android.ecom.pigeon.user.http.response;

import X.C1099430ebi;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class K3SResponse implements Serializable {
    public static final C1099430ebi Companion = new Object() { // from class: X.0ebi
    };

    @SerializedName("k3s_url")
    public String k3sUrl = "";

    @SerializedName("thumbnail_url")
    public String k3sThumbnailUrl = "";

    public final String getK3sThumbnailUrl() {
        return this.k3sThumbnailUrl;
    }

    public final String getK3sUrl() {
        return this.k3sUrl;
    }

    public final void setK3sThumbnailUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.k3sThumbnailUrl = str;
    }

    public final void setK3sUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.k3sUrl = str;
    }
}
