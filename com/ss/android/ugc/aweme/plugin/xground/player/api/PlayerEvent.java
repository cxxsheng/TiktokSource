package com.ss.android.ugc.aweme.plugin.xground.player.api;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PlayerEvent {
    public final int LIZ;
    public final JSONObject LIZIZ;

    static {
        new Companion(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayerEvent)) {
            return false;
        }
        PlayerEvent playerEvent = (PlayerEvent) obj;
        return this.LIZ == playerEvent.LIZ && Intrinsics.areEqual(this.LIZIZ, playerEvent.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        JSONObject jSONObject = this.LIZIZ;
        return i + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerEvent(code=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public PlayerEvent(int i, JSONObject jSONObject) {
        this.LIZ = i;
        this.LIZIZ = jSONObject;
    }
}
