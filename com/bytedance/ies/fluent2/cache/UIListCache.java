package com.bytedance.ies.fluent2.cache;

import X.C18EO;
import X.C1AED;
import X.C1AFF;
import X.C1AFG;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS620S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class UIListCache<Item> extends ListCache<Item> {
    public static final C1AED LJIIL = new C18EO() { // from class: X.1AED
    };
    public final ListCache<Item> LJIIIIZZ;
    public final Function1<Item, Boolean> LJIIIZ;
    public final C18EO<Item> LJIIJ;
    public final String LJIIJJI;

    @Override // com.bytedance.ies.fluent2.cache.ListCache
    public final String LJIIIIZZ() {
        return this.LJIIJJI;
    }

    @Override // com.bytedance.ies.fluent2.cache.ListCache, X.InterfaceC2180411AEy
    public final void LJII(Function2<? super List<? extends ChangeEvent<Item>>, Object, Boolean> function2) {
        this.LIZLLL = new ALambdaS620S0200000_44(function2, this.LJIIIZ, 3);
        this.LJIIIIZZ.LJII(function2);
    }

    public final int LJIJJ(int i, List list) {
        List<V> list2 = this.LIZJ;
        int size = list.size();
        if (i < size) {
            while (true) {
                int i2 = i + 1;
                int iLastIndexOf = list2.lastIndexOf(list.get(i));
                if (iLastIndexOf > -1) {
                    return iLastIndexOf;
                }
                if (i2 >= size) {
                    break;
                }
                i = i2;
            }
        }
        return size();
    }

    public final void LJIJJLI(C1AFG transaction, ChangeEvent changeEvent) {
        int iIndexOf;
        Object objValueOf;
        int iNextInt;
        List<? extends V> list = changeEvent.LIZJ;
        if (list.isEmpty()) {
            return;
        }
        Function1<Item, Boolean> function1 = this.LJIIIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            LogConfig<V> logConfig = this.LIZIZ;
            if (logConfig != 0) {
                logConfig.LIZ(this.LJIIJJI, "网络层插入事件同步失败 —— ui 层都过滤了");
                return;
            }
            return;
        }
        List<? extends V> list2 = changeEvent.LJII;
        int i = changeEvent.LIZIZ;
        int i2 = i - 1;
        List<V> list3 = this.LIZJ;
        int i3 = -1;
        if (i2 >= 0) {
            while (true) {
                int i4 = i2 - 1;
                iIndexOf = list3.indexOf(list2.get(i2));
                if (iIndexOf > -1) {
                    break;
                }
                if (i4 < 0) {
                    i3 = iIndexOf;
                    break;
                }
                i2 = i4;
            }
            iIndexOf = i3;
        } else {
            iIndexOf = i3;
        }
        int iLJIJJ = LJIJJ(i + list.size(), list2);
        LogConfig<V> logConfig2 = this.LIZIZ;
        if (logConfig2 != 0) {
            String str = this.LJIIJJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("网络层插入事件同步 —— ui 层开始插入位置: ");
            sb.append(iIndexOf);
            sb.append("，ui 层结束插入位置: ");
            sb.append(iLJIJJ);
            sb.append("，当前 ui 层数据量: ");
            sb.append(size());
            logConfig2.LIZ(str, StringBuilderCache.release(sb));
        }
        int i5 = iIndexOf + 1;
        List listSubList = this.LIZJ.subList(i5, iLJIJJ);
        if (listSubList.isEmpty()) {
            transaction.LIZIZ(i5, arrayList);
            return;
        }
        List<V> uiList = this.LIZJ;
        C18EO<Item> strategy = this.LJIIJ;
        Intrinsics.checkNotNullParameter(uiList, "uiList");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        ArrayList arrayList2 = new ArrayList();
        int size = listSubList.size() + i5;
        Iterator it = arrayList.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            Object noName_0 = it.next();
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            int i8 = i6 - 1;
            if (i8 >= 0 && i8 <= CollectionsKt__CollectionsKt.getLastIndex(arrayList2)) {
                objValueOf = arrayList2.get(i8);
            } else {
                objValueOf = Integer.valueOf(i5);
            }
            Iterator<Integer> it2 = RangesKt___RangesKt.until(((Number) objValueOf).intValue(), size).iterator();
            while (true) {
                if (it2.hasNext()) {
                    iNextInt = ((IntIterator) it2).nextInt();
                    Object noName_1 = uiList.get(iNextInt);
                    CompareAction noName_2 = CompareAction.ADD;
                    strategy.getClass();
                    Intrinsics.checkNotNullParameter(noName_0, "$noName_0");
                    Intrinsics.checkNotNullParameter(noName_1, "$noName_1");
                    Intrinsics.checkNotNullParameter(noName_2, "$noName_2");
                    if (PositionResult.UI_DATA_FIRST == PositionResult.ORIGINAL_DATA_FIRST) {
                        break;
                    }
                } else {
                    iNextInt = size;
                    break;
                }
            }
            arrayList2.add(Integer.valueOf(iNextInt));
            i6 = i7;
        }
        int i9 = 1;
        int i10 = 0;
        while (i9 <= arrayList2.size()) {
            if (i9 == arrayList2.size()) {
                transaction.LIZIZ(((Number) arrayList2.get(i10)).intValue() + i10, arrayList.subList(i10, i9));
                return;
            } else if (((Number) arrayList2.get(i9)).intValue() == ((Number) arrayList2.get(i10)).intValue()) {
                i9++;
            } else {
                transaction.LIZIZ(((Number) arrayList2.get(i10)).intValue() + i10, arrayList.subList(i10, i9));
                i10 = i9;
                i9++;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UIListCache(ListCache<Item> origin, Function1<? super Item, Boolean> filter, C18EO<Item> strategy, LogConfig<Item> logConfig) {
        super(logConfig);
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LJIIIIZZ = origin;
        this.LJIIIZ = filter;
        this.LJIIJ = strategy;
        List<V> list = this.LIZJ;
        List<Item> list2 = origin.LIZJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((Boolean) filter.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        list.addAll(arrayList);
        this.LJIIIIZZ.LJ.LIZLLL = new C1AFF(this);
        this.LJIIJJI = "UIListCache";
    }
}
