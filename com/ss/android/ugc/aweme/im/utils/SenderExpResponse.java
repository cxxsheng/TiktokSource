package com.ss.android.ugc.aweme.im.utils;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes29.dex */
public final class SenderExpResponse extends BaseResponse implements Serializable {

    @SerializedName("exp_result")
    public final Map<String, ExpResult> expMap;

    @SerializedName("ignore")
    public final boolean ignore;

    public final Map<String, ExpResult> getExpMap() {
        return this.expMap;
    }

    public final boolean getIgnore() {
        return this.ignore;
    }
}
