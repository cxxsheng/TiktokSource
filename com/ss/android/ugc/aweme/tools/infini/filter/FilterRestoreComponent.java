package com.ss.android.ugc.aweme.tools.infini.filter;

import X.C0K4I;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC771640U8p;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.FilterModel;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class FilterRestoreComponent extends LogicComponent<InterfaceC771640U8p> implements InterfaceC771640U8p, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "FilterRestore";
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
        super.onCreate();
        LiveData<Long> liveDataYh = ((InfiniWindowsPreviewApi) this.b.getValue(this, f[0])).Yh();
        if (liveDataYh != null) {
            liveDataYh.observe(this, new C0K4I(new ALambdaS913S0100000_29(this, 815)));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FilterRestoreComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FilterRestoreComponent.class, "project", "getProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FilterRestoreComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FilterRestoreComponent.class, "filterApi", "getFilterApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.InterfaceC771640U8p
    public final void ej0() {
        FilterBean filterBeanLJIIIIZZ;
        InfiniFilterApi infiniFilterApi;
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = f;
        InterfaceC741680SwN interfaceC741680SwNR5 = ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).r5();
        if (FilterExtKt.LJFF(interfaceC741680SwNR5) && (!interfaceC741680SwNR5.getEditor().LJIIIIZZ().LJJIIJZLJL().isEmpty())) {
            interfaceC741680SwNR5.getEditor().LJIIIIZZ().LLIIJI();
            FilterModel filterModel = (FilterModel) CollectionsKt___CollectionsKt.firstOrNull((List) interfaceC741680SwNR5.getData().getFilterList());
            interfaceC741680SwNR5.getData().clearFilterList();
            if (filterModel != null && (filterBeanLJIIIIZZ = FilterExtKt.LJIIIIZZ(filterModel)) != null && (infiniFilterApi = (InfiniFilterApi) this.e.getValue(this, kPropertyArr[3])) != null) {
                infiniFilterApi.Uy(interfaceC741680SwNR5, filterBeanLJIIIIZZ, SystemClock.elapsedRealtime(), false);
            }
        }
    }

    public FilterRestoreComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZIZ(diContainer, InfiniFilterApi.class);
    }

    @Override // X.InterfaceC771640U8p
    public final void XU0(InterfaceC741680SwN interfaceC741680SwN) {
        FilterBean filterBeanLJIIIIZZ;
        float fFloatValue;
        if (interfaceC741680SwN == null) {
            interfaceC741680SwN = ((InfiniWindowsPreviewApi) this.b.getValue(this, f[0])).r5();
        }
        if (interfaceC741680SwN.getEditor().LJIIIZ().getColorFilter() != null) {
            FilterModel filterModel = interfaceC741680SwN.getData().getFilterModel();
            if (filterModel != null && (filterBeanLJIIIIZZ = FilterExtKt.LJIIIIZZ(filterModel)) != null) {
                interfaceC741680SwN.getEditor().LJIIIZ().LLFII(null);
                InfiniFilterApi infiniFilterApi = (InfiniFilterApi) this.e.getValue(this, f[3]);
                if (infiniFilterApi != null) {
                    Float filterIntensity = filterModel.getFilterIntensity();
                    if (filterIntensity != null) {
                        fFloatValue = filterIntensity.floatValue();
                    } else {
                        fFloatValue = 0.8f;
                    }
                    infiniFilterApi.Ik(interfaceC741680SwN, filterBeanLJIIIIZZ, fFloatValue);
                }
            }
            interfaceC741680SwN.getData().setFilterModel(null);
        }
    }
}
