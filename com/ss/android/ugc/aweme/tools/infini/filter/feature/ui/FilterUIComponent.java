package com.ss.android.ugc.aweme.tools.infini.filter.feature.ui;

import X.AbstractC2274651Dts;
import X.C0SPH;
import X.C0T61;
import X.C0U93;
import X.C0UD2;
import X.C1369280lcx;
import X.C1369290lcy;
import X.C1369300lcz;
import X.C1369310ld0;
import X.C1369390ld8;
import X.C1369400ld9;
import X.C1369420ldB;
import X.C1369580ldR;
import X.C1369700ldd;
import X.C1373420ljd;
import X.C1DRD;
import X.C2274291DtI;
import X.C512790Jx4;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C706770RhA;
import X.C723980SLh;
import X.C768780Tyz;
import X.InterfaceC1369110lcg;
import X.InterfaceC1369120lch;
import X.InterfaceC1369210lcq;
import X.InterfaceC1369230lcs;
import X.InterfaceC1369240lct;
import X.InterfaceC1369340ld3;
import X.InterfaceC1882870yzK;
import X.InterfaceC429620GmD;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC767530Twy;
import Y.ACListenerS552S0100000_28;
import Y.AObjectS289S0100000_29;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.property.CreationModelRefactor;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.services.composer.editor.FilterComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterExtKt;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterPanelTab;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.creative.FilterModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS0S0210201_16;
import kotlin.jvm.internal.ALambdaS130S0101000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS53S0210000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class FilterUIComponent extends UISlotComponent<InterfaceC1369120lch, FilterUIScene, C1369390ld8, C1369400ld9> implements InterfaceC1882870yzK, InterfaceC1369120lch, InterfaceC680210QfQ, C0UD2 {
    public static final /* synthetic */ KProperty<Object>[] z;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final List<C1369280lcx> f13337m;
    public C1369290lcy n;
    public C1369290lcy o;
    public final MutableLiveData<C1369290lcy> p;
    public C1369280lcx q;
    public C1369280lcx r;
    public final MutableLiveData<C1369280lcx> s;

    /* renamed from: t, reason: collision with root package name */
    public String f13338t;
    public final HashMap<InterfaceC741680SwN, String> u;
    public InfiniFilterApi.ShowPanelFrom v;
    public final Lazy w;
    public final MutableLiveData<Boolean> x;
    public final MutableLiveData<FilterPanelTab> y;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "FilterUIComponent";
    }

    @Override // X.C0UD2
    public final void j0() {
    }

    @Override // X.InterfaceC1369120lch
    public final LiveData<Boolean> LIZLLL() {
        return this.x;
    }

    @Override // X.InterfaceC1369120lch
    public final InfiniFilterApi.ShowPanelFrom LJJLIIIJLJLI() {
        return this.v;
    }

    @Override // X.InterfaceC1369120lch
    public final LiveData<FilterPanelTab> getCurrentTab() {
        return this.y;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1369390ld8> getDefaultStates() {
        return new ALambdaS860S0100000_29(this, 970);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1369400ld9> getSceneActions() {
        return new ALambdaS860S0100000_29(this, 974);
    }

    public final InterfaceC1369240lct A0() {
        return (InterfaceC1369240lct) this.j.getValue(this, z[8]);
    }

    public final InterfaceC1369210lcq B0() {
        return (InterfaceC1369210lcq) this.k.getValue(this, z[9]);
    }

    public final InfiniWindowsPreviewApi D0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, z[1]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.b.getValue(this, z[0]);
    }

    public final C0SPH z0() {
        return (C0SPH) this.h.getValue(this, z[6]);
    }

    @Override // X.InterfaceC1369120lch
    public final void hidePanel() {
        C0U93 c0u93LIZLLL;
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        hide();
        this.x.setValue(Boolean.FALSE);
        C680160QfL c680160QfL = this.g;
        KProperty<?>[] kPropertyArr = z;
        InterfaceC1369110lcg interfaceC1369110lcg = (InterfaceC1369110lcg) c680160QfL.getValue(this, kPropertyArr[5]);
        if (interfaceC1369110lcg != null) {
            interfaceC1369110lcg.hide();
        }
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) this.e.getValue(this, kPropertyArr[3]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDZo0 = interfaceC429780GmT.zo0()) != null) {
            interfaceC429620GmDZo0.LIZJ((C1369580ldR) this.w.getValue());
        }
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.d.getValue(this, kPropertyArr[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.FilterPanel);
        }
        D0().rV("filterPanel", false);
        CreativeMonitorExperiment.LJII("adjust_filter_complete", new ALambdaS900S0100000_16(this, 1029));
    }

    @Override // X.InterfaceC1369120lch
    public final boolean k9() {
        boolean z2;
        InterfaceC741680SwN interfaceC741680SwNR5 = D0().r5();
        if (!CreationReviewerExtKt.p(getCreationData())) {
            return false;
        }
        CreationData creationData = getCreationData();
        if (interfaceC741680SwNR5.getEditor().LJIIJ().getClipCount() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!CreationReviewerExtKt.A0(creationData, z2, Boolean.valueOf(InfiniPackDataReviewerExtKt.LJJJJLL(interfaceC741680SwNR5.getData()))) || !C723980SLh.LIZ()) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FilterUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FilterUIComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FilterUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FilterUIComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FilterUIComponent.class, "rootApi", "getRootApi()Lcom/ss/android/ugc/aweme/services/component/InfiniBusinessRootApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(FilterUIComponent.class, "adjustmentApi", "getAdjustmentApi()Lcom/ss/android/ugc/aweme/tools/infini/adjust/InfiniAdjustmentApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(FilterUIComponent.class, "advEditorApi", "getAdvEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(FilterUIComponent.class, "filterRepoApi", "getFilterRepoApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/logic/FilterRepoApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(FilterUIComponent.class, "filterAbilityApi", "getFilterAbilityApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/logic/FilterAbilityApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(FilterUIComponent.class, "filterAdvanceApi", "getFilterAdvanceApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/logic/FilterAdvanceApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(FilterUIComponent.class, "filterDraftApi", "getFilterDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/logic/FilterDraftApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
    }

    public final void E0() {
        boolean zK9;
        int i;
        int i2;
        int i3;
        String str;
        C692300Qyv c692300QyvY6;
        C692300Qyv c692300QyvY62;
        C692300Qyv c692300QyvY63;
        C692300Qyv c692300QyvY64;
        C0SPH c0sphZ0 = z0();
        if (c0sphZ0 != null && (c692300QyvY64 = c0sphZ0.Y6()) != null && Intrinsics.areEqual(c692300QyvY64.getValue(), Boolean.TRUE)) {
            zK9 = CreationReviewerExtKt.p(getCreationData());
        } else {
            zK9 = k9();
        }
        if (zK9) {
            i = 0;
        } else {
            InterfaceC741680SwN interfaceC741680SwNR5 = D0().r5();
            CreationData creationData = getCreationData();
            boolean z2 = true;
            if (interfaceC741680SwNR5.getEditor().LJIIJ().getClipCount() <= 1) {
                z2 = false;
            }
            if (CreationReviewerExtKt.LLJJL(creationData, z2, Boolean.valueOf(InfiniPackDataReviewerExtKt.LJJJJLL(interfaceC741680SwNR5.getData())))) {
                i = 4;
            } else {
                i = 8;
            }
        }
        C0SPH c0sphZ02 = z0();
        if (c0sphZ02 != null && (c692300QyvY63 = c0sphZ02.Y6()) != null && Intrinsics.areEqual(c692300QyvY63.getValue(), Boolean.TRUE)) {
            i2 = R.drawable.__res_0x7f083338;
        } else if (FilterExtKt.LJII(D0().r5())) {
            i2 = R.drawable.__res_0x7f08333b;
        } else {
            i2 = 0;
        }
        C0SPH c0sphZ03 = z0();
        if (c0sphZ03 != null && (c692300QyvY62 = c0sphZ03.Y6()) != null && Intrinsics.areEqual(c692300QyvY62.getValue(), Boolean.TRUE)) {
            i3 = 0;
        } else {
            i3 = R.drawable.__res_0x7f08333a;
        }
        C0SPH c0sphZ04 = z0();
        if (c0sphZ04 != null && (c692300QyvY6 = c0sphZ04.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
            str = "应用到全片";
        } else if (FilterExtKt.LJII(D0().r5())) {
            str = " 已分段应用";
        } else {
            str = " 分段应用";
        }
        setState(new ALambdaS913S0100000_29(new C1369420ldB(i, i2, i3, str), 857));
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C692300Qyv c692300QyvY6;
        InterfaceC1369240lct interfaceC1369240lctA0;
        C1369700ldd<List<FilterModel>> c1369700lddLLLLLLLLLL;
        MutableLiveData mutableLiveDataHR;
        super.onCreate();
        InterfaceC1369230lcs interfaceC1369230lcs = (InterfaceC1369230lcs) this.i.getValue(this, z[7]);
        if (interfaceC1369230lcs != null && (mutableLiveDataHR = interfaceC1369230lcs.hR()) != null) {
            mutableLiveDataHR.observe(this, new AObjectS289S0100000_29(this, 43));
        }
        D0().Ec().observe(this, new AObjectS289S0100000_29(this, 44));
        if (CreationReviewerExtKt.p(getCreationData()) || C723980SLh.LIZ()) {
            D0().L40().observe(this, new C512790Jx4(new ALambdaS913S0100000_29(this, 856)));
            C0SPH c0sphZ0 = z0();
            if (c0sphZ0 != null && (c692300QyvY6 = c0sphZ0.Y6()) != null) {
                c692300QyvY6.observe(this, new AObjectS289S0100000_29(this, 45));
            }
        }
        if (CreationModelRefactor.LIZ() && (interfaceC1369240lctA0 = A0()) != null && (c1369700lddLLLLLLLLLL = interfaceC1369240lctA0.LLLLLLLLLL()) != null) {
            Observer observer = new Observer() { // from class: X.085j
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    List it = (List) obj;
                    Intrinsics.checkNotNullParameter(it, "it");
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(it, 10));
                    Iterator<T> it2 = it.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((FilterModel) it2.next()).getEditFilterId());
                    }
                }
            };
            Intrinsics.checkNotNullParameter(observer, "observer");
            Transformations.distinctUntilChanged(c1369700lddLLLLLLLLLL.LIZ).observe(this, observer);
        }
    }

    public final void bm(String str) {
        InterfaceC1369340ld3 interfaceC1369340ld3;
        C692300Qyv c692300QyvY6;
        C0SPH c0sphZ0 = z0();
        if ((c0sphZ0 == null || (c692300QyvY6 = c0sphZ0.Y6()) == null || !Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) && (interfaceC1369340ld3 = (InterfaceC1369340ld3) this.l.getValue(this, z[10])) != null) {
            interfaceC1369340ld3.bm(str);
        }
    }

    public final void I0(C1369280lcx c1369280lcx) {
        MutableLiveData mutableLiveDataHR;
        List list;
        InterfaceC1369230lcs interfaceC1369230lcs = (InterfaceC1369230lcs) this.i.getValue(this, z[7]);
        Object obj = null;
        if (interfaceC1369230lcs != null && (mutableLiveDataHR = interfaceC1369230lcs.hR()) != null && (list = (List) mutableLiveDataHR.getValue()) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(c1369280lcx.LIZLLL.LJ, ((C1369290lcy) next).LIZJ)) {
                    obj = next;
                    break;
                }
            }
            C1369290lcy c1369290lcy = (C1369290lcy) obj;
            if (c1369290lcy != null && !Intrinsics.areEqual(c1369290lcy, this.o)) {
                this.n = this.o;
                this.o = c1369290lcy;
                this.p.setValue(c1369290lcy);
                C1369290lcy c1369290lcy2 = this.o;
                C1369310ld0 c1369310ld0 = new C1369310ld0(c1369290lcy2, this.n);
                if (c1369290lcy2 != null) {
                    setState(new ALambdaS502S0200000_29(c1369310ld0, c1369290lcy2, 164));
                }
            }
        }
    }

    @Override // X.C0UD2
    public final void LLLIZZ(InfiniComposer composer) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        for (PackComposer packComposer : composer.getPacks()) {
            FilterComposer filter = packComposer.getFilter();
            if (filter != null) {
                InfiniWindowsPreviewApi infiniWindowsPreviewApiD0 = D0();
                String uuid = packComposer.getUuid();
                if (uuid == null) {
                    uuid = "";
                }
                InterfaceC741680SwN interfaceC741680SwNWp0 = infiniWindowsPreviewApiD0.wp0(uuid);
                if (interfaceC741680SwNWp0 != null) {
                    String filterId = filter.getFilterId();
                    if (StringExtKt.isNotNullOrEmpty(filterId) && filterId != null) {
                        this.u.put(interfaceC741680SwNWp0, filterId);
                    }
                }
            }
        }
    }

    public final void x0(Function0<Unit> function0) {
        C692300Qyv c692300QyvY6;
        C0SPH c0sphZ0 = z0();
        if ((c0sphZ0 == null || (c692300QyvY6 = c0sphZ0.Y6()) == null || !Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) && FilterExtKt.LJII(D0().r5())) {
            Activity activityLJ = C2274291DtI.LJ(this);
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = C2274291DtI.LJ(this).getString(R.string.__res_0x7f111fda);
            c1drd.LIZ.LIZ = C2274291DtI.LJ(this).getString(R.string.__res_0x7f112118);
            c1drd.LIZ(C2274291DtI.LJ(this).getString(R.string.__res_0x7f110cca), new DialogInterface.OnClickListener() { // from class: X.0ld2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                }
            });
            c1drd.LIZIZ(C2274291DtI.LJ(this).getString(R.string.__res_0x7f111e60), new ACListenerS552S0100000_28(function0, 25));
            CreativeStyleDialogFactory.LIZ(activityLJ, 1226, c1drd).show();
            return;
        }
        function0.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    @Override // X.InterfaceC1369120lch
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gB0(com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi.ShowPanelFrom r6) {
        /*
            r5 = this;
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5.show()
            r5.v = r6
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r5.x
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.setValue(r2)
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.tools.infini.filter.FilterPanelTab> r1 = r5.y
            com.ss.android.ugc.aweme.tools.infini.filter.FilterPanelTab r0 = com.ss.android.ugc.aweme.tools.infini.filter.FilterPanelTab.FILTER
            r1.setValue(r0)
            com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi$ShowPanelFrom r0 = com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi.ShowPanelFrom.ADVANCE_EDITOR
            r3 = 1
            if (r6 == r0) goto L34
            X.0SPH r0 = r5.z0()
            r4 = 0
            if (r0 == 0) goto L35
            X.0Qyv r0 = r0.Y6()
            if (r0 == 0) goto L35
            java.lang.Object r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L35
        L34:
            r4 = 1
        L35:
            kotlin.jvm.internal.ALambdaS98S0110000_29 r1 = new kotlin.jvm.internal.ALambdaS98S0110000_29
            r0 = 6
            r1.<init>(r5, r4, r0)
            r5.setState(r1)
            r5.E0()
            r0 = 0
            r5.F0(r0)
            X.0QfL r1 = r5.e
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIComponent.z
            r0 = 3
            r0 = r2[r0]
            java.lang.Object r0 = r1.getValue(r5, r0)
            X.0GmT r0 = (X.InterfaceC429780GmT) r0
            if (r0 == 0) goto L65
            X.0GmD r1 = r0.zo0()
            if (r1 == 0) goto L65
            kotlin.Lazy r0 = r5.w
            java.lang.Object r0 = r0.getValue()
            X.0ldR r0 = (X.C1369580ldR) r0
            r1.LIZIZ(r0)
        L65:
            X.0QfL r1 = r5.d
            r0 = 2
            r0 = r2[r0]
            java.lang.Object r0 = r1.getValue(r5, r0)
            X.0Twy r0 = (X.InterfaceC767530Twy) r0
            if (r0 == 0) goto L7f
            X.0U93 r2 = X.C768780Tyz.LIZLLL(r0)
            if (r2 == 0) goto L7f
            X.0ljQ r1 = X.C1373290ljQ.LIZ
            com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason r0 = com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason.FilterPanel
            r2.LJFF(r1, r0)
        L7f:
            if (r4 != 0) goto L8a
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r1 = r5.D0()
            java.lang.String r0 = "filterPanel"
            r1.rV(r0, r3)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIComponent.gB0(com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi$ShowPanelFrom):void");
    }

    public final void t0(EventMapBuilder eventMapBuilder) {
        boolean zAreEqual;
        C692300Qyv c692300QyvY6;
        C0SPH c0sphZ0 = z0();
        int i = 0;
        if (c0sphZ0 != null && (c692300QyvY6 = c0sphZ0.Y6()) != null) {
            zAreEqual = Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        eventMapBuilder.appendParam("creation_id", getCreationData().getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", getCreationData().getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("content_type", CreationReviewerExtKt.LJJIL(getCreationData()));
        eventMapBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(getCreationData()));
        eventMapBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(getCreationData()));
        eventMapBuilder.appendParam("mix_type", CreationReviewerExtKt.LJJLIIIJJI(getCreationData()));
        eventMapBuilder.appendParam("is_draft", ObjectExtKt.toInt(getCreationData().fromDraft()));
        eventMapBuilder.appendParam("is_sync_page", AdvancedEditMobHelperKt.LIZ);
        if (zAreEqual) {
            eventMapBuilder.appendParam("enter_from", "clip_edit_page");
            if (this.v == InfiniFilterApi.ShowPanelFrom.EDIT_PAGE) {
                i = 1;
            }
            eventMapBuilder.appendParam("is_segmented_edit", i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F0(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIComponent.F0(java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC429780GmT.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniBusinessRootApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC1369110lcg.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC1369230lcs.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC1369240lct.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC1369210lcq.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC1369340ld3.class);
        this.f13337m = new ArrayList();
        this.p = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
        this.u = new HashMap<>();
        this.v = InfiniFilterApi.ShowPanelFrom.EDIT_PAGE;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 971));
        this.x = new MutableLiveData<>(Boolean.FALSE);
        this.y = new MutableLiveData<>(FilterPanelTab.FILTER);
    }

    public final void s0(InterfaceC741680SwN interfaceC741680SwN, final C1369280lcx c1369280lcx, final boolean z2) {
        final boolean z3;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (c1369280lcx.LIZIZ == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        u0(interfaceC741680SwN, c1369280lcx, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIComponent$addFilter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                int iLJI;
                C1369290lcy c1369290lcy;
                MutableLiveData mutableLiveDataHR;
                List list;
                Object next;
                C692300Qyv c692300QyvY6;
                int iOe;
                FilterUIComponent filterUIComponent = this.this$0;
                C1369280lcx c1369280lcx2 = c1369280lcx;
                filterUIComponent.q = filterUIComponent.r;
                filterUIComponent.r = c1369280lcx2;
                filterUIComponent.s.setValue(c1369280lcx2);
                C1369280lcx c1369280lcx3 = filterUIComponent.q;
                int iDc = 0;
                if (c1369280lcx3 != null) {
                    c1369280lcx3.LIZ = false;
                }
                C1369280lcx c1369280lcx4 = filterUIComponent.r;
                boolean z4 = true;
                if (c1369280lcx4 != null) {
                    c1369280lcx4.LIZ = true;
                }
                C1369300lcz c1369300lcz = new C1369300lcz(c1369280lcx4, c1369280lcx3);
                if (c1369280lcx2.LIZLLL.LJIIL == null) {
                    z4 = false;
                }
                filterUIComponent.setState(new ALambdaS53S0210000_29(c1369300lcz, z4, c1369280lcx2, 4));
                C0SPH c0sphZ0 = filterUIComponent.z0();
                if (c0sphZ0 != null && (c692300QyvY6 = c0sphZ0.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
                    int iIntValue = ((InfiniBusinessRootApi) filterUIComponent.f.getValue(filterUIComponent, FilterUIComponent.z[4])).getRootSize().getSecond().intValue();
                    C0SPH c0sphZ02 = filterUIComponent.z0();
                    if (c0sphZ02 != null) {
                        iOe = c0sphZ02.Oe();
                    } else {
                        iOe = 0;
                    }
                    int i = iIntValue - iOe;
                    C0SPH c0sphZ03 = filterUIComponent.z0();
                    if (c0sphZ03 != null) {
                        iDc = c0sphZ03.dc();
                    }
                    iLJI = (i - iDc) / 2;
                } else {
                    iLJI = ((int) (C706770RhA.LJI(C2274291DtI.LJFF(filterUIComponent)) * 0.5f)) - ((int) UIUtils.dip2Px(23.0f));
                }
                filterUIComponent.setState(new ALambdaS130S0101000_29(c1369280lcx2, iLJI, 4));
                InterfaceC1369210lcq interfaceC1369210lcqB0 = filterUIComponent.B0();
                if (interfaceC1369210lcqB0 != null) {
                    interfaceC1369210lcqB0.Bb0();
                }
                this.this$0.bm("add_filter");
                if (z2) {
                    FilterUIComponent filterUIComponent2 = this.this$0;
                    InterfaceC1369230lcs interfaceC1369230lcs = (InterfaceC1369230lcs) filterUIComponent2.i.getValue(filterUIComponent2, FilterUIComponent.z[7]);
                    String str = null;
                    if (interfaceC1369230lcs != null && (mutableLiveDataHR = interfaceC1369230lcs.hR()) != null && (list = (List) mutableLiveDataHR.getValue()) != null) {
                        C1369280lcx c1369280lcx5 = c1369280lcx;
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(c1369280lcx5.LIZLLL.LJ, ((C1369290lcy) next).LIZJ)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        c1369290lcy = (C1369290lcy) next;
                    } else {
                        c1369290lcy = null;
                    }
                    FilterUIComponent filterUIComponent3 = this.this$0;
                    C1369280lcx c1369280lcx6 = c1369280lcx;
                    if (c1369290lcy != null) {
                        str = c1369290lcy.LIZIZ;
                    }
                    CreativeMonitorExperiment.LJFF("select_filter", C0T61.LIZJ(filterUIComponent3.getCreationData()), new ALambdaS98S1200000_16(filterUIComponent3, c1369280lcx6, str, 32));
                    FilterUIComponent filterUIComponent4 = this.this$0;
                    boolean z5 = z3;
                    filterUIComponent4.getClass();
                    CreativeMonitorExperiment.LJII("tool_performance_edit_filter_apply", new ALambdaS0S0210201_16(SystemClock.elapsedRealtime(), jElapsedRealtime, c1369280lcx, r6.LJFF / 100.0f, z5, filterUIComponent4, 1));
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS554S0200000_29(this, c1369280lcx, 98), new ALambdaS554S0200000_29(this, c1369280lcx, 99));
        setState(new ALambdaS913S0100000_29(c1369280lcx, 854));
        I0(c1369280lcx);
    }

    public final void u0(InterfaceC741680SwN interfaceC741680SwN, C1369280lcx c1369280lcx, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
        C692300Qyv c692300QyvY6;
        C0SPH c0sphZ0 = z0();
        if (c0sphZ0 != null && (c692300QyvY6 = c0sphZ0.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
            InterfaceC1369240lct interfaceC1369240lctA0 = A0();
            if (interfaceC1369240lctA0 != null) {
                interfaceC1369240lctA0.mC0(interfaceC741680SwN, c1369280lcx, new ALambdaS860S0100000_29(function0, (Function0<Unit>) 964), new ALambdaS860S0100000_29(function02, (Function0<Unit>) 965), new ALambdaS860S0100000_29(function03, (Function0<Unit>) 966));
                return;
            }
            return;
        }
        InterfaceC1369240lct interfaceC1369240lctA02 = A0();
        if (interfaceC1369240lctA02 == null) {
            return;
        }
        interfaceC1369240lctA02.In0(interfaceC741680SwN, c1369280lcx, new ALambdaS860S0100000_29(function0, (Function0<Unit>) 967), new ALambdaS860S0100000_29(function02, (Function0<Unit>) 968), new ALambdaS860S0100000_29(function03, (Function0<Unit>) 969));
    }
}
