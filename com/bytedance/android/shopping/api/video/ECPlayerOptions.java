package com.bytedance.android.shopping.api.video;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ECPlayerOptions {
    public boolean LIZ;
    public final boolean LIZIZ;
    public int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public boolean LJII;
    public Bundle LJIIIIZZ;

    public ECPlayerOptions() {
        this(false, false, 0, 0, 0, false, false, false, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECPlayerOptions)) {
            return false;
        }
        ECPlayerOptions eCPlayerOptions = (ECPlayerOptions) obj;
        return this.LIZ == eCPlayerOptions.LIZ && this.LIZIZ == eCPlayerOptions.LIZIZ && this.LIZJ == eCPlayerOptions.LIZJ && this.LIZLLL == eCPlayerOptions.LIZLLL && this.LJ == eCPlayerOptions.LJ && this.LJFF == eCPlayerOptions.LJFF && this.LJI == eCPlayerOptions.LJI && this.LJII == eCPlayerOptions.LJII && Intrinsics.areEqual(this.LJIIIIZZ, eCPlayerOptions.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = (((((((((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Bundle bundle = this.LJIIIIZZ;
        return i + (bundle == null ? 0 : bundle.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECPlayerOptions(mute=");
        sb.append(this.LIZ);
        sb.append(", loop=");
        sb.append(this.LIZIZ);
        sb.append(", initialStartTimeMs=");
        sb.append(this.LIZJ);
        sb.append(", loopPlayStartTime=");
        sb.append(this.LIZLLL);
        sb.append(", loopPlayEndTime=");
        sb.append(this.LJ);
        sb.append(", isAudioOnly=");
        sb.append(this.LJFF);
        sb.append(", needCookie=");
        sb.append(this.LJI);
        sb.append(", isSharePlayer=");
        sb.append(this.LJII);
        sb.append(", gaussianParams=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getLoop() {
        return this.LIZIZ;
    }

    public final boolean isSharePlayer() {
        return this.LJII;
    }

    public final void setGaussianParams(Bundle bundle) {
        this.LJIIIIZZ = bundle;
    }

    public final void setInitialStartTimeMs(int i) {
        this.LIZJ = i;
    }

    public final void setSharePlayer(boolean z) {
        this.LJII = z;
    }

    public ECPlayerOptions(boolean z, boolean z2, int i, int i2, int i3, boolean z3, boolean z4, boolean z5, Bundle bundle, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i4 & 1) != 0 ? false : z;
        z2 = (i4 & 2) != 0 ? false : z2;
        i = (i4 & 4) != 0 ? 0 : i;
        i2 = (i4 & 8) != 0 ? -1 : i2;
        i3 = (i4 & 16) != 0 ? -1 : i3;
        z3 = (i4 & 32) != 0 ? false : z3;
        z4 = (i4 & 64) != 0 ? false : z4;
        z5 = (i4 & 128) != 0 ? false : z5;
        bundle = (i4 & 256) != 0 ? null : bundle;
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = z5;
        this.LJIIIIZZ = bundle;
    }
}
