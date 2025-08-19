package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MultiDeleteResult {

    @SerializedName("cid")
    public final String cid;

    @SerializedName("result")
    public final Boolean result;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiDeleteResult)) {
            return false;
        }
        MultiDeleteResult multiDeleteResult = (MultiDeleteResult) obj;
        return Intrinsics.areEqual(this.cid, multiDeleteResult.cid) && Intrinsics.areEqual(this.result, multiDeleteResult.result);
    }

    public final int hashCode() {
        String str = this.cid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.result;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiDeleteResult(cid=");
        sb.append(this.cid);
        sb.append(", result=");
        sb.append(this.result);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.cid;
    }

    public final Boolean LIZIZ() {
        return this.result;
    }

    public MultiDeleteResult() {
        this(null, Boolean.FALSE);
    }

    public MultiDeleteResult(String str, Boolean bool) {
        this.cid = str;
        this.result = bool;
    }
}
