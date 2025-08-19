package com.ss.android.ugc.aweme.plugin.xground.player.api;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CloudGameBizEvent {
    public final int LIZ;
    public final Map<String, String> LIZIZ;

    static {
        new Companion(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloudGameBizEvent)) {
            return false;
        }
        CloudGameBizEvent cloudGameBizEvent = (CloudGameBizEvent) obj;
        return this.LIZ == cloudGameBizEvent.LIZ && Intrinsics.areEqual(this.LIZIZ, cloudGameBizEvent.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Map<String, String> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudGameBizEvent(code=");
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

    public final int getCode() {
        return this.LIZ;
    }

    public final Map<String, String> getData() {
        return this.LIZIZ;
    }

    public CloudGameBizEvent(int i, Map<String, String> map) {
        this.LIZ = i;
        this.LIZIZ = map;
    }
}
