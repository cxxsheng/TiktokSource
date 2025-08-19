package com.bytedance.android.shopping.store.home.entity;

import X.C599610NWy;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECStoreTabRenderConfig implements Serializable {
    public static final C599610NWy Companion = new C599610NWy();

    @SerializedName("size")
    public Integer size;

    @SerializedName("tmp_id")
    public String tmpId;

    @SerializedName("token")
    public String token;

    public final Integer getSize() {
        return this.size;
    }

    public final String getTmpId() {
        return this.tmpId;
    }

    public final String getToken() {
        return this.token;
    }

    public final void setSize(Integer num) {
        this.size = num;
    }

    public final void setTmpId(String str) {
        this.tmpId = str;
    }

    public final void setToken(String str) {
        this.token = str;
    }
}
