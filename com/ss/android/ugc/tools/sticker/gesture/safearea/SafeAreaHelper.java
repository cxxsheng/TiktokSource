package com.ss.android.ugc.tools.sticker.gesture.safearea;

import X.C0S4R;
import X.C726540SVd;
import X.C734710Sl8;
import X.C734770SlE;
import X.C737430SpW;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes10.dex */
public final class SafeAreaHelper {
    public final BaseSticker LIZ;
    public PointF LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public final float LIZ() {
        return ((Number) this.LIZLLL.getValue()).floatValue();
    }

    public final RectF LIZJ() {
        return (RectF) this.LIZJ.getValue();
    }

    public SafeAreaHelper(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.LIZ = sticker;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1324));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(863));
    }

    public final boolean LJ(float f) {
        if (!this.LIZ.LJJIJL()) {
            return true;
        }
        RectF rectF = new RectF(this.LIZ.LJJJJIZL());
        RectF rectFLIZIZ = LIZIZ(this.LIZ.LJJJJLL() - f, rectF);
        RectF rectFLIZ = C726540SVd.LIZ(C726540SVd.LIZIZ(rectFLIZIZ));
        rectFLIZ.inset(LIZ(), LIZ());
        boolean zContains = LIZJ().contains(rectFLIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SafeAreaHelper:isRotateInSafeArea] result: ");
        sb.append(zContains);
        sb.append(", deltaAngle: ");
        sb.append(f);
        sb.append(", minRect: ");
        sb.append(rectFLIZ);
        sb.append(", safeAreaRect: ");
        sb.append(LIZJ());
        sb.append(", srcScale: ");
        sb.append(this.LIZ.LJJJJZI());
        sb.append(", srcRotation: ");
        sb.append(this.LIZ.LJJJJLI());
        sb.append(", srcRect: ");
        sb.append(rectF);
        sb.append(", dstRect: ");
        sb.append(rectFLIZIZ);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return zContains;
    }

    public final boolean LJFF(float f) {
        if (this.LIZ.LJJIJL() && f >= 1.0f) {
            RectF rectF = new RectF(new RectF(this.LIZ.LJJJJIZL()));
            Matrix matrix = new Matrix();
            matrix.postScale(f, f, rectF.centerX(), rectF.centerY());
            matrix.mapRect(rectF);
            RectF rectFLIZIZ = LIZIZ(this.LIZ.LJJJJLL(), rectF);
            RectF rectFLIZ = C726540SVd.LIZ(C726540SVd.LIZIZ(rectFLIZIZ));
            rectFLIZ.inset(LIZ(), LIZ());
            boolean zContains = LIZJ().contains(rectFLIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SafeAreaHelper:isScaleInSafeArea] result: ");
            sb.append(zContains);
            sb.append(", deltaScale: ");
            sb.append(f);
            sb.append(", minRect: ");
            sb.append(rectFLIZ);
            sb.append(", safeAreaRect: ");
            sb.append(LIZJ());
            sb.append(", srcScale: ");
            sb.append(this.LIZ.LJJJJZI());
            sb.append(", srcRotation: ");
            sb.append(this.LIZ.LJJJJLI());
            sb.append(", srcRect: ");
            sb.append(rectF);
            sb.append(", dstRect: ");
            sb.append(rectFLIZIZ);
            C737430SpW.LIZ(StringBuilderCache.release(sb));
            return zContains;
        }
        return true;
    }

    public static RectF LIZIZ(float f, RectF rectF) {
        RectF rectF2 = new RectF(rectF);
        Matrix matrix = new Matrix();
        matrix.postRotate(f, rectF.centerX(), rectF.centerY());
        matrix.mapRect(rectF2);
        return rectF2;
    }

    public final void LIZLLL(float f, float f2) {
        float fLIZIZ;
        float fLJ;
        float fLIZIZ2;
        if (!this.LIZ.LJJIJL()) {
            return;
        }
        float fLJJJJZI = f * this.LIZ.LJJJJZI();
        float fLJJJJZI2 = f2 * this.LIZ.LJJJJZI();
        RectF rectF = new RectF(this.LIZ.LJJJJIZL());
        RectF rectFLIZIZ = LIZIZ(this.LIZ.LJJJJLL(), rectF);
        RectF rectFLIZ = C726540SVd.LIZ(C726540SVd.LIZIZ(rectFLIZIZ));
        boolean zContains = LIZJ().contains(rectFLIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SafeAreaHelper:isMoveInSafeArea] result: ");
        sb.append(zContains);
        sb.append(", deltaX: ");
        sb.append(fLJJJJZI);
        sb.append(", deltaY: ");
        sb.append(fLJJJJZI2);
        sb.append(", minRect: ");
        sb.append(rectFLIZ);
        sb.append(", safeAreaRect: ");
        sb.append(LIZJ());
        sb.append(", srcScale: ");
        sb.append(this.LIZ.LJJJJZI());
        sb.append(", srcRotation: ");
        sb.append(this.LIZ.LJJJJLI());
        sb.append(", srcRect: ");
        sb.append(rectF);
        sb.append(", dstRect: ");
        sb.append(rectFLIZIZ);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        boolean z = !zContains;
        ViewGroup viewGroup = null;
        if (z) {
            if (this.LIZIZ == null) {
                Pair pair = new Pair(Float.valueOf(this.LIZ.LJIL()), Float.valueOf(this.LIZ.LJJ()));
                RectF rectFLIZ2 = C726540SVd.LIZ(C726540SVd.LIZIZ(LIZIZ(this.LIZ.LJJJJLL(), new RectF(this.LIZ.LJJJJIZL()))));
                rectFLIZ2.inset(LIZ(), LIZ());
                ViewParent parent = this.LIZ.LJJJJJL().getContentView().getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                }
                float f3 = 2;
                float fWidth = LIZJ().left + (rectFLIZ2.width() / f3) + 1.0f;
                float fLJ2 = 0.0f;
                if (C0S4R.LIZ()) {
                    C734710Sl8 c734710Sl8 = this.LIZ.g;
                    if (c734710Sl8 != null) {
                        fLIZIZ = c734710Sl8.LJIILL(fWidth);
                    } else {
                        fLIZIZ = 0.0f;
                    }
                } else {
                    fLIZIZ = C734770SlE.LIZIZ(fWidth, viewGroup);
                }
                float fHeight = LIZJ().top + (rectFLIZ2.height() / f3) + 1.0f;
                if (C0S4R.LIZ()) {
                    C734710Sl8 c734710Sl82 = this.LIZ.g;
                    if (c734710Sl82 != null) {
                        fLJ = c734710Sl82.LJIILIIL(fHeight);
                    } else {
                        fLJ = 0.0f;
                    }
                } else {
                    fLJ = C734770SlE.LJ(fHeight, viewGroup);
                }
                float fWidth2 = (LIZJ().right - (rectFLIZ2.width() / f3)) - 1.0f;
                if (C0S4R.LIZ()) {
                    C734710Sl8 c734710Sl83 = this.LIZ.g;
                    if (c734710Sl83 != null) {
                        fLIZIZ2 = c734710Sl83.LJIILL(fWidth2);
                    } else {
                        fLIZIZ2 = 0.0f;
                    }
                } else {
                    fLIZIZ2 = C734770SlE.LIZIZ(fWidth2, viewGroup);
                }
                float fHeight2 = (LIZJ().bottom - (rectFLIZ2.height() / f3)) - 1.0f;
                if (C0S4R.LIZ()) {
                    C734710Sl8 c734710Sl84 = this.LIZ.g;
                    if (c734710Sl84 != null) {
                        fLJ2 = c734710Sl84.LJIILIIL(fHeight2);
                    }
                } else {
                    fLJ2 = C734770SlE.LJ(fHeight2, viewGroup);
                }
                float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(((Number) pair.getFirst()).floatValue(), fLIZIZ), fLIZIZ2);
                float fCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(((Number) pair.getSecond()).floatValue(), fLJ), fLJ2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[SafeAreaHelper:findBestCenter] curCenterX: ");
                sb2.append(((Number) pair.getFirst()).floatValue());
                sb2.append(", curCenterY: ");
                sb2.append(((Number) pair.getSecond()).floatValue());
                sb2.append("minCenterX: ");
                sb2.append(fLIZIZ);
                sb2.append(", minCenterY: ");
                sb2.append(fLJ);
                sb2.append(", maxCenterX: ");
                sb2.append(fLIZIZ2);
                sb2.append(", maxCenterY: ");
                sb2.append(fLJ2);
                sb2.append(", resultCenterX: ");
                sb2.append(fCoerceAtMost);
                sb2.append(", resultCenterY: ");
                sb2.append(fCoerceAtMost2);
                sb2.append(", ");
                C737430SpW.LIZ(StringBuilderCache.release(sb2));
                Pair pair2 = new Pair(Float.valueOf(fCoerceAtMost), Float.valueOf(fCoerceAtMost2));
                this.LIZIZ = new PointF(((Number) pair2.getFirst()).floatValue(), ((Number) pair2.getSecond()).floatValue());
                return;
            }
            return;
        }
        this.LIZIZ = null;
    }
}
