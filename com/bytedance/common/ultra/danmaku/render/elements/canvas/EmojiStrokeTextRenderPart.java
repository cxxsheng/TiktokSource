package com.bytedance.common.ultra.danmaku.render.elements.canvas;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.render.elements.canvas.span.CustomDrawSpan;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class EmojiStrokeTextRenderPart extends StrokeTextRenderPart {
    public final Map<Integer, List<SpanItem>> allSpanItems;
    public final CharSequence emojiString;
    public float measuredWidth;
    public final List<SpanItem> spanItems;
    public int textStart;
    public final int textWidth;
    public final TextPaint workStrokePaint;
    public final TextPaint workTextPaint;
    public static final Companion Companion = new Companion();
    public static final int $stable = 8;

    public static final class Companion {
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.StrokeTextRenderPart
    public int getTextWidth() {
        return this.textWidth;
    }

    private final boolean spansCheck(Map<Integer, List<SpanItem>> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = map.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll((List) it.next());
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            SpanItem spanItem = (SpanItem) it2.next();
            if (!Boolean.valueOf(spansCheck$lambda$14(arrayList, spanItem)).booleanValue()) {
                arrayList.remove(spanItem);
                removeSpanItem(map, spanItem.getStart(), spanItem);
                return false;
            }
            return true;
        }
        return true;
    }

    private final void resetPaint(TextPaint textPaint, Paint paint) {
        textPaint.set(getBaseTextPaint());
        paint.set(getBaseStrokePaint());
    }

    public static final boolean spansCheck$lambda$14(List<SpanItem> list, SpanItem spanItem) {
        CharacterStyle span = spanItem.getSpan();
        int start = spanItem.getStart();
        int end = spanItem.getEnd();
        if (!(span instanceof ReplacementSpan)) {
            return true;
        }
        Iterator<SpanItem> it = list.iterator();
        while (it.hasNext()) {
            it.next();
            if (start > spanItem.getStart() && start < spanItem.getEnd()) {
                return false;
            }
            if (end < spanItem.getEnd() && end > spanItem.getStart()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.StrokeTextRenderPart, com.bytedance.common.ultra.danmaku.render.elements.canvas.IRenderPart
    public /* bridge */ /* synthetic */ void onDraw(Object obj, float f, float f2) {
        onDraw((Canvas) obj, f, f2);
    }

    private final void putSpanItem(Map<Integer, List<SpanItem>> map, int i, SpanItem spanItem) {
        List<SpanItem> arrayList = map.get(Integer.valueOf(i));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(Integer.valueOf(i), arrayList);
        }
        arrayList.add(spanItem);
    }

    private final void removeSpanItem(Map<Integer, List<SpanItem>> map, int i, SpanItem spanItem) {
        List<SpanItem> list = map.get(Integer.valueOf(i));
        if (list != null) {
            list.remove(spanItem);
            if (list.size() == 0) {
                map.remove(Integer.valueOf(i));
            }
        }
    }

    private final String subString(SpannableString spannableString, int i, int i2) {
        try {
            return spannableString.subSequence(i, i2).toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.ul.dan.ren.ele.can1.emo8", "substr", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e.getMessage() + ", subString:" + ((Object) this.emojiString), e);
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.StrokeTextRenderPart
    public void onDraw(Canvas canvas, float f, float f2) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!(this.emojiString instanceof SpannableString)) {
            super.onDraw(canvas, f, f2);
            return;
        }
        if (f == 0.0f && f2 == 0.0f) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(canvas.save());
            numValueOf.intValue();
            canvas.translate(f, f2);
        }
        realDraw(canvas, (SpannableString) this.emojiString, this.allSpanItems);
        if (numValueOf != null) {
            canvas.restoreToCount(numValueOf.intValue());
        }
    }

    private final void realDraw(Canvas canvas, SpannableString spannableString, Map<Integer, ? extends List<SpanItem>> map) {
        TextPaint textPaint = this.workTextPaint;
        TextPaint textPaint2 = this.workStrokePaint;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        resetPaint(textPaint, textPaint2);
        this.textStart = 0;
        this.measuredWidth = 0.0f;
        float baseLine = getBaseLine();
        int i = 0;
        while (i < spannableString.length()) {
            List list = (List) linkedHashMap.get(Integer.valueOf(i));
            if (list != null && !list.isEmpty()) {
                handleText(canvas, spannableString, this.textStart, i, baseLine, textPaint, textPaint2);
                linkedHashMap.remove(Integer.valueOf(i));
                resetPaint(textPaint, textPaint2);
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                    while (it2.hasNext()) {
                        ((SpanItem) it2.next()).getSpan().updateDrawState(textPaint);
                    }
                }
            }
            List<SpanItem> list2 = map.get(Integer.valueOf(i));
            if (list2 != null && !list2.isEmpty()) {
                handleText(canvas, spannableString, this.textStart, i, baseLine, textPaint, textPaint2);
                int iHandleSpan = handleSpan(canvas, spannableString, list2, linkedHashMap, 0, textPaint, textPaint2);
                if (iHandleSpan != -1) {
                    i = iHandleSpan;
                }
            }
            i++;
        }
        if (this.textStart < spannableString.length()) {
            handleText(canvas, spannableString, this.textStart, spannableString.length(), baseLine, textPaint, textPaint2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiStrokeTextRenderPart(Function3<? super CharSequence, ? super Integer, ? super List<SpanItem>, ? extends CharSequence> emojiParser, CharSequence charSequence, TextPaint baseTextPaint, TextPaint baseStrokePaint, List<SpanItem> spanItems) {
        super(charSequence, baseTextPaint, baseStrokePaint);
        Intrinsics.checkNotNullParameter(emojiParser, "emojiParser");
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        Intrinsics.checkNotNullParameter(baseTextPaint, "baseTextPaint");
        Intrinsics.checkNotNullParameter(baseStrokePaint, "baseStrokePaint");
        Intrinsics.checkNotNullParameter(spanItems, "spanItems");
        this.spanItems = spanItems;
        this.workTextPaint = new TextPaint();
        this.workStrokePaint = new TextPaint();
        CharSequence charSequenceInvoke = emojiParser.invoke(charSequence, Integer.valueOf(getTextHeight()), spanItems);
        this.emojiString = charSequenceInvoke;
        this.allSpanItems = new LinkedHashMap();
        setTextHeight(getTextHeight() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        int end = 0;
        if (charSequenceInvoke instanceof SpannableString) {
            Object[] spans = ((SpannableString) charSequenceInvoke).getSpans(0, ((SpannableString) charSequenceInvoke).length(), ReplacementSpan.class);
            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj : spans) {
                CharacterStyle characterStyle = (CharacterStyle) obj;
                int spanStart = ((SpannableString) this.emojiString).getSpanStart(characterStyle);
                int spanEnd = ((SpannableString) this.emojiString).getSpanEnd(characterStyle);
                Intrinsics.checkNotNull(characterStyle);
                arrayList.add(new SpanItem(characterStyle, spanStart, spanEnd, false, false));
            }
            Map<Integer, List<SpanItem>> map = this.allSpanItems;
            for (SpanItem spanItem : this.spanItems) {
                putSpanItem(map, spanItem.getStart(), spanItem);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                SpanItem spanItem2 = (SpanItem) it.next();
                putSpanItem(map, spanItem2.getStart(), spanItem2);
            }
            spansCheck(this.allSpanItems);
            ArrayList arrayList2 = new ArrayList();
            Iterator<Map.Entry<Integer, List<SpanItem>>> it2 = this.allSpanItems.entrySet().iterator();
            while (it2.hasNext()) {
                for (SpanItem spanItem3 : it2.next().getValue()) {
                    if (spanItem3.getSpan() instanceof ReplacementSpan) {
                        arrayList2.add(spanItem3);
                    }
                }
            }
            if (arrayList2.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new Comparator() { // from class: com.bytedance.common.ultra.danmaku.render.elements.canvas.EmojiStrokeTextRenderPart$special$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((SpanItem) t2).getStart()), Integer.valueOf(((SpanItem) t3).getStart()));
                    }
                });
            }
            Iterator it3 = arrayList2.iterator();
            int iMeasureText = 0;
            while (it3.hasNext()) {
                SpanItem spanItem4 = (SpanItem) it3.next();
                int iMeasureText2 = iMeasureText + ((int) baseTextPaint.measureText(subString((SpannableString) this.emojiString, end, spanItem4.getStart())));
                String strSubString = subString((SpannableString) this.emojiString, spanItem4.getStart(), spanItem4.getEnd());
                CharacterStyle span = spanItem4.getSpan();
                Intrinsics.checkNotNull(span, "null cannot be cast to non-null type android.text.style.ReplacementSpan");
                iMeasureText = iMeasureText2 + ((ReplacementSpan) span).getSize(baseTextPaint, strSubString, spanItem4.getStart(), spanItem4.getEnd(), baseTextPaint.getFontMetricsInt());
                end = spanItem4.getEnd();
            }
            if (end < ((SpannableString) this.emojiString).length()) {
                CharSequence charSequence2 = this.emojiString;
                iMeasureText += (int) baseTextPaint.measureText(subString((SpannableString) charSequence2, end, ((SpannableString) charSequence2).length()));
            }
            this.textWidth = iMeasureText;
            return;
        }
        this.textWidth = (int) Math.ceil(baseTextPaint.measureText(charSequence, 0, charSequence.length()));
    }

    private final void drawText(Canvas canvas, String str, float f, float f2, Paint paint, Paint paint2) {
        canvas.drawText(str, f, f2, paint2);
        canvas.drawText(str, f, f2, paint);
    }

    private final void handleText(Canvas canvas, SpannableString spannableString, int i, int i2, float f, Paint paint, Paint paint2) {
        String strSubString = subString(spannableString, i, i2);
        canvas.save();
        drawText(canvas, strSubString, this.measuredWidth, f, paint, paint2);
        canvas.restore();
        this.measuredWidth += paint.measureText(strSubString);
        this.textStart = i2;
    }

    private final int handleSpan(Canvas canvas, SpannableString spannableString, List<SpanItem> list, Map<Integer, List<SpanItem>> map, int i, TextPaint textPaint, TextPaint textPaint2) {
        int i2;
        int end = -1;
        for (SpanItem spanItem : list) {
            CharacterStyle span = spanItem.getSpan();
            int start = spanItem.getStart();
            int end2 = spanItem.getEnd();
            boolean needStroke = spanItem.getNeedStroke();
            String strSubString = subString(spannableString, start, end2);
            if (span instanceof ReplacementSpan) {
                ReplacementSpan replacementSpan = (ReplacementSpan) span;
                replacementSpan.updateDrawState(textPaint);
                int size = replacementSpan.getSize(textPaint, strSubString, start, end2, textPaint.getFontMetricsInt());
                if (needStroke) {
                    replacementSpan.draw(canvas, strSubString, start, end2, this.measuredWidth, i, (int) getBaseLine(), getTextHeight(), textPaint2);
                }
                i2 = end2;
                replacementSpan.draw(canvas, strSubString, start, end2, this.measuredWidth, i, (int) getBaseLine(), getTextHeight(), textPaint);
                this.measuredWidth += size;
                this.textStart = spanItem.getEnd();
                end = spanItem.getEnd();
            } else {
                i2 = end2;
                if (span instanceof CustomDrawSpan) {
                    span.updateDrawState(textPaint);
                    if (needStroke) {
                        ((CustomDrawSpan) span).draw(canvas, strSubString, start, end2, this.measuredWidth, i, (int) getBaseLine(), getTextHeight(), textPaint2);
                    }
                    i2 = end2;
                    ((CustomDrawSpan) span).draw(canvas, strSubString, start, end2, this.measuredWidth, i, (int) getBaseLine(), getTextHeight(), textPaint);
                } else {
                    span.updateDrawState(textPaint);
                }
            }
            putSpanItem(map, i2, spanItem);
        }
        return end;
    }
}
