package com.ss.android.ugc.aweme.sticker.presenter.handler;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AudioGraphParams {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioGraphParams)) {
            return false;
        }
        AudioGraphParams audioGraphParams = (AudioGraphParams) obj;
        return Intrinsics.areEqual(this.LIZ, audioGraphParams.LIZ) && this.LIZIZ == audioGraphParams.LIZIZ && this.LIZJ == audioGraphParams.LIZJ && this.LIZLLL == audioGraphParams.LIZLLL && this.LJ == audioGraphParams.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioGraphParams(effectId=");
        sb.append(this.LIZ);
        sb.append(", useOutPut=");
        sb.append(this.LIZIZ);
        sb.append(", useAudioGraph=");
        sb.append(this.LIZJ);
        sb.append(", useMicIn=");
        sb.append(this.LIZLLL);
        sb.append(", useBgm=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEffectId() {
        return this.LIZ;
    }

    public final boolean getUseAudioGraph() {
        return this.LIZJ;
    }

    public final boolean getUseBgm() {
        return this.LJ;
    }

    public final boolean getUseMicIn() {
        return this.LIZLLL;
    }

    public final boolean getUseOutPut() {
        return this.LIZIZ;
    }

    public /* synthetic */ AudioGraphParams(boolean z, boolean z2, boolean z3, boolean z4) {
        this(null, z, z2, z3, z4);
    }

    public AudioGraphParams(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
    }
}
