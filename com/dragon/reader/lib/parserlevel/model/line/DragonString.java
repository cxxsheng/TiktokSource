package com.dragon.reader.lib.parserlevel.model.line;

import com.bytedance.android.bcm.impl.BcmRecorder$contentMap$1;
import com.dragon.reader.lib.drawlevel.span.ReaderCharacterStyle;
import com.dragon.reader.lib.drawlevel.span.ReaderClickSpan;
import com.dragon.reader.lib.interfaces.IViewVisibility;
import com.dragon.reader.lib.model.range.DragonIntRange;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class DragonString implements IViewVisibility, MutableString {
    public boolean a;
    public final LinkedHashMap<DragonIntRange, HashMap<String, Object>> b = new LinkedHashMap<>();
    public final ReentrantReadWriteLock c = new ReentrantReadWriteLock();
    public final TreeMap<DragonIntRange, HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>> d = new TreeMap<>(new Comparator<DragonIntRange>() { // from class: X.1BeT
        @Override // java.util.Comparator
        public final int compare(DragonIntRange dragonIntRange, DragonIntRange dragonIntRange2) {
            int iIntValue;
            int iIntValue2;
            DragonIntRange entry1 = dragonIntRange;
            DragonIntRange entry2 = dragonIntRange2;
            Intrinsics.checkExpressionValueIsNotNull(entry1, "entry1");
            Integer lower = entry1.getLower();
            Intrinsics.checkExpressionValueIsNotNull(entry2, "entry2");
            if (!Intrinsics.areEqual(lower, entry2.getLower())) {
                iIntValue = entry1.getLower().intValue();
                Integer lower2 = entry2.getLower();
                Intrinsics.checkExpressionValueIsNotNull(lower2, "entry2.lower");
                iIntValue2 = lower2.intValue();
            } else {
                iIntValue = entry1.getUpper().intValue();
                Integer upper = entry2.getUpper();
                Intrinsics.checkExpressionValueIsNotNull(upper, "entry2.upper");
                iIntValue2 = upper.intValue();
            }
            return iIntValue - iIntValue2;
        }
    });
    public final ArrayList<Pair<DragonIntRange, ReaderClickSpan>> e = new ArrayList<>();
    public Function3<? super DragonIntRange, ? super HashMap<String, Object>, ? super Integer, Unit> mergeCustomAction;
    public float textWidth;

    public abstract List<Float> getCharWidthList();

    public abstract CharSequence getText();

    public final float getTextWidth() {
        return this.textWidth;
    }

    public final int length() {
        return getText().length();
    }

    public String toString() {
        return getText().toString();
    }

    @Override // com.dragon.reader.lib.interfaces.IViewVisibility
    public final void onInvisible() {
        this.a = false;
        if (!this.b.isEmpty()) {
            Collection<HashMap<String, Object>> collectionValues = this.b.values();
            Intrinsics.checkExpressionValueIsNotNull(collectionValues, "attrsRangeMap.values");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                HashMap it2 = (HashMap) it.next();
                if (it2 != null && !it2.isEmpty()) {
                    Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                    for (Map.Entry entry : it2.entrySet()) {
                        if (entry.getValue() instanceof IViewVisibility) {
                            Object value = entry.getValue();
                            if (value != null) {
                                ((IViewVisibility) value).onInvisible();
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type com.dragon.reader.lib.interfaces.IViewVisibility");
                            }
                        }
                    }
                }
            }
        }
        ReentrantReadWriteLock.ReadLock lock = this.c.readLock();
        lock.lock();
        try {
            if (!this.d.isEmpty()) {
                Collection<HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>> collectionValues2 = this.d.values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues2, "customRangeMap.values");
                Iterator<T> it3 = collectionValues2.iterator();
                while (it3.hasNext()) {
                    HashMap it4 = (HashMap) it3.next();
                    if (it4 != null && !it4.isEmpty()) {
                        Intrinsics.checkExpressionValueIsNotNull(it4, "it");
                        Iterator it5 = it4.entrySet().iterator();
                        while (it5.hasNext()) {
                            ((ReaderCharacterStyle) ((Map.Entry) it5.next()).getValue()).LIZ(false);
                        }
                    }
                }
            }
        } finally {
            lock.unlock();
        }
    }

    @Override // com.dragon.reader.lib.interfaces.IViewVisibility
    public final void onVisible() {
        this.a = true;
        if (!this.b.isEmpty()) {
            Collection<HashMap<String, Object>> collectionValues = this.b.values();
            Intrinsics.checkExpressionValueIsNotNull(collectionValues, "attrsRangeMap.values");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                HashMap it2 = (HashMap) it.next();
                if (it2 != null && !it2.isEmpty()) {
                    Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                    for (Map.Entry entry : it2.entrySet()) {
                        if (entry.getValue() instanceof IViewVisibility) {
                            Object value = entry.getValue();
                            if (value != null) {
                                ((IViewVisibility) value).onVisible();
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type com.dragon.reader.lib.interfaces.IViewVisibility");
                            }
                        }
                    }
                }
            }
        }
        ReentrantReadWriteLock.ReadLock lock = this.c.readLock();
        lock.lock();
        try {
            if (!this.d.isEmpty()) {
                Collection<HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>> collectionValues2 = this.d.values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues2, "customRangeMap.values");
                Iterator<T> it3 = collectionValues2.iterator();
                while (it3.hasNext()) {
                    HashMap it4 = (HashMap) it3.next();
                    if (it4 != null && !it4.isEmpty()) {
                        Intrinsics.checkExpressionValueIsNotNull(it4, "it");
                        Iterator it5 = it4.entrySet().iterator();
                        while (it5.hasNext()) {
                            ((ReaderCharacterStyle) ((Map.Entry) it5.next()).getValue()).LIZ(true);
                        }
                    }
                }
            }
        } finally {
            lock.unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00fe, code lost:
    
        r6.intValue();
        r1 = r11.mergeCustomAction;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0103, code lost:
    
        if (r1 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0105, code lost:
    
        r1.invoke(r4, r2, -1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r11 = this;
            java.util.ArrayList<kotlin.Pair<com.dragon.reader.lib.model.range.DragonIntRange, com.dragon.reader.lib.drawlevel.span.ReaderClickSpan>> r0 = r11.e
            r0.clear()
            java.lang.Class<com.dragon.reader.lib.drawlevel.span.ReaderClickSpan> r0 = com.dragon.reader.lib.drawlevel.span.ReaderClickSpan.class
            java.util.LinkedHashMap r10 = r11.LIZIZ(r0)
            boolean r0 = r10.isEmpty()
            java.lang.String r1 = "getAllAttrRange().entries"
            r5 = 1
            if (r0 == 0) goto L42
            java.util.LinkedHashMap<com.dragon.reader.lib.model.range.DragonIntRange, java.util.HashMap<java.lang.String, java.lang.Object>> r0 = r11.b
            java.util.Set r0 = r0.entrySet()
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            java.util.Iterator r4 = r0.iterator()
        L21:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L41
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r3 = r0.getKey()
            java.lang.Object r2 = r0.getValue()
            kotlin.jvm.functions.Function3<? super com.dragon.reader.lib.model.range.DragonIntRange, ? super java.util.HashMap<java.lang.String, java.lang.Object>, ? super java.lang.Integer, kotlin.Unit> r1 = r11.mergeCustomAction
            if (r1 == 0) goto L21
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r1.invoke(r3, r2, r0)
            goto L21
        L41:
            return
        L42:
            java.util.LinkedHashMap<com.dragon.reader.lib.model.range.DragonIntRange, java.util.HashMap<java.lang.String, java.lang.Object>> r0 = r11.b
            java.util.Set r0 = r0.entrySet()
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            java.util.Iterator r9 = r0.iterator()
        L4f:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L10f
            java.lang.Object r0 = r9.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r4 = r0.getKey()
            com.dragon.reader.lib.model.range.DragonRange r4 = (com.dragon.reader.lib.model.range.DragonRange) r4
            java.lang.Object r2 = r0.getValue()
            java.lang.Comparable r8 = r4.getLower()
            java.lang.Integer r8 = (java.lang.Integer) r8
            java.lang.Comparable r6 = r4.getUpper()
            java.lang.Integer r6 = (java.lang.Integer) r6
        L71:
            int r1 = r8.intValue()
            java.lang.String r0 = "entryEnd"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r6, r0)
            int r0 = r6.intValue()
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r1, r0)
            if (r0 >= 0) goto Lfe
            java.util.Set r0 = r10.entrySet()
            java.util.Iterator r7 = r0.iterator()
        L8c:
            boolean r0 = r7.hasNext()
            r3 = 0
            if (r0 == 0) goto Le7
            java.lang.Object r5 = r7.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r0 = r5.getKey()
            com.dragon.reader.lib.model.range.DragonRange r0 = (com.dragon.reader.lib.model.range.DragonRange) r0
            boolean r0 = r0.LIZJ(r8)
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r5.getValue()
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r1 = r0.iterator()
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r2 = r1.next()
            com.dragon.reader.lib.drawlevel.span.ReaderClickSpan r2 = (com.dragon.reader.lib.drawlevel.span.ReaderClickSpan) r2
            com.dragon.reader.lib.drawlevel.span.ReaderClickSpan$SpanConfig r0 = r2.getSpanConfig()
            java.lang.String r1 = "entry.spanConfig"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            r0.getClass()
            com.dragon.reader.lib.drawlevel.span.ReaderClickSpan$SpanConfig r0 = r2.getSpanConfig()
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            r0.getClass()
            java.lang.Object r0 = r5.getKey()
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r2)
            java.lang.Object r0 = r0.getSecond()
            com.dragon.reader.lib.drawlevel.span.ReaderClickSpan r0 = (com.dragon.reader.lib.drawlevel.span.ReaderClickSpan) r0
            com.dragon.reader.lib.drawlevel.span.ReaderClickSpan$SpanConfig r0 = r0.getSpanConfig()
            r0.getClass()
            throw r3
        Le7:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r3)
            r0 = r0 ^ 1
            if (r0 == 0) goto Lf2
            r8.intValue()
        Lf2:
            int r0 = r8.intValue()
            int r0 = r0 + 1
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            goto L71
        Lfe:
            r6.intValue()
            kotlin.jvm.functions.Function3<? super com.dragon.reader.lib.model.range.DragonIntRange, ? super java.util.HashMap<java.lang.String, java.lang.Object>, ? super java.lang.Integer, kotlin.Unit> r1 = r11.mergeCustomAction
            if (r1 == 0) goto L4f
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.invoke(r4, r2, r0)
            goto L4f
        L10f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dragon.reader.lib.parserlevel.model.line.DragonString.LIZ():void");
    }

    public final void LIZLLL(float f) {
        this.textWidth = f;
    }

    public final void setMergeCustomAction(Function3<? super DragonIntRange, ? super HashMap<String, Object>, ? super Integer, Unit> function3) {
        this.mergeCustomAction = function3;
    }

    public final char charAt(int i) {
        return getText().charAt(i);
    }

    public DragonString(int i) {
    }

    public final void LIZJ(Function2<? super DragonIntRange, ? super HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>, Unit> function2) {
        ReentrantReadWriteLock.ReadLock lock = this.c.readLock();
        lock.lock();
        try {
            for (Map.Entry<DragonIntRange, HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>> entry : this.d.entrySet()) {
                function2.invoke(entry.getKey(), entry.getValue());
            }
        } finally {
            lock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LinkedHashMap<DragonIntRange, Object> getAttrRanges(String str) {
        Object next;
        LinkedHashMap<DragonIntRange, Object> linkedHashMap = new LinkedHashMap<>();
        Set<Map.Entry<DragonIntRange, HashMap<String, Object>>> setEntrySet = this.b.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "attrsRangeMap.entries");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Set setEntrySet2 = ((HashMap) entry.getValue()).entrySet();
            Intrinsics.checkExpressionValueIsNotNull(setEntrySet2, "entry.value.entries");
            Iterator it2 = setEntrySet2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((Map.Entry) next).getKey(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Map.Entry entry2 = (Map.Entry) next;
            if (entry2 != null) {
                Object key = entry.getKey();
                Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
                Object value = entry2.getValue();
                Intrinsics.checkExpressionValueIsNotNull(value, "it.value");
                linkedHashMap.put(key, value);
            }
        }
        return linkedHashMap;
    }

    public final <T extends ReaderCharacterStyle> LinkedHashMap<DragonIntRange, List<T>> LIZIZ(Class<T> cls) {
        BcmRecorder$contentMap$1 bcmRecorder$contentMap$1 = (LinkedHashMap<DragonIntRange, List<T>>) new LinkedHashMap();
        ReentrantReadWriteLock.ReadLock lock = this.c.readLock();
        lock.lock();
        try {
            Set<Map.Entry<DragonIntRange, HashMap<Class<? extends ReaderCharacterStyle>, ReaderCharacterStyle>>> setEntrySet = this.d.entrySet();
            Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "customRangeMap.entries");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Set<Map.Entry> setEntrySet2 = ((HashMap) entry.getValue()).entrySet();
                Intrinsics.checkExpressionValueIsNotNull(setEntrySet2, "entry.value.entries");
                for (Map.Entry entry2 : setEntrySet2) {
                    if (cls.isAssignableFrom(entry2.getValue().getClass())) {
                        List arrayList = (List) bcmRecorder$contentMap$1.get(entry.getKey());
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            Object key = entry.getKey();
                            Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
                            bcmRecorder$contentMap$1.put(key, arrayList);
                        }
                        Object value = entry2.getValue();
                        if (value != null) {
                            arrayList.add((ReaderCharacterStyle) value);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type T");
                        }
                    }
                }
            }
            return bcmRecorder$contentMap$1;
        } finally {
            lock.unlock();
        }
    }

    public final void addAttrsRange(String str, Object obj, DragonIntRange dragonIntRange) {
        if (str.length() != 0) {
            int iIntValue = dragonIntRange.getLower().intValue();
            Integer upper = dragonIntRange.getUpper();
            Intrinsics.checkExpressionValueIsNotNull(upper, "range.upper");
            if (Intrinsics.compare(iIntValue, upper.intValue()) <= 0) {
                HashMap<String, Object> map = this.b.get(dragonIntRange);
                if (map == null) {
                    map = new HashMap<>();
                    this.b.put(dragonIntRange, map);
                }
                map.put(str, obj);
            }
        }
    }
}
