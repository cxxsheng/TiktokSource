package com.bytedance.android.livesdkapi.browse;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LiveSubscriberJsEvent {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveSubscriberJsEvent)) {
            return false;
        }
        LiveSubscriberJsEvent liveSubscriberJsEvent = (LiveSubscriberJsEvent) obj;
        return Intrinsics.areEqual(this.LIZ, liveSubscriberJsEvent.LIZ) && Intrinsics.areEqual(this.LIZIZ, liveSubscriberJsEvent.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSubscriberJsEvent(eventName=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getParams() {
        return this.LIZIZ;
    }

    public LiveSubscriberJsEvent(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = map;
    }
}
