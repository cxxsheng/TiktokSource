package com.ss.android.ugc.aweme.tools.infini.bottombar;

import X.AbstractC1373430lje;
import X.AbstractC1386510m4k;
import X.AbstractC2274651Dts;
import X.AbstractC762910TpW;
import X.C0TSE;
import X.C0TSI;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C763150Tpu;
import X.InterfaceC1386410m4a;
import X.InterfaceC1882870yzK;
import X.InterfaceC703650Rc8;
import X.InterfaceC729650Scy;
import X.InterfaceC756270Teo;
import X.InterfaceC762870TpS;
import X.InterfaceC767530Twy;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.EditButtonClickDisable;
import com.ss.android.ugc.aweme.shortvideo.EditButtonClickDisableTime;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniBottomBarGroupComponent extends UIGroupLogicComponent<C0TSE> implements C0TSE, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final C680160QfL j;
    public final C680150QfK k;
    public final CreationData l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13195m;
    public AlsComponentBuilder n;
    public final int o;
    public final List<String> p;
    public final Boolean q;
    public final C694510R5y<Unit> r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public final C679470QeE f13196t;
    public final String u;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.o;
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.f13196t;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.u;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0TSE
    public final C694510R5y vn0() {
        return this.r;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        gG();
    }

    @Override // X.C0TSE
    public final void G0() {
        E0(new AbstractC762910TpW() { // from class: X.0TpU
        });
    }

    @Override // X.C0TSE
    public final void Xz0() {
        if (EditButtonClickDisable.getEnable()) {
            this.s = 0L;
        }
    }

    @Override // X.C0TSE
    public final void gG() {
        E0(new AbstractC762910TpW() { // from class: X.0TpT
        });
        this.r.LJI(Unit.INSTANCE);
    }

    @Override // X.C0TSE
    public final void rg() {
        if (EditButtonClickDisable.getEnable()) {
            this.s = System.currentTimeMillis();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniBottomBarGroupComponent.class, "imShareApi", "getImShareApi()Lcom/ss/android/ugc/aweme/tools/infini/im/InfiniIMShareApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniBottomBarGroupComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniBottomBarGroupComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.C0TSE
    public final boolean c3() {
        if (!EditButtonClickDisable.getEnable() || System.currentTimeMillis() - this.s > EditButtonClickDisableTime.getTime()) {
            return true;
        }
        CreativeMonitorExperiment.LIZLLL(null, 1, "story_publish_button_click_disable click too fast");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00cb  */
    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarGroupComponent.onCreate():void");
    }

    public final void D0(String str) {
        InterfaceC1386410m4a interfaceC1386410m4aLJ = C763150Tpu.LIZIZ.LJ();
        if (interfaceC1386410m4aLJ != null) {
            interfaceC1386410m4aLJ.LIZLLL("edit", str, this.l.getEditReportModel().getShootWay());
        }
    }

    public final void E0(AbstractC762910TpW event) {
        AbstractC1386510m4k abstractC1386510m4k;
        List<LogicComponent<?>> listLIZLLL;
        Intrinsics.checkNotNullParameter(event, "event");
        AlsComponentBuilder alsComponentBuilder = this.n;
        if (alsComponentBuilder != null && (abstractC1386510m4k = alsComponentBuilder.LIZ) != null && (listLIZLLL = abstractC1386510m4k.LIZLLL()) != null) {
            for (LifecycleOwner lifecycleOwner : listLIZLLL) {
                if (lifecycleOwner instanceof C0TSI) {
                    ((C0TSI) lifecycleOwner).onEvent(event);
                }
            }
        }
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        UIGroupLogicComponent.x0(this, AFLambdaS375S0000000_18.get$arr$(191));
        D0("group_bind_child");
        this.n = UIGroupLogicComponent.t0(this, new ALambdaS241S0300000_18(this, (InfiniBottomBarGroupComponent) childComponentsContainer, (AbstractC2274651Dts) CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(R.id.ko0)), (ArrayList<Integer>) 65));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniBottomBarGroupComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene, diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = C680170QfM.LIZIZ(this.b, InterfaceC756270Teo.class);
        this.k = C680170QfM.LIZ(this.b, InterfaceC729650Scy.class);
        this.l = (CreationData) this.b.LJII(null, CreationData.class);
        this.f13195m = C680170QfM.LIZIZ(this.b, InterfaceC767530Twy.class);
        this.o = R.layout.__res_0x7f0d1d2a;
        this.p = new ArrayList();
        this.q = Boolean.FALSE;
        this.r = new C694510R5y<>();
        this.f13196t = new C679470QeE(AreaType.EDITOR_PUBLISH, PermanentType.ENABLE, AreaPriority.DEFAULT);
        this.u = "InfiniBottomBarGroupComponent";
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        AbstractC1386510m4k abstractC1386510m4k;
        List<LogicComponent<?>> listLIZLLL;
        InterfaceC762870TpS interfaceC762870TpS;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC703650Rc8 interfaceC703650Rc8 = (InterfaceC703650Rc8) findReadyComponent(this, InterfaceC703650Rc8.class);
        if (interfaceC703650Rc8 != null && interfaceC703650Rc8.Uc() && reason == UIAreaManagerReason.FirstActive) {
            return false;
        }
        show();
        AlsComponentBuilder alsComponentBuilder = this.n;
        if (alsComponentBuilder != null && (abstractC1386510m4k = alsComponentBuilder.LIZ) != null && (listLIZLLL = abstractC1386510m4k.LIZLLL()) != null) {
            for (LifecycleOwner lifecycleOwner : listLIZLLL) {
                if ((lifecycleOwner instanceof InterfaceC762870TpS) && (interfaceC762870TpS = (InterfaceC762870TpS) lifecycleOwner) != null) {
                    interfaceC762870TpS.LLLLIILLL(action, reason);
                }
            }
        }
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        AbstractC1386510m4k abstractC1386510m4k;
        List<LogicComponent<?>> listLIZLLL;
        InterfaceC762870TpS interfaceC762870TpS;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.g != null) {
            this.a.hide(z0());
        }
        AlsComponentBuilder alsComponentBuilder = this.n;
        if (alsComponentBuilder != null && (abstractC1386510m4k = alsComponentBuilder.LIZ) != null && (listLIZLLL = abstractC1386510m4k.LIZLLL()) != null) {
            for (LifecycleOwner lifecycleOwner : listLIZLLL) {
                if ((lifecycleOwner instanceof InterfaceC762870TpS) && (interfaceC762870TpS = (InterfaceC762870TpS) lifecycleOwner) != null) {
                    interfaceC762870TpS.LLLLLZIL(action, reason);
                }
            }
            return true;
        }
        return true;
    }
}
