package com.ss.android.ugc.awemepushapi;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes45.dex */
public final class PushGuideResponse extends BaseResponse implements Serializable {

    @SerializedName("data")
    public final Map<String, Object> pushGuide;

    public final Map<String, Object> getPushGuide() {
        return this.pushGuide;
    }
}
