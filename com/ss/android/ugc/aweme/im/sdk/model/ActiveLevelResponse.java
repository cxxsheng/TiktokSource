package com.ss.android.ugc.aweme.im.sdk.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;

/* loaded from: classes45.dex */
public final class ActiveLevelResponse extends BaseResponse {

    @SerializedName("level_info")
    public Map<String, ActiveLevel> a;

    public final Map<String, ActiveLevel> LJJLIIIJLJLI() {
        return this.a;
    }
}
