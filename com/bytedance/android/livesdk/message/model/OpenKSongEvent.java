package com.bytedance.android.livesdk.message.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class OpenKSongEvent {
    public final MusicPanel LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenKSongEvent)) {
            return false;
        }
        OpenKSongEvent openKSongEvent = (OpenKSongEvent) obj;
        return Intrinsics.areEqual(this.LIZ, openKSongEvent.LIZ) && Intrinsics.areEqual(this.LIZIZ, openKSongEvent.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenKSongEvent(musicPanel=");
        sb.append(this.LIZ);
        sb.append(", source=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MusicPanel getMusicPanel() {
        return this.LIZ;
    }

    public final String getSource() {
        return this.LIZIZ;
    }

    public OpenKSongEvent(MusicPanel musicPanel, String str) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        this.LIZ = musicPanel;
        this.LIZIZ = str;
    }
}
