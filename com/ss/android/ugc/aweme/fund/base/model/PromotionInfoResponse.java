package com.ss.android.ugc.aweme.fund.base.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PromotionInfoResponse implements Serializable {

    @SerializedName("RetCode")
    public String code;

    @SerializedName("RetMsg")
    public String msg;

    @SerializedName("PutResultMap")
    public Map<String, PutResult> resultMap;

    @SerializedName("RetStatus")
    public String status;

    public final PromotionInfoResponse copy(String str, String str2, String str3, Map<String, PutResult> map) {
        return new PromotionInfoResponse(str, str2, str3, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionInfoResponse)) {
            return false;
        }
        PromotionInfoResponse promotionInfoResponse = (PromotionInfoResponse) obj;
        return Intrinsics.areEqual(this.status, promotionInfoResponse.status) && Intrinsics.areEqual(this.code, promotionInfoResponse.code) && Intrinsics.areEqual(this.msg, promotionInfoResponse.msg) && Intrinsics.areEqual(this.resultMap, promotionInfoResponse.resultMap);
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.code;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.msg;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, PutResult> map = this.resultMap;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Map<String, PutResult> getResultMap() {
        return this.resultMap;
    }

    public final String getStatus() {
        return this.status;
    }

    public PromotionInfoResponse() {
        this(null, null, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionInfoResponse(status=");
        sb.append(this.status);
        sb.append(", code=");
        sb.append(this.code);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", resultMap=");
        sb.append(this.resultMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final void setResultMap(Map<String, PutResult> map) {
        this.resultMap = map;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public PromotionInfoResponse(String str, String str2, String str3, Map<String, PutResult> map) {
        this.status = str;
        this.code = str2;
        this.msg = str3;
        this.resultMap = map;
    }
}
