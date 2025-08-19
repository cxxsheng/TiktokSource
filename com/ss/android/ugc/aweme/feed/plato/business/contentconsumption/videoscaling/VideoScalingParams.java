package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling;

import android.view.View;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VideoScalingParams {
    public float LIZ;
    public float LIZIZ;
    public int LIZJ;
    public View LIZLLL;
    public final View LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public PhotoScaleScene LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public float LJIJ;

    public VideoScalingParams() {
        this(0.0f, 0.0f, 0, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoScalingParams)) {
            return false;
        }
        VideoScalingParams videoScalingParams = (VideoScalingParams) obj;
        return Float.compare(this.LIZ, videoScalingParams.LIZ) == 0 && Float.compare(this.LIZIZ, videoScalingParams.LIZIZ) == 0 && this.LIZJ == videoScalingParams.LIZJ && Intrinsics.areEqual(this.LIZLLL, videoScalingParams.LIZLLL) && Intrinsics.areEqual(this.LJ, videoScalingParams.LJ) && this.LJFF == videoScalingParams.LJFF && this.LJI == videoScalingParams.LJI;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + this.LIZJ) * 31;
        View view = this.LIZLLL;
        int iHashCode = (iFloatToIntBits + (view == null ? 0 : view.hashCode())) * 31;
        View view2 = this.LJ;
        return ((((iHashCode + (view2 != null ? view2.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoScalingParams(showHeight=");
        sb.append(this.LIZ);
        sb.append(", totalHeight=");
        sb.append(this.LIZIZ);
        sb.append(", blackCoverHeight=");
        sb.append(this.LIZJ);
        sb.append(", videoView=");
        sb.append(this.LIZLLL);
        sb.append(", coverView=");
        sb.append(this.LJ);
        sb.append(", onlyTransY=");
        sb.append(this.LJFF);
        sb.append(", scaleVerticalVideo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float getShowHeight() {
        return this.LIZ;
    }

    public final void LIZ(PhotoScaleScene photoScaleScene) {
        Intrinsics.checkNotNullParameter(photoScaleScene, "<set-?>");
        this.LJIILJJIL = photoScaleScene;
    }

    public VideoScalingParams(float f, float f2, int i, View view, int i2) {
        f = (i2 & 1) != 0 ? 0.0f : f;
        f2 = (i2 & 2) != 0 ? 0.0f : f2;
        i = (i2 & 4) != 0 ? 0 : i;
        view = (i2 & 8) != 0 ? null : view;
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = i;
        this.LIZLLL = view;
        this.LJ = null;
        this.LJFF = false;
        this.LJI = false;
        this.LJIIIIZZ = true;
        this.LJIILJJIL = PhotoScaleScene.UNKNOWN;
    }
}
