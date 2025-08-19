package com.bytedance.android.shopping.store.hybrid.entity;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public final class ECStoreHybridTabInitialDataResponseDTO extends CommerceBaseResponse {

    @SerializedName("block")
    public final JsonObject block;

    @SerializedName("bundle_url")
    public final String bundleUrl;

    @SerializedName("components")
    public final List<HashMap<String, Object>> components;

    @SerializedName("pass_through_fe")
    public final String passThrough2FE;

    public final JsonObject getBlock() {
        return this.block;
    }

    public final String getBundleUrl() {
        return this.bundleUrl;
    }

    public final List<HashMap<String, Object>> getComponents() {
        return this.components;
    }

    public final String getPassThrough2FE() {
        return this.passThrough2FE;
    }

    public ECStoreHybridTabInitialDataResponseDTO() {
        this(null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ECStoreHybridTabInitialDataResponseDTO(String str, List<? extends HashMap<String, Object>> list, String str2, JsonObject jsonObject) {
        this.bundleUrl = str;
        this.components = list;
        this.passThrough2FE = str2;
        this.block = jsonObject;
    }
}
