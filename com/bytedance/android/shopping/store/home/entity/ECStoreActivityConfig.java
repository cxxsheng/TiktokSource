package com.bytedance.android.shopping.store.home.entity;

import X.C599600NWx;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECStoreActivityConfig implements Serializable {
    public static final C599600NWx Companion = new C599600NWx();

    @SerializedName("tmp_id")
    public String tmpId;

    @SerializedName("token")
    public String token;

    public final String getTmpId() {
        return this.tmpId;
    }

    public final String getToken() {
        return this.token;
    }

    public final void setTmpId(String str) {
        this.tmpId = str;
    }

    public final void setToken(String str) {
        this.token = str;
    }
}
