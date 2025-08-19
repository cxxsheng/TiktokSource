package com.bytedance.liko.leakdetector.strategy.fd;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.liko.leakdetector.strategy.fd.FdLeakDetector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class FdLeakDetector {
    public static Handler handler;
    public static volatile boolean hasInstalled;
    public static final FdLeakDetector INSTANCE = new FdLeakDetector();
    public static final HandlerThread handlerThread = new PthreadHandlerThreadV2("FdLeakThread");

    public final void dumpFdAndReport() {
    }

    public final void install() {
        if (hasInstalled) {
            return;
        }
        HandlerThread handlerThread2 = handlerThread;
        ThreadMethodProxy.start(handlerThread2);
        final Looper looper = handlerThread2.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.02DT
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    FdLeakDetector.INSTANCE.dumpFdAndReport();
                    sendEmptyMessageDelayed(0, 60000L);
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "FdLeakDetector_install");
        handler = transmitHandler;
        transmitHandler.sendEmptyMessageDelayed(0, 60000L);
        hasInstalled = true;
    }

    public final String getTag(String str) {
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null)) {
            return (String) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null).get(0);
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/", false, 2, (Object) null)) {
            return str;
        }
        String strSubstring = str.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null));
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    private final void parse(List<String> list) {
        Object next;
        if (list.size() < 500 && list.size() < 20) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : list) {
            linkedHashSet.add(str);
            String tag = INSTANCE.getTag(str);
            Integer num = (Integer) linkedHashMap.get(tag);
            if (num != null) {
                linkedHashMap.put(tag, Integer.valueOf(num.intValue() + 1));
            } else {
                linkedHashMap.put(tag, 1);
            }
            Integer num2 = (Integer) linkedHashMap2.get(str);
            if (num2 != null) {
                linkedHashMap2.put(str, Integer.valueOf(num2.intValue() + 1));
            } else {
                linkedHashMap2.put(str, 1);
            }
        }
        Iterator it = linkedHashMap2.entrySet().iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                int iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                do {
                    Object next2 = it.next();
                    int iIntValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
        }
        Map.Entry<String, Integer> entry = (Map.Entry) next;
        if (entry != null && entry.getValue().intValue() >= 20) {
            parseSingle(linkedHashSet, linkedHashMap2, entry);
        } else {
            if (list.size() < 500) {
                return;
            }
            parseTotal(list, linkedHashSet, linkedHashMap2, linkedHashMap);
        }
    }

    private final void report(List<String> list, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FdLeakWarning: ");
        sb.append(str);
        sb.append('\n');
        stringBuffer.append(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("at ");
        sb2.append(FdLeakDetector.class.getName());
        sb2.append(".INSTANCE (FdLeakDetector.java:0)\n");
        stringBuffer.append(StringBuilderCache.release(sb2));
        for (String str2 : list) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str2);
            sb3.append('\n');
            stringBuffer.append(StringBuilderCache.release(sb3));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("start report \n");
        sb4.append(stringBuffer);
        StringBuilderCache.release(sb4);
    }

    private final void parseSingle(Set<String> set, final Map<String, Integer> map, Map.Entry<String, Integer> entry) {
        List<String> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(set), new Comparator<T>() { // from class: X.02DE
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                int iIntValue;
                Integer num = (Integer) map.get(t3);
                int iIntValue2 = 0;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer numValueOf = Integer.valueOf(iIntValue);
                Integer num2 = (Integer) map.get(t2);
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                }
                return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue2));
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        for (String str : listSortedWith) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('(');
            sb.append(map.get(str));
            sb.append(')');
            arrayList.add(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("found more than ");
        sb2.append(20);
        sb2.append(" fd(");
        sb2.append(entry.getValue().intValue());
        sb2.append(") by single count with max fd:");
        sb2.append(entry.getKey());
        report(arrayList, StringBuilderCache.release(sb2));
    }

    private final void parseTotal(List<String> list, Set<String> set, Map<String, Integer> map, final Map<String, Integer> map2) {
        Object next;
        List<String> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(set), new Comparator<T>() { // from class: X.02DS
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                int iIntValue;
                Map map3 = map2;
                FdLeakDetector fdLeakDetector = FdLeakDetector.INSTANCE;
                Integer num = (Integer) map3.get(fdLeakDetector.getTag((String) t3));
                int iIntValue2 = 0;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer numValueOf = Integer.valueOf(iIntValue);
                Integer num2 = (Integer) map2.get(fdLeakDetector.getTag((String) t2));
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                }
                return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue2));
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        for (String str : listSortedWith) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('(');
            sb.append(map.get(str));
            sb.append(')');
            arrayList.add(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = new StringBuilder("found more than 500 fd(");
        sb2.append(list.size());
        sb2.append(") by total count with max fd:");
        Iterator<T> it = map2.entrySet().iterator();
        String str2 = null;
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                int iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                do {
                    Object next2 = it.next();
                    int iIntValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            str2 = (String) entry.getKey();
        }
        sb2.append(str2);
        report(arrayList, sb2.toString());
    }
}
