package com.bytedance.ies.fluent.cache;

import X.AbstractC2180471AFe;
import X.AbstractC2180521AFj;
import X.C1AFZ;
import X.C2180501AFh;
import X.C2180511AFi;
import X.InterfaceC2180461AFd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ListCacheSecond<Item> extends AbstractC2180471AFe<Item> {
    @Override // X.InterfaceC2180441AFb
    public final int size() {
        throw null;
    }

    @Override // X.InterfaceC2180441AFb
    public final List<Item> get() {
        this.LIZ.indexOf(null);
        this.LIZ.get();
        throw null;
    }

    @Override // X.InterfaceC2180461AFd
    public final C1AFZ<Item> LJ(final AbstractC2180521AFj cacheOperateSource) {
        Intrinsics.checkNotNullParameter(cacheOperateSource, "cacheOperateSource");
        return new C2180511AFi(new Function4<List<? extends C2180501AFh<Item>>, List<? extends Function0<? extends Unit>>, List<? extends Function0<? extends Unit>>, Boolean, Boolean>() { // from class: com.bytedance.ies.fluent.cache.ListCacheSecond$beginTransaction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Boolean invoke(Object obj, List<? extends Function0<? extends Unit>> list, List<? extends Function0<? extends Unit>> list2, Boolean bool) {
                boolean zLIZ;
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
                    zLIZ = this.LIZ(abstractC2180521AFj, events, errors, callbacks);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.flu.ca.ListCacheSecond$beginTransaction$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    Iterator<T> it = errors.iterator();
                    while (it.hasNext()) {
                        ((Function0) it.next()).invoke();
                    }
                    zLIZ = false;
                }
                return Boolean.valueOf(zLIZ);
            }
        });
    }

    @Override // X.InterfaceC2180441AFb
    public final int indexOf(Item item) {
        return get().indexOf(item);
    }

    public final boolean LIZ(AbstractC2180521AFj abstractC2180521AFj, List<? extends C2180501AFh<Item>> list, List<? extends Function0<Unit>> list2, List<? extends Function0<Unit>> list3) {
        InterfaceC2180461AFd<Item> interfaceC2180461AFd = this.LIZ;
        if (interfaceC2180461AFd instanceof ListCache) {
            abstractC2180521AFj.getClass();
            interfaceC2180461AFd.indexOf(null);
            Iterator<T> it = list.iterator();
            if (!it.hasNext()) {
                return ((ListCache) interfaceC2180461AFd).LIZJ(abstractC2180521AFj, CollectionsKt__CollectionsKt.emptyList(), list3, list2);
            }
            it.next();
            throw null;
        }
        throw new IllegalStateException("origin must be ListCache");
    }
}
