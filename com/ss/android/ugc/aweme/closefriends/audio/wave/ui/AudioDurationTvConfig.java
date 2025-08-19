package com.ss.android.ugc.aweme.closefriends.audio.wave.ui;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AudioDurationTvConfig {
    public final long LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final int LIZLLL;
    public final Integer LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioDurationTvConfig)) {
            return false;
        }
        AudioDurationTvConfig audioDurationTvConfig = (AudioDurationTvConfig) obj;
        return this.LIZ == audioDurationTvConfig.LIZ && this.LIZIZ == audioDurationTvConfig.LIZIZ && Float.compare(this.LIZJ, audioDurationTvConfig.LIZJ) == 0 && this.LIZLLL == audioDurationTvConfig.LIZLLL && Intrinsics.areEqual(this.LJ, audioDurationTvConfig.LJ) && this.LJFF == audioDurationTvConfig.LJFF;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iFloatToIntBits = ((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + this.LIZLLL) * 31;
        Integer num = this.LJ;
        return ((iFloatToIntBits + (num == null ? 0 : num.hashCode())) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDurationTvConfig(duration=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(", textSize=");
        sb.append(this.LIZJ);
        sb.append(", leftMargin=");
        sb.append(this.LIZLLL);
        sb.append(", minWidth=");
        sb.append(this.LJ);
        sb.append(", count=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ AudioDurationTvConfig(long j, int i, float f, int i2, Integer num) {
        this(j, i, f, i2, num, true);
    }

    public AudioDurationTvConfig(long j, int i, float f, int i2, Integer num, boolean z) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = i2;
        this.LJ = num;
        this.LJFF = z;
    }
}
