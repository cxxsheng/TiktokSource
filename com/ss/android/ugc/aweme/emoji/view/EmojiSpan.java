package com.ss.android.ugc.aweme.emoji.view;

import X.C1849320y7D;
import X.InterfaceC1750510vXq;
import X.InterfaceC1866720yZH;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import com.bytedance.dux.utils.ReplaceStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;

/* loaded from: classes43.dex */
public class EmojiSpan extends ImageSpan implements IntegrateSpan {
    public final Integer a;
    public final CharSequence b;
    public boolean c;
    public final String d;
    public final ReplaceStrategy e;

    public CharSequence getText() {
        CharSequence charSequence = this.b;
        if (charSequence == null) {
            return "";
        }
        return charSequence;
    }

    public EmojiSpan(Drawable drawable, Integer num, CharSequence charSequence, ReplaceStrategy replaceStrategy) {
        this(drawable, num, charSequence, "parseEmoji");
        this.e = replaceStrategy;
    }

    public EmojiSpan(Drawable drawable, Integer num, CharSequence charSequence, String str) {
        super(drawable);
        this.e = ReplaceStrategy.DOUYIN_EMOJI;
        this.a = num;
        this.b = charSequence;
        this.d = str;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Integer num = this.a;
        if (num != null && num.intValue() != i2 - i && this.c) {
            PlatformAbility.LIZIZ.getLocalTest().LIZLLL();
            return 0;
        }
        Rect bounds = getDrawable().getBounds();
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i3 = fontMetricsInt2.bottom - fontMetricsInt2.top;
            int i4 = (bounds.bottom - bounds.top) / 2;
            int i5 = i3 / 4;
            int i6 = i4 - i5;
            int i7 = -(i4 + i5);
            fontMetricsInt.ascent = i7;
            fontMetricsInt.top = i7;
            fontMetricsInt.bottom = i6;
            fontMetricsInt.descent = i6;
        }
        return bounds.right;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Integer num = this.a;
        if (num != null && num.intValue() != i2 - i && this.c) {
            this.c = false;
            return;
        }
        Drawable drawable = getDrawable();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i6 = ((((fontMetricsInt.top + i4) + i4) + fontMetricsInt.bottom) / 2) - (drawable.getBounds().bottom / 2);
        if (i6 < 0 && i3 == 0) {
            i6 = 0;
        }
        canvas.save();
        canvas.translate(f + 0, i6);
        if ((drawable instanceof BitmapDrawable) && ((BitmapDrawable) drawable).getBitmap().isRecycled()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1750510vXq logger = platformAbility.getLogger();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bitmap is recycled,text=");
            sb.append((Object) getText());
            sb.append(",from=");
            sb.append(this.d);
            logger.log(6, "EmojiSpan", StringBuilderCache.release(sb));
            InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            c1849320y7DLJI.LJJIFFI("where", "EmojiSpan-draw");
            c1849320y7DLJI.LJJIFFI("from", this.d);
            c1849320y7DLJI.LJIILIIL(getText(), "text");
            mobEvent.onEventV3("emoji_span_bitmap_recycled_error", c1849320y7DLJI.builder());
        } else {
            drawable.draw(canvas);
        }
        canvas.restore();
        Integer num2 = this.a;
        if (num2 != null && num2.intValue() != i2 - i) {
            this.c = true;
        }
    }
}
