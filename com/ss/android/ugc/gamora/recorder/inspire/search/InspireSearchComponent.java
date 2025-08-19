package com.ss.android.ugc.gamora.recorder.inspire.search;

import X.AbstractC2274651Dts;
import X.AbstractC694000R3z;
import X.C0R40;
import X.C424490Gdw;
import X.C424620Ge9;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC420350GTm;
import X.InterfaceC420390GTq;
import X.InterfaceC424300Gdd;
import X.InterfaceC429690GmK;
import X.InterfaceC680210QfQ;
import X.InterfaceC685800QoR;
import X.InterfaceC688480Qsl;
import android.content.res.Configuration;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public final class InspireSearchComponent extends UISlotComponent<InterfaceC420350GTm, InspireSearchScene, C424620Ge9, C424490Gdw> implements InterfaceC420350GTm, InterfaceC680210QfQ, InterfaceC429690GmK {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final ObjectContainer a;
    public final Lazy b;
    public final Function0<C424620Ge9> c;
    public final Function0<C424490Gdw> d;
    public final Function0<InspireSearchScene> e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final Lazy j;
    public final Lazy k;
    public final Function1<Class<? extends InterfaceC383470Ety>, InterfaceC383470Ety> l;

    /* renamed from: m, reason: collision with root package name */
    public Job f14008m;
    public boolean n;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C424620Ge9> getDefaultStates() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C424490Gdw> getSceneActions() {
        return this.d;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<InspireSearchScene> getSceneInstance() {
        return this.e;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Job job = this.f14008m;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f14008m = null;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        Job job = this.f14008m;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f14008m = null;
    }

    public final InterfaceC424300Gdd s0() {
        return (InterfaceC424300Gdd) this.h.getValue(this, o[2]);
    }

    public final InterfaceC685800QoR t0() {
        return (InterfaceC685800QoR) this.i.getValue(this, o[3]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InterfaceC688480Qsl.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC688480Qsl.class, new ALambdaS893S0100000_9(this, 1152));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InspireSearchComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InspireSearchComponent.class, "inspireLogicApi", "getInspireLogicApi()Lcom/ss/android/ugc/gamora/recorder/inspire/InspireLogicComponentApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InspireSearchComponent.class, "inspireUIApi", "getInspireUIApi()Lcom/ss/android/ugc/gamora/recorder/inspire/InspireApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InspireSearchComponent.class, "newBottomRootApi", "getNewBottomRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.InterfaceC420350GTm
    public final void ix0() {
        String name;
        show();
        this.n = true;
        s0().LJJIIJ(false);
        InterfaceC685800QoR interfaceC685800QoRT0 = t0();
        if (interfaceC685800QoRT0 != null) {
            interfaceC685800QoRT0.LJJIIJ(false);
        }
        setState(AFLambdaS362S0000000_9.get$arr$(618));
        InspireCategory inspireCategoryT71 = s0().t71();
        if (inspireCategoryT71 == null || (name = inspireCategoryT71.getName()) == null) {
            name = "";
        }
        CreativeMonitorExperiment.LJII("inspiration_search_bar_click", new ALambdaS60S1000000_9(name, 63));
    }

    @Override // X.InterfaceC429690GmK
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        setState(new ALambdaS893S0100000_9(newConfig, 1151));
    }

    @Override // X.InterfaceC420350GTm
    public final void LJJLIIIIJ(boolean z) {
        if (z) {
            if (this.n) {
                show();
                s0().LJJIIJ(false);
                InterfaceC685800QoR interfaceC685800QoRT0 = t0();
                if (interfaceC685800QoRT0 != null) {
                    interfaceC685800QoRT0.LJJIIJ(false);
                    return;
                }
                return;
            }
            return;
        }
        hide();
        s0().LJJIIJ(true);
        InterfaceC685800QoR interfaceC685800QoRT02 = t0();
        if (interfaceC685800QoRT02 == null) {
            return;
        }
        interfaceC685800QoRT02.LJJIIJ(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspireSearchComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 591));
        this.c = new ALambdaS840S0100000_9(this, 589);
        this.d = new ALambdaS840S0100000_9(this, 592);
        this.e = new ALambdaS840S0100000_9(this, 593);
        this.f = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC420390GTq.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC424300Gdd.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 590));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(872));
        this.l = new ALambdaS893S0100000_9(this, 1149);
    }
}
