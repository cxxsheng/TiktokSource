package com.dragon.reader.parser.normal.line;

import X.InterfaceC2215721Bh1;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.annotation.Alignment;
import com.dragon.reader.lib.drawlevel.CharStyle;
import com.dragon.reader.lib.drawlevel.span.ReaderClickSpan;
import com.dragon.reader.lib.interfaces.IDragonRenderArgs;
import com.dragon.reader.lib.interfaces.IEpubLine;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.model.range.DragonIntRange;
import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.line.DefaultDragonString;
import com.dragon.reader.lib.parserlevel.model.line.DragonString;
import com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph;
import com.dragon.reader.lib.parserlevel.model.line.LineType;
import com.dragon.reader.lib.utils.ComparatorKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes43.dex */
public abstract class DragonMarkingLine extends AbsMarkingLine {
    public int baseTextColor;
    public int baseTextSize;
    public float indentOffset;
    public boolean isParaFirstLine;
    public boolean isParaLastLine;
    public float letterSpace;
    public float paddingBottom;
    public float paddingLeft;
    public float paddingRight;
    public float paddingTop;
    public ReaderClickSpan s;
    public int textSize;
    public int touchSlop;
    public final DefaultDragonString q = new DefaultDragonString(hashCode());
    public float[] r = new float[0];
    public final char[] drawChar = new char[1];
    public Alignment alignment = Alignment.ALIGN_JUSTIFY;
    public final HashMap<Integer, SortedMap<Integer, CharStyle>> charStyleMap = new HashMap<>();

    /* renamed from: t, reason: collision with root package name */
    public final PointF f8160t = new PointF();

    public void drawDecoration(IDragonRenderArgs iDragonRenderArgs, Canvas canvas, TextPaint textPaint, int i, int i2, HashMap<String, Object> map) {
    }

    public void drawText(IDragonRenderArgs iDragonRenderArgs, Canvas canvas, TextPaint textPaint, int i, int i2, HashMap<String, Object> map, ReaderClickSpan readerClickSpan) {
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
    public boolean isValidTextLine() {
        return true;
    }

    public Alignment getAlignment() {
        return this.alignment;
    }

    public final int getBaseTextColor() {
        return this.baseTextColor;
    }

    public final int getBaseTextSize() {
        return this.baseTextSize;
    }

    public final HashMap<Integer, SortedMap<Integer, CharStyle>> getCharStyleMap() {
        return this.charStyleMap;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
    public DragonString getContent() {
        return this.q;
    }

    public final char[] getDrawChar() {
        return this.drawChar;
    }

    public float getIndentOffset() {
        return this.indentOffset;
    }

    public final float getLetterSpace() {
        return this.letterSpace;
    }

    public final float getPaddingBottom() {
        return this.paddingBottom;
    }

    public final float getPaddingLeft() {
        return this.paddingLeft;
    }

    public final float getPaddingRight() {
        return this.paddingRight;
    }

    public final float getPaddingTop() {
        return this.paddingTop;
    }

    public final int getTextSize() {
        return this.textSize;
    }

    public final int getTouchSlop() {
        return this.touchSlop;
    }

    public final boolean isParaFirstLine() {
        return this.isParaFirstLine;
    }

    public final boolean isParaLastLine() {
        return this.isParaLastLine;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
    public boolean isParagraphLastLine() {
        return this.isParaLastLine;
    }

    public final float getLineHeight() {
        return this.textSize * 1.4f;
    }

    public List<Float> getCharWidthList() {
        return getText().getCharWidthList();
    }

    public int length() {
        return getText().length();
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public float measuredHeight() {
        return getLineHeight() + this.paddingTop + this.paddingBottom;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
    public boolean canMark() {
        if (getParentParagraph().getType() == IDragonParagraph.Type.PARAGRAPH && getLineType() != LineType.IMG) {
            return true;
        }
        return false;
    }

    public final float[] getOffsets() {
        if (this.r.length != getText().length() + 1) {
            float[] fArrCopyOf = Arrays.copyOf(this.r, getText().length() + 1);
            Intrinsics.checkExpressionValueIsNotNull(fArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
            this.r = fArrCopyOf;
        }
        return this.r;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public RectF computerRenderRectF() {
        float fCoerceAtMost;
        float indentOffset = getRectF().left + this.paddingLeft + getIndentOffset();
        float f = getRectF().top + this.paddingTop;
        if (ArraysKt___ArraysKt.last(getOffsets()) != 0.0f) {
            fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(ArraysKt___ArraysKt.last(getOffsets()), getRectF().right - this.paddingRight);
        } else {
            fCoerceAtMost = getRectF().right - this.paddingRight;
        }
        return new RectF(indentOffset, f, fCoerceAtMost, getRectF().bottom - this.paddingBottom);
    }

    public void setAlignment(Alignment alignment) {
        this.alignment = alignment;
    }

    public final void setBaseTextColor(int i) {
        this.baseTextColor = i;
    }

    public final void setBaseTextSize(int i) {
        this.baseTextSize = i;
    }

    public void setIndentOffset(float f) {
        this.indentOffset = f;
    }

    public final void setLetterSpace(float f) {
        this.letterSpace = f;
    }

    public final void setPaddingBottom(float f) {
        this.paddingBottom = f;
    }

    public final void setPaddingLeft(float f) {
        this.paddingLeft = f;
    }

    public final void setPaddingRight(float f) {
        this.paddingRight = f;
    }

    public final void setPaddingTop(float f) {
        this.paddingTop = f;
    }

    public final void setParaFirstLine(boolean z) {
        this.isParaFirstLine = z;
    }

    public final void setParaLastLine(boolean z) {
        this.isParaLastLine = z;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
    public void setParentParagraph(IDragonParagraph iDragonParagraph) {
        super.setParentParagraph(iDragonParagraph);
    }

    public final void setTextSize(int i) {
        this.textSize = i;
    }

    public final void setTouchSlop(int i) {
        this.touchSlop = i;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
    public float getCharXByCharIndex(int i) {
        return getCharRectByCharIndex(i).left;
    }

    public char charAt(int i) {
        return getText().charAt(i);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
    public int getCharIndexForPoint(PointF pointF) {
        int length = getOffsets().length - 1;
        for (int i = 0; i < length; i++) {
            if (pointF.x >= getOffsets()[i] && pointF.x <= getOffsets()[i + 1]) {
                return 0 + i;
            }
        }
        return 0;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
    public RectF getCharRectByCharIndex(int i) {
        float f;
        float f2 = getOffsets()[i];
        float f3 = getRenderRectF().top;
        int i2 = i + 1;
        if (i2 < getOffsets().length) {
            f = getOffsets()[i2];
        } else {
            f = getRenderRectF().right;
        }
        return new RectF(f2, f3, f, getRenderRectF().bottom);
    }

    public void measureOffsets(float f) {
        int length = getText().length();
        int i = 0;
        getOffsets()[0] = f;
        List<Float> charWidthList = getText().getCharWidthList();
        while (i < length) {
            float fFloatValue = charWidthList.get(i).floatValue();
            if (i != length - 1) {
                fFloatValue += this.letterSpace;
            }
            f += fFloatValue;
            i++;
            getOffsets()[i] = RangesKt___RangesKt.coerceAtMost(f, getRectF().right - (-this.paddingRight));
        }
        getRenderRectF().set(computerRenderRectF());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
    public void onDrawStart(IDragonRenderArgs iDragonRenderArgs) {
        float indentOffset;
        TextPaint paint = iDragonRenderArgs.getPaint();
        IReaderConfig readerConfig = iDragonRenderArgs.getReaderClient().getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig, "args.readerClient.readerConfig");
        this.baseTextColor = readerConfig.getBaseTextColor();
        if (!iDragonRenderArgs.getReaderClient().getOptimizeConfig().measureCharWidthInLayoutLine()) {
            if (this instanceof InterfaceC2215721Bh1) {
                configPaint(paint, iDragonRenderArgs);
                ((InterfaceC2215721Bh1) this).measureOffsetsWithoutMerge(iDragonRenderArgs.getReaderClient(), paint);
                getRenderRectF().set(computerRenderRectF());
            } else {
                if (!(this instanceof IEpubLine)) {
                    return;
                }
                if (iDragonRenderArgs.getReaderClient().getOptimizeConfig().getChineseEnglishLayoutLine() != 0) {
                    RectF rectF = getRectF();
                    if (Alignment.ALIGN_RIGHT == getAlignment()) {
                        indentOffset = (rectF.right - this.paddingRight) - getText().getTextWidth();
                    } else if (Alignment.ALIGN_CENTER == getAlignment()) {
                        indentOffset = ((((rectF.width() - this.paddingRight) - this.paddingLeft) - getText().getTextWidth()) / 2) + rectF.left;
                    } else {
                        indentOffset = getRectF().left + this.paddingLeft + getIndentOffset();
                    }
                    measureOffsets(indentOffset);
                } else {
                    ((IEpubLine) this).measureOffsetsWithoutMerge(iDragonRenderArgs.getReaderClient(), paint);
                }
                getRenderRectF().set(computerRenderRectF());
            }
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
    public void onRenderImpl(IDragonRenderArgs iDragonRenderArgs) {
        Pair<DragonIntRange, ReaderClickSpan> pair;
        int iIntValue;
        int iIntValue2;
        DragonMarkingLine dragonMarkingLine = this;
        IDragonRenderArgs iDragonRenderArgs2 = iDragonRenderArgs;
        if (dragonMarkingLine.touchSlop <= 0) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(iDragonRenderArgs2.getReaderClient().getContext());
            Intrinsics.checkExpressionValueIsNotNull(viewConfiguration, "ViewConfiguration.get(args.readerClient.context)");
            dragonMarkingLine.touchSlop = viewConfiguration.getScaledTouchSlop();
        }
        TextPaint paint = iDragonRenderArgs2.getPaint();
        Canvas canvas = iDragonRenderArgs2.getCanvas();
        IReaderConfig readerConfig = iDragonRenderArgs2.getReaderClient().getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig, "args.readerClient.readerConfig");
        if (readerConfig.isDebug()) {
            dragonMarkingLine.drawGuideLine(iDragonRenderArgs2.getCanvas(), iDragonRenderArgs2.getPaint(), iDragonRenderArgs2);
            paint.reset();
        }
        Set<Map.Entry<DragonIntRange, HashMap<String, Object>>> setEntrySet = dragonMarkingLine.getText().b.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "getText().getAllAttrRange().entries");
        ArrayList<Pair<DragonIntRange, ReaderClickSpan>> arrayList = dragonMarkingLine.getText().e;
        for (Map.Entry<DragonIntRange, HashMap<String, Object>> entry : setEntrySet) {
            DragonIntRange key = entry.getKey();
            HashMap<String, Object> value = entry.getValue();
            Integer start = key.getLower();
            Integer end = key.getUpper();
            Intrinsics.checkExpressionValueIsNotNull(start, "start");
            int iIntValue3 = start.intValue();
            Intrinsics.checkExpressionValueIsNotNull(end, "end");
            List<Pair<DragonIntRange, ReaderClickSpan>> listFindReaderCharacterStyleDrawTextInRange = dragonMarkingLine.findReaderCharacterStyleDrawTextInRange(iIntValue3, end.intValue(), arrayList);
            dragonMarkingLine.drawBackground(iDragonRenderArgs2);
            if (listFindReaderCharacterStyleDrawTextInRange != null && (!listFindReaderCharacterStyleDrawTextInRange.isEmpty())) {
                int size = listFindReaderCharacterStyleDrawTextInRange.size();
                int i = 0;
                while (i < size) {
                    Pair<DragonIntRange, ReaderClickSpan> pair2 = listFindReaderCharacterStyleDrawTextInRange.get(i);
                    DragonIntRange first = pair2.getFirst();
                    ReaderClickSpan second = pair2.getSecond();
                    int i2 = i - 1;
                    Pair<DragonIntRange, ReaderClickSpan> pair3 = null;
                    if (i2 >= 0) {
                        pair = listFindReaderCharacterStyleDrawTextInRange.get(i2);
                    } else {
                        pair = null;
                    }
                    i++;
                    if (i <= listFindReaderCharacterStyleDrawTextInRange.size() - 1) {
                        pair3 = listFindReaderCharacterStyleDrawTextInRange.get(i);
                    }
                    if (pair == null) {
                        iIntValue = start.intValue();
                    } else {
                        Integer upper = pair.getFirst().getUpper();
                        Intrinsics.checkExpressionValueIsNotNull(upper, "previous.first.upper");
                        iIntValue = upper.intValue();
                    }
                    if (pair3 == null) {
                        iIntValue2 = end.intValue();
                    } else {
                        Integer lower = pair3.getFirst().getLower();
                        Intrinsics.checkExpressionValueIsNotNull(lower, "next.first.lower");
                        iIntValue2 = lower.intValue();
                    }
                    Integer readerCharacterStart = first.getLower();
                    Integer upper2 = first.getUpper();
                    int iIntValue4 = start.intValue();
                    Intrinsics.checkExpressionValueIsNotNull(readerCharacterStart, "readerCharacterStart");
                    if (Intrinsics.compare(iIntValue4, readerCharacterStart.intValue()) < 0) {
                        dragonMarkingLine.drawText(iDragonRenderArgs2, canvas, paint, iIntValue, readerCharacterStart.intValue(), value, null);
                        if (Intrinsics.compare(upper2.intValue(), iIntValue2) < 0) {
                            dragonMarkingLine.drawText(iDragonRenderArgs2, canvas, paint, readerCharacterStart.intValue(), upper2.intValue(), value, second);
                            dragonMarkingLine = dragonMarkingLine;
                            iDragonRenderArgs2 = iDragonRenderArgs2;
                            canvas = canvas;
                            paint = paint;
                            dragonMarkingLine.drawText(iDragonRenderArgs2, canvas, paint, upper2.intValue(), iIntValue2, value, null);
                        } else {
                            dragonMarkingLine = dragonMarkingLine;
                            iDragonRenderArgs2 = iDragonRenderArgs2;
                            canvas = canvas;
                            paint = paint;
                            dragonMarkingLine.drawText(iDragonRenderArgs2, canvas, paint, readerCharacterStart.intValue(), iIntValue2, value, second);
                        }
                    } else if (Intrinsics.areEqual(start, readerCharacterStart)) {
                        if (Intrinsics.compare(upper2.intValue(), iIntValue2) < 0) {
                            DragonMarkingLine dragonMarkingLine2 = dragonMarkingLine;
                            IDragonRenderArgs iDragonRenderArgs3 = iDragonRenderArgs2;
                            Canvas canvas2 = canvas;
                            TextPaint textPaint = paint;
                            dragonMarkingLine2.drawText(iDragonRenderArgs3, canvas2, textPaint, readerCharacterStart.intValue(), upper2.intValue(), value, second);
                            dragonMarkingLine = dragonMarkingLine2;
                            iDragonRenderArgs2 = iDragonRenderArgs3;
                            canvas = canvas2;
                            paint = textPaint;
                            dragonMarkingLine.drawText(iDragonRenderArgs2, canvas, paint, upper2.intValue(), iIntValue2, value, null);
                        } else {
                            dragonMarkingLine = dragonMarkingLine;
                            iDragonRenderArgs2 = iDragonRenderArgs2;
                            canvas = canvas;
                            paint = paint;
                            dragonMarkingLine.drawText(iDragonRenderArgs2, canvas, paint, iIntValue, iIntValue2, value, second);
                        }
                    } else {
                        dragonMarkingLine.drawText(iDragonRenderArgs2, canvas, paint, iIntValue, readerCharacterStart.intValue(), value, null);
                        if (Intrinsics.compare(upper2.intValue(), iIntValue2) < 0) {
                            DragonMarkingLine dragonMarkingLine3 = dragonMarkingLine;
                            IDragonRenderArgs iDragonRenderArgs4 = iDragonRenderArgs2;
                            Canvas canvas3 = canvas;
                            TextPaint textPaint2 = paint;
                            dragonMarkingLine3.drawText(iDragonRenderArgs4, canvas3, textPaint2, readerCharacterStart.intValue(), upper2.intValue(), value, second);
                            dragonMarkingLine = dragonMarkingLine3;
                            iDragonRenderArgs2 = iDragonRenderArgs4;
                            canvas = canvas3;
                            paint = textPaint2;
                            dragonMarkingLine.drawText(iDragonRenderArgs2, canvas, paint, upper2.intValue(), iIntValue2, value, null);
                        } else {
                            dragonMarkingLine = dragonMarkingLine;
                            iDragonRenderArgs2 = iDragonRenderArgs2;
                            canvas = canvas;
                            paint = paint;
                            dragonMarkingLine.drawText(iDragonRenderArgs2, canvas, paint, readerCharacterStart.intValue(), iIntValue2, value, second);
                        }
                    }
                }
            } else {
                dragonMarkingLine.drawText(iDragonRenderArgs2, canvas, paint, start.intValue(), end.intValue(), value, null);
            }
            dragonMarkingLine.drawDecoration(iDragonRenderArgs2, canvas, paint, start.intValue(), end.intValue(), value);
        }
    }

    public void configPaint(Paint paint, IDragonRenderArgs iDragonRenderArgs) {
        paint.reset();
        paint.setAntiAlias(true);
        paint.setTypeface(iDragonRenderArgs.getReaderClient().getReaderConfig().getFontStyle(getParentParagraph().getType()));
        paint.setTextSize(this.textSize);
        paint.setColor(this.baseTextColor);
        paint.setFakeBoldText(iDragonRenderArgs.getReaderClient().getReaderConfig().isFakeBold(getParentParagraph().getType()));
    }

    public ReaderClickSpan findClickSpan(PointF pointF, LinkedHashMap<DragonIntRange, List<ReaderClickSpan>> linkedHashMap) {
        ReaderClickSpan readerClickSpan = null;
        if (!linkedHashMap.isEmpty()) {
            Iterator<Map.Entry<DragonIntRange, List<ReaderClickSpan>>> it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                for (ReaderClickSpan readerClickSpan2 : it.next().getValue()) {
                    if (readerClickSpan2.isContains(pointF) && Math.sqrt(Math.pow(pointF.x - this.f8160t.x, 2.0d) + Math.pow(pointF.y - this.f8160t.y, 2.0d)) <= this.touchSlop) {
                        if (readerClickSpan != null) {
                            ReaderClickSpan.SpanConfig spanConfig = readerClickSpan.getSpanConfig();
                            Intrinsics.checkExpressionValueIsNotNull(spanConfig, "resultSpan.spanConfig");
                            int eventLevel = spanConfig.getEventLevel();
                            ReaderClickSpan.SpanConfig spanConfig2 = readerClickSpan2.getSpanConfig();
                            Intrinsics.checkExpressionValueIsNotNull(spanConfig2, "clickSpan.spanConfig");
                            if (eventLevel < spanConfig2.getEventLevel()) {
                            }
                        }
                        readerClickSpan = readerClickSpan2;
                    }
                }
            }
        }
        return readerClickSpan;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
    public void removeCharStyle(int i, int i2, int i3) {
        super.removeCharStyle(i, i2, i3);
        while (i < i2) {
            SortedMap<Integer, CharStyle> sortedMap = this.charStyleMap.get(Integer.valueOf(i));
            if (sortedMap != null) {
                sortedMap.remove(Integer.valueOf(i3));
            }
            i++;
        }
    }

    public void drawGuideLine(Canvas canvas, Paint paint, IDragonRenderArgs iDragonRenderArgs) {
        paint.setColor(-65536);
        paint.setStrokeWidth(1.0f);
        float baseLine = getBaseLine();
        canvas.drawLine(getRectF().left, baseLine, getRectF().right, baseLine, paint);
        paint.setColor(-16776961);
        float lineHeight = getRectF().top + this.paddingTop + ((getLineHeight() - getTextBounds().height()) / 2);
        RectF rectF = new RectF(getOffsets()[0], lineHeight, getOffsets()[getOffsets().length - 1], getTextBounds().height() + lineHeight);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        canvas.drawRect(rectF, paint);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#DDA0DD"));
        canvas.drawRect(getRectF().left, getRectF().top, getRectF().right, getRectF().top + this.paddingTop, paint);
        canvas.drawRect(getRectF().left, getRectF().top, getRectF().left + this.paddingLeft, getRectF().bottom, paint);
        canvas.drawRect(getRectF().right - this.paddingRight, getRectF().top, getRectF().right, getRectF().bottom, paint);
        canvas.drawRect(getRectF().left, getRectF().bottom - this.paddingBottom, getRectF().right, getRectF().bottom, paint);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public boolean onTouchEvent(MotionEvent motionEvent, ReaderClient readerClient, boolean z) {
        View attachedView;
        LinkedHashMap<DragonIntRange, List<ReaderClickSpan>> customAttrRanges = getCustomAttrRanges(ReaderClickSpan.class);
        if (customAttrRanges != null) {
            if (customAttrRanges.isEmpty()) {
                return false;
            }
            PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        ReaderClickSpan readerClickSpanFindClickSpan = findClickSpan(pointF, customAttrRanges);
                        ReaderClickSpan readerClickSpan = this.s;
                        if (readerClickSpan == null || (readerClickSpanFindClickSpan != null && readerClickSpan == readerClickSpanFindClickSpan)) {
                            return true;
                        }
                        readerClickSpan.getSpanConfig().setHighlight(false);
                        View attachedView2 = getParentPage().getAttachedView();
                        if (attachedView2 != null) {
                            attachedView2.invalidate();
                        }
                        return false;
                    }
                } else {
                    ReaderClickSpan readerClickSpan2 = this.s;
                    if (readerClickSpan2 != null) {
                        readerClickSpan2.getSpanConfig().setHighlight(false);
                        View attachedView3 = getParentPage().getAttachedView();
                        if (attachedView3 != null) {
                            attachedView3.invalidate();
                        }
                        if (z && (attachedView = getParentPage().getAttachedView()) != null) {
                            ReaderClickSpan readerClickSpan3 = this.s;
                            if (readerClickSpan3 == null) {
                                Intrinsics.throwNpe();
                            }
                            readerClickSpan3.onClick(attachedView, AbsMarkingLine.handleSelection$default(this, pointF.x, false, 2, null));
                        }
                        return true;
                    }
                }
            } else {
                this.f8160t.set(motionEvent.getX(), motionEvent.getY());
                ReaderClickSpan readerClickSpanFindClickSpan2 = findClickSpan(pointF, customAttrRanges);
                this.s = readerClickSpanFindClickSpan2;
                if (readerClickSpanFindClickSpan2 != null) {
                    readerClickSpanFindClickSpan2.getSpanConfig().setHighlight(true);
                    View attachedView4 = getParentPage().getAttachedView();
                    if (attachedView4 != null) {
                        attachedView4.invalidate();
                    }
                    return true;
                }
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.util.LinkedHashMap<com.dragon.reader.lib.model.range.DragonIntRange, kotlin.collections.List<com.dragon.reader.lib.drawlevel.span.ReaderClickSpan>>");
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine
    public void addCharStyle(int i, int i2, CharStyle charStyle, int i3) {
        super.addCharStyle(i, i2, charStyle, i3);
        while (i < i2) {
            HashMap<Integer, SortedMap<Integer, CharStyle>> map = this.charStyleMap;
            Integer numValueOf = Integer.valueOf(i);
            SortedMap<Integer, CharStyle> treeMap = map.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap<>(ComparatorKt.getIntDescentComparator());
                map.put(numValueOf, treeMap);
            }
            treeMap.put(Integer.valueOf(i3), charStyle);
            i++;
        }
    }
}
