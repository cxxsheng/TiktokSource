package com.ss.android.ugc.aweme.visionsearch.model.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class VisionSearchRsp implements Serializable {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra extra;

    @SerializedName("data")
    public Data response;

    @SerializedName("status_code")
    public Integer statusCode;

    public final VisionSearchRsp copy(Data data, Integer num, Extra extra) {
        return new VisionSearchRsp(data, num, extra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisionSearchRsp)) {
            return false;
        }
        VisionSearchRsp visionSearchRsp = (VisionSearchRsp) obj;
        return Intrinsics.areEqual(this.response, visionSearchRsp.response) && Intrinsics.areEqual(this.statusCode, visionSearchRsp.statusCode) && Intrinsics.areEqual(this.extra, visionSearchRsp.extra);
    }

    public int hashCode() {
        Data data = this.response;
        int iHashCode = (data == null ? 0 : data.hashCode()) * 31;
        Integer num = this.statusCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Extra extra = this.extra;
        return iHashCode2 + (extra != null ? extra.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisionSearchRsp(response=");
        sb.append(this.response);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final Data getResponse() {
        return this.response;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public VisionSearchRsp() {
        this(null, null, null);
    }

    public final void setExtra(Extra extra) {
        this.extra = extra;
    }

    public final void setResponse(Data data) {
        this.response = data;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public VisionSearchRsp(Data data, Integer num, Extra extra) {
        this.response = data;
        this.statusCode = num;
        this.extra = extra;
    }
}
