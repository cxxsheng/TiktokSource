package com.bytedance.ies.ugc.aweme.photos.detail.flow.event;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PlayStateEvent {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayStateEvent)) {
            return false;
        }
        PlayStateEvent playStateEvent = (PlayStateEvent) obj;
        return Intrinsics.areEqual(this.LIZ, playStateEvent.LIZ) && Intrinsics.areEqual(this.LIZIZ, playStateEvent.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayStateEvent(id=");
        sb.append(this.LIZ);
        sb.append(", state=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PlayStateEvent(String str, String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = str;
        this.LIZIZ = state;
    }
}
