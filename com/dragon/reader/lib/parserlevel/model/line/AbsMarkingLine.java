package com.dragon.reader.lib.parserlevel.model.line;

import X.C2215661Bgv;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import com.bytedance.android.bst.impl.pipeline.DaemonService$bstNodesShelter$1;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.CharStyle;
import com.dragon.reader.lib.drawlevel.span.ReaderCharacterStyle;
import com.dragon.reader.lib.drawlevel.span.ReaderClickSpan;
import com.dragon.reader.lib.drawlevel.span.ReaderMarkingSpan;
import com.dragon.reader.lib.interfaces.IDragonRenderArgs;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.marking.SelectPointInfo;
import com.dragon.reader.lib.model.range.DragonIntRange;
import com.dragon.reader.lib.model.range.DragonRange;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.ReaderUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS622S0200000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class AbsMarkingLine extends AbsDragonLine {
    public IDragonParagraph p;
    public int startOffsetInParagraph = -1;
    public final Rect textBounds = new Rect();
    public LineType lineType = LineType.P;

    public void addCharStyle(int i, int i2, CharStyle charStyle, int i3) {
    }

    public abstract boolean canMark();

    public abstract int getCharIndexForPoint(PointF pointF);

    public abstract RectF getCharRectByCharIndex(int i);

    public abstract float getCharXByCharIndex(int i);

    public abstract DragonString getContent();

    public final SelectPointInfo handleSelection(float f) {
        return handleSelection$default(this, f, false, 2, null);
    }

    public boolean hasFloatElement() {
        return false;
    }

    public boolean isFloatElement(int i) {
        return false;
    }

    public abstract boolean isValidTextLine();

    public void onDrawEnd(IDragonRenderArgs iDragonRenderArgs) {
    }

    public void onDrawStart(IDragonRenderArgs iDragonRenderArgs) {
    }

    public void onRenderImpl(IDragonRenderArgs iDragonRenderArgs) {
    }

    public void removeCharStyle(int i, int i2, int i3) {
    }

    public final LineType getLineType() {
        return this.lineType;
    }

    public final int getStartOffsetInParagraph() {
        return this.startOffsetInParagraph;
    }

    public final Rect getTextBounds() {
        return this.textBounds;
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "getContent", imports = {}))
    public final DragonString getText() {
        return getContent();
    }

    public boolean isParagraphFirstLine() {
        if (this.startOffsetInParagraph == 0) {
            return true;
        }
        return false;
    }

    public final float getAscent() {
        return getBaseLine() + this.textBounds.bottom;
    }

    public final float getDescent() {
        return getBaseLine() + this.textBounds.top;
    }

    public final int getEndOffsetInChapter() {
        return getParentParagraph().getStartOffset() + getEndOffsetInParagraph();
    }

    public final IDragonParagraph getParentParagraph() {
        IDragonParagraph iDragonParagraph = this.p;
        if (iDragonParagraph == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paragraph");
        }
        return iDragonParagraph;
    }

    public final int getStartOffsetInChapter() {
        return getParentParagraph().getStartOffset() + this.startOffsetInParagraph;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public void onInVisible() {
        super.onInVisible();
        getText().onInvisible();
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public void onVisible() {
        super.onVisible();
        getText().onVisible();
    }

    public int getEndOffsetInParagraph() {
        if (this.startOffsetInParagraph < 0) {
            return -1;
        }
        return (r1 + getText().length()) - 1;
    }

    public boolean isParagraphLastLine() {
        if (getEndOffsetInParagraph() == getParentParagraph().getLength() - 1) {
            return true;
        }
        return false;
    }

    public final boolean isSupportEndpoint() {
        List<MarkingElement> elements;
        IDragonParagraph parentParagraph = getParentParagraph();
        if (!(parentParagraph instanceof AbsParagraph)) {
            parentParagraph = null;
        }
        AbsParagraph absParagraph = (AbsParagraph) parentParagraph;
        if (absParagraph != null && (elements = absParagraph.getElements()) != null && (!elements.isEmpty())) {
            return true;
        }
        return false;
    }

    public final float getBaseLine() {
        return ((getRenderRectF().top + ((getRenderRectF().height() - this.textBounds.height()) / 2.0f)) + this.textBounds.height()) - this.textBounds.bottom;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsMarkingLine(offsetInPara=");
        sb.append(this.startOffsetInParagraph);
        sb.append(", paragraph=");
        IDragonParagraph iDragonParagraph = this.p;
        if (iDragonParagraph == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paragraph");
        }
        sb.append(iDragonParagraph.getId());
        sb.append(", text=");
        sb.append(getText());
        sb.append(", textBounds=");
        sb.append(this.textBounds);
        sb.append(", lineType=");
        sb.append(this.lineType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setLineType(LineType lineType) {
        this.lineType = lineType;
    }

    public void setParentParagraph(IDragonParagraph iDragonParagraph) {
        this.p = iDragonParagraph;
    }

    public final void setStartOffsetInParagraph(int i) {
        this.startOffsetInParagraph = i;
    }

    public float getMarkingRectBottom(ReaderClient readerClient) {
        return getRenderRectF().bottom;
    }

    public float getMarkingRectTop(ReaderClient readerClient) {
        return getRenderRectF().top;
    }

    public final boolean containsEndpoint(C2215661Bgv c2215661Bgv) {
        return containsEndpoint(c2215661Bgv.LIZJ, c2215661Bgv.LIZLLL);
    }

    public final boolean containsOffset(int i) {
        if (i >= this.startOffsetInParagraph && i <= getEndOffsetInParagraph()) {
            return true;
        }
        return false;
    }

    public void drawCustomAfterRender(IDragonRenderArgs iDragonRenderArgs) {
        getContent().LIZJ(new ALambdaS622S0200000_47(this, iDragonRenderArgs, 3));
    }

    public void drawCustomBeforeRender(IDragonRenderArgs iDragonRenderArgs) {
        getContent().LIZJ(new ALambdaS622S0200000_47(this, iDragonRenderArgs, 4));
    }

    public LinkedHashMap<DragonIntRange, Object> getAttrRanges(String str) {
        return getText().getAttrRanges(str);
    }

    public <T extends ReaderCharacterStyle> LinkedHashMap<DragonIntRange, List<T>> getCustomAttrRanges(Class<T> cls) {
        return getText().LIZIZ(cls);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public float getMarkingHeight(ReaderClient readerClient) {
        return getRenderRectF().height();
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public final void onRender(IDragonRenderArgs iDragonRenderArgs) {
        onDrawStart(iDragonRenderArgs);
        drawCustomBeforeRender(iDragonRenderArgs);
        onRenderImpl(iDragonRenderArgs);
        drawCustomAfterRender(iDragonRenderArgs);
        onDrawEnd(iDragonRenderArgs);
    }

    public <T extends ReaderMarkingSpan> boolean isMarkingLine(Class<T> cls) {
        Iterator it = getText().LIZIZ(cls).values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(it2.next().getClass(), cls)) {
                    z = true;
                    break;
                }
            }
        }
        return z;
    }

    public boolean removeAttrsRange(final String str) {
        if (str == null) {
            return false;
        }
        Collection<HashMap<String, Object>> collectionValues = getText().b.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "attrsRangeMap.values");
        return CollectionsKt__MutableCollectionsKt.removeAll(collectionValues, new Function1<HashMap<String, Object>, Boolean>() { // from class: com.dragon.reader.lib.parserlevel.model.line.DragonString$removeAttrRange$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(HashMap<String, Object> map) {
                boolean z;
                Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().getKey(), str)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                return Boolean.valueOf(z);
            }
        });
    }

    /* JADX WARN: Finally extract failed */
    public boolean removeCustomAttrRangeIncludeSubClass(Class<? extends ReaderCharacterStyle> cls) {
        int readHoldCount;
        DragonString text = getText();
        ReentrantReadWriteLock reentrantReadWriteLock = text.c;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Iterator<Map.Entry<DragonIntRange, HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>>> it = text.d.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<DragonIntRange, HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>> next = it.next();
                Intrinsics.checkExpressionValueIsNotNull(next, "iterator.next()");
                Map.Entry<DragonIntRange, HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>> entry = next;
                Iterator<Map.Entry<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>> it2 = entry.getValue().entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle> next2 = it2.next();
                    Intrinsics.checkExpressionValueIsNotNull(next2, "mapIterator.next()");
                    Map.Entry<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle> entry2 = next2;
                    if (Intrinsics.areEqual(entry2.getKey(), cls) || cls.isAssignableFrom(entry2.getKey())) {
                        it2.remove();
                        entry2.getValue().LIZ(false);
                        z = true;
                    }
                }
                if (entry.getValue().isEmpty()) {
                    it.remove();
                }
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            if (ReaderClickSpan.class.isAssignableFrom(cls)) {
                text.LIZ();
            }
            return z;
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    public boolean removeCustomAttrsRange(Class<? extends ReaderCharacterStyle> cls) {
        int readHoldCount;
        DragonString text = getText();
        ReentrantReadWriteLock reentrantReadWriteLock = text.c;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Iterator<Map.Entry<DragonIntRange, HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>>> it = text.d.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<DragonIntRange, HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>> next = it.next();
                Intrinsics.checkExpressionValueIsNotNull(next, "iterator.next()");
                Map.Entry<DragonIntRange, HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>> entry = next;
                Iterator<Map.Entry<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>> it2 = entry.getValue().entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle> next2 = it2.next();
                    Intrinsics.checkExpressionValueIsNotNull(next2, "mapIterator.next()");
                    Map.Entry<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle> entry2 = next2;
                    if (Intrinsics.areEqual(entry2.getKey(), cls)) {
                        it2.remove();
                        entry2.getValue().LIZ(false);
                        z = true;
                    }
                }
                if (entry.getValue().isEmpty()) {
                    it.remove();
                }
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            if (ReaderClickSpan.class.isAssignableFrom(cls)) {
                text.LIZ();
            }
            return z;
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public void applyAttrsFromReaderClickSpan(TextPaint textPaint, ReaderClickSpan readerClickSpan) {
        if (readerClickSpan != null && readerClickSpan.getSpanConfig().isTextColorEnabled) {
            textPaint.setColor(readerClickSpan.getTextColor());
        }
    }

    public final C2215661Bgv getEndpointByOffsetInPara(int i, boolean z) {
        IDragonParagraph parentParagraph = getParentParagraph();
        if (!(parentParagraph instanceof AbsParagraph)) {
            parentParagraph = null;
        }
        AbsParagraph absParagraph = (AbsParagraph) parentParagraph;
        if (absParagraph == null) {
            return null;
        }
        return absParagraph.getMarkingEndpoint(i, z);
    }

    public final boolean containsEndpoint(int i, int i2) {
        int i3;
        IDragonParagraph parentParagraph = getParentParagraph();
        Object obj = null;
        if (!(parentParagraph instanceof AbsParagraph)) {
            parentParagraph = null;
        }
        AbsParagraph absParagraph = (AbsParagraph) parentParagraph;
        if (absParagraph == null) {
            return false;
        }
        Iterator<T> it = absParagraph.getElements().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((MarkingElement) next).LIZ == i) {
                obj = next;
                break;
            }
        }
        MarkingElement markingElement = (MarkingElement) obj;
        if (markingElement == null || (i3 = markingElement.LIZJ + i2) >= markingElement.LIZLLL || !containsOffset(i3)) {
            return false;
        }
        return true;
    }

    public final int getOffsetInParaByEndpoint(int i, int i2) {
        IDragonParagraph parentParagraph = getParentParagraph();
        if (!(parentParagraph instanceof AbsParagraph)) {
            parentParagraph = null;
        }
        AbsParagraph absParagraph = (AbsParagraph) parentParagraph;
        if (absParagraph != null) {
            Iterator<MarkingElement> it = absParagraph.getElements().iterator();
            int i3 = i2;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                MarkingElement next = it.next();
                int i4 = next.LIZ;
                if (i4 < i) {
                    i3 += next.LIZLLL - next.LIZJ;
                } else if (i4 == i) {
                    int i5 = next.LIZJ;
                    return i5 + Math.min(i2, next.LIZLLL - i5);
                }
            }
            return i3;
        }
        return -1;
    }

    public final SelectPointInfo handleSelection(float f, boolean z) {
        int length;
        float f2;
        float f3;
        RectF rectF;
        int length2 = getContent().length();
        RectF[] rectFArr = new RectF[length2];
        for (int i = 0; i < length2; i++) {
            rectFArr[i] = new RectF();
        }
        for (int i2 = 0; i2 < length2; i2++) {
            rectFArr[i2] = getCharRectByCharIndex(i2);
        }
        SelectPointInfo selectPointInfo = new SelectPointInfo();
        if (z) {
            if (f > ((RectF) ArraysKt___ArraysKt.last(rectFArr)).left) {
                selectPointInfo.LIZ = ((RectF) ArraysKt___ArraysKt.last(rectFArr)).right;
                selectPointInfo.LIZIZ = ((RectF) ArraysKt___ArraysKt.last(rectFArr)).top;
                selectPointInfo.LIZLLL = (int) ((RectF) ArraysKt___ArraysKt.last(rectFArr)).height();
                length = getContent().length();
            } else {
                length = 0;
            }
            if (f < ((RectF) ArraysKt___ArraysKt.first(rectFArr)).left) {
                selectPointInfo.LIZ = ((RectF) ArraysKt___ArraysKt.first(rectFArr)).left;
                selectPointInfo.LIZIZ = ((RectF) ArraysKt___ArraysKt.first(rectFArr)).top;
                selectPointInfo.LIZLLL = (int) ((RectF) ArraysKt___ArraysKt.first(rectFArr)).height();
                length = 0;
            }
            for (int i3 = 0; i3 < length2; i3++) {
                RectF rectF2 = rectFArr[i3];
                float f4 = rectF2.left;
                if (f >= f4 && (i3 == length2 - 1 || f <= rectFArr[i3 + 1].left)) {
                    selectPointInfo.LIZ = f4;
                    selectPointInfo.LIZIZ = rectF2.top;
                    selectPointInfo.LIZLLL = (int) rectF2.height();
                    length = i3;
                }
            }
        } else {
            if (f > ((RectF) ArraysKt___ArraysKt.last(rectFArr)).right) {
                selectPointInfo.LIZ = ((RectF) ArraysKt___ArraysKt.last(rectFArr)).right;
                selectPointInfo.LIZIZ = ((RectF) ArraysKt___ArraysKt.last(rectFArr)).top;
                selectPointInfo.LIZLLL = (int) ((RectF) ArraysKt___ArraysKt.last(rectFArr)).height();
                length = getContent().length();
            } else {
                length = 0;
            }
            if (f < ((RectF) ArraysKt___ArraysKt.first(rectFArr)).right) {
                selectPointInfo.LIZ = ((RectF) ArraysKt___ArraysKt.first(rectFArr)).left;
                selectPointInfo.LIZIZ = ((RectF) ArraysKt___ArraysKt.first(rectFArr)).top;
                selectPointInfo.LIZLLL = (int) ((RectF) ArraysKt___ArraysKt.first(rectFArr)).height();
                length = 0;
            }
            for (int i4 = 0; i4 < length2; i4++) {
                if ((i4 == 0 || f >= rectFArr[i4 - 1].right) && f <= rectFArr[i4].right) {
                    if (i4 == 0) {
                        f2 = rectFArr[0].left;
                    } else {
                        f2 = rectFArr[i4 - 1].right;
                    }
                    selectPointInfo.LIZ = f2;
                    if (i4 == 0) {
                        f3 = rectFArr[0].left;
                    } else {
                        f3 = rectFArr[i4 - 1].top;
                    }
                    selectPointInfo.LIZIZ = f3;
                    if (i4 == 0) {
                        rectF = rectFArr[0];
                    } else {
                        rectF = rectFArr[i4 - 1];
                    }
                    selectPointInfo.LIZLLL = (int) rectF.height();
                    if (i4 == 0) {
                        length = 0;
                    } else {
                        length = i4;
                    }
                }
            }
        }
        selectPointInfo.LIZJ = getParentParagraph().getIndex();
        selectPointInfo.LJ = this.startOffsetInParagraph + length;
        try {
            selectPointInfo.LJI = getContent().getText().subSequence(length, length + 1).toString();
        } catch (Exception e) {
            ReaderLog.e(e.toString(), new Object[0]);
            selectPointInfo.LJI = "";
        }
        selectPointInfo.LJFF = getEndpointByOffsetInPara(selectPointInfo.LJ, true);
        return selectPointInfo;
    }

    public float getUnderLineY(ReaderClient readerClient, ReaderClickSpan.SpanConfig spanConfig, int i) {
        if (spanConfig.getSpanType() == 0) {
            return getRenderRectF().bottom;
        }
        return getRectF().bottom;
    }

    public boolean removeAttrsRange(final String str, final int i, final int i2) {
        if (str != null && i < i2) {
            Set<Map.Entry<DragonIntRange, HashMap<String, Object>>> setEntrySet = getText().b.entrySet();
            Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "attrsRangeMap.entries");
            return CollectionsKt__MutableCollectionsKt.removeAll(setEntrySet, new Function1<Map.Entry<DragonIntRange, HashMap<String, Object>>, Boolean>() { // from class: com.dragon.reader.lib.parserlevel.model.line.DragonString$removeAttrRange$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x0070  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Boolean invoke(java.util.Map.Entry<com.dragon.reader.lib.model.range.DragonIntRange, java.util.HashMap<java.lang.String, java.lang.Object>> r5) {
                    /*
                        r4 = this;
                        java.util.Map$Entry r5 = (java.util.Map.Entry) r5
                        int r3 = r2
                        java.lang.Object r0 = r5.getKey()
                        java.lang.String r2 = "it.key"
                        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r2)
                        com.dragon.reader.lib.model.range.DragonRange r0 = (com.dragon.reader.lib.model.range.DragonRange) r0
                        java.lang.Comparable r1 = r0.getLower()
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        java.lang.String r0 = "it.key.lower"
                        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                        int r0 = r1.intValue()
                        int r0 = kotlin.jvm.internal.Intrinsics.compare(r3, r0)
                        if (r0 > 0) goto L70
                        java.lang.Object r0 = r5.getKey()
                        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r2)
                        com.dragon.reader.lib.model.range.DragonRange r0 = (com.dragon.reader.lib.model.range.DragonRange) r0
                        java.lang.Comparable r0 = r0.getUpper()
                        java.lang.Number r0 = (java.lang.Number) r0
                        int r1 = r0.intValue()
                        int r0 = r3
                        int r0 = kotlin.jvm.internal.Intrinsics.compare(r1, r0)
                        if (r0 > 0) goto L70
                        java.lang.Object r1 = r5.getValue()
                        java.lang.String r0 = "it.value"
                        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                        java.util.Map r1 = (java.util.Map) r1
                        java.util.Set r0 = r1.entrySet()
                        java.util.Iterator r2 = r0.iterator()
                    L52:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto L70
                        java.lang.Object r0 = r2.next()
                        java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                        java.lang.Object r1 = r0.getKey()
                        java.lang.String r0 = r4
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L52
                        r0 = 1
                    L6b:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L70:
                        r0 = 0
                        goto L6b
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.dragon.reader.lib.parserlevel.model.line.DragonString$removeAttrRange$2.invoke(java.lang.Object):java.lang.Object");
                }
            });
        }
        return false;
    }

    public boolean checkExistReaderCharacterStyleDrawTextInRange(int i, int i2, List<? extends Pair<? extends DragonIntRange, ? extends ReaderClickSpan>> list) {
        if (!list.isEmpty()) {
            Iterator<? extends Pair<? extends DragonIntRange, ? extends ReaderClickSpan>> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().getFirst().intersect(Integer.valueOf(i), Integer.valueOf(i2)) != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<Pair<DragonIntRange, ReaderClickSpan>> findReaderCharacterStyleDrawTextInRange(int i, int i2, List<? extends Pair<? extends DragonIntRange, ? extends ReaderClickSpan>> list) {
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Pair<? extends DragonIntRange, ? extends ReaderClickSpan> pair : list) {
                DragonIntRange first = pair.getFirst();
                ReaderClickSpan second = pair.getSecond();
                DragonRange<Integer> dragonRangeIntersect = first.intersect(Integer.valueOf(i), Integer.valueOf(i2));
                if (dragonRangeIntersect != null) {
                    Object lower = dragonRangeIntersect.getLower();
                    Intrinsics.checkExpressionValueIsNotNull(lower, "intersectRange.lower");
                    int iIntValue = ((Number) lower).intValue();
                    Object upper = dragonRangeIntersect.getUpper();
                    Intrinsics.checkExpressionValueIsNotNull(upper, "intersectRange.upper");
                    arrayList.add(TuplesKt.to(new DragonIntRange(iIntValue, ((Number) upper).intValue()), second));
                }
            }
            return arrayList;
        }
        return null;
    }

    public List<Pair<DragonIntRange, ReaderClickSpan>> findReaderCharacterStyleInRange(int i, int i2, LinkedHashMap<DragonIntRange, ReaderClickSpan> linkedHashMap) {
        if (!linkedHashMap.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<DragonIntRange, ReaderClickSpan> entry : linkedHashMap.entrySet()) {
                DragonIntRange key = entry.getKey();
                ReaderClickSpan value = entry.getValue();
                DragonRange<Integer> dragonRangeIntersect = key.intersect(Integer.valueOf(i), Integer.valueOf(i2));
                if (dragonRangeIntersect != null) {
                    Object lower = dragonRangeIntersect.getLower();
                    Intrinsics.checkExpressionValueIsNotNull(lower, "intersectRange.lower");
                    int iIntValue = ((Number) lower).intValue();
                    Object upper = dragonRangeIntersect.getUpper();
                    Intrinsics.checkExpressionValueIsNotNull(upper, "intersectRange.upper");
                    arrayList.add(TuplesKt.to(new DragonIntRange(iIntValue, ((Number) upper).intValue()), value));
                }
            }
            return arrayList;
        }
        return null;
    }

    public LinkedHashMap<DragonIntRange, Object> getAttrRanges(String str, int i, int i2) {
        DragonString text = getText();
        LinkedHashMap<DragonIntRange, Object> linkedHashMap = null;
        if (i >= i2) {
            text.getClass();
        } else {
            LinkedHashMap<DragonIntRange, Object> attrRanges = text.getAttrRanges(str);
            if (attrRanges != null && !attrRanges.isEmpty()) {
                linkedHashMap = new LinkedHashMap<>();
                for (Map.Entry<DragonIntRange, Object> entry : attrRanges.entrySet()) {
                    DragonRange<Integer> dragonRangeIntersect = entry.getKey().intersect(Integer.valueOf(i), Integer.valueOf(i2));
                    if (dragonRangeIntersect != null) {
                        Object lower = dragonRangeIntersect.getLower();
                        Intrinsics.checkExpressionValueIsNotNull(lower, "range.lower");
                        int iIntValue = ((Number) lower).intValue();
                        Object upper = dragonRangeIntersect.getUpper();
                        Intrinsics.checkExpressionValueIsNotNull(upper, "range.upper");
                        DragonIntRange dragonIntRange = new DragonIntRange(iIntValue, ((Number) upper).intValue());
                        Object value = entry.getValue();
                        Intrinsics.checkExpressionValueIsNotNull(value, "entry.value");
                        linkedHashMap.put(dragonIntRange, value);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean addCustomAttrsRange(ReaderClient readerClient, ReaderCharacterStyle readerCharacterStyle, DragonIntRange dragonIntRange) {
        int readHoldCount;
        int i = 0;
        if (readerClient == null) {
            return false;
        }
        DragonString text = getText();
        text.getClass();
        int iIntValue = dragonIntRange.getLower().intValue();
        Integer upper = dragonIntRange.getUpper();
        Intrinsics.checkExpressionValueIsNotNull(upper, "range.upper");
        if (Intrinsics.compare(iIntValue, upper.intValue()) <= 0) {
            ReentrantReadWriteLock reentrantReadWriteLock = text.c;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    lock.unlock();
                }
            } else {
                readHoldCount = 0;
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                HashMap map = text.d.get(dragonIntRange);
                if (map == null) {
                    map = new HashMap();
                    text.d.put(dragonIntRange, map);
                }
                map.put(readerCharacterStyle.getClass(), readerCharacterStyle);
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                if (ReaderClickSpan.class.isAssignableFrom(readerCharacterStyle.getClass())) {
                    text.LIZ();
                }
                if (text.a) {
                    readerCharacterStyle.LIZ(true);
                    return true;
                }
            } catch (Throwable th) {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                throw th;
            }
        }
        return true;
    }

    public <T extends ReaderCharacterStyle> LinkedHashMap<DragonIntRange, T> getCustomAttrRanges(Class<T> cls, int i, int i2) {
        DragonString text = getText();
        text.getClass();
        if (i >= i2) {
            return null;
        }
        DaemonService$bstNodesShelter$1 daemonService$bstNodesShelter$1 = (LinkedHashMap<DragonIntRange, T>) new LinkedHashMap();
        ReentrantReadWriteLock.ReadLock lock = text.c.readLock();
        lock.lock();
        try {
            Set<Map.Entry<DragonIntRange, HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>>> setEntrySet = text.d.entrySet();
            Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "customRangeMap.entries");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((DragonIntRange) entry.getKey()).LIZIZ(new DragonRange(Integer.valueOf(i), Integer.valueOf(i2)))) {
                    for (Map.Entry entry2 : ((HashMap) entry.getValue()).entrySet()) {
                        if (cls.isAssignableFrom((Class) entry2.getKey())) {
                            Object key = entry.getKey();
                            Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
                            Object value = entry2.getValue();
                            if (value != null) {
                                daemonService$bstNodesShelter$1.put(key, (ReaderCharacterStyle) value);
                                return daemonService$bstNodesShelter$1;
                            }
                            throw new TypeCastException("null cannot be cast to non-null type T");
                        }
                    }
                }
            }
            return daemonService$bstNodesShelter$1;
        } finally {
            lock.unlock();
        }
    }

    /* JADX WARN: Finally extract failed */
    public boolean removeCustomAttrsRange(Class<? extends ReaderCharacterStyle> cls, int i, int i2) {
        int readHoldCount;
        int i3 = 0;
        if (i >= i2) {
            return false;
        }
        DragonString text = getText();
        ReentrantReadWriteLock reentrantReadWriteLock = text.c;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i4 = 0; i4 < readHoldCount; i4++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Iterator<Map.Entry<DragonIntRange, HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>>> it = text.d.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<DragonIntRange, HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>> next = it.next();
                Intrinsics.checkExpressionValueIsNotNull(next, "iterator.next()");
                Map.Entry<DragonIntRange, HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>> entry = next;
                DragonIntRange key = entry.getKey();
                Intrinsics.checkExpressionValueIsNotNull(key, "mapEntry.key");
                Integer lower = key.getLower();
                Intrinsics.checkExpressionValueIsNotNull(lower, "mapEntry.key.lower");
                if (Intrinsics.compare(i, lower.intValue()) <= 0) {
                    DragonIntRange key2 = entry.getKey();
                    Intrinsics.checkExpressionValueIsNotNull(key2, "mapEntry.key");
                    if (Intrinsics.compare(key2.getUpper().intValue(), i2) <= 0) {
                        Iterator<Map.Entry<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>> it2 = entry.getValue().entrySet().iterator();
                        while (it2.hasNext()) {
                            Map.Entry<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle> next2 = it2.next();
                            Intrinsics.checkExpressionValueIsNotNull(next2, "mapIterator.next()");
                            Map.Entry<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle> entry2 = next2;
                            if (Intrinsics.areEqual(entry2.getKey(), cls)) {
                                it2.remove();
                                entry2.getValue().LIZ(false);
                                z = true;
                            }
                        }
                        if (entry.getValue().isEmpty()) {
                            it.remove();
                        }
                    }
                }
            }
            while (i3 < readHoldCount) {
                lock.lock();
                i3++;
            }
            writeLock.unlock();
            if (ReaderClickSpan.class.isAssignableFrom(cls)) {
                text.LIZ();
            }
            return z;
        } catch (Throwable th) {
            while (i3 < readHoldCount) {
                lock.lock();
                i3++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public void addAttrsRange(ReaderClient readerClient, String str, Object obj, DragonIntRange dragonIntRange) {
        if (str != null && obj != null && dragonIntRange != null) {
            getText().addAttrsRange(str, obj, dragonIntRange);
        }
    }

    public void drawMarkingBackground(IDragonRenderArgs iDragonRenderArgs, List<? extends ReaderMarkingSpan> list, int i, int i2) {
        for (ReaderMarkingSpan readerMarkingSpan : list) {
            IReaderConfig readerConfig = iDragonRenderArgs.getReaderClient().getReaderConfig();
            Intrinsics.checkExpressionValueIsNotNull(readerConfig, "args.readerClient.readerConfig");
            iDragonRenderArgs.getPaint().setColor(readerMarkingSpan.getBackgroundColor(readerConfig.getTheme()));
            iDragonRenderArgs.getCanvas().drawRect(getCharXByCharIndex(i), getMarkingRectTop(iDragonRenderArgs.getReaderClient()), getCharXByCharIndex(i2), getMarkingRectBottom(iDragonRenderArgs.getReaderClient()), iDragonRenderArgs.getPaint());
        }
    }

    public void drawMarkingLine(IDragonRenderArgs iDragonRenderArgs, List<? extends ReaderClickSpan> list, int i, int i2) {
        float charXByCharIndex = (((getCharXByCharIndex(getText().length()) - getCharXByCharIndex(0)) - getText().getTextWidth()) / getText().length()) - 1;
        for (ReaderClickSpan readerClickSpan : list) {
            iDragonRenderArgs.getPaint().setColor(readerClickSpan.getUnderlineColor());
            if (i >= 0 && i2 <= getText().length()) {
                readerClickSpan.addRectF(getCharXByCharIndex(i), getRectF().top, getCharXByCharIndex(i2), getRectF().bottom);
                ReaderClickSpan.SpanConfig spanConfig = readerClickSpan.getSpanConfig();
                Intrinsics.checkExpressionValueIsNotNull(spanConfig, "clickSpan.spanConfig");
                if (spanConfig.isUnderlineEnabled()) {
                    int underlineStrokeWidth = spanConfig.getUnderlineStrokeWidth();
                    if (underlineStrokeWidth == 0) {
                        underlineStrokeWidth = ReaderUtils.dp2px(iDragonRenderArgs.getReaderClient().getContext(), 1.0f);
                    }
                    iDragonRenderArgs.getPaint().setStrokeWidth(underlineStrokeWidth);
                    float underLineY = getUnderLineY(iDragonRenderArgs.getReaderClient(), spanConfig, underlineStrokeWidth);
                    float charXByCharIndex2 = getCharXByCharIndex(i);
                    if (i > 0) {
                        if (charXByCharIndex > 0) {
                            charXByCharIndex2 += charXByCharIndex / 2;
                        } else {
                            charXByCharIndex2 += 5.0f;
                        }
                    }
                    float charXByCharIndex3 = getCharXByCharIndex(i2);
                    if (i2 < getText().length()) {
                        if (charXByCharIndex < 0) {
                            charXByCharIndex3 -= charXByCharIndex / 2;
                        } else {
                            charXByCharIndex3 -= 5.0f;
                        }
                    }
                    iDragonRenderArgs.getCanvas().drawLine(charXByCharIndex2, underLineY, charXByCharIndex3, underLineY, iDragonRenderArgs.getPaint());
                }
            }
        }
    }

    public static /* synthetic */ SelectPointInfo handleSelection$default(AbsMarkingLine absMarkingLine, float f, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = true;
            }
            return absMarkingLine.handleSelection(f, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleSelection");
    }
}
