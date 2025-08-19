package com.bytedance.common.ultra.danmaku.render.elements.canvas;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class EmojiStrokeTextRenderPartV1 extends StrokeTextRenderPart {
    public static final int $stable = 8;
    public final List<Drawable> drawables;
    public final Function2<CharSequence, Integer, CharSequence> emojiParser;
    public final int textWidth;

    public interface Drawable {
        void draw(Canvas canvas);
    }

    public static final class SpanDrawable implements Drawable {
        public static final int $stable = 8;
        public final int bottom;
        public final int end;
        public final Paint paint;
        public final ReplacementSpan span;
        public final int start;
        public final String text;
        public final int top;
        public final float x;
        public final int y;

        private Object[] getObjects() {
            return new Object[]{this.span, this.text, Integer.valueOf(this.start), Integer.valueOf(this.end), Float.valueOf(this.x), Integer.valueOf(this.top), Integer.valueOf(this.y), Integer.valueOf(this.bottom), this.paint};
        }

        public final SpanDrawable copy(ReplacementSpan span, String text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
            Intrinsics.checkNotNullParameter(span, "span");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(paint, "paint");
            return new SpanDrawable(span, text, i, i2, f, i3, i4, i5, paint);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SpanDrawable) {
                return CheckNpe.checkEqual(((SpanDrawable) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("EmojiStrokeTextRenderPartV1$SpanDrawable:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final int getEnd() {
            return this.end;
        }

        public final Paint getPaint() {
            return this.paint;
        }

        public final ReplacementSpan getSpan() {
            return this.span;
        }

        public final int getStart() {
            return this.start;
        }

        public final String getText() {
            return this.text;
        }

        public final int getTop() {
            return this.top;
        }

        public final float getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }

        @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.EmojiStrokeTextRenderPartV1.Drawable
        public void draw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            this.span.draw(canvas, this.text, this.start, this.end, this.x, this.top, this.y, this.bottom, this.paint);
        }

        public SpanDrawable(ReplacementSpan span, String text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
            Intrinsics.checkNotNullParameter(span, "span");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(paint, "paint");
            this.span = span;
            this.text = text;
            this.start = i;
            this.end = i2;
            this.x = f;
            this.top = i3;
            this.y = i4;
            this.bottom = i5;
            this.paint = paint;
        }
    }

    public static final class TextDrawable implements Drawable {
        public static final int $stable = 8;
        public final Paint strokePaint;
        public final String text;
        public final Paint textPaint;
        public final float x;
        public final float y;

        private Object[] getObjects() {
            return new Object[]{this.text, Float.valueOf(this.x), Float.valueOf(this.y), this.strokePaint, this.textPaint};
        }

        public final TextDrawable copy(String text, float f, float f2, Paint strokePaint, Paint textPaint) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(strokePaint, "strokePaint");
            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
            return new TextDrawable(text, f, f2, strokePaint, textPaint);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TextDrawable) {
                return CheckNpe.checkEqual(((TextDrawable) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("EmojiStrokeTextRenderPartV1$TextDrawable:%s,%s,%s,%s,%s", getObjects());
        }

        public final Paint getStrokePaint() {
            return this.strokePaint;
        }

        public final String getText() {
            return this.text;
        }

        public final Paint getTextPaint() {
            return this.textPaint;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }

        @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.EmojiStrokeTextRenderPartV1.Drawable
        public void draw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            canvas.drawText(this.text, this.x, this.y, this.strokePaint);
            canvas.drawText(this.text, this.x, this.y, this.textPaint);
        }

        public TextDrawable(String text, float f, float f2, Paint strokePaint, Paint textPaint) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(strokePaint, "strokePaint");
            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
            this.text = text;
            this.x = f;
            this.y = f2;
            this.strokePaint = strokePaint;
            this.textPaint = textPaint;
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.StrokeTextRenderPart
    public int getTextWidth() {
        return this.textWidth;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.StrokeTextRenderPart, com.bytedance.common.ultra.danmaku.render.elements.canvas.IRenderPart
    public /* bridge */ /* synthetic */ void onDraw(Object obj, float f, float f2) {
        onDraw((Canvas) obj, f, f2);
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.StrokeTextRenderPart
    public void onDraw(Canvas canvas, float f, float f2) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        List<Drawable> list = this.drawables;
        if (list != null && !list.isEmpty()) {
            if (f == 0.0f && f2 == 0.0f) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(canvas.save());
                numValueOf.intValue();
                canvas.translate(f, f2);
            }
            Iterator<T> it = this.drawables.iterator();
            while (it.hasNext()) {
                ((Drawable) it.next()).draw(canvas);
            }
            if (numValueOf != null) {
                canvas.restoreToCount(numValueOf.intValue());
                return;
            }
            return;
        }
        super.onDraw(canvas, f, f2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EmojiStrokeTextRenderPartV1(Function2<? super CharSequence, ? super Integer, ? extends CharSequence> emojiParser, CharSequence charSequence, TextPaint baseTextPaint, TextPaint baseStrokePaint) {
        super(charSequence, baseTextPaint, baseStrokePaint);
        Intrinsics.checkNotNullParameter(emojiParser, "emojiParser");
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        Intrinsics.checkNotNullParameter(baseTextPaint, "baseTextPaint");
        Intrinsics.checkNotNullParameter(baseStrokePaint, "baseStrokePaint");
        this.emojiParser = emojiParser;
        CharSequence charSequence2 = (CharSequence) emojiParser.invoke(charSequence, Integer.valueOf(getTextHeight()));
        int i = 0;
        if (charSequence2 instanceof SpannableString) {
            SpannableString spannableString = (SpannableString) charSequence2;
            ReplacementSpan[] replacementSpanArr = (ReplacementSpan[]) spannableString.getSpans(0, spannableString.length(), ReplacementSpan.class);
            float baseLine = getBaseLine();
            ArrayList arrayList = new ArrayList();
            arrayList.ensureCapacity(replacementSpanArr.length + 2);
            this.drawables = arrayList;
            Intrinsics.checkNotNull(replacementSpanArr);
            int length = replacementSpanArr.length;
            float fMeasureText = 0.0f;
            int i2 = 0;
            while (i2 < length) {
                ReplacementSpan replacementSpan = replacementSpanArr[i2];
                int spanStart = spannableString.getSpanStart(replacementSpan);
                int spanEnd = spannableString.getSpanEnd(replacementSpan);
                if (i < spanStart) {
                    String string = charSequence2.subSequence(i, spanStart).toString();
                    ((ArrayList) this.drawables).add(new TextDrawable(string, fMeasureText, baseLine, baseStrokePaint, baseTextPaint));
                    fMeasureText += baseTextPaint.measureText(string);
                }
                String string2 = charSequence2.subSequence(spanStart, spanEnd).toString();
                int size = replacementSpan.getSize(baseTextPaint, string2, spanStart, spanEnd, baseTextPaint.getFontMetricsInt());
                if (size > 0) {
                    Intrinsics.checkNotNull(replacementSpan);
                    ((ArrayList) this.drawables).add(new SpanDrawable(replacementSpan, string2, spanStart, spanEnd, fMeasureText, 0, (int) getBaseLine(), getTextHeight(), baseTextPaint));
                    fMeasureText += size;
                }
                i2++;
                i = spanEnd;
            }
            if (i < spannableString.length()) {
                String string3 = charSequence2.subSequence(i, spannableString.length()).toString();
                ((ArrayList) this.drawables).add(new TextDrawable(string3, fMeasureText, baseLine, baseStrokePaint, baseTextPaint));
                fMeasureText += baseTextPaint.measureText(string3);
            }
            this.textWidth = (int) fMeasureText;
            return;
        }
        this.drawables = null;
        this.textWidth = (int) Math.ceil(baseTextPaint.measureText(charSequence, 0, charSequence.length()));
    }
}
