package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.restore;

import X.C726540SVd;
import X.C738840Srn;
import X.C739020Ss5;
import X.C743850Szs;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FlashStickerMeasureUtils {
    public static final FlashStickerMeasureUtils LIZ = new FlashStickerMeasureUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(836));

    public static Pair LIZIZ(FlashMobInfoStruct struct, int i, int i2) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Lazy lazy = LIZIZ;
        ((FlashMobInteractCommonStickerView) lazy.getValue()).D1(struct);
        ((View) lazy.getValue()).measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        return TuplesKt.to(Integer.valueOf(((View) lazy.getValue()).getMeasuredWidth()), Integer.valueOf(((View) lazy.getValue()).getMeasuredHeight()));
    }

    public static void LIZ(String title, C739020Ss5 sticker, RectF safeAreaRect) {
        Pair pair;
        CharSequence text;
        float fWidth;
        FlashMobInteractCommonStickerView flashMobInteractCommonStickerView;
        FlashMobInteractCommonStickerView flashMobInteractCommonStickerView2;
        DuxTextView titleTv;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(safeAreaRect, "safeAreaRect");
        PointF[] pointFArr = C738840Srn.LIZ(sticker).LIZ;
        Pair pair2 = TuplesKt.to(Float.valueOf(sticker.N.LJ.getCoreView().getPivotX()), Float.valueOf(sticker.N.LJ.getCoreView().getPivotY()));
        sticker.N.LJ.LJII();
        View coreView = sticker.N.LJ.getCoreView();
        PointF[] pointFArr2 = C738840Srn.LIZ(sticker).LIZ;
        if (Math.abs(sticker.LJJJJLI()) <= 1.0f) {
            pair = TuplesKt.to(Float.valueOf(pointFArr[0].x - pointFArr2[0].x), Float.valueOf(pointFArr[0].y - pointFArr2[0].y));
        } else {
            pair = TuplesKt.to(Float.valueOf(((Number) pair2.getFirst()).floatValue() - coreView.getPivotX()), Float.valueOf(((Number) pair2.getSecond()).floatValue() - coreView.getPivotY()));
        }
        float fFloatValue = ((Number) pair.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
        RectF rectFLIZ = C726540SVd.LIZ(pointFArr2);
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flash position, originDx:");
        sb.append(fFloatValue);
        sb.append(" originDy:");
        sb.append(fFloatValue2);
        sb.append(", minRect=");
        sb.append(rectFLIZ);
        sb.append(", safeAreaRect=");
        sb.append(safeAreaRect);
        sb.append(", text=");
        View coreView2 = sticker.N.LJ.getCoreView();
        if ((coreView2 instanceof FlashMobInteractCommonStickerView) && (flashMobInteractCommonStickerView2 = (FlashMobInteractCommonStickerView) coreView2) != null && (titleTv = flashMobInteractCommonStickerView2.getTitleTv()) != null) {
            text = titleTv.getText();
        } else {
            text = null;
        }
        sb.append((Object) text);
        c743850Szs.LJIILLIIL("FlashMobStickerCommonLogicApi.kt", "changeFlashMobStickerTitle", StringBuilderCache.release(sb));
        if (rectFLIZ.width() >= safeAreaRect.width()) {
            fWidth = (safeAreaRect.width() - 10) / rectFLIZ.width();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("flash position, safeWidth:");
            sb2.append(safeAreaRect.width());
            sb2.append(" stickerWidth:");
            sb2.append(rectFLIZ.width());
            sb2.append(" dScale:");
            sb2.append(fWidth);
            sb2.append(" srcRect:");
            sb2.append(rectFLIZ);
            c743850Szs.LJIILLIIL("FlashMobStickerCommonLogicApi.kt", "changeFlashMobStickerTitle", StringBuilderCache.release(sb2));
            RectF rectF = new RectF(rectFLIZ);
            Matrix matrix = new Matrix();
            matrix.postScale(fWidth, fWidth, rectF.centerX(), rectF.centerY());
            matrix.mapRect(rectF);
            float fLJJJJZI = sticker.LJJJJZI() * fWidth;
            FlashMobInteractCommonStickerView.Companion companion = FlashMobInteractCommonStickerView.Companion;
            if (fLJJJJZI > companion.getActualDefaultScale()) {
                fLJJJJZI = companion.getActualDefaultScale();
            }
            sticker.N.setScale(fLJJJJZI);
            sticker.N.LJ.LJII();
            if ((coreView instanceof FlashMobInteractCommonStickerView) && (flashMobInteractCommonStickerView = (FlashMobInteractCommonStickerView) coreView) != null) {
                flashMobInteractCommonStickerView.e2(title);
            }
            rectFLIZ = C738840Srn.LIZ(sticker).LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("flash position, sacleRect:");
            sb3.append(rectF);
            sb3.append(" minRect centerX:");
            sb3.append(rectFLIZ.centerX());
            sb3.append(" centerY:");
            sb3.append(rectFLIZ.centerY());
            sb3.append(" pivotX:");
            sb3.append(sticker.N.LJ.getCoreView().getPivotX());
            sb3.append(" pivotY:");
            sb3.append(sticker.N.LJ.getCoreView().getPivotY());
            c743850Szs.LJIILLIIL("FlashMobStickerCommonLogicApi.kt", "changeFlashMobStickerTitle", StringBuilderCache.release(sb3));
        } else {
            fWidth = 1.0f;
        }
        rectFLIZ.offset(fFloatValue, fFloatValue2);
        if (rectFLIZ.right - safeAreaRect.right > -1.0f) {
            c743850Szs.LJIILLIIL("FlashMobStickerCommonLogicApi.kt", "changeFlashMobStickerTitle", "flash position, 超过 右边安全线");
            fFloatValue += (safeAreaRect.right - rectFLIZ.right) - 1.0f;
        }
        if (rectFLIZ.left - safeAreaRect.left < 1.0f) {
            c743850Szs.LJIILLIIL("FlashMobStickerCommonLogicApi.kt", "changeFlashMobStickerTitle", "flash position, 超过 左边安全线");
            fFloatValue += (safeAreaRect.left - rectFLIZ.left) + 1.0f;
        }
        if (rectFLIZ.bottom - safeAreaRect.bottom > -1.0f) {
            c743850Szs.LJIILLIIL("FlashMobStickerCommonLogicApi.kt", "changeFlashMobStickerTitle", "flash position, 超过 底部安全线");
            fFloatValue2 += (safeAreaRect.bottom - rectFLIZ.bottom) - 1.0f;
        }
        if (rectFLIZ.top - safeAreaRect.top < 1.0f) {
            c743850Szs.LJIILLIIL("FlashMobStickerCommonLogicApi.kt", "changeFlashMobStickerTitle", "flash position, 超过 上安全线");
            fFloatValue2 += (safeAreaRect.top - rectFLIZ.top) + 1.0f;
        }
        sticker.N.LJIIIZ(fFloatValue, fFloatValue2);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("flash position, dx:");
        sb4.append(fFloatValue);
        sb4.append(" dy:");
        sb4.append(fFloatValue2);
        sb4.append(" dScale:");
        sb4.append(fWidth);
        sb4.append(" finalScale:");
        sb4.append(fWidth * sticker.LJJJJZI());
        c743850Szs.LJIILLIIL("FlashMobStickerCommonLogicApi.kt", "changeFlashMobStickerTitle", StringBuilderCache.release(sb4));
        sticker.N.LJ.LJII();
    }
}
