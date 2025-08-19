package com.ss.android.ugc.aweme.miniluna.viprefactor.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CommerceInfoRequest {

    @SerializedName("includes")
    public final List<String> includes;

    public final CommerceInfoRequest copy(List<String> list) {
        return new CommerceInfoRequest(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CommerceInfoRequest) && Intrinsics.areEqual(this.includes, ((CommerceInfoRequest) obj).includes);
    }

    public int hashCode() {
        List<String> list = this.includes;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceInfoRequest(includes=");
        sb.append(this.includes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getIncludes() {
        return this.includes;
    }

    public CommerceInfoRequest() {
        this(null);
    }

    public CommerceInfoRequest(List<String> list) {
        this.includes = list;
    }
}
