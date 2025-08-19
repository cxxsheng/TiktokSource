package com.ss.android.ugc.aweme.tools.infini.bottombar.group;

import X.AbstractC2274651Dts;
import X.AbstractC762910TpW;
import X.C0TQY;
import X.C0TSE;
import X.C0TSI;
import X.C680150QfK;
import X.C680170QfM;
import X.C761630TnS;
import X.C761640TnT;
import X.C762890TpU;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC761650TnU;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishNew;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationStoryPublishExtKt;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS28S0010000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniBottomBarNextComponent extends UISlotComponent<InterfaceC761650TnU, InfiniBottomBarNextScene, C761630TnS, C761640TnT> implements InterfaceC680210QfQ, InterfaceC761650TnU, InterfaceC1882870yzK, C0TSI {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final Lazy e;
    public final Function0<C761630TnS> f;
    public final Function0<C761640TnT> g;
    public final String h;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C761630TnS> getDefaultStates() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.h;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C761640TnT> getSceneActions() {
        return this.g;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        s0();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.b.getValue(this, i[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniBottomBarNextComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniBottomBarNextComponent.class, "nextApi", "getNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniBottomBarNextComponent.class, "infiniBottomBarApi", "getInfiniBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void s0() {
        boolean zLJIIIIZZ;
        boolean z = true;
        if (CreationEditQuickPublishNew.LIZ()) {
            zLJIIIIZZ = CreationStoryPublishExtKt.LIZ(getCreationData(), true);
        } else {
            zLJIIIIZZ = C0TQY.LJIIIIZZ(getCreationData(), new ALambdaS849S0100000_18(this, 431));
        }
        if (!C0TQY.LJII(getCreationData()) || zLJIIIIZZ) {
            z = false;
        }
        setState(new ALambdaS28S0010000_18(z, 4));
    }

    @Override // X.C0TSI
    public void onEvent(AbstractC762910TpW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C762890TpU) {
            FriendsDailyUtils.INSTANCE.getClass();
            if (FriendsDailyUtils.LIZ()) {
                s0();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniBottomBarNextComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniNextApi.class);
        this.d = C680170QfM.LIZ(diContainer, C0TSE.class);
        this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS309S0000000_12.get$arr$(496));
        this.f = new ALambdaS849S0100000_18(this, 430);
        this.g = new ALambdaS849S0100000_18(this, 434);
        this.h = "InfiniBottomBarNextComponent";
    }
}
