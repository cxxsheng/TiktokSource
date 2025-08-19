package com.ss.android.ugc.aweme.tools.infini.bottombar;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C0QX8;
import X.C0TSE;
import X.C2066107wO;
import X.C679450QeC;
import X.C679470QeE;
import X.C694510R5y;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC762870TpS;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class InfiniDefaultBottomBarComponent extends UISlotComponent<C0TSE, C0QX8, C2066107wO, C679450QeC> implements InterfaceC680210QfQ, C0TSE, InterfaceC762870TpS, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final C694510R5y<Unit> b;
    public final String c;
    public final Function0<C2066107wO> d;
    public final Function0<C679450QeC> e;
    public final C679470QeE f;

    @Override // X.C0TSE
    public final void G0() {
    }

    @Override // X.C0TSE
    public final void Xz0() {
    }

    @Override // X.C0TSE
    public final boolean c3() {
        return true;
    }

    @Override // X.C0TSE
    public final void gG() {
    }

    @Override // X.C0TSE
    public final void rg() {
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.f;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C2066107wO> getDefaultStates() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C679450QeC> getSceneActions() {
        return this.e;
    }

    @Override // X.C0TSE
    public final C694510R5y vn0() {
        return this.b;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        hide();
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == UIAreaManagerReason.FirstActive) {
            show();
            return true;
        }
        show();
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniDefaultBottomBarComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new C694510R5y<>();
        this.c = "InfiniDefaultBottomBarComponent";
        this.d = AFLambdaS300S0000000_4.get$arr$(964);
        this.e = AFLambdaS314S0000000_16.get$arr$(766);
        this.f = new C679470QeE(AreaType.EDITOR_PUBLISH, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }
}
