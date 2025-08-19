package com.ss.android.ugc.aweme.social.camera.flow.publish.component;

import X.AbstractC2274651Dts;
import X.C0TC3;
import X.C0TD2;
import X.C1233904lS;
import X.C1283704tU;
import X.C1299104vy;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1387300m61;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC746870TBi;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class FlowPublishComponent extends UISlotComponent<C0TC3, C1299104vy, C1283704tU, C1233904lS> implements C0TC3, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final Function0<C1283704tU> e;
    public final Function0<C1233904lS> f;
    public final String g;

    @Override // X.C0TC3
    public final void CY0() {
    }

    @Override // X.C0TC3
    public final void G0() {
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1283704tU> getDefaultStates() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1233904lS> getSceneActions() {
        return this.f;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        whenReady(this, InterfaceC746870TBi.class, new ALambdaS913S0100000_29(this, 558));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FlowPublishComponent.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FlowPublishComponent.class, "shareApi", "getShareApi()Lcom/ss/android/ugc/aweme/share/PublishIMShareApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FlowPublishComponent.class, "quickStoryPublishApi", "getQuickStoryPublishApi()Lcom/ss/android/ugc/aweme/social/camera/component/QuickStoryPublishApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowPublishComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, DraftAndPublishApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC1387300m61.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0TD2.class);
        this.e = AFLambdaS298S0000000_2.get$arr$(179);
        this.f = new ALambdaS860S0100000_29(this, 728);
        this.g = "FlowPublishComponent";
    }
}
