package com.bytedance.ies.fluent.cache;

import X.AbstractC2180471AFe;
import X.AbstractC2180521AFj;
import X.C1AFZ;
import X.C2180501AFh;
import X.C2180511AFi;
import X.InterfaceC2180461AFd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS975S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ListCacheFirst<Item> extends AbstractC2180471AFe<Item> {
    public final Map<Item, Integer> LIZIZ;
    public final Set<Item> LIZJ;
    public final Function1<Item, Unit> LIZLLL;
    public final Object LJ;

    @Override // X.InterfaceC2180441AFb
    public final List<Item> get() {
        if (this.LIZIZ.isEmpty()) {
            return this.LIZ.get();
        }
        ArrayList arrayList = new ArrayList();
        LIZIZ(new ALambdaS975S0100000_38(arrayList, 0));
        return arrayList;
    }

    @Override // X.InterfaceC2180441AFb
    public final int size() {
        if (this.LIZIZ.isEmpty()) {
            return this.LIZ.size();
        }
        return (this.LIZ.size() - this.LIZIZ.size()) - CollectionsKt___CollectionsKt.sumOfInt(this.LIZIZ.values());
    }

    public static List LIZ(List list) {
        if (list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        arrayList.add(it.next());
        throw null;
    }

    @Override // X.InterfaceC2180461AFd
    public final C1AFZ<Item> LJ(final AbstractC2180521AFj cacheOperateSource) {
        Intrinsics.checkNotNullParameter(cacheOperateSource, "cacheOperateSource");
        if (this.LIZIZ.isEmpty()) {
            return this.LIZ.LJ(cacheOperateSource);
        }
        return new C2180511AFi(new Function4<List<? extends C2180501AFh<Item>>, List<? extends Function0<? extends Unit>>, List<? extends Function0<? extends Unit>>, Boolean, Boolean>() { // from class: com.bytedance.ies.fluent.cache.ListCacheFirst$beginTransaction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Boolean invoke(Object obj, List<? extends Function0<? extends Unit>> list, List<? extends Function0<? extends Unit>> list2, Boolean bool) {
                boolean zLIZJ;
                List events = (List) obj;
                List<? extends Function0<? extends Unit>> callbacks = list;
                List<? extends Function0<? extends Unit>> errors = list2;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(events, "events");
                Intrinsics.checkNotNullParameter(callbacks, "callbacks");
                Intrinsics.checkNotNullParameter(errors, "errors");
                AbstractC2180521AFj abstractC2180521AFj = cacheOperateSource;
                abstractC2180521AFj.LIZJ = zBooleanValue;
                try {
                    zLIZJ = this.LIZJ(abstractC2180521AFj, events, errors, callbacks);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.flu.ca.ListCacheFirst$beginTransaction$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    Iterator<T> it = errors.iterator();
                    while (it.hasNext()) {
                        ((Function0) it.next()).invoke();
                    }
                    zLIZJ = false;
                }
                return Boolean.valueOf(zLIZJ);
            }
        });
    }

    public final void LIZIZ(Function2<? super Item, ? super Integer, Unit> function2) {
        List<Item> list = this.LIZ.get();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Item item = list.get(i);
            function2.invoke(item, Integer.valueOf(i));
            if (this.LIZIZ.containsKey(item)) {
                Integer num = this.LIZIZ.get(item);
                Intrinsics.checkNotNull(num);
                num.intValue();
                throw null;
            }
        }
    }

    @Override // X.InterfaceC2180441AFb
    public final int indexOf(Item item) {
        if (this.LIZIZ.isEmpty()) {
            return this.LIZ.indexOf(item);
        }
        List<Item> list = this.LIZ.get();
        int size = list.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            Item item2 = list.get(i);
            if (Intrinsics.areEqual(item2, item)) {
                return i2;
            }
            if (!this.LIZIZ.containsKey(item2)) {
                i++;
                i2++;
            } else {
                Integer num = this.LIZIZ.get(item2);
                Intrinsics.checkNotNull(num);
                num.intValue();
                throw null;
            }
        }
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListCacheFirst(InterfaceC2180461AFd origin, Map firstLevels, Set lockItems, Function1 removedCallback) {
        super(origin);
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(null, "judgeSub");
        Intrinsics.checkNotNullParameter(firstLevels, "firstLevels");
        Intrinsics.checkNotNullParameter(lockItems, "lockItems");
        Intrinsics.checkNotNullParameter(removedCallback, "removedCallback");
        this.LIZIZ = firstLevels;
        this.LIZJ = lockItems;
        this.LIZLLL = removedCallback;
        this.LJ = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x028d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x021a  */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(X.AbstractC2180521AFj r27, java.util.List<? extends X.C2180501AFh<Item>> r28, java.util.List<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r29, java.util.List<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r30) {
        /*
            Method dump skipped, instructions count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.fluent.cache.ListCacheFirst.LIZJ(X.1AFj, java.util.List, java.util.List, java.util.List):boolean");
    }
}
