package com.ss.android.ugc.aweme.memories.component.playcontrol.ui;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C1373490ljk;
import X.C1374250lky;
import X.C1387700m6f;
import X.C2335101GLx;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1374260lkz;
import X.InterfaceC1374890lm0;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC762870TpS;
import X.InterfaceC767530Twy;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class MemoriesPlayControlUIComponent extends UISlotComponent<InterfaceC1374260lkz, MemoriesPlayControlScene, C2335101GLx, C1374250lky> implements InterfaceC680210QfQ, InterfaceC1374260lkz, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final String f;
    public final C679470QeE g;

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.g;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C2335101GLx> getDefaultStates() {
        return AFLambdaS349S0000000_51.get$arr$(205);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1374250lky> getSceneActions() {
        return AFLambdaS327S0000000_29.get$arr$(387);
    }

    public final InfiniWindowsPreviewApi s0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, h[1]);
    }

    public final InterfaceC767530Twy t0() {
        return (InterfaceC767530Twy) this.b.getValue(this, h[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MemoriesPlayControlUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MemoriesPlayControlUIComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MemoriesPlayControlUIComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MemoriesPlayControlUIComponent.class, "memoriesTarotFlowLogicApi", "getMemoriesTarotFlowLogicApi()Lcom/ss/android/ugc/aweme/memories/component/tarotflow/MemoriesTarotFlowLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        long jOp0 = s0().Op0() / 1000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate: total:  ");
        sb.append(jOp0);
        sb.append(" total.toInt() ==> ");
        sb.append((int) jOp0);
        C1387700m6f.LIZIZ("MemoriesPlayUI", StringBuilderCache.release(sb));
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS913S0100000_29(this, 413));
        }
        InterfaceC767530Twy interfaceC767530TwyT0 = t0();
        if (interfaceC767530TwyT0 != null) {
            interfaceC767530TwyT0.SE0(new C1373490ljk(this, this, false));
        }
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        setState(AFLambdaS411S0000000_51.get$arr$(95));
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesPlayControlUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniGesturesApi.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC1374890lm0.class);
        this.f = "MemoriesPlayControlUIComponent";
        this.g = new C679470QeE(AreaType.EDITOR_WINDOW, PermanentType.DISABLE, AreaPriority.DEFAULT);
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC1374890lm0 interfaceC1374890lm0 = (InterfaceC1374890lm0) this.e.getValue(this, h[3]);
        String packComposerId = s0().r5().getData().getPackComposerId();
        if (packComposerId == null) {
            packComposerId = "";
        }
        if (Intrinsics.areEqual(interfaceC1374890lm0.K00(packComposerId), Boolean.TRUE)) {
            return true;
        }
        setState(AFLambdaS411S0000000_51.get$arr$(96));
        return true;
    }
}
