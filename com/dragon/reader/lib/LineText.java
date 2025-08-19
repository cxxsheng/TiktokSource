package com.dragon.reader.lib;

import X.InterfaceC2215721Bh1;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.drawlevel.CharStyle;
import com.dragon.reader.lib.drawlevel.CharStyleKt;
import com.dragon.reader.lib.drawlevel.SingleThemeColor;
import com.dragon.reader.lib.drawlevel.StaticCharStyle;
import com.dragon.reader.lib.drawlevel.span.ReaderClickSpan;
import com.dragon.reader.lib.interfaces.IDragonRenderArgs;
import com.dragon.reader.lib.util.CollectionKt;
import com.dragon.reader.parser.normal.line.DragonMarkingLine;
import java.util.HashMap;
import java.util.SortedMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes43.dex */
public final class LineText extends DragonMarkingLine implements InterfaceC2215721Bh1 {
    public float u;

    @Override // com.dragon.reader.parser.normal.line.DragonMarkingLine, com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
    public final boolean isValidTextLine() {
        return true;
    }

    @Override // com.dragon.reader.parser.normal.line.DragonMarkingLine, com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public final float measuredHeight() {
        return getLineHeight() + getPaddingTop() + getPaddingBottom();
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine, com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LineText{text='");
        sb.append(getText());
        sb.append("', textSize=");
        sb.append(getTextSize());
        sb.append("}, offset=[");
        sb.append(getStartOffsetInParagraph());
        sb.append(',');
        sb.append(getEndOffsetInParagraph());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // com.dragon.reader.parser.normal.line.DragonMarkingLine
    public final void configPaint(Paint paint, IDragonRenderArgs iDragonRenderArgs) {
        super.configPaint(paint, iDragonRenderArgs);
        paint.setLetterSpacing(0.0f);
    }

    @Override // X.InterfaceC2215721Bh1
    public final void measureOffsetsWithoutMerge(ReaderClient readerClient, TextPaint textPaint) {
        Intrinsics.checkExpressionValueIsNotNull(readerClient.getRectProvider(), "readerClient.rectProvider");
        int iWidth = (int) ((r1.getRect().width() - getIndentOffset()) - getPaddingRight());
        int length = getText().length();
        textPaint.setTextSize(getTextSize());
        this.u = 0.0f;
        float f = iWidth;
        if (f > getText().getTextWidth() && !isParaLastLine()) {
            this.u = (f - getText().getTextWidth()) / (length - 1);
        }
        float paddingLeft = getRectF().left + getPaddingLeft() + getIndentOffset();
        for (int i = 0; i < length; i++) {
            getOffsets()[i] = paddingLeft;
            String strValueOf = String.valueOf(getText().charAt(i));
            Intrinsics.checkExpressionValueIsNotNull(strValueOf, "java.lang.String.valueOf(getText().charAt(i))");
            paddingLeft += textPaint.measureText(strValueOf);
            if (paddingLeft != length - 1) {
                paddingLeft += this.u;
            }
        }
        getOffsets()[getOffsets().length - 1] = RangesKt___RangesKt.coerceAtMost(paddingLeft, getRectF().right);
        getRenderRectF().set(computerRenderRectF());
    }

    @Override // com.dragon.reader.parser.normal.line.DragonMarkingLine
    public final void drawText(IDragonRenderArgs iDragonRenderArgs, Canvas canvas, TextPaint textPaint, int i, int i2, HashMap<String, Object> map, ReaderClickSpan readerClickSpan) {
        CharStyle charStyle;
        configPaint(textPaint, iDragonRenderArgs);
        applyAttrsFromReaderClickSpan(textPaint, readerClickSpan);
        StaticCharStyle staticCharStyle = new StaticCharStyle(textPaint.isFakeBoldText(), new SingleThemeColor(textPaint.getColor()));
        while (i < i2) {
            getDrawChar()[0] = getText().charAt(i);
            SortedMap<Integer, CharStyle> sortedMap = getCharStyleMap().get(Integer.valueOf(i));
            if (sortedMap == null || (charStyle = (CharStyle) CollectionKt.firstValue(sortedMap)) == null) {
                charStyle = staticCharStyle;
            }
            textPaint.setFakeBoldText(CharStyleKt.isBoldOrDefault(charStyle, staticCharStyle));
            textPaint.setColor(CharStyleKt.getColorOrDefault(charStyle, staticCharStyle).get(getTheme()).intValue());
            canvas.drawText(getDrawChar(), 0, 1, getOffsets()[i], getBaseLine(), textPaint);
            i++;
        }
    }
}
