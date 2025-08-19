package com.ss.android.ugc.aweme.tools.infini.core.eventdispatch;

import X.C429640GmF;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC429620GmD;
import X.InterfaceC429680GmJ;
import X.InterfaceC429690GmK;
import X.InterfaceC429700GmL;
import X.InterfaceC429730GmO;
import X.InterfaceC429750GmQ;
import X.InterfaceC429760GmR;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC718050RzM;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.register.InfiniActivityEventListenerList;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ActivityEventComponent extends LogicComponent<InterfaceC429780GmT> implements InterfaceC429780GmT, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final String d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final C429640GmF s0() {
        return (C429640GmF) this.b.getValue();
    }

    public final InterfaceC718050RzM t0() {
        return (InterfaceC718050RzM) this.c.getValue();
    }

    @Override // X.InterfaceC429780GmT
    public final InterfaceC429620GmD<InterfaceC429750GmQ> D60() {
        C429640GmF c429640GmFS0 = s0();
        if (((LinkedHashMap) c429640GmFS0.LIZ).get(InterfaceC429750GmQ.class) == null) {
            c429640GmFS0.LIZ.put(InterfaceC429750GmQ.class, new InfiniActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c429640GmFS0.LIZ).get(InterfaceC429750GmQ.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.register.InfiniEventListener<T of com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.register.EventsContainer.getEventListeners>");
        return (InterfaceC429620GmD) obj;
    }

    @Override // X.InterfaceC429780GmT
    public final InterfaceC429620GmD<InterfaceC429760GmR> SY() {
        C429640GmF c429640GmFS0 = s0();
        if (((LinkedHashMap) c429640GmFS0.LIZ).get(InterfaceC429760GmR.class) == null) {
            c429640GmFS0.LIZ.put(InterfaceC429760GmR.class, new InfiniActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c429640GmFS0.LIZ).get(InterfaceC429760GmR.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.register.InfiniEventListener<T of com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.register.EventsContainer.getEventListeners>");
        return (InterfaceC429620GmD) obj;
    }

    @Override // X.InterfaceC429780GmT
    public final InterfaceC429620GmD<InterfaceC429730GmO> h80() {
        C429640GmF c429640GmFS0 = s0();
        if (((LinkedHashMap) c429640GmFS0.LIZ).get(InterfaceC429730GmO.class) == null) {
            c429640GmFS0.LIZ.put(InterfaceC429730GmO.class, new InfiniActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c429640GmFS0.LIZ).get(InterfaceC429730GmO.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.register.InfiniEventListener<T of com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.register.EventsContainer.getEventListeners>");
        return (InterfaceC429620GmD) obj;
    }

    @Override // X.InterfaceC429780GmT
    public final InterfaceC429620GmD<InterfaceC429680GmJ> ii1() {
        C429640GmF c429640GmFS0 = s0();
        if (((LinkedHashMap) c429640GmFS0.LIZ).get(InterfaceC429680GmJ.class) == null) {
            c429640GmFS0.LIZ.put(InterfaceC429680GmJ.class, new InfiniActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c429640GmFS0.LIZ).get(InterfaceC429680GmJ.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.register.InfiniEventListener<T of com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.register.EventsContainer.getEventListeners>");
        return (InterfaceC429620GmD) obj;
    }

    @Override // X.InterfaceC429780GmT
    public final InterfaceC429620GmD<InterfaceC429690GmK> kF0() {
        C429640GmF c429640GmFS0 = s0();
        if (((LinkedHashMap) c429640GmFS0.LIZ).get(InterfaceC429690GmK.class) == null) {
            c429640GmFS0.LIZ.put(InterfaceC429690GmK.class, new InfiniActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c429640GmFS0.LIZ).get(InterfaceC429690GmK.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.register.InfiniEventListener<T of com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.register.EventsContainer.getEventListeners>");
        return (InterfaceC429620GmD) obj;
    }

    @Override // X.InterfaceC429780GmT
    public final InterfaceC429620GmD<InterfaceC429700GmL> zo0() {
        C429640GmF c429640GmFS0 = s0();
        if (((LinkedHashMap) c429640GmFS0.LIZ).get(InterfaceC429700GmL.class) == null) {
            c429640GmFS0.LIZ.put(InterfaceC429700GmL.class, new InfiniActivityEventListenerList());
        }
        Object obj = ((LinkedHashMap) c429640GmFS0.LIZ).get(InterfaceC429700GmL.class);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.register.InfiniEventListener<T of com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.register.EventsContainer.getEventListeners>");
        return (InterfaceC429620GmD) obj;
    }

    public ActivityEventComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(735));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 338));
        this.d = "ActivityEventComponent";
    }
}
