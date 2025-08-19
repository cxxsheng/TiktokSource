package com.ss.android.ugc.aweme.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.decoupling.service.TextSpanOptAdaptServiceImpl;

/* loaded from: classes12.dex */
public final class CustomVerticalCenterSpan extends ReplacementSpan {
    public final int a;
    public final int b;
    public final Context c;
    public final Boolean d = Boolean.FALSE;

    public interface TextSpanOptAdaptService {
        boolean isEnable();
    }

    public CustomVerticalCenterSpan(Context context, int i, int i2) {
        this.c = context;
        this.a = i;
        this.b = i2;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        TextSpanOptAdaptService textSpanOptAdaptServiceLIZ;
        CharSequence charSequenceSubSequence;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(TextSpanOptAdaptService.class, false);
        if (serviceFromMap != null) {
            textSpanOptAdaptServiceLIZ = (TextSpanOptAdaptService) serviceFromMap;
        } else {
            textSpanOptAdaptServiceLIZ = TextSpanOptAdaptServiceImpl.LIZ();
        }
        if (textSpanOptAdaptServiceLIZ.isEnable()) {
            charSequenceSubSequence = charSequence.toString().subSequence(i, i2);
        } else {
            charSequenceSubSequence = charSequence.subSequence(i, i2);
        }
        TextPaint textPaint = new TextPaint(paint);
        textPaint.setTextSize(UIUtils.sp2px(this.c, this.a));
        return (int) textPaint.measureText(charSequenceSubSequence.toString());
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextSpanOptAdaptService textSpanOptAdaptServiceLIZ;
        CharSequence charSequenceSubSequence;
        if (!this.d.booleanValue()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(TextSpanOptAdaptService.class, false);
            if (serviceFromMap != null) {
                textSpanOptAdaptServiceLIZ = (TextSpanOptAdaptService) serviceFromMap;
            } else {
                textSpanOptAdaptServiceLIZ = TextSpanOptAdaptServiceImpl.LIZ();
            }
            if (textSpanOptAdaptServiceLIZ.isEnable()) {
                charSequenceSubSequence = charSequence.toString().subSequence(i, i2);
            } else {
                charSequenceSubSequence = charSequence.subSequence(i, i2);
            }
            TextPaint textPaint = new TextPaint(paint);
            textPaint.setTextSize(UIUtils.sp2px(this.c, this.a));
            textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.c, this.b));
            Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
            canvas.drawText(charSequenceSubSequence.toString(), f, i4 - ((((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - ((i5 + i3) / 2)) / 2), textPaint);
            return;
        }
        paint.ascent();
        paint.descent();
        throw null;
    }
}
