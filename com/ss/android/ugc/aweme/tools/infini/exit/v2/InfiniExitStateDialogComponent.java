package com.ss.android.ugc.aweme.tools.infini.exit.v2;

import X.AbstractC2274071Dsw;
import X.C0GOD;
import X.C0R65;
import X.C1385750m3W;
import X.C1385760m3X;
import X.C1385790m3a;
import X.C1385820m3d;
import X.C1G59;
import X.C694510R5y;
import X.C761940Tnx;
import X.InterfaceC1385860m3h;
import X.InterfaceC1882870yzK;
import X.InterfaceC2273981Dsn;
import X.InterfaceC2397861In7;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import android.view.View;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfiniExitStateDialogComponent extends LogicComponent<C0GOD> implements InterfaceC680210QfQ, C0GOD, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final C694510R5y<Unit> b;
    public final C694510R5y c;
    public final C694510R5y<Unit> d;
    public final C694510R5y<Unit> e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final String i;
    public ExitDialog j;
    public final Lazy k;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.C0GOD
    public final C694510R5y MQ() {
        return this.d;
    }

    @Override // X.C0GOD
    public final C694510R5y f2() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.i;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0GOD
    public final void Hg1() {
        this.d.LJI(Unit.INSTANCE);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.e.LJI(Unit.INSTANCE);
    }

    public final InterfaceC2397861In7 s0() {
        return (InterfaceC2397861In7) this.f.getValue();
    }

    @Override // X.C0GOD
    public final void z60() {
        DuxMultiStylePrompt duxMultiStylePrompt;
        ExitDialog exitDialog;
        DuxMultiStylePrompt duxMultiStylePrompt2;
        ExitDialog exitDialog2 = this.j;
        if (exitDialog2 != null && (duxMultiStylePrompt = exitDialog2.LIZIZ) != null && duxMultiStylePrompt.LIZLLL() && (exitDialog = this.j) != null && (duxMultiStylePrompt2 = exitDialog.LIZIZ) != null) {
            duxMultiStylePrompt2.LIZJ();
        }
    }

    @Override // X.C0GOD
    public final void J30(Function1<? super C1385760m3X, C1385760m3X> interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((CopyOnWriteArrayList) this.g.getValue()).add(interceptor);
    }

    public InfiniExitStateDialogComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.b = c694510R5y;
        this.c = c694510R5y;
        this.d = new C694510R5y<>();
        this.e = new C694510R5y<>();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 946));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(665));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 947));
        this.i = "InfiniExitStateDialogComponent";
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(this, 83));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0GOD
    public final void MG0(View anchorView) {
        C1385750m3W c1385750m3W;
        InterfaceC2273981Dsn interfaceC2273981Dsn;
        AbstractC2274071Dsw abstractC2274071DswLLZLL;
        Function0<Unit> function0;
        DuxMultiStylePrompt duxMultiStylePrompt;
        DuxMultiStylePrompt duxMultiStylePrompt2;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.b.LJI(Unit.INSTANCE);
        ExitDialog exitDialog = this.j;
        boolean z = true;
        if (exitDialog != null && (duxMultiStylePrompt = exitDialog.LIZIZ) != null && duxMultiStylePrompt.LIZLLL()) {
            ExitDialog exitDialog2 = this.j;
            if (exitDialog2 != null && (duxMultiStylePrompt2 = exitDialog2.LIZIZ) != null) {
                duxMultiStylePrompt2.LIZJ();
                return;
            }
            return;
        }
        Iterator it = ((List) this.k.getValue()).iterator();
        while (it.hasNext()) {
            C1385760m3X c1385760m3XLIZ = ((InterfaceC1385860m3h) it.next()).LIZ(anchorView);
            if (c1385760m3XLIZ.LIZ != ExitActionDescriptorType.NotMe) {
                if (Intrinsics.areEqual(c1385760m3XLIZ.LIZIZ, "FallbackExitActionDescriptorProducer")) {
                    C1G59.LIZJ(C761940Tnx.LIZIZ, "[InfiniExitDialogStateComponent] targetExitActionDescriptor is FallbackExitActionDescriptorProducer");
                }
                Iterator it2 = ((CopyOnWriteArrayList) this.g.getValue()).iterator();
                C1385760m3X c1385760m3XInvoke = c1385760m3XLIZ;
                while (it2.hasNext()) {
                    c1385760m3XInvoke = ((Function1) it2.next()).invoke(c1385760m3XInvoke);
                }
                C1385760m3X c1385760m3XInvoke2 = ((C1385790m3a) this.h.getValue()).invoke(c1385760m3XInvoke);
                ExitActionDescriptorType exitActionDescriptorType = c1385760m3XInvoke2.LIZ;
                if (exitActionDescriptorType == ExitActionDescriptorType.DoAction) {
                    C1385820m3d c1385820m3d = c1385760m3XInvoke2.LIZJ;
                    if (c1385820m3d == null || (function0 = c1385820m3d.LIZ) == null) {
                        return;
                    }
                    function0.invoke();
                    return;
                }
                if (exitActionDescriptorType != ExitActionDescriptorType.ShowExitDialog || (c1385750m3W = c1385760m3XInvoke2.LIZLLL) == null) {
                    return;
                }
                Intrinsics.checkNotNull(c1385750m3W);
                final ExitDialog exitDialog3 = new ExitDialog((FragmentActivity) this.a.LJII(null, FragmentActivity.class), c1385750m3W);
                this.j = exitDialog3;
                Intrinsics.checkNotNull(exitDialog3);
                DuxMultiStylePrompt duxMultiStylePrompt3 = exitDialog3.LIZIZ;
                if (duxMultiStylePrompt3 != null) {
                    duxMultiStylePrompt3.LJFF(0, 0);
                }
                KeyEventDispatcher.Component component = exitDialog3.LIZ;
                Lazy lazy = SCreationConfig.LIZ;
                if (!SCreationConfig.LJIIIZ() || !(component instanceof C0R65) || !((C0R65) component).LJJJJZI()) {
                    z = false;
                }
                SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
                if (singleCreativeCallScope.getEnable()) {
                    CallResult callResult = singleCreativeCallScope.getCallResult();
                    KeyEventDispatcher.Component component2 = exitDialog3.LIZ;
                    if ((component2 instanceof InterfaceC2273981Dsn) && (interfaceC2273981Dsn = (InterfaceC2273981Dsn) component2) != null && (abstractC2274071DswLLZLL = interfaceC2273981Dsn.LLZLL()) != null) {
                        abstractC2274071DswLLZLL.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0m3g
                            @Override // androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                DuxMultiStylePrompt duxMultiStylePrompt4;
                                Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
                                Intrinsics.checkNotNullParameter(event, "event");
                                if (event == Lifecycle.Event.ON_DESTROY && (duxMultiStylePrompt4 = exitDialog3.LIZIZ) != null) {
                                    duxMultiStylePrompt4.LIZJ();
                                }
                            }
                        });
                    }
                    callResult.setValue(Unit.INSTANCE);
                }
                if (!singleCreativeCallScope.getEnable()) {
                    singleCreativeCallScope.getCallResult().setValue(Unit.INSTANCE);
                }
                if (singleCreativeCallScope.getCallResult().getValue() != null) {
                    return;
                }
                "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
                throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
            }
        }
        C1G59.LIZJ(C761940Tnx.LIZIZ, "[InfiniExitDialogStateComponent] targetExitActionDescriptor is null");
    }
}
