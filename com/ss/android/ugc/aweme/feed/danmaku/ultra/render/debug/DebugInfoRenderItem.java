package com.ss.android.ugc.aweme.feed.danmaku.ultra.render.debug;

import X.C0XAR;
import X.C0XBO;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import com.bytedance.common.ultra.danmaku.render.IRootRenderItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.skity.text.TextLine;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.services.comment.IDanmakuTestService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DebugInfoRenderItem {
    public static final RectF LIZIZ = new RectF();
    public static final Lazy<Paint> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(344));
    public static final Lazy<com.bytedance.skity.graphics.Paint> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(328));
    public static final Lazy<Paint> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(324));
    public static final Lazy<com.bytedance.skity.graphics.Paint> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(325));
    public static final Lazy<Paint> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(329));
    public static final Lazy<com.bytedance.skity.graphics.Paint> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(330));
    public static final Lazy<Paint> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(326));
    public static final Lazy<com.bytedance.skity.graphics.Paint> LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(327));
    public final IRootRenderItem LIZ;

    public DebugInfoRenderItem(IRootRenderItem rootItem) {
        Intrinsics.checkNotNullParameter(rootItem, "rootItem");
        this.LIZ = rootItem;
    }

    public final void LIZJ(Canvas canvas) {
        Paint value;
        Object service = ServiceManager.get().getService(IDanmakuTestService.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        if (((IDanmakuTestService) service).isDanmakuShowBounds()) {
            IRootRenderItem iRootRenderItem = this.LIZ;
            RectF rectF = LIZIZ;
            iRootRenderItem.capture(rectF, 2);
            Paint value2 = LIZJ.getValue();
            Lazy<Paint> lazy = LJI;
            LIZ(canvas, rectF, value2, lazy.getValue());
            if (this.LIZ.getShowDiggCount()) {
                this.LIZ.capture(rectF, 1);
                LIZ(canvas, rectF, LJ.getValue(), lazy.getValue());
            }
        }
        Object service2 = ServiceManager.get().getService(IDanmakuTestService.class);
        Intrinsics.checkNotNullExpressionValue(service2, "getService(...)");
        if (((IDanmakuTestService) service2).isDanmakuShowSpeed()) {
            IRootRenderItem iRootRenderItem2 = this.LIZ;
            RectF rectF2 = LIZIZ;
            iRootRenderItem2.capture(rectF2, 2);
            String strValueOf = String.valueOf(this.LIZ.getDanmakuShowDuration());
            float f = rectF2.left;
            float fHeight = rectF2.top + (-C0XAR.LIZ().getFontMetrics().ascent) + rectF2.height();
            Paint.FontMetrics fontMetrics = C0XAR.LIZ().getFontMetrics();
            canvas.drawText(strValueOf, f, fHeight - (fontMetrics.bottom - fontMetrics.ascent), C0XAR.LIZ());
            if (this.LIZ.getShowDiggCount()) {
                this.LIZ.capture(rectF2, 1);
            }
            long danmakuShowDuration = this.LIZ.getDanmakuShowDuration() - (SystemClock.uptimeMillis() - this.LIZ.getRealShowUptimeMills());
            String strValueOf2 = String.valueOf(danmakuShowDuration);
            float fWidth = rectF2.left + rectF2.width();
            float fHeight2 = rectF2.top + (-C0XAR.LIZ().getFontMetrics().ascent) + rectF2.height();
            Paint.FontMetrics fontMetrics2 = C0XAR.LIZ().getFontMetrics();
            float f2 = fHeight2 - (fontMetrics2.bottom - fontMetrics2.ascent);
            if (Math.abs(danmakuShowDuration) < 1000) {
                value = C0XAR.LIZ();
            } else {
                value = LIZJ.getValue();
            }
            canvas.drawText(strValueOf2, fWidth, f2, value);
        }
        Object service3 = ServiceManager.get().getService(IDanmakuTestService.class);
        Intrinsics.checkNotNullExpressionValue(service3, "getService(...)");
        if (((IDanmakuTestService) service3).isDanmakuExpectShowTimeShow()) {
            IRootRenderItem iRootRenderItem3 = this.LIZ;
            RectF rectF3 = LIZIZ;
            iRootRenderItem3.capture(rectF3, 2);
            String strValueOf3 = String.valueOf(this.LIZ.getOriginShowTime());
            float f3 = rectF3.left;
            float fHeight3 = rectF3.top + (-C0XAR.LIZ().getFontMetrics().ascent) + rectF3.height();
            Paint.FontMetrics fontMetrics3 = C0XAR.LIZ().getFontMetrics();
            canvas.drawText(strValueOf3, f3, fHeight3 - (fontMetrics3.bottom - fontMetrics3.ascent), C0XAR.LIZ());
        }
    }

    public static void LIZ(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        if (Math.abs(rectF.width()) < 0.01d) {
            return;
        }
        canvas.drawRect(rectF, paint);
        float f = -paint2.getFontMetrics().ascent;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("w: ");
        sb.append(rectF.width());
        sb.append(", h: ");
        sb.append(rectF.height());
        canvas.drawText(StringBuilderCache.release(sb), rectF.left, rectF.top + f, paint2);
    }

    public static void LIZIZ(com.bytedance.skity.graphics.Canvas canvas, RectF rectF, com.bytedance.skity.graphics.Paint paint, com.bytedance.skity.graphics.Paint paint2) {
        if (Math.abs(rectF.width()) < 0.01d) {
            return;
        }
        canvas.drawRect(rectF, paint);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("w: ");
        sb.append(rectF.width());
        sb.append(", h: ");
        sb.append(rectF.height());
        String strRelease = StringBuilderCache.release(sb);
        TextLine.Companion.getClass();
        TextLine textLineLIZ = C0XBO.LIZ(strRelease, paint2, null);
        if (textLineLIZ != null) {
            textLineLIZ.draw(canvas, rectF.left, rectF.top + textLineLIZ.getBaseline(), paint2, false);
        }
    }
}
