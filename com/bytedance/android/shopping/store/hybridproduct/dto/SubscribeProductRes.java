package com.bytedance.android.shopping.store.hybridproduct.dto;

import X.C605060NhV;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes53.dex */
public final class SubscribeProductRes extends CommerceBaseResponse {

    @SerializedName("button_display")
    public final String buttonDisplay;

    @SerializedName("fail_res")
    public final Map<String, String> failRes;

    @SerializedName("success_res")
    public final Map<String, C605060NhV> successRes;

    @SerializedName("toast_display")
    public final String toastDisplay;

    public final String getButtonDisplay() {
        return this.buttonDisplay;
    }

    public final Map<String, String> getFailRes() {
        return this.failRes;
    }

    public final Map<String, C605060NhV> getSuccessRes() {
        return this.successRes;
    }

    public final String getToastDisplay() {
        return this.toastDisplay;
    }
}
