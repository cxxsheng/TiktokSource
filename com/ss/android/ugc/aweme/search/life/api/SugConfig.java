package com.ss.android.ugc.aweme.search.life.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SugConfig implements Serializable {

    @SerializedName("sug_server_extra")
    public String sugServerExtra = "";

    @SerializedName("sug_source")
    public String sugSource = "";

    public final String getSugServerExtra() {
        return this.sugServerExtra;
    }

    public final String getSugSource() {
        return this.sugSource;
    }

    public final void setSugServerExtra(String str) {
        this.sugServerExtra = str;
    }

    public final void setSugSource(String str) {
        this.sugSource = str;
    }
}
