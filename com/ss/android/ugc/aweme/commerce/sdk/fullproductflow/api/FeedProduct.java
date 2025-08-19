package com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class FeedProduct implements Serializable {

    @SerializedName("aweme")
    public String awemeString;

    public final String getAwemeString() {
        return this.awemeString;
    }

    public final void setAwemeString(String str) {
        this.awemeString = str;
    }
}
