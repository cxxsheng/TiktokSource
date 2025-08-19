package com.bytedance.common.ultra.danmaku.render.elements.canvas;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import com.bytedance.common.ultra.danmaku.render.elements.cache.ICacheKey;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class StrokeTextRenderPart implements ICacheableRenderPart<Canvas> {
    public static final int $stable = 8;
    public final float baseLine;
    public final TextPaint baseStrokePaint;
    public final TextPaint baseTextPaint;
    public final CharSequence charSequence;
    public final Rect margins;
    public int textHeight;
    public final int textWidth;

    public static class CacheKey implements ICacheKey {
        public static final int $stable = 8;
        public final CharSequence charSequence;
        public final TextPaint strokePaint;
        public final TextPaint textPaint;

        public final CharSequence getCharSequence() {
            return this.charSequence;
        }

        public final TextPaint getStrokePaint() {
            return this.strokePaint;
        }

        public final TextPaint getTextPaint() {
            return this.textPaint;
        }

        @Override // com.bytedance.common.ultra.danmaku.render.elements.cache.ICacheKey
        public int hashCode() {
            return (((this.charSequence.hashCode() * 31) + this.textPaint.hashCode()) * 31) + this.strokePaint.hashCode();
        }

        @Override // com.bytedance.common.ultra.danmaku.render.elements.cache.ICacheKey
        public boolean equals(Object obj) {
            if (obj instanceof CacheKey) {
                CacheKey cacheKey = (CacheKey) obj;
                if (Intrinsics.areEqual(cacheKey.charSequence, this.charSequence) && Intrinsics.areEqual(cacheKey.textPaint, this.textPaint) && Intrinsics.areEqual(cacheKey.strokePaint, this.strokePaint)) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public CacheKey(CharSequence charSequence, TextPaint textPaint, TextPaint strokePaint) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
            Intrinsics.checkNotNullParameter(strokePaint, "strokePaint");
            this.charSequence = charSequence;
            this.textPaint = textPaint;
            this.strokePaint = strokePaint;
        }
    }

    public final float getBaseLine() {
        return this.baseLine;
    }

    public final TextPaint getBaseStrokePaint() {
        return this.baseStrokePaint;
    }

    public final TextPaint getBaseTextPaint() {
        return this.baseTextPaint;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.IRenderPart
    public int getBoundsHeight() {
        return this.textHeight;
    }

    public final CharSequence getCharSequence() {
        return this.charSequence;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.IRenderPart
    public Rect getMargins() {
        return this.margins;
    }

    public final int getTextHeight() {
        return this.textHeight;
    }

    public int getTextWidth() {
        return this.textWidth;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.IRenderPart
    public int getBoundsWidth() {
        return getTextWidth();
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.ICacheableRenderPart
    public ICacheKey getCacheKey() {
        return new CacheKey(this.charSequence, this.baseTextPaint, this.baseStrokePaint);
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.IRenderPart
    public String getDebugInfo() {
        Integer numValueOf;
        Integer numValueOf2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("strokeText-text=");
        sb.append((Object) this.charSequence);
        sb.append(", fontMetrics { bottom=");
        Paint.FontMetricsInt fontMetricsInt = this.baseTextPaint.getFontMetricsInt();
        Integer numValueOf3 = null;
        if (fontMetricsInt != null) {
            numValueOf = Integer.valueOf(fontMetricsInt.bottom);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ascent=");
        Paint.FontMetricsInt fontMetricsInt2 = this.baseTextPaint.getFontMetricsInt();
        if (fontMetricsInt2 != null) {
            numValueOf2 = Integer.valueOf(fontMetricsInt2.ascent);
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(", top=");
        Paint.FontMetricsInt fontMetricsInt3 = this.baseTextPaint.getFontMetricsInt();
        if (fontMetricsInt3 != null) {
            numValueOf3 = Integer.valueOf(fontMetricsInt3.top);
        }
        sb.append(numValueOf3);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public final void setTextHeight(int i) {
        this.textHeight = i;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.IRenderPart
    public void onDraw(Canvas canvas, float f, float f2) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        CharSequence charSequence = this.charSequence;
        canvas.drawText(charSequence, 0, charSequence.length(), f, this.baseLine + f2, this.baseStrokePaint);
        CharSequence charSequence2 = this.charSequence;
        canvas.drawText(charSequence2, 0, charSequence2.length(), f, this.baseLine + f2, this.baseTextPaint);
    }

    public StrokeTextRenderPart(CharSequence charSequence, TextPaint baseTextPaint, TextPaint baseStrokePaint) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        Intrinsics.checkNotNullParameter(baseTextPaint, "baseTextPaint");
        Intrinsics.checkNotNullParameter(baseStrokePaint, "baseStrokePaint");
        this.charSequence = charSequence;
        this.baseTextPaint = baseTextPaint;
        this.baseStrokePaint = baseStrokePaint;
        this.textWidth = (int) Math.ceil(baseTextPaint.measureText(charSequence, 0, charSequence.length()));
        Paint.FontMetricsInt fontMetricsInt = baseTextPaint.getFontMetricsInt();
        this.textHeight = fontMetricsInt.bottom - fontMetricsInt.ascent;
        this.baseLine = -baseTextPaint.getFontMetrics().ascent;
        this.margins = new Rect();
    }
}
