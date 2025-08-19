package com.ss.android.ugc.aweme.miniapp.bdp.service.share;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MiniAppShareTask {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public boolean LIZLLL;
    public MiniAppShareState LJ;
    public final MiniAppShareResultHandler LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniAppShareTask)) {
            return false;
        }
        MiniAppShareTask miniAppShareTask = (MiniAppShareTask) obj;
        return Intrinsics.areEqual(this.LIZ, miniAppShareTask.LIZ) && Intrinsics.areEqual(this.LIZIZ, miniAppShareTask.LIZIZ) && this.LIZJ == miniAppShareTask.LIZJ && this.LIZLLL == miniAppShareTask.LIZLLL && this.LJ == miniAppShareTask.LJ && Intrinsics.areEqual(this.LJFF, miniAppShareTask.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        MiniAppShareState miniAppShareState = this.LJ;
        int iHashCode2 = (i + (miniAppShareState == null ? 0 : miniAppShareState.hashCode())) * 31;
        MiniAppShareResultHandler miniAppShareResultHandler = this.LJFF;
        return iHashCode2 + (miniAppShareResultHandler != null ? miniAppShareResultHandler.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppShareTask(miniAppId=");
        sb.append(this.LIZ);
        sb.append(", shareId=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", isBackToMiniApp=");
        sb.append(this.LIZLLL);
        sb.append(", shareState=");
        sb.append(this.LJ);
        sb.append(", shareResultHandler=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public MiniAppShareTask(String miniAppId, String shareId, long j, MiniAppShareState miniAppShareState, MiniAppShareResultHandler miniAppShareResultHandler) {
        Intrinsics.checkNotNullParameter(miniAppId, "miniAppId");
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        this.LIZ = miniAppId;
        this.LIZIZ = shareId;
        this.LIZJ = j;
        this.LIZLLL = false;
        this.LJ = miniAppShareState;
        this.LJFF = miniAppShareResultHandler;
    }
}
