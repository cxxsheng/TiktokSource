package com.ss.android.ugc.aweme.miniapp.bdp.service.share;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MiniAppShareResult {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final MiniAppShareResultExtra LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniAppShareResult)) {
            return false;
        }
        MiniAppShareResult miniAppShareResult = (MiniAppShareResult) obj;
        return Intrinsics.areEqual(this.LIZ, miniAppShareResult.LIZ) && this.LIZIZ == miniAppShareResult.LIZIZ && this.LIZJ == miniAppShareResult.LIZJ && Intrinsics.areEqual(this.LIZLLL, miniAppShareResult.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        MiniAppShareResultExtra miniAppShareResultExtra = this.LIZLLL;
        return iHashCode + (miniAppShareResultExtra == null ? 0 : miniAppShareResultExtra.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppShareResult(shareId='");
        sb.append(this.LIZ);
        sb.append("', isSuccess=");
        sb.append(this.LIZIZ);
        sb.append(", isCancel= ");
        sb.append(this.LIZJ);
        sb.append(",  extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public MiniAppShareResult(String shareId, boolean z, boolean z2, MiniAppShareResultExtra miniAppShareResultExtra) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        this.LIZ = shareId;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = miniAppShareResultExtra;
    }
}
