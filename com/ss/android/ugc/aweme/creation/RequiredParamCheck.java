package com.ss.android.ugc.aweme.creation;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RequiredParamCheck {
    public final Boolean enabled;

    public final RequiredParamCheck copy(Boolean bool) {
        return new RequiredParamCheck(bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RequiredParamCheck) && Intrinsics.areEqual(this.enabled, ((RequiredParamCheck) obj).enabled);
    }

    public int hashCode() {
        Boolean bool = this.enabled;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequiredParamCheck(enabled=");
        sb.append(this.enabled);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public RequiredParamCheck(Boolean bool) {
        this.enabled = bool;
    }
}
