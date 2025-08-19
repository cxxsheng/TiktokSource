package com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.register;

import X.C1G59;
import X.C429610GmC;
import X.C530450KkS;
import X.InterfaceC429620GmD;
import X.InterfaceC429660GmH;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InfiniActivityEventListenerList<T extends InterfaceC429660GmH> implements InterfaceC429620GmD<T> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(736));

    public final CopyOnWriteArrayList<Pair<Integer, T>> LJFF() {
        return (CopyOnWriteArrayList) this.LIZ.getValue();
    }

    public final List<T> LJ() {
        CopyOnWriteArrayList<Pair<Integer, T>> copyOnWriteArrayListLJFF = LJFF();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayListLJFF, 10));
        Iterator<Pair<Integer, T>> it = copyOnWriteArrayListLJFF.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getSecond());
        }
        return arrayList;
    }

    @Override // X.InterfaceC429620GmD
    public final boolean LIZIZ(T listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<Pair<Integer, T>> it = LJFF().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Pair<Integer, T> next = it.next();
            if (next.getFirst().intValue() == listener.hashCode()) {
                if (next != null) {
                    C530450KkS c530450KkS = C530450KkS.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ActivityEventListenerList-addListener: fail ");
                    sb.append(listener.getClass().getSimpleName());
                    sb.append(' ');
                    sb.append(listener);
                    C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
                    return false;
                }
            }
        }
        LJFF().add(new Pair<>(Integer.valueOf(listener.hashCode()), listener));
        return true;
    }

    @Override // X.InterfaceC429620GmD
    public final boolean LIZJ(T listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<Pair<Integer, T>> it = LJFF().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Pair<Integer, T> next = it.next();
            if (next.getFirst().intValue() == listener.hashCode()) {
                if (next != null) {
                    LJFF().remove(next);
                    return true;
                }
            }
        }
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityEventListenerList-removeListener: fail ");
        sb.append(listener.getClass().getSimpleName());
        sb.append(' ');
        sb.append(listener);
        C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
        return false;
    }

    @Override // X.InterfaceC429620GmD
    public final boolean LIZLLL(int i) {
        Iterator<Pair<Integer, T>> it = LJFF().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Pair<Integer, T> next = it.next();
            if (next.getFirst().intValue() == i) {
                if (next != null) {
                    LJFF().remove(next);
                    return true;
                }
            }
        }
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityEventListenerList-removeListener: fail ");
        sb.append(i);
        C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
        return false;
    }

    @Override // X.InterfaceC429620GmD
    public final boolean LIZ(int i, C429610GmC listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<Pair<Integer, T>> it = LJFF().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Pair<Integer, T> next = it.next();
            if (next.getFirst().intValue() == i) {
                if (next != null) {
                    C530450KkS c530450KkS = C530450KkS.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ActivityEventListenerList-addListener: fail ");
                    sb.append(C429610GmC.class.getSimpleName());
                    sb.append(' ');
                    sb.append(listener);
                    C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
                    return false;
                }
            }
        }
        LJFF().add(new Pair<>(Integer.valueOf(i), listener));
        return true;
    }
}
