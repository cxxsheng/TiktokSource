package com.ss.android.ugc.aweme.tools.infini.filter.feature.logic;

import X.C425660Gfp;
import X.C512770Jx2;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1369230lcs;
import X.InterfaceC1369240lct;
import X.InterfaceC1369340ld3;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class FilterDraftComponent extends LogicComponent<InterfaceC1369340ld3> implements InterfaceC1882870yzK, InterfaceC680210QfQ, InterfaceC1369340ld3 {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "FilterDraftComponent";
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
        MutableLiveData mutableLiveDataHR;
        super.onCreate();
        InterfaceC1369230lcs interfaceC1369230lcs = (InterfaceC1369230lcs) this.e.getValue(this, g[3]);
        if (interfaceC1369230lcs != null && (mutableLiveDataHR = interfaceC1369230lcs.hR()) != null) {
            mutableLiveDataHR.observe(this, new C512770Jx2(new ALambdaS913S0100000_29(this, 851)));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FilterDraftComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FilterDraftComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FilterDraftComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FilterDraftComponent.class, "filterRepoApi", "getFilterRepoApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/logic/FilterRepoApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FilterDraftComponent.class, "filterAbilityApi", "getFilterAbilityApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/logic/FilterAbilityApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public FilterDraftComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC1369230lcs.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC1369240lct.class);
    }

    @Override // X.InterfaceC1369340ld3
    public final void bm(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C680160QfL c680160QfL = this.d;
        KProperty<?>[] kPropertyArr = g;
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) c680160QfL.getValue(this, kPropertyArr[2]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.FILTER, reason, new ALambdaS860S0100000_29(this, 963), null, C425660Gfp.LIZ((CreationData) this.b.getValue(this, kPropertyArr[0])));
        }
    }
}
