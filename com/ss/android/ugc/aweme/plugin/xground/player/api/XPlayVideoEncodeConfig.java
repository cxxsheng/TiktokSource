package com.ss.android.ugc.aweme.plugin.xground.player.api;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class XPlayVideoEncodeConfig {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XPlayVideoEncodeConfig)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final Integer getCodecId() {
        return null;
    }

    public final Integer getCodecMode() {
        return null;
    }

    public final Integer getFps() {
        return null;
    }

    public final int getHeight() {
        return 0;
    }

    public final Integer getMaxBitrate() {
        return null;
    }

    public final Integer getMinBitrate() {
        return null;
    }

    public final int getWidth() {
        return 0;
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XPlayVideoEncodeConfig(width=");
        sb.append(0);
        sb.append(", height=");
        sb.append(0);
        sb.append(", fps=");
        sb.append((Object) null);
        sb.append(", maxBitrate=");
        sb.append((Object) null);
        sb.append(", minBitrate=");
        sb.append((Object) null);
        sb.append(", codecMode=");
        sb.append((Object) null);
        sb.append(", codecId=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
