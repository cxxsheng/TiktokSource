package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MultiBlockResult {

    @SerializedName("result")
    public final Boolean result;

    @SerializedName("sec_uid")
    public final String secUid;

    @SerializedName("uid")
    public final String uid;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiBlockResult)) {
            return false;
        }
        MultiBlockResult multiBlockResult = (MultiBlockResult) obj;
        return Intrinsics.areEqual(this.uid, multiBlockResult.uid) && Intrinsics.areEqual(this.secUid, multiBlockResult.secUid) && Intrinsics.areEqual(this.result, multiBlockResult.result);
    }

    public final int hashCode() {
        String str = this.uid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secUid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.result;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiBlockResult(uid=");
        sb.append(this.uid);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(", result=");
        sb.append(this.result);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.result;
    }

    public final String LIZIZ() {
        return this.secUid;
    }

    public final String LIZJ() {
        return this.uid;
    }

    public MultiBlockResult() {
        this(null, null, Boolean.FALSE);
    }

    public MultiBlockResult(String str, String str2, Boolean bool) {
        this.uid = str;
        this.secUid = str2;
        this.result = bool;
    }
}
