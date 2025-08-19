package com.ss.android.ugc.aweme.album.als.eventDispatch;

import X.InterfaceC431100Gob;
import X.InterfaceC676910Qa6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ActivityEventListenerList<T extends InterfaceC676910Qa6> implements InterfaceC431100Gob<T> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(126));

    public final List<T> LIZJ() {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.LIZ.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(((Pair) it.next()).getSecond());
        }
        return arrayList;
    }

    @Override // X.InterfaceC431100Gob
    public final boolean LIZIZ(T listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator it = ((CopyOnWriteArrayList) this.LIZ.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Number) ((Pair) next).getFirst()).intValue() == listener.hashCode()) {
                if (next != null) {
                    ((CopyOnWriteArrayList) this.LIZ.getValue()).remove(next);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC431100Gob
    public final boolean LIZ(T listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator it = ((CopyOnWriteArrayList) this.LIZ.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Number) ((Pair) next).getFirst()).intValue() == listener.hashCode()) {
                if (next != null) {
                    return false;
                }
            }
        }
        ((CopyOnWriteArrayList) this.LIZ.getValue()).add(TuplesKt.to(Integer.valueOf(listener.hashCode()), listener));
        return true;
    }
}
