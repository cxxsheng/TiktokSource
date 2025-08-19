package com.ss.android.ugc.aweme.rewarded_ad.pendant;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class Response<T> implements Serializable {

    @SerializedName("data")
    public final T data;

    @SerializedName("err_no")
    public final int errorNo;

    @SerializedName("err_tips")
    public final String errorTips;
    public String rawResponse;

    public final T getData() {
        return this.data;
    }

    public final int getErrorNo() {
        return this.errorNo;
    }

    public final String getErrorTips() {
        return this.errorTips;
    }

    public final String getRawResponse() {
        return this.rawResponse;
    }

    public Response() {
        this(-1, null, null);
    }

    public final String toJson() {
        String json = GsonProtectorUtils.toJson(new Gson(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void setRawResponse(String str) {
        this.rawResponse = str;
    }

    public Response(int i, String str, T t2) {
        this.errorNo = i;
        this.errorTips = str;
        this.data = t2;
    }
}
