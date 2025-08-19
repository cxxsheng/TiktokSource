package com.bytedance.kmp.live.common.ui.staticimage.config;

import X.C369100ESj;
import X.C385960Exz;
import X.C388910F6o;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class Animation {
    public static final Companion Companion = new Companion();
    public final ParcelableSnapshotMutableState LIZ;
    public final int LIZIZ;
    public final ParcelableSnapshotMutableState LIZJ;
    public final float LIZLLL;
    public final ParcelableSnapshotMutableState LJ;
    public final float LJFF;
    public final ParcelableSnapshotMutableState LJI;
    public final float LJII;
    public final ParcelableSnapshotMutableState LJIIIIZZ;
    public final float LJIIIZ;
    public final ParcelableSnapshotMutableState LJIIJ;
    public final float LJIIJJI;
    public final ParcelableSnapshotMutableState LJIIL;
    public final float LJIILIIL;
    public final ParcelableSnapshotMutableState LJIILJJIL;
    public final float LJIILL;
    public final ParcelableSnapshotMutableState LJIILLIIL;
    public final float LJIIZILJ;
    public final ParcelableSnapshotMutableState LJIJ;
    public final float LJIJI;
    public final ParcelableSnapshotMutableState LJIJJ;
    public final float LJIJJLI;

    public static final class Companion {
        public final KSerializer<Animation> serializer() {
            return C369100ESj.LIZ;
        }
    }

    public Animation() {
        Integer numValueOf = Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
        C388910F6o.LJIILIIL();
        this.LIZ = C388910F6o.LJ(numValueOf, C385960Exz.LIZ);
        Float fValueOf = Float.valueOf(1.0f);
        C388910F6o.LJIILIIL();
        this.LIZJ = C388910F6o.LJ(fValueOf, C385960Exz.LIZ);
        this.LIZLLL = 1.0f;
        C388910F6o.LJIILIIL();
        this.LJ = C388910F6o.LJ(fValueOf, C385960Exz.LIZ);
        this.LJFF = 1.0f;
        C388910F6o.LJIILIIL();
        this.LJI = C388910F6o.LJ(fValueOf, C385960Exz.LIZ);
        this.LJII = 1.0f;
        C388910F6o.LJIILIIL();
        this.LJIIIIZZ = C388910F6o.LJ(fValueOf, C385960Exz.LIZ);
        this.LJIIIZ = 1.0f;
        C388910F6o.LJIILIIL();
        this.LJIIJ = C388910F6o.LJ(fValueOf, C385960Exz.LIZ);
        this.LJIIJJI = 1.0f;
        C388910F6o.LJIILIIL();
        this.LJIIL = C388910F6o.LJ(fValueOf, C385960Exz.LIZ);
        this.LJIILIIL = 1.0f;
        C388910F6o.LJIILIIL();
        this.LJIILJJIL = C388910F6o.LJ(fValueOf, C385960Exz.LIZ);
        this.LJIILL = 1.0f;
        C388910F6o.LJIILIIL();
        this.LJIILLIIL = C388910F6o.LJ(fValueOf, C385960Exz.LIZ);
        this.LJIIZILJ = 1.0f;
        Float fValueOf2 = Float.valueOf(2.0f);
        C388910F6o.LJIILIIL();
        this.LJIJ = C388910F6o.LJ(fValueOf2, C385960Exz.LIZ);
        this.LJIJI = 2.0f;
        C388910F6o.LJIILIIL();
        this.LJIJJ = C388910F6o.LJ(fValueOf2, C385960Exz.LIZ);
        this.LJIJJLI = 2.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        return "Animation(duration=" + ((Number) this.LIZ.getValue()).intValue() + ", avatarScaleStart=" + ((Number) this.LIZJ.getValue()).floatValue() + ", avatarScaleEnd=" + ((Number) this.LJ.getValue()).floatValue() + ", staticCircleAlphaStart=" + ((Number) this.LJI.getValue()).floatValue() + ", staticCircleAlphaEnd=" + ((Number) this.LJIIIIZZ.getValue()).floatValue() + ", dynCircleAlphaStart=" + ((Number) this.LJIIJ.getValue()).floatValue() + ", dynCircleAlphaEnd=" + ((Number) this.LJIIL.getValue()).floatValue() + ", dynCircleScaleStart=" + ((Number) this.LJIILJJIL.getValue()).floatValue() + ", dynCircleScaleEnd=" + ((Number) this.LJIILLIIL.getValue()).floatValue() + ", dynCircleWidthStart=" + ((Number) this.LJIJ.getValue()).floatValue() + ", dynCircleWidthEnd=" + ((Number) this.LJIJJ.getValue()).floatValue() + ')';
    }

    public Animation(int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C369100ESj.LIZIZ);
        }
        Integer numValueOf = Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
        C388910F6o.LJIILIIL();
        this.LIZ = C388910F6o.LJ(numValueOf, C385960Exz.LIZ);
        if ((i & 1) == 0) {
            this.LIZIZ = 0;
        } else {
            this.LIZIZ = i2;
        }
        Float fValueOf = Float.valueOf(1.0f);
        C388910F6o.LJIILIIL();
        this.LIZJ = C388910F6o.LJ(fValueOf, C385960Exz.LIZ);
        if ((i & 2) == 0) {
            this.LIZLLL = 1.0f;
        } else {
            this.LIZLLL = f;
        }
        Float fValueOf2 = Float.valueOf(1.0f);
        C388910F6o.LJIILIIL();
        this.LJ = C388910F6o.LJ(fValueOf2, C385960Exz.LIZ);
        if ((i & 4) == 0) {
            this.LJFF = 1.0f;
        } else {
            this.LJFF = f2;
        }
        Float fValueOf3 = Float.valueOf(1.0f);
        C388910F6o.LJIILIIL();
        this.LJI = C388910F6o.LJ(fValueOf3, C385960Exz.LIZ);
        if ((i & 8) == 0) {
            this.LJII = 1.0f;
        } else {
            this.LJII = f3;
        }
        Float fValueOf4 = Float.valueOf(1.0f);
        C388910F6o.LJIILIIL();
        this.LJIIIIZZ = C388910F6o.LJ(fValueOf4, C385960Exz.LIZ);
        if ((i & 16) == 0) {
            this.LJIIIZ = 1.0f;
        } else {
            this.LJIIIZ = f4;
        }
        Float fValueOf5 = Float.valueOf(1.0f);
        C388910F6o.LJIILIIL();
        this.LJIIJ = C388910F6o.LJ(fValueOf5, C385960Exz.LIZ);
        if ((i & 32) == 0) {
            this.LJIIJJI = 1.0f;
        } else {
            this.LJIIJJI = f5;
        }
        Float fValueOf6 = Float.valueOf(1.0f);
        C388910F6o.LJIILIIL();
        this.LJIIL = C388910F6o.LJ(fValueOf6, C385960Exz.LIZ);
        if ((i & 64) == 0) {
            this.LJIILIIL = 1.0f;
        } else {
            this.LJIILIIL = f6;
        }
        Float fValueOf7 = Float.valueOf(1.0f);
        C388910F6o.LJIILIIL();
        this.LJIILJJIL = C388910F6o.LJ(fValueOf7, C385960Exz.LIZ);
        if ((i & 128) == 0) {
            this.LJIILL = 1.0f;
        } else {
            this.LJIILL = f7;
        }
        Float fValueOf8 = Float.valueOf(1.0f);
        C388910F6o.LJIILIIL();
        this.LJIILLIIL = C388910F6o.LJ(fValueOf8, C385960Exz.LIZ);
        this.LJIIZILJ = (i & 256) == 0 ? 1.0f : f8;
        Float fValueOf9 = Float.valueOf(2.0f);
        C388910F6o.LJIILIIL();
        this.LJIJ = C388910F6o.LJ(fValueOf9, C385960Exz.LIZ);
        if ((i & 512) == 0) {
            this.LJIJI = 2.0f;
        } else {
            this.LJIJI = f9;
        }
        Float fValueOf10 = Float.valueOf(2.0f);
        C388910F6o.LJIILIIL();
        this.LJIJJ = C388910F6o.LJ(fValueOf10, C385960Exz.LIZ);
        if ((i & 1024) == 0) {
            this.LJIJJLI = 2.0f;
        } else {
            this.LJIJJLI = f10;
        }
    }
}
