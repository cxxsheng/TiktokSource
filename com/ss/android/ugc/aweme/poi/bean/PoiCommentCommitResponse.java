package com.ss.android.ugc.aweme.poi.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PoiCommentCommitResponse implements Serializable {

    @SerializedName("has_rate")
    public final Boolean hasRate;

    @SerializedName("status_code")
    public final Integer status_code;

    @SerializedName("status_msg")
    public final String status_msg;

    public final PoiCommentCommitResponse copy(Integer num, String str, Boolean bool) {
        return new PoiCommentCommitResponse(num, str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiCommentCommitResponse)) {
            return false;
        }
        PoiCommentCommitResponse poiCommentCommitResponse = (PoiCommentCommitResponse) obj;
        return Intrinsics.areEqual(this.status_code, poiCommentCommitResponse.status_code) && Intrinsics.areEqual(this.status_msg, poiCommentCommitResponse.status_msg) && Intrinsics.areEqual(this.hasRate, poiCommentCommitResponse.hasRate);
    }

    public int hashCode() {
        Integer num = this.status_code;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.status_msg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.hasRate;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCommentCommitResponse(status_code=");
        sb.append(this.status_code);
        sb.append(", status_msg=");
        sb.append(this.status_msg);
        sb.append(", hasRate=");
        sb.append(this.hasRate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getHasRate() {
        return this.hasRate;
    }

    public final Integer getStatus_code() {
        return this.status_code;
    }

    public final String getStatus_msg() {
        return this.status_msg;
    }

    public PoiCommentCommitResponse() {
        this(null, null, null);
    }

    public PoiCommentCommitResponse(Integer num, String str, Boolean bool) {
        this.status_code = num;
        this.status_msg = str;
        this.hasRate = bool;
    }
}
