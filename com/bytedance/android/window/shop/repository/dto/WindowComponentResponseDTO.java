package com.bytedance.android.window.shop.repository.dto;

import X.C0NY6;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class WindowComponentResponseDTO extends CommerceBaseResponse {

    @SerializedName("components")
    public final List<C0NY6> components;

    @SerializedName("extra_schema")
    public final String extraSchema;

    @SerializedName("log_extra")
    public final Map<String, String> logExtra;

    public final List<C0NY6> getComponents() {
        return this.components;
    }

    public final String getExtraSchema() {
        return this.extraSchema;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }
}
