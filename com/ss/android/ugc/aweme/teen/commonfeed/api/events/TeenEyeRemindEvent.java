package com.ss.android.ugc.aweme.teen.commonfeed.api.events;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenEyeRemindEvent {
    public final boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenEyeRemindEvent)) {
            return false;
        }
        TeenEyeRemindEvent teenEyeRemindEvent = (TeenEyeRemindEvent) obj;
        return this.LIZ == teenEyeRemindEvent.LIZ && Intrinsics.areEqual(this.LIZIZ, teenEyeRemindEvent.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenEyeRemindEvent(isShow=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAid() {
        return this.LIZIZ;
    }

    public final boolean isShow() {
        return this.LIZ;
    }

    public TeenEyeRemindEvent(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
