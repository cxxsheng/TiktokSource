package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CanShowResponse {
    public Boolean can_show;

    public final CanShowResponse copy(Boolean bool) {
        return new CanShowResponse(bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CanShowResponse) && Intrinsics.areEqual(this.can_show, ((CanShowResponse) obj).can_show);
    }

    public int hashCode() {
        Boolean bool = this.can_show;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CanShowResponse(can_show=");
        sb.append(this.can_show);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getCan_show() {
        return this.can_show;
    }

    public CanShowResponse() {
        this(null);
    }

    public final void setCan_show(Boolean bool) {
        this.can_show = bool;
    }

    public CanShowResponse(Boolean bool) {
        this.can_show = bool;
    }
}
