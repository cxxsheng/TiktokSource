package com.ss.android.ugc.aweme.im.sdk.chat.menu.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;

/* loaded from: classes45.dex */
public final class DynamicComponentResponse extends BaseResponse {

    @SerializedName("dynamic_buttons")
    public Map<String, DynamicComponentInfo> a;

    public final Map<String, DynamicComponentInfo> LJJLIIIJLJLI() {
        return this.a;
    }
}
