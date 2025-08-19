package com.ss.android.ugc.aweme.tools.infini.livephoto;

import X.AbstractC2274651Dts;
import X.C0GKG;
import X.C1369920ldz;
import X.C1385640m3L;
import X.C470410IQa;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfiniLivePhotoIndicatorUIComponent extends UISlotComponent<C0GKG, C1369920ldz, C470410IQa, C1385640m3L> implements C0GKG, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final String b;
    public final Function0<C470410IQa> c;
    public final Function0<C1385640m3L> d;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C470410IQa> getDefaultStates() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1385640m3L> getSceneActions() {
        return this.d;
    }

    @Override // X.C0GKG
    public final void Bz0(int i) {
        show();
        setState(new ALambdaS43S0001000_29(i, 35));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniLivePhotoIndicatorUIComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = "InfiniLivePhotoIndicatorUIComponent";
        this.c = AFLambdaS327S0000000_29.get$arr$(692);
        this.d = AFLambdaS327S0000000_29.get$arr$(693);
    }
}
