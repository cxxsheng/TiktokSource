package com.ss.android.ugc.aweme.tools.infini.bottombar;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C01NQ;
import X.C0TSE;
import X.C1237604m3;
import X.C1299304w0;
import X.C679470QeE;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC762870TpS;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class InfiniNoteNextButtonComponent extends UISlotComponent<C0TSE, C1299304w0, C01NQ, C1237604m3> implements InterfaceC680210QfQ, C0TSE, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final String c;
    public final Function0<C01NQ> d;
    public final Function0<C1237604m3> e;
    public final C694510R5y<Unit> f;
    public final Lazy g;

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

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C01NQ> getDefaultStates() {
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
    public final Function0<C1237604m3> getSceneActions() {
        return this.e;
    }

    @Override // X.C0TSE
    public final C694510R5y vn0() {
        return this.f;
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return (C679470QeE) this.g.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniNoteNextButtonComponent.class, "nextApi", "getNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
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
    public InfiniNoteNextButtonComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniNextApi.class);
        this.c = "InfiniNoteNextButtonComponent";
        this.d = (InfiniNoteNextButtonComponent$defaultStates$1) new Function0<C01NQ>() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniNoteNextButtonComponent$defaultStates$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C01NQ invoke() {
                return new C01NQ(0);
            }
        };
        this.e = new ALambdaS847S0100000_16(this, 998);
        this.f = new C694510R5y<>();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(767));
    }
}
