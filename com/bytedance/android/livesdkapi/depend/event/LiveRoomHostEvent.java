package com.bytedance.android.livesdkapi.depend.event;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes23.dex */
public final class LiveRoomHostEvent {
    public final String LIZ;
    public final String LIZIZ;

    public LiveRoomHostEvent() {
        this("", "");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{type: ");
        sb.append(this.LIZ);
        sb.append(", reason: ");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public LiveRoomHostEvent(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
