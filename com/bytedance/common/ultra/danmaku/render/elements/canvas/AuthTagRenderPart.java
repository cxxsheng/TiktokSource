package com.bytedance.common.ultra.danmaku.render.elements.canvas;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.render.elements.cache.ICacheKey;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class AuthTagRenderPart implements ICacheableRenderPart<Canvas> {
    public final RectF backgroundBounds;
    public final Paint backgroundPaint;
    public final float backgroundRadius;
    public final float baseLine;
    public final int height;
    public final Rect margins;
    public final int textHeight;
    public final Paint textPaint;
    public final PointF textStartPointF;
    public final int textWidth;
    public final int width;
    public static final Companion Companion = new Companion();
    public static final int $stable = 8;
    public static final int authTagHPadding = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int authTagVPadding = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    public static final class Companion {
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.IRenderPart
    public int getBoundsHeight() {
        return this.height;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.IRenderPart
    public int getBoundsWidth() {
        return this.width;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.IRenderPart
    public Rect getMargins() {
        return this.margins;
    }

    public static final class CacheKey implements ICacheKey {
        public static final int $stable = 8;
        public final Paint backgroundPaint;
        public final Paint textPaint;

        @Override // com.bytedance.common.ultra.danmaku.render.elements.cache.ICacheKey
        public int hashCode() {
            return (this.textPaint.hashCode() * 31) + this.backgroundPaint.hashCode();
        }

        @Override // com.bytedance.common.ultra.danmaku.render.elements.cache.ICacheKey
        public boolean equals(Object obj) {
            if (obj instanceof CacheKey) {
                CacheKey cacheKey = (CacheKey) obj;
                if (Intrinsics.areEqual(cacheKey.textPaint, this.textPaint) && Intrinsics.areEqual(cacheKey.backgroundPaint, this.backgroundPaint)) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public CacheKey(Paint textPaint, Paint backgroundPaint) {
            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
            Intrinsics.checkNotNullParameter(backgroundPaint, "backgroundPaint");
            this.textPaint = textPaint;
            this.backgroundPaint = backgroundPaint;
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.ICacheableRenderPart
    public ICacheKey getCacheKey() {
        return new CacheKey(this.textPaint, this.backgroundPaint);
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.IRenderPart
    public String getDebugInfo() {
        Integer numValueOf;
        Integer numValueOf2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("authTag-fontMetrics { bottom=");
        Paint.FontMetricsInt fontMetricsInt = this.textPaint.getFontMetricsInt();
        Integer numValueOf3 = null;
        if (fontMetricsInt != null) {
            numValueOf = Integer.valueOf(fontMetricsInt.bottom);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ascent=");
        Paint.FontMetricsInt fontMetricsInt2 = this.textPaint.getFontMetricsInt();
        if (fontMetricsInt2 != null) {
            numValueOf2 = Integer.valueOf(fontMetricsInt2.ascent);
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(", top=");
        Paint.FontMetricsInt fontMetricsInt3 = this.textPaint.getFontMetricsInt();
        if (fontMetricsInt3 != null) {
            numValueOf3 = Integer.valueOf(fontMetricsInt3.top);
        }
        sb.append(numValueOf3);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public AuthTagRenderPart(Paint textPaint, Paint backgroundPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        Intrinsics.checkNotNullParameter(backgroundPaint, "backgroundPaint");
        this.textPaint = textPaint;
        this.backgroundPaint = backgroundPaint;
        this.textWidth = (int) textPaint.measureText("作者");
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        this.textHeight = fontMetricsInt.bottom - fontMetricsInt.ascent;
        float f = -textPaint.getFontMetrics().ascent;
        this.baseLine = f;
        int i = authTagHPadding;
        int i2 = authTagVPadding;
        RectF rectF = new RectF(0.0f, 0.0f, r2 + i, r1 + i2);
        this.backgroundBounds = rectF;
        this.backgroundRadius = rectF.height() / 2.0f;
        this.textStartPointF = new PointF(i / 2.0f, (i2 / 2.0f) + f);
        this.width = (int) rectF.width();
        this.height = (int) rectF.height();
        this.margins = new Rect();
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.IRenderPart
    public void onDraw(Canvas canvas, float f, float f2) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (f != 0.0f || f2 != 0.0f) {
            this.backgroundBounds.offsetTo(f, f2);
        }
        RectF rectF = this.backgroundBounds;
        float f3 = this.backgroundRadius;
        canvas.drawRoundRect(rectF, f3, f3, this.backgroundPaint);
        PointF pointF = this.textStartPointF;
        canvas.drawText("作者", pointF.x + f, pointF.y + f2, this.textPaint);
    }
}
