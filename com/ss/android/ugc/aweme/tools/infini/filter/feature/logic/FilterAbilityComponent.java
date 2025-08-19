package com.ss.android.ugc.aweme.tools.infini.filter.feature.logic;

import X.C1369260lcv;
import X.C1369280lcx;
import X.C1369290lcy;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C712910Rr4;
import X.C717750Rys;
import X.InterfaceC1369230lcs;
import X.InterfaceC1369240lct;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import Y.AObjectS166S0100000_29;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.property.CreationModelRefactor;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.AdvKevaHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.model.FilterConfig;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.component.AbsInfiniFilterDataComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS148S0400000_29;
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class FilterAbilityComponent extends AbsInfiniFilterDataComponent<InterfaceC1369240lct> implements InterfaceC1882870yzK, InterfaceC680210QfQ, InterfaceC1369240lct {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final MutableLiveData<Unit> j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "FilterLogicComponent";
    }

    @Override // X.InterfaceC1369240lct
    public final LiveData<Unit> V8() {
        return this.j;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.e;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.creationmodel.lite.DataComponent
    public final C717750Rys s0() {
        return (C717750Rys) this.i.getValue(this, k[3]);
    }

    public final InterfaceC1369230lcs z0() {
        return (InterfaceC1369230lcs) this.g.getValue(this, k[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FilterAbilityComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FilterAbilityComponent.class, "filterRepoApi", "getFilterRepoApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/logic/FilterRepoApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FilterAbilityComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FilterAbilityComponent.class, "creationModelManager", "getCreationModelManager()Lcom/bytedance/creationmodel/lite/CreationModelManager;", 0);
        Reflection.property1(propertyReference1Impl4);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.InterfaceC1369240lct
    public final void g61() {
        MutableLiveData mutableLiveDataHR;
        MutableLiveData mutableLiveDataHR2;
        List list;
        InterfaceC1369230lcs interfaceC1369230lcsZ0 = z0();
        if (interfaceC1369230lcsZ0 != null && (mutableLiveDataHR2 = interfaceC1369230lcsZ0.hR()) != null && (list = (List) mutableLiveDataHR2.getValue()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C1369290lcy) it.next()).LIZLLL);
            }
            List<C1369280lcx> listFlatten = CollectionsKt__IterablesKt.flatten(arrayList);
            if (listFlatten != null) {
                B0(listFlatten);
                return;
            }
        }
        InterfaceC1369230lcs interfaceC1369230lcsZ02 = z0();
        if (interfaceC1369230lcsZ02 != null && (mutableLiveDataHR = interfaceC1369230lcsZ02.hR()) != null) {
            mutableLiveDataHR.observe(this, new AObjectS166S0100000_29(this, 225));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.h;
        KProperty<?>[] kPropertyArr = k;
        if (((BaseShortVideoContext) c680150QfK.getValue(this, kPropertyArr[2])).fromDraft() && !CreationReviewerExtKt.LLZ((CreationData) this.h.getValue(this, kPropertyArr[2]))) {
            for (InterfaceC741680SwN interfaceC741680SwN : ((InfiniWindowsPreviewApi) this.f.getValue(this, kPropertyArr[0])).Ae().LJJIJLIJ()) {
                t0(interfaceC741680SwN.getData().getUuid(), new ALambdaS502S0200000_29(this, interfaceC741680SwN, 159));
            }
        }
    }

    public FilterAbilityComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.e = diContainer;
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC1369230lcs.class);
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = C680170QfM.LIZ(diContainer, C717750Rys.class);
        this.j = new MutableLiveData<>();
    }

    @Override // X.InterfaceC1369240lct
    public final void kO(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        pack.getEditor().LJIIIIZZ().LLIIJI();
        if (CreationModelRefactor.LIZ()) {
            t0(pack.getData().getUuid(), new ALambdaS913S0100000_29(this, 846));
        } else {
            pack.getData().clearFilterList();
        }
        this.j.setValue(Unit.INSTANCE);
    }

    public static float x0(C1369280lcx c1369280lcx) {
        List<FilterConfig.FilterConfigItem> items;
        FilterConfig.FilterConfigItem filterConfigItem;
        int max;
        float value;
        float f;
        Lazy lazy = AdvKevaHelper.LIZ;
        float fLIZIZ = AdvKevaHelper.LIZIZ(String.valueOf(c1369280lcx.LIZLLL.LIZ));
        int i = c1369280lcx.LJFF;
        if (i >= 0) {
            value = i;
            f = 100.0f;
        } else {
            if (fLIZIZ >= 0.0f) {
                return fLIZIZ;
            }
            FilterConfig filterConfig = c1369280lcx.LIZLLL.LJIIL;
            if (filterConfig != null && (items = filterConfig.getItems()) != null && (filterConfigItem = (FilterConfig.FilterConfigItem) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null && (max = filterConfigItem.getMax() - filterConfigItem.getMin()) != 0) {
                value = filterConfigItem.getValue();
                f = max;
            } else {
                return 0.8f;
            }
        }
        return value / f;
    }

    public final void B0(List<C1369280lcx> list) {
        Object next;
        FilterModel filterModel;
        InterfaceC741680SwN interfaceC741680SwNR5 = ((InfiniWindowsPreviewApi) this.f.getValue(this, k[0])).r5();
        ArrayList arrayList = new ArrayList();
        for (C712910Rr4 c712910Rr4 : interfaceC741680SwNR5.getEditor().LJIIIIZZ().LJJIIJZLJL()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(String.valueOf(((C1369280lcx) next).LIZLLL.LIZ), c712910Rr4.LJFF)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1369280lcx c1369280lcx = (C1369280lcx) next;
            if (c1369280lcx != null) {
                if (CreationModelRefactor.LIZ()) {
                    String strValueOf = String.valueOf(c1369280lcx.LIZLLL.LIZ);
                    C1369260lcv c1369260lcv = c1369280lcx.LIZLLL;
                    String str = c1369260lcv.LJFF;
                    String str2 = c1369260lcv.LIZIZ;
                    float f = c712910Rr4.LJIIIZ;
                    filterModel = new FilterModel(strValueOf, Boolean.TRUE, Float.valueOf(f), null, 1, str2, str, null, c712910Rr4.LIZIZ);
                } else {
                    filterModel = new FilterModel(null, null, null, null, 0, null, null, null, null);
                    boolean z = true;
                    filterModel.setFilter(1);
                    filterModel.setEditFilterId(String.valueOf(c1369280lcx.LIZLLL.LIZ));
                    filterModel.setEditFilterLabel(c1369280lcx.LIZLLL.LJFF);
                    filterModel.setSelectedFilterResId(c1369280lcx.LIZLLL.LIZIZ);
                    if (filterModel.getEditFilterId() == null) {
                        z = false;
                    }
                    filterModel.setEditedWithLightingFilter(Boolean.valueOf(z));
                    filterModel.setFilterIntensity(Float.valueOf(c712910Rr4.LJIIIZ));
                    filterModel.setSlotId(c712910Rr4.LIZIZ);
                }
                arrayList.add(filterModel);
            }
        }
        if (CreationModelRefactor.LIZ()) {
            t0(interfaceC741680SwNR5.getData().getUuid(), new ALambdaS502S0200000_29(this, (FilterAbilityComponent) arrayList, (List<FilterModel>) 162));
        } else {
            interfaceC741680SwNR5.getData().updateFilterList(arrayList);
        }
    }

    @Override // X.InterfaceC1369240lct
    public final void Rt(InterfaceC741680SwN pack, String clipId) {
        Object next;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(clipId, "clipId");
        pack.getEditor().LJIIIIZZ().LL(clipId);
        if (CreationModelRefactor.LIZ()) {
            t0(pack.getData().getUuid(), new ALambdaS154S1100000_29(this, clipId, 18));
        } else {
            Iterator<T> it = pack.getData().getFilterList().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((FilterModel) next).getSlotId(), clipId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            FilterModel filterModel = (FilterModel) next;
            if (filterModel != null) {
                pack.getData().removeFilter(filterModel);
            }
        }
        this.j.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC1369240lct
    public final void Ol0(InterfaceC741680SwN pack, String str, boolean z) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (str != null) {
            pack.getEditor().LJIIIIZZ().LJJJJ(str, z);
        }
    }

    public final void A0(C1369280lcx c1369280lcx, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
        int i = c1369280lcx.LIZIZ;
        if (i == 2) {
            return;
        }
        if (i == 1) {
            function0.invoke();
            return;
        }
        InterfaceC1369230lcs interfaceC1369230lcsZ0 = z0();
        if (interfaceC1369230lcsZ0 != null) {
            interfaceC1369230lcsZ0.OZ0(c1369280lcx.LIZLLL, new ALambdaS502S0200000_29(c1369280lcx, (C1369280lcx) function0, (Function0<Unit>) BalanceExecutionNormalLow.ID), new ALambdaS554S0200000_29(c1369280lcx, (C1369280lcx) function02, (Function0<Unit>) 96), new ALambdaS502S0200000_29(c1369280lcx, (C1369280lcx) function03, (Function0<Unit>) 161));
        }
    }

    @Override // X.InterfaceC1369240lct
    public final void In0(InterfaceC741680SwN pack, C1369280lcx filterContentModel, Function0<Unit> success, Function0<Unit> process, Function0<Unit> failed) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(filterContentModel, "filterContentModel");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(failed, "failed");
        A0(filterContentModel, new ALambdaS148S0400000_29(this, (FilterAbilityComponent) filterContentModel, (C1369280lcx) pack, (InterfaceC741680SwN) success, (Function0<Unit>) 5), process, failed);
    }

    @Override // X.InterfaceC1369240lct
    public final void mC0(InterfaceC741680SwN pack, C1369280lcx filterContentModel, Function0<Unit> success, Function0<Unit> process, Function0<Unit> failed) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(filterContentModel, "filterContentModel");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(failed, "failed");
        A0(filterContentModel, new ALambdaS148S0400000_29(pack, (InterfaceC741680SwN) this, (FilterAbilityComponent) filterContentModel, (C1369280lcx) success, (Function0<Unit>) 6), process, failed);
    }
}
