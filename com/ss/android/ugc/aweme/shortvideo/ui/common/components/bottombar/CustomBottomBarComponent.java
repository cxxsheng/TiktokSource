package com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar;

import X.C0TC3;
import X.C0TD2;
import X.C1233904lS;
import X.C1283704tU;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1387300m61;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC746870TBi;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class CustomBottomBarComponent extends UISlotComponent<C0TC3, CustomBottomBarScene, C1283704tU, C1233904lS> implements C0TC3, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final PublishData b;
    public final Lazy c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final Function0<C1283704tU> g;
    public final Function0<C1233904lS> h;
    public final String i;

    @Override // X.C0TC3
    public final void CY0() {
    }

    @Override // X.C0TC3
    public final void G0() {
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1283704tU> getDefaultStates() {
        return this.g;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.i;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1233904lS> getSceneActions() {
        return this.h;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        whenReady(this, InterfaceC746870TBi.class, new ALambdaS913S0100000_29(this, 540));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CustomBottomBarComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CustomBottomBarComponent.class, "draftAndPublishApi", "getDraftAndPublishApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/draftandpublish/DraftAndPublishApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CustomBottomBarComponent.class, "quickStoryPublishApi", "getQuickStoryPublishApi()Lcom/ss/android/ugc/aweme/social/camera/component/QuickStoryPublishApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CustomBottomBarComponent.class, "shareApi", "getShareApi()Lcom/ss/android/ugc/aweme/share/PublishIMShareApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomBottomBarComponent(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = ((PublishPageParams) C680170QfM.LIZ(diContainer, PublishPageParams.class).getValue(this, j[0])).a;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 713));
        this.d = C680170QfM.LIZIZ(diContainer, DraftAndPublishApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0TD2.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC1387300m61.class);
        this.g = new ALambdaS860S0100000_29(this, 714);
        this.h = new ALambdaS860S0100000_29(this, 715);
        this.i = "CustomBottomBarComponent";
    }
}
