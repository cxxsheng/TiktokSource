package com.ss.android.ugc.aweme.search.model;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class TranscodingResponse implements Serializable {

    @SerializedName("code")
    public final int code = -1;

    @SerializedName("data")
    public final TranscodeInfo data;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final TranscodeExtra extra;

    @SerializedName("msg")
    public final String msg;

    @SerializedName("status")
    public final String status;

    public final int getCode() {
        return this.code;
    }

    public final TranscodeInfo getData() {
        return this.data;
    }

    public final TranscodeExtra getExtra() {
        return this.extra;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getStatus() {
        return this.status;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
