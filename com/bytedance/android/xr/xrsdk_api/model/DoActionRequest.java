package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DoActionRequest {
    public final Long aweme_id;

    public final DoActionRequest copy(Long l) {
        return new DoActionRequest(l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DoActionRequest) && Intrinsics.areEqual(this.aweme_id, ((DoActionRequest) obj).aweme_id);
    }

    public int hashCode() {
        Long l = this.aweme_id;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoActionRequest(aweme_id=");
        sb.append(this.aweme_id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getAweme_id() {
        return this.aweme_id;
    }

    public DoActionRequest() {
        this(null);
    }

    public DoActionRequest(Long l) {
        this.aweme_id = l;
    }
}
