package com.ss.android.ugc.aweme.album.als.eventDispatch;

import X.C0QU8;
import X.C431090Goa;
import X.InterfaceC383470Ety;
import X.InterfaceC431100Gob;
import X.InterfaceC526010KdI;
import X.InterfaceC676920Qa7;
import X.InterfaceC676930Qa8;
import X.InterfaceC676940Qa9;
import X.InterfaceC676950QaA;
import X.InterfaceC676960QaB;
import X.InterfaceC680210QfQ;
import X.InterfaceC688480Qsl;
import X.InterfaceC688510Qso;
import Y.AComparatorS69S0000000_16;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ActivityEventComponent extends LogicComponent<InterfaceC676920Qa7> implements InterfaceC676920Qa7, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public InterfaceC688480Qsl b;
    public final Lazy c;
    public final Lazy d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC688510Qso s0() {
        return (InterfaceC688510Qso) this.c.getValue();
    }

    public final C431090Goa t0() {
        return (C431090Goa) this.d.getValue();
    }

    @Override // X.InterfaceC676920Qa7
    public final InterfaceC431100Gob<InterfaceC526010KdI> O4() {
        C431090Goa c431090GoaT0 = t0();
        if (((LinkedHashMap) c431090GoaT0.LIZ).get(InterfaceC526010KdI.class) == null) {
            c431090GoaT0.LIZ.put(InterfaceC526010KdI.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaT0.LIZ).get(InterfaceC526010KdI.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        return (InterfaceC431100Gob) obj;
    }

    @Override // X.InterfaceC676920Qa7
    public final InterfaceC431100Gob<C0QU8> pA0() {
        C431090Goa c431090GoaT0 = t0();
        if (((LinkedHashMap) c431090GoaT0.LIZ).get(C0QU8.class) == null) {
            c431090GoaT0.LIZ.put(C0QU8.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaT0.LIZ).get(C0QU8.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        return (InterfaceC431100Gob) obj;
    }

    @Override // X.InterfaceC676920Qa7
    public final void fI() {
        C431090Goa c431090GoaT0 = t0();
        if (((LinkedHashMap) c431090GoaT0.LIZ).get(InterfaceC526010KdI.class) == null) {
            c431090GoaT0.LIZ.put(InterfaceC526010KdI.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaT0.LIZ).get(InterfaceC526010KdI.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        InterfaceC431100Gob interfaceC431100Gob = (InterfaceC431100Gob) obj;
        Intrinsics.checkNotNull(interfaceC431100Gob, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListenersList>");
        Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(((ActivityEventListenerList) interfaceC431100Gob).LIZJ(), new AComparatorS69S0000000_16(0))).iterator();
        while (it.hasNext()) {
            ((InterfaceC526010KdI) it.next()).onFinish();
        }
        ThreadExtensionKt.postOnUIThread(0L, new ALambdaS847S0100000_16(this, 122));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        InterfaceC688480Qsl interfaceC688480Qsl = this.b;
        if (interfaceC688480Qsl != null) {
            interfaceC688480Qsl.D20().LIZIZ(s0());
            interfaceC688480Qsl.mt().LIZIZ(s0());
            interfaceC688480Qsl.xo().LIZIZ(s0());
            interfaceC688480Qsl.DC().LIZIZ(s0());
            interfaceC688480Qsl.sy0().LIZIZ(s0());
            interfaceC688480Qsl.wl0().LIZIZ(s0());
            interfaceC688480Qsl.lI().LIZIZ(s0());
            interfaceC688480Qsl.O4().LIZIZ(s0());
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC688480Qsl interfaceC688480Qsl = this.b;
        if (interfaceC688480Qsl != null) {
            interfaceC688480Qsl.D20().LJFF(s0());
            interfaceC688480Qsl.mt().LJFF(s0());
            interfaceC688480Qsl.xo().LJFF(s0());
            interfaceC688480Qsl.DC().LJFF(s0());
            interfaceC688480Qsl.sy0().LJFF(s0());
            interfaceC688480Qsl.wl0().LJFF(s0());
            interfaceC688480Qsl.lI().LJFF(s0());
        }
    }

    public ActivityEventComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, BuildConfig.VERSION_CODE));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(59));
    }

    @Override // X.InterfaceC676920Qa7
    public final boolean VJ0(MotionEvent motionEvent) {
        C431090Goa c431090GoaT0 = t0();
        if (((LinkedHashMap) c431090GoaT0.LIZ).get(InterfaceC676960QaB.class) == null) {
            c431090GoaT0.LIZ.put(InterfaceC676960QaB.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaT0.LIZ).get(InterfaceC676960QaB.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        InterfaceC431100Gob interfaceC431100Gob = (InterfaceC431100Gob) obj;
        Intrinsics.checkNotNull(interfaceC431100Gob, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListenersList>");
        Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(((ActivityEventListenerList) interfaceC431100Gob).LIZJ(), new AComparatorS69S0000000_16(5))).iterator();
        while (it.hasNext()) {
            if (((InterfaceC676960QaB) it.next()).onTouchEvent(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC676920Qa7
    public final void dg(Intent intent) {
        if (intent == null) {
            return;
        }
        C431090Goa c431090GoaT0 = t0();
        if (((LinkedHashMap) c431090GoaT0.LIZ).get(InterfaceC676950QaA.class) == null) {
            c431090GoaT0.LIZ.put(InterfaceC676950QaA.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaT0.LIZ).get(InterfaceC676950QaA.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        InterfaceC431100Gob interfaceC431100Gob = (InterfaceC431100Gob) obj;
        Intrinsics.checkNotNull(interfaceC431100Gob, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListenersList>");
        Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(((ActivityEventListenerList) interfaceC431100Gob).LIZJ(), new AComparatorS69S0000000_16(4))).iterator();
        while (it.hasNext()) {
            ((InterfaceC676950QaA) it.next()).onNewIntent(intent);
        }
    }

    @Override // X.InterfaceC676920Qa7
    public final boolean Bk1(int i, KeyEvent keyEvent) {
        C431090Goa c431090GoaT0 = t0();
        if (((LinkedHashMap) c431090GoaT0.LIZ).get(C0QU8.class) == null) {
            c431090GoaT0.LIZ.put(C0QU8.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaT0.LIZ).get(C0QU8.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        InterfaceC431100Gob interfaceC431100Gob = (InterfaceC431100Gob) obj;
        Intrinsics.checkNotNull(interfaceC431100Gob, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListenersList>");
        Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(((ActivityEventListenerList) interfaceC431100Gob).LIZJ(), new AComparatorS69S0000000_16(1))).iterator();
        while (it.hasNext()) {
            if (((C0QU8) it.next()).onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC676920Qa7
    public final boolean NJ0(int i, KeyEvent keyEvent) {
        if (keyEvent == null) {
            return false;
        }
        C431090Goa c431090GoaT0 = t0();
        if (((LinkedHashMap) c431090GoaT0.LIZ).get(InterfaceC676940Qa9.class) == null) {
            c431090GoaT0.LIZ.put(InterfaceC676940Qa9.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaT0.LIZ).get(InterfaceC676940Qa9.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        InterfaceC431100Gob interfaceC431100Gob = (InterfaceC431100Gob) obj;
        Intrinsics.checkNotNull(interfaceC431100Gob, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListenersList>");
        Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(((ActivityEventListenerList) interfaceC431100Gob).LIZJ(), new AComparatorS69S0000000_16(3))).iterator();
        while (it.hasNext()) {
            if (((InterfaceC676940Qa9) it.next()).onKeyLongPress(i, keyEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC676920Qa7
    public final boolean Uj1(int i, int i2, Intent intent) {
        C431090Goa c431090GoaT0 = t0();
        if (((LinkedHashMap) c431090GoaT0.LIZ).get(InterfaceC676930Qa8.class) == null) {
            c431090GoaT0.LIZ.put(InterfaceC676930Qa8.class, new ActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c431090GoaT0.LIZ).get(InterfaceC676930Qa8.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.EventListener<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListeners>");
        InterfaceC431100Gob interfaceC431100Gob = (InterfaceC431100Gob) obj;
        Intrinsics.checkNotNull(interfaceC431100Gob, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList<T of com.ss.android.ugc.aweme.album.als.eventDispatch.EventsContainer.getEventListenersList>");
        Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(((ActivityEventListenerList) interfaceC431100Gob).LIZJ(), new AComparatorS69S0000000_16(2))).iterator();
        while (it.hasNext()) {
            if (((InterfaceC676930Qa8) it.next()).onActivityResult(i, i2, intent)) {
                return true;
            }
        }
        return false;
    }
}
