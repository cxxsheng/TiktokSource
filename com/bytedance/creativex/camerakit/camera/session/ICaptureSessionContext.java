package com.bytedance.creativex.camerakit.camera.session;

import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.asve.context.Translate;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEDisplaySettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ICaptureSessionContext {
    public final Integer LIZ;
    public final PreviewSize LIZIZ;
    public final PreviewSize LIZJ;
    public final PreviewSize LIZLLL;
    public final PreviewRatio LJ;
    public final VEDisplaySettings.VEDisplayFitMode LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public final Boolean LJIIIIZZ;
    public final Float LJIIIZ;
    public final Integer LJIIJ;
    public final Translate LJIIJJI;
    public final VECameraSettings.PREVIEW_SIZE_STRATEGY LJIIL;
    public final Boolean LJIILIIL;
    public final Boolean LJIILJJIL;
    public final Boolean LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ICaptureSessionContext)) {
            return false;
        }
        ICaptureSessionContext iCaptureSessionContext = (ICaptureSessionContext) obj;
        return Intrinsics.areEqual(this.LIZ, iCaptureSessionContext.LIZ) && Intrinsics.areEqual(this.LIZIZ, iCaptureSessionContext.LIZIZ) && Intrinsics.areEqual(this.LIZJ, iCaptureSessionContext.LIZJ) && Intrinsics.areEqual(this.LIZLLL, iCaptureSessionContext.LIZLLL) && this.LJ == iCaptureSessionContext.LJ && this.LJFF == iCaptureSessionContext.LJFF && Intrinsics.areEqual(this.LJI, iCaptureSessionContext.LJI) && Intrinsics.areEqual(this.LJII, iCaptureSessionContext.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, iCaptureSessionContext.LJIIIIZZ) && Intrinsics.areEqual((Object) this.LJIIIZ, (Object) iCaptureSessionContext.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, iCaptureSessionContext.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, iCaptureSessionContext.LJIIJJI) && this.LJIIL == iCaptureSessionContext.LJIIL && Intrinsics.areEqual(this.LJIILIIL, iCaptureSessionContext.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, iCaptureSessionContext.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, iCaptureSessionContext.LJIILL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (((((((((((num == null ? 0 : num.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        Integer num2 = this.LJI;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Float f = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num4 = this.LJIIJ;
        int iHashCode6 = (((((iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31;
        Boolean bool2 = this.LJIILIIL;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJIILJJIL;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJIILL;
        return iHashCode8 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        return "ICaptureSessionContext(initCameraFacing=" + this.LIZ + ", outputSize=" + this.LIZIZ + ", previewSize=" + this.LIZJ + ", renderSize=" + this.LIZLLL + ", previewRatio=" + this.LJ + ", fitMode=" + this.LJFF + ", fpsMin=" + this.LJI + ", fpsMax=" + this.LJII + ", cameraAntiShake=" + this.LJIIIIZZ + ", encodeBitrate=" + this.LJIIIZ + ", softEncodeQP=" + this.LJIIJ + ", translate=" + this.LJIIJJI + ", previewSizeStrategy=" + this.LJIIL + ", enableTakePicture4VideoMode=" + this.LJIILIIL + ", enableCamera2Zsl=" + this.LJIILJJIL + ", enableZslStrategy=" + this.LJIILL + ')';
    }

    public final Translate getTranslate() {
        return this.LJIIJJI;
    }

    public ICaptureSessionContext(Integer num, PreviewSize outputSize, PreviewSize previewSize, PreviewSize renderSize, PreviewRatio previewRatio, VEDisplaySettings.VEDisplayFitMode fitMode, Integer num2, Integer num3, Boolean bool, Float f, Integer num4, Translate translate, VECameraSettings.PREVIEW_SIZE_STRATEGY previewSizeStrategy, Boolean bool2, Boolean bool3, Boolean bool4) {
        Intrinsics.checkNotNullParameter(outputSize, "outputSize");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        Intrinsics.checkNotNullParameter(renderSize, "renderSize");
        Intrinsics.checkNotNullParameter(previewRatio, "previewRatio");
        Intrinsics.checkNotNullParameter(fitMode, "fitMode");
        Intrinsics.checkNotNullParameter(translate, "translate");
        Intrinsics.checkNotNullParameter(previewSizeStrategy, "previewSizeStrategy");
        this.LIZ = num;
        this.LIZIZ = outputSize;
        this.LIZJ = previewSize;
        this.LIZLLL = renderSize;
        this.LJ = previewRatio;
        this.LJFF = fitMode;
        this.LJI = num2;
        this.LJII = num3;
        this.LJIIIIZZ = bool;
        this.LJIIIZ = f;
        this.LJIIJ = num4;
        this.LJIIJJI = translate;
        this.LJIIL = previewSizeStrategy;
        this.LJIILIIL = bool2;
        this.LJIILJJIL = bool3;
        this.LJIILL = bool4;
    }

    public static ICaptureSessionContext LIZ(ICaptureSessionContext iCaptureSessionContext, Integer num, PreviewSize previewSize, PreviewSize previewSize2, PreviewSize previewSize3, PreviewRatio previewRatio, VEDisplaySettings.VEDisplayFitMode vEDisplayFitMode, Integer num2, Integer num3, Float f, Integer num4, Translate translate, VECameraSettings.PREVIEW_SIZE_STRATEGY preview_size_strategy, Boolean bool, Boolean bool2, Boolean bool3, int i) {
        Boolean bool4;
        Boolean bool5 = bool3;
        Boolean bool6 = bool2;
        Boolean bool7 = bool;
        VECameraSettings.PREVIEW_SIZE_STRATEGY previewSizeStrategy = preview_size_strategy;
        Translate translate2 = translate;
        Integer num5 = num4;
        Float f2 = f;
        Integer num6 = num3;
        Integer num7 = num2;
        VEDisplaySettings.VEDisplayFitMode fitMode = vEDisplayFitMode;
        PreviewRatio previewRatio2 = previewRatio;
        PreviewSize renderSize = previewSize3;
        PreviewSize previewSize4 = previewSize2;
        PreviewSize outputSize = previewSize;
        Integer num8 = num;
        if ((i & 1) != 0) {
            num8 = iCaptureSessionContext.LIZ;
        }
        if ((i & 2) != 0) {
            outputSize = iCaptureSessionContext.LIZIZ;
        }
        if ((i & 4) != 0) {
            previewSize4 = iCaptureSessionContext.LIZJ;
        }
        if ((i & 8) != 0) {
            renderSize = iCaptureSessionContext.LIZLLL;
        }
        if ((i & 16) != 0) {
            previewRatio2 = iCaptureSessionContext.LJ;
        }
        if ((i & 32) != 0) {
            fitMode = iCaptureSessionContext.LJFF;
        }
        if ((i & 64) != 0) {
            num7 = iCaptureSessionContext.LJI;
        }
        if ((i & 128) != 0) {
            num6 = iCaptureSessionContext.LJII;
        }
        if ((i & 256) != 0) {
            bool4 = iCaptureSessionContext.LJIIIIZZ;
        } else {
            bool4 = null;
        }
        if ((i & 512) != 0) {
            f2 = iCaptureSessionContext.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            num5 = iCaptureSessionContext.LJIIJ;
        }
        if ((i & 2048) != 0) {
            translate2 = iCaptureSessionContext.LJIIJJI;
        }
        if ((i & 4096) != 0) {
            previewSizeStrategy = iCaptureSessionContext.LJIIL;
        }
        if ((i & 8192) != 0) {
            bool7 = iCaptureSessionContext.LJIILIIL;
        }
        if ((i & 16384) != 0) {
            bool6 = iCaptureSessionContext.LJIILJJIL;
        }
        if ((i & 32768) != 0) {
            bool5 = iCaptureSessionContext.LJIILL;
        }
        iCaptureSessionContext.getClass();
        Intrinsics.checkNotNullParameter(outputSize, "outputSize");
        Intrinsics.checkNotNullParameter(previewSize4, "previewSize");
        Intrinsics.checkNotNullParameter(renderSize, "renderSize");
        Intrinsics.checkNotNullParameter(previewRatio2, "previewRatio");
        Intrinsics.checkNotNullParameter(fitMode, "fitMode");
        Intrinsics.checkNotNullParameter(translate2, "translate");
        Intrinsics.checkNotNullParameter(previewSizeStrategy, "previewSizeStrategy");
        Integer num9 = num6;
        Integer num10 = num7;
        return new ICaptureSessionContext(num8, outputSize, previewSize4, renderSize, previewRatio2, fitMode, num10, num9, bool4, f2, num5, translate2, previewSizeStrategy, bool7, bool6, bool5);
    }
}
