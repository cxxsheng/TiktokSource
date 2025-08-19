package com.bytedance.bdp.appbase.service.protocol.media.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpAudioResult {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Object LIZLLL;

    public final BdpAudioResult copy(boolean z, int i, String str, Object obj) {
        return new BdpAudioResult(z, i, str, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BdpAudioResult)) {
            return false;
        }
        BdpAudioResult bdpAudioResult = (BdpAudioResult) obj;
        return this.LIZ == bdpAudioResult.LIZ && this.LIZIZ == bdpAudioResult.LIZIZ && Intrinsics.areEqual(this.LIZJ, bdpAudioResult.LIZJ) && Intrinsics.areEqual(this.LIZLLL, bdpAudioResult.LIZLLL);
    }

    public int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Object obj = this.LIZLLL;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpAudioResult(success=");
        sb.append(this.LIZ);
        sb.append(", errCode=");
        sb.append(this.LIZIZ);
        sb.append(", errMsg=");
        sb.append(this.LIZJ);
        sb.append(", result=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getErrCode() {
        return this.LIZIZ;
    }

    public final String getErrMsg() {
        return this.LIZJ;
    }

    public final Object getResult() {
        return this.LIZLLL;
    }

    public final boolean getSuccess() {
        return this.LIZ;
    }

    public BdpAudioResult(boolean z, int i, String str, Object obj) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = obj;
    }
}
