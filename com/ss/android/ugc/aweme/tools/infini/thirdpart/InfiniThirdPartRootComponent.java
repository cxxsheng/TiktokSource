package com.ss.android.ugc.aweme.tools.infini.thirdpart;

import X.AbstractC2274651Dts;
import X.C2274291DtI;
import X.InterfaceC1385650m3M;
import X.InterfaceC1882870yzK;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfiniThirdPartRootComponent extends UIGroupLogicComponent<InterfaceC1385650m3M> implements InterfaceC1385650m3M, InterfaceC1882870yzK {
    public final String j;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return R.layout.__res_0x7f0d1fc5;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.j;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.b.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.b, InfiniWindowsPreviewApi.class, new ALambdaS913S0100000_29(this, 1089));
        }
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        C2274291DtI.LIZIZ(childComponentsContainer, true, AFLambdaS387S0000000_29.get$arr$(404), 1);
        AlsDSLKt.LIZIZ(childComponentsContainer, AFLambdaS371S0000000_16.get$arr$(474));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniThirdPartRootComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene, diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = "InfiniThirdPartRootComponent";
    }
}
