package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.filter;

import X.C03NB;
import X.C0SP0;
import X.C0SP2;
import X.C0SPE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC724950SPa;
import androidx.lifecycle.LiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.EditMode;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorFilterComponent extends LogicComponent<C0SP0> implements InterfaceC1882870yzK, C0SP0, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680150QfK f;
    public EditMode g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "ADVEditorFilterComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    public final C0SPE s0() {
        return (C0SPE) this.c.getValue(this, h[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        LiveData<Boolean> liveDataLIZLLL;
        super.onCreate();
        InfiniFilterApi infiniFilterApi = (InfiniFilterApi) this.b.getValue(this, h[0]);
        if (infiniFilterApi != null && (liveDataLIZLLL = infiniFilterApi.LIZLLL()) != null) {
            liveDataLIZLLL.observe(this, new C03NB(new ALambdaS901S0100000_17(this, 290)));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorFilterComponent.class, "editFilterApi", "getEditFilterApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorFilterComponent.class, "advTrackApi", "getAdvTrackApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorTrackPanelAPI;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorFilterComponent.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorBottomBarAPIV2;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEditorFilterComponent.class, "advNavigationBar", "getAdvNavigationBar()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorNavigationBarAPI;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ADVEditorFilterComponent.class, "advPreviewApi", "getAdvPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorPreviewAPI;", 0);
        Reflection.property1(propertyReference1Impl5);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public ADVEditorFilterComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InfiniFilterApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, C0SPE.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC724950SPa.class);
        this.e = C680170QfM.LIZ(diContainer, ADVEditorNavigationBarAPI.class);
        this.f = C680170QfM.LIZ(diContainer, C0SP2.class);
    }
}
