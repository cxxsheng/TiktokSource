package com.bytedance.android.shopping.store.home.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ShopHeaderVideoInfo implements Serializable {

    @SerializedName("aweme_module")
    public String awemeMoule;

    public final String getAwemeMoule() {
        return this.awemeMoule;
    }

    public final void setAwemeMoule(String str) {
        this.awemeMoule = str;
    }
}
