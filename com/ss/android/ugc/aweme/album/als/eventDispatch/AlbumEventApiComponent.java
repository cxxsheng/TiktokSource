package com.ss.android.ugc.aweme.album.als.eventDispatch;

import X.C0QRP;
import X.C0QRR;
import X.C0QRS;
import X.C0QRT;
import X.C0QRU;
import X.C0QRV;
import X.C431090Goa;
import X.InterfaceC383470Ety;
import X.InterfaceC431100Gob;
import X.InterfaceC673000QLf;
import X.InterfaceC673010QLg;
import X.InterfaceC680210QfQ;
import Y.AComparatorS69S0000000_16;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumEventApiComponent extends LogicComponent<C0QRP> implements InterfaceC680210QfQ, C0QRP {
    public final ObjectContainer a;
    public final Lazy b;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final C431090Goa x0() {
        return (C431090Goa) this.b.getValue();
    }

    @Override // X.C0QRP
    public final InterfaceC431100Gob<InterfaceC673000QLf> K80() {
        C431090Goa c431090GoaX0 = x0();
        if (((LinkedHashMap) c431090GoaX0.LIZ).get(InterfaceC673000QLf.class) == null) {
            c431090GoaX0.LIZ.put(InterfaceC673000QLf.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(InterfaceC673000QLf.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        return (InterfaceC431100Gob) obj;
    }

    @Override // X.C0QRP
    public final InterfaceC431100Gob<C0QRS> N50() {
        C431090Goa c431090GoaX0 = x0();
        if (((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRS.class) == null) {
            c431090GoaX0.LIZ.put(C0QRS.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRS.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        return (InterfaceC431100Gob) obj;
    }

    @Override // X.C0QRP
    public final InterfaceC431100Gob<InterfaceC673010QLg> S61() {
        C431090Goa c431090GoaX0 = x0();
        if (((LinkedHashMap) c431090GoaX0.LIZ).get(InterfaceC673010QLg.class) == null) {
            c431090GoaX0.LIZ.put(InterfaceC673010QLg.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(InterfaceC673010QLg.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        return (InterfaceC431100Gob) obj;
    }

    @Override // X.C0QRP
    public final InterfaceC431100Gob<C0QRT> UB0() {
        C431090Goa c431090GoaX0 = x0();
        if (((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRT.class) == null) {
            c431090GoaX0.LIZ.put(C0QRT.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRT.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        return (InterfaceC431100Gob) obj;
    }

    @Override // X.C0QRP
    public final InterfaceC431100Gob<C0QRV> X90() {
        C431090Goa c431090GoaX0 = x0();
        if (((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRV.class) == null) {
            c431090GoaX0.LIZ.put(C0QRV.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRV.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        return (InterfaceC431100Gob) obj;
    }

    @Override // X.C0QRP
    public final InterfaceC431100Gob<C0QRR> cx0() {
        C431090Goa c431090GoaX0 = x0();
        if (((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRR.class) == null) {
            c431090GoaX0.LIZ.put(C0QRR.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRR.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        return (InterfaceC431100Gob) obj;
    }

    @Override // X.C0QRP
    public final InterfaceC431100Gob<C0QRU> qI0() {
        C431090Goa c431090GoaX0 = x0();
        if (((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRU.class) == null) {
            c431090GoaX0.LIZ.put(C0QRU.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRU.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        return (InterfaceC431100Gob) obj;
    }

    @Override // X.C0QRP
    public final void NA0() {
        C431090Goa c431090GoaX0 = x0();
        if (((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRT.class) == null) {
            c431090GoaX0.LIZ.put(C0QRT.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRT.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        InterfaceC431100Gob interfaceC431100Gob = (InterfaceC431100Gob) obj;
        Intrinsics.checkNotNull(interfaceC431100Gob, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListenersList>");
        Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(((ActivityEventListenerList) interfaceC431100Gob).LIZJ(), new AComparatorS69S0000000_16(10))).iterator();
        while (it.hasNext()) {
            ((C0QRT) it.next()).c0();
        }
    }

    @Override // X.C0QRP
    public final void SU0() {
        C431090Goa c431090GoaX0 = x0();
        if (((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRT.class) == null) {
            c431090GoaX0.LIZ.put(C0QRT.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRT.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        InterfaceC431100Gob interfaceC431100Gob = (InterfaceC431100Gob) obj;
        Intrinsics.checkNotNull(interfaceC431100Gob, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListenersList>");
        Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(((ActivityEventListenerList) interfaceC431100Gob).LIZJ(), new AComparatorS69S0000000_16(7))).iterator();
        while (it.hasNext()) {
            ((C0QRT) it.next()).LLJLL();
        }
    }

    public final void s0() {
        C431090Goa c431090GoaX0 = x0();
        if (((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRV.class) == null) {
            c431090GoaX0.LIZ.put(C0QRV.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRV.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        InterfaceC431100Gob interfaceC431100Gob = (InterfaceC431100Gob) obj;
        Intrinsics.checkNotNull(interfaceC431100Gob, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListenersList>");
        Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(((ActivityEventListenerList) interfaceC431100Gob).LIZJ(), new AComparatorS69S0000000_16(14))).iterator();
        while (it.hasNext()) {
            ((C0QRV) it.next()).LJJLL();
        }
    }

    public AlbumEventApiComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(60));
    }

    @Override // X.C0QRP
    public final void FX(boolean z) {
        C431090Goa c431090GoaX0 = x0();
        if (((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRS.class) == null) {
            c431090GoaX0.LIZ.put(C0QRS.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRS.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        InterfaceC431100Gob interfaceC431100Gob = (InterfaceC431100Gob) obj;
        Intrinsics.checkNotNull(interfaceC431100Gob, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListenersList>");
        Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(((ActivityEventListenerList) interfaceC431100Gob).LIZJ(), new AComparatorS69S0000000_16(8))).iterator();
        while (it.hasNext()) {
            ((C0QRS) it.next()).LLILL(z);
        }
    }

    @Override // X.C0QRP
    public final void aS(boolean z) {
        C431090Goa c431090GoaX0 = x0();
        if (((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRU.class) == null) {
            c431090GoaX0.LIZ.put(C0QRU.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRU.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        InterfaceC431100Gob interfaceC431100Gob = (InterfaceC431100Gob) obj;
        Intrinsics.checkNotNull(interfaceC431100Gob, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListenersList>");
        Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(((ActivityEventListenerList) interfaceC431100Gob).LIZJ(), new AComparatorS69S0000000_16(6))).iterator();
        while (it.hasNext()) {
            ((C0QRU) it.next()).onBottomTabMixedViewShowHideEvent(z);
        }
    }

    public final void u0(boolean z) {
        C431090Goa c431090GoaX0 = x0();
        if (((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRS.class) == null) {
            c431090GoaX0.LIZ.put(C0QRS.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRS.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        InterfaceC431100Gob interfaceC431100Gob = (InterfaceC431100Gob) obj;
        Intrinsics.checkNotNull(interfaceC431100Gob, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListenersList>");
        Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(((ActivityEventListenerList) interfaceC431100Gob).LIZJ(), new AComparatorS69S0000000_16(12))).iterator();
        while (it.hasNext()) {
            ((C0QRS) it.next()).LLJLLL(z);
        }
    }

    @Override // X.C0QRP
    public final void aq0(MyMediaModel myMediaModel, boolean z) {
        C431090Goa c431090GoaX0 = x0();
        if (((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRR.class) == null) {
            c431090GoaX0.LIZ.put(C0QRR.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRR.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        InterfaceC431100Gob interfaceC431100Gob = (InterfaceC431100Gob) obj;
        Intrinsics.checkNotNull(interfaceC431100Gob, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListenersList>");
        Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(((ActivityEventListenerList) interfaceC431100Gob).LIZJ(), new AComparatorS69S0000000_16(11))).iterator();
        while (it.hasNext()) {
            ((C0QRR) it.next()).LLLZZ(myMediaModel, z);
        }
    }

    public final void t0(MyMediaModel myMediaModel, MvImageChooseAdapter.ClickFrom clickFrom) {
        C431090Goa c431090GoaX0 = x0();
        if (((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRR.class) == null) {
            c431090GoaX0.LIZ.put(C0QRR.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaX0.LIZ).get(C0QRR.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        InterfaceC431100Gob interfaceC431100Gob = (InterfaceC431100Gob) obj;
        Intrinsics.checkNotNull(interfaceC431100Gob, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListenersList>");
        Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(((ActivityEventListenerList) interfaceC431100Gob).LIZJ(), new AComparatorS69S0000000_16(9))).iterator();
        while (it.hasNext()) {
            ((C0QRR) it.next()).LJJJZ(myMediaModel, clickFrom);
        }
    }
}
