package com.ss.android.ugc.aweme.partshow;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class JumpEntranceInfo {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Aweme LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JumpEntranceInfo)) {
            return false;
        }
        JumpEntranceInfo jumpEntranceInfo = (JumpEntranceInfo) obj;
        return Intrinsics.areEqual(this.LIZ, jumpEntranceInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, jumpEntranceInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, jumpEntranceInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, jumpEntranceInfo.LIZLLL);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (((context == null ? 0 : context.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Aweme aweme = this.LIZLLL;
        return iHashCode2 + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JumpEntranceInfo(context=");
        sb.append(this.LIZ);
        sb.append(", entrance=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", aweme=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme getAweme() {
        return this.LIZLLL;
    }

    public final Context getContext() {
        return this.LIZ;
    }

    public final String getEntrance() {
        return this.LIZIZ;
    }

    public final String getEventType() {
        return this.LIZJ;
    }

    public JumpEntranceInfo(Context context, String entrance, String str, Aweme aweme) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        this.LIZ = context;
        this.LIZIZ = entrance;
        this.LIZJ = str;
        this.LIZLLL = aweme;
    }
}
