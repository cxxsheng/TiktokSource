package com.bytedance.android.ug.expore.widget.minigame;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class GetPromotionInfoResp implements Serializable {

    @SerializedName("bubbles")
    public final List<Bubbles> bubbles;

    @SerializedName("err_msg")
    public final String errorMsg;

    @SerializedName("err_no")
    public final int errorNo;

    public final GetPromotionInfoResp copy(List<Bubbles> list, String errorMsg, int i) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        return new GetPromotionInfoResp(list, errorMsg, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetPromotionInfoResp)) {
            return false;
        }
        GetPromotionInfoResp getPromotionInfoResp = (GetPromotionInfoResp) obj;
        return Intrinsics.areEqual(this.bubbles, getPromotionInfoResp.bubbles) && Intrinsics.areEqual(this.errorMsg, getPromotionInfoResp.errorMsg) && this.errorNo == getPromotionInfoResp.errorNo;
    }

    public int hashCode() {
        List<Bubbles> list = this.bubbles;
        return ((((list == null ? 0 : list.hashCode()) * 31) + this.errorMsg.hashCode()) * 31) + this.errorNo;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetPromotionInfoResp(bubbles=");
        sb.append(this.bubbles);
        sb.append(", errorMsg=");
        sb.append(this.errorMsg);
        sb.append(", errorNo=");
        sb.append(this.errorNo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Bubbles> getBubbles() {
        return this.bubbles;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final int getErrorNo() {
        return this.errorNo;
    }

    public GetPromotionInfoResp() {
        this(null, "", 0);
    }

    public GetPromotionInfoResp(List<Bubbles> list, String errorMsg, int i) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.bubbles = list;
        this.errorMsg = errorMsg;
        this.errorNo = i;
    }
}
