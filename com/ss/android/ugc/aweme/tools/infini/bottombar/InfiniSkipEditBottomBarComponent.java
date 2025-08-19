package com.ss.android.ugc.aweme.tools.infini.bottombar;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C0GOD;
import X.C0TSE;
import X.C1256704p8;
import X.C1400705Tm;
import X.C1401005Tp;
import X.C679470QeE;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC762870TpS;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class InfiniSkipEditBottomBarComponent extends UISlotComponent<C0TSE, C1400705Tm, C1401005Tp, C1256704p8> implements InterfaceC680210QfQ, C0TSE, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final String b;
    public final Function0<C1401005Tp> c;
    public final Function0<C1256704p8> d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C694510R5y<Unit> g;
    public final C679470QeE h;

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
        return this.h;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1401005Tp> getDefaultStates() {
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
    public final Function0<C1256704p8> getSceneActions() {
        return this.d;
    }

    @Override // X.C0TSE
    public final C694510R5y vn0() {
        return this.g;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.e.getValue(this, i[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSkipEditBottomBarComponent.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSkipEditBottomBarComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSkipEditBottomBarComponent.class, "nextApi", "getNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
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
    public InfiniSkipEditBottomBarComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.b = "InfiniSkipEditBottomBarComponent";
        this.c = new ALambdaS847S0100000_16(this, 999);
        this.d = new ALambdaS847S0100000_16(this, 1001);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniNextApi.class);
        this.g = new C694510R5y<>();
        this.h = new C679470QeE(AreaType.EDITOR_PUBLISH, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }
}
