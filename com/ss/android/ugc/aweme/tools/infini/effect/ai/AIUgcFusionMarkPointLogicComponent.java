package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GKJ;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC417940GKf;
import X.InterfaceC680210QfQ;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIUgcFusionMarkPointLogicComponent extends LogicComponent<C0GKJ> implements InterfaceC680210QfQ, C0GKJ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final AIUgcFusionMarkPointLogicComponent b;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "AIUgcFusionMarkPointLogicComponent";
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InterfaceC417940GKf.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC417940GKf.class, new ALambdaS893S0100000_9(this, 794));
        }
    }

    public AIUgcFusionMarkPointLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
    }
}
