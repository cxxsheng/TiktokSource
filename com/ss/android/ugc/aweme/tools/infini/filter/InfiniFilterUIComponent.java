package com.ss.android.ugc.aweme.tools.infini.filter;

import X.AbstractC2274651Dts;
import X.C0S2Q;
import X.C0S6L;
import X.C0SMM;
import X.C0SPH;
import X.C0SYF;
import X.C0T61;
import X.C0U93;
import X.C0UD2;
import X.C1367620laH;
import X.C1367640laJ;
import X.C1367660laL;
import X.C1367810laa;
import X.C1367840lad;
import X.C1367850lae;
import X.C1367860laf;
import X.C1367920lal;
import X.C1367930lam;
import X.C1367940lan;
import X.C1368180lbB;
import X.C1369560ldP;
import X.C1369570ldQ;
import X.C1370690lfE;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1476405jT;
import X.C1DRD;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C425660Gfp;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C702650RaW;
import X.C705340Rer;
import X.C712910Rr4;
import X.C718060RzN;
import X.C720740S8v;
import X.C723980SLh;
import X.C759160TjT;
import X.C768780Tyz;
import X.InterfaceC1368210lbE;
import X.InterfaceC1369110lcg;
import X.InterfaceC1882870yzK;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC765180TtB;
import X.InterfaceC767530Twy;
import X.InterfaceC771640U8p;
import X.InterfaceC771650U8q;
import Y.ACListenerS552S0100000_28;
import Y.AObjectS289S0100000_29;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEBranch;
import com.bytedance.ies.nle.editor_jni.NLECommit;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.experiment.RecordRequestOptiPrefetchFilterNExp;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.metrics.ChooseFilterEvent;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.property.CreationModelRefactor;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.services.composer.editor.FilterComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.AdvKevaHelper;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.gamora.editor.filter.core.FilterItemIconStyle;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.aweme.creative.FilterModel;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS0S0210201_16;
import kotlin.jvm.internal.ALambdaS18S0300100_29;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS28S0000100_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.ALambdaS9S0000001_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes24.dex */
public final class InfiniFilterUIComponent extends UISlotComponent<InfiniFilterApi, InfiniFilterScene, C1367840lad, C1367810laa> implements InfiniFilterApi, InterfaceC680210QfQ, C0UD2, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] N;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final CompositeDisposable D;
    public final Lazy E;
    public boolean F;
    public final MutableLiveData<Unit> G;
    public final MutableLiveData<Boolean> H;
    public final MutableLiveData<FilterPanelTab> I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f13334J;
    public boolean K;
    public String L;
    public boolean M;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public String f13335m;
    public final C694510R5y<Integer> n;
    public final C680150QfK o;
    public final C1367640laJ p;
    public InterfaceC741680SwN q;
    public String r;
    public FilterBean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13336t;
    public final Function0<C1367840lad> u;
    public final Function0<C1367810laa> v;
    public final String w;
    public final C1367620laH x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.C0UD2
    public final void j0() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final C705340Rer<Integer> Dg0() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final LiveData<Boolean> LIZLLL() {
        return this.H;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final LiveData<Unit> V8() {
        return this.G;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final LiveData<FilterPanelTab> getCurrentTab() {
        return this.I;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1367840lad> getDefaultStates() {
        return this.u;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.w;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1367810laa> getSceneActions() {
        return this.v;
    }

    public final InterfaceC756950Tfu Ae() {
        return (InterfaceC756950Tfu) this.g.getValue(this, N[5]);
    }

    public final InterfaceC1369110lcg B0() {
        return (InterfaceC1369110lcg) this.j.getValue(this, N[8]);
    }

    public final C0SPH D0() {
        return (C0SPH) this.h.getValue(this, N[6]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final InfiniFilterApi.ShowPanelFrom LJJLIIIJLJLI() {
        InfiniFilterApi.ShowPanelFrom showPanelFrom = getState().LJIILJJIL;
        if (showPanelFrom == null) {
            return InfiniFilterApi.ShowPanelFrom.EDIT_PAGE;
        }
        return showPanelFrom;
    }

    public final InterfaceC1368210lbE N0() {
        return (InterfaceC1368210lbE) this.z.getValue();
    }

    public final InfiniWindowsPreviewApi Q0() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, N[0]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, N[4]);
    }

    public final String I0() {
        String str = this.r;
        if (str == null) {
            return Q0().r5().getEditor().LJIIJ().LJJLIIIIJ().LJJIJIIJI();
        }
        return str;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.D.clear();
        CoroutineScopeKt.cancel$default((CoroutineScope) this.E.getValue(), null, 1, null);
    }

    public final int A0() {
        InterfaceC1369110lcg interfaceC1369110lcgB0 = B0();
        if (interfaceC1369110lcgB0 != null && interfaceC1369110lcgB0.qo0() && this.K) {
            return 3;
        }
        if (this.K) {
            return 1;
        }
        InterfaceC1369110lcg interfaceC1369110lcgB02 = B0();
        if (interfaceC1369110lcgB02 == null || !interfaceC1369110lcgB02.qo0()) {
            return 0;
        }
        return 2;
    }

    public final void Bb0() {
        boolean zAreEqual;
        C692300Qyv c692300QyvY6;
        C0SPH c0sphD0 = D0();
        if (c0sphD0 != null && (c692300QyvY6 = c0sphD0.Y6()) != null) {
            zAreEqual = Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (CreationReviewerExtKt.p(getCreationData()) && zAreEqual) {
            Q0().mj(C1370690lfE.LIZIZ);
        }
    }

    public final boolean U0() {
        Boolean boolValueOf;
        InfiniPackData data;
        PackEditorRuntime editor;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        CreationData creationData = getCreationData();
        InterfaceC741680SwN interfaceC741680SwN = this.q;
        boolean z = false;
        if (interfaceC741680SwN != null && (editor = interfaceC741680SwN.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null && iNLEMainTrackEditorRuntimeLJIIJ.getClipCount() > 1) {
            z = true;
        }
        InterfaceC741680SwN interfaceC741680SwN2 = this.q;
        if (interfaceC741680SwN2 != null && (data = interfaceC741680SwN2.getData()) != null) {
            boolValueOf = Boolean.valueOf(InfiniPackDataReviewerExtKt.LJJJJLL(data));
        } else {
            boolValueOf = null;
        }
        return CreationReviewerExtKt.LLJJL(creationData, z, boolValueOf);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final void LJJJIL() {
        FilterBean filterBeanLJIIIIZZ;
        Object next;
        InterfaceC741680SwN interfaceC741680SwNR5 = Q0().r5();
        String strLJJIJIIJI = interfaceC741680SwNR5.getEditor().LJIIJ().LJJLIIIIJ().LJJIJIIJI();
        Iterator<T> it = interfaceC741680SwNR5.getData().getFilterList().iterator();
        while (true) {
            filterBeanLJIIIIZZ = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((FilterModel) next).getSlotId(), strLJJIJIIJI)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FilterModel filterModel = (FilterModel) next;
        if (filterModel != null) {
            filterBeanLJIIIIZZ = FilterExtKt.LJIIIIZZ(filterModel);
        }
        this.s = filterBeanLJIIIIZZ;
        setState(new ALambdaS913S0100000_29(filterModel, 844));
        this.F = true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final boolean k9() {
        boolean z;
        Boolean boolValueOf;
        InfiniPackData data;
        PackEditorRuntime editor;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        if (!CreationReviewerExtKt.p(getCreationData())) {
            return false;
        }
        CreationData creationData = getCreationData();
        InterfaceC741680SwN interfaceC741680SwN = this.q;
        if (interfaceC741680SwN != null && (editor = interfaceC741680SwN.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null && iNLEMainTrackEditorRuntimeLJIIJ.getClipCount() > 1) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC741680SwN interfaceC741680SwN2 = this.q;
        if (interfaceC741680SwN2 != null && (data = interfaceC741680SwN2.getData()) != null) {
            boolValueOf = Boolean.valueOf(InfiniPackDataReviewerExtKt.LJJJJLL(data));
        } else {
            boolValueOf = null;
        }
        if (!CreationReviewerExtKt.A0(creationData, z, boolValueOf) || !C723980SLh.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C0SPH c0sphD0;
        C692300Qyv c692300QyvY6;
        super.onCreate();
        Q0().Ec().observe(this, new C702650RaW(new ALambdaS913S0100000_29(this, 840)));
        if (CreationReviewerExtKt.p(getCreationData()) || C723980SLh.LIZ()) {
            Q0().L40().observe(this, new C702650RaW(new ALambdaS913S0100000_29(this, 841)));
        }
        Q0().Yh().observe(this, new C702650RaW(new ALambdaS900S0100000_16(this, 1026)));
        if ((CreationReviewerExtKt.p(getCreationData()) || C723980SLh.LIZ()) && (c0sphD0 = D0()) != null && (c692300QyvY6 = c0sphD0.Y6()) != null) {
            c692300QyvY6.observe(this, new AObjectS289S0100000_29(this, 41));
        }
    }

    public final int x0() throws Resources.NotFoundException {
        int iU0;
        int iRh;
        C692300Qyv c692300QyvY6;
        C692300Qyv c692300QyvY62;
        C0SPH c0sphD0 = D0();
        if (c0sphD0 != null && (c692300QyvY62 = c0sphD0.Y6()) != null && Intrinsics.areEqual(c692300QyvY62.getValue(), Boolean.TRUE)) {
            iU0 = u0(getState().LJIILL.LIZ.LIZ);
        } else {
            iU0 = 0;
        }
        C0SPH c0sphD02 = D0();
        if (c0sphD02 != null && (c692300QyvY6 = c0sphD02.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
            iRh = Rh();
        } else {
            iRh = 0;
        }
        return Math.max(iRh - iU0, 0);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniFilterUIComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniFilterUIComponent.class, "dataBindingApi", "getDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniFilterUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniFilterUIComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniFilterUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniFilterUIComponent.class, "project", "getProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniFilterUIComponent.class, "advEditorApi", "getAdvEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniFilterUIComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniFilterUIComponent.class, "adjustmentApi", "getAdjustmentApi()Lcom/ss/android/ugc/aweme/tools/infini/adjust/InfiniAdjustmentApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniFilterUIComponent.class, "filterRestoreApi", "getFilterRestoreApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterRestoreApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniFilterUIComponent.class, "adjustmentRestoreApi", "getAdjustmentRestoreApi()Lcom/ss/android/ugc/aweme/tools/infini/adjust/InfiniAdjustmentRestoreApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniFilterUIComponent.class, "rootApi", "getRootApi()Lcom/ss/android/ugc/aweme/services/component/InfiniBusinessRootApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        N = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final void LLLIIIL() {
        if (a1(C1367930lam.LIZJ(getState().LJI)) || U0()) {
            CreativeMonitorExperiment.LJII("save_filter", new ALambdaS913S0100000_29(this, 839));
            int i = C1367940lan.LIZIZ[getState().LJIIIIZZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    Q0().rV("filterPanel", false);
                    C0SPH c0sphD0 = D0();
                    if (c0sphD0 != null) {
                        c0sphD0.YS0(false);
                    }
                    Q0().rV("filterPanel", true);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            int iA0 = A0();
            if (iA0 != 1) {
                if (iA0 != 2) {
                    if (iA0 == 3) {
                        Q0().r5().getEditor().LJIIZILJ().LJLZ(null, null, ActionType.SAVE_FILTER_ADJUSTMENT.getNameId());
                    }
                } else {
                    Q0().r5().getEditor().LJIIZILJ().LJLZ(null, null, ActionType.SAVE_ADJUSTMENT.getNameId());
                }
            } else {
                Q0().r5().getEditor().LJIIZILJ().LJLZ(null, null, ActionType.SAVE_FILTER.getNameId());
            }
            hidePanel();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final int Rh() throws Resources.NotFoundException {
        int iDip2Px;
        int iDip2Px2;
        int iDip2Px3;
        C0SPH c0sphD0 = D0();
        if (c0sphD0 == null) {
            return 0;
        }
        int iOe = c0sphD0.Oe() + c0sphD0.dc();
        try {
            iDip2Px = C2274291DtI.LJ(this).getResources().getDimensionPixelSize(R.dimen.__res_0x7f0700ea);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.fi.inf10", "gtarbotaremar2fofilpan", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            iDip2Px = (int) UIUtils.dip2Px(48.0f);
        }
        try {
            iDip2Px2 = C2274291DtI.LJ(this).getResources().getDimensionPixelSize(R.dimen.__res_0x7f0700ed);
        } catch (Resources.NotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.fi.inf10", "gtarbotaremar2fofilpan", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            iDip2Px2 = (int) UIUtils.dip2Px(20.0f);
        }
        try {
            iDip2Px3 = C2274291DtI.LJ(this).getResources().getDimensionPixelSize(R.dimen.__res_0x7f0700eb);
        } catch (Resources.NotFoundException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.fi.inf10", "gtarbotaremar2fofilpan", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            iDip2Px3 = (int) UIUtils.dip2Px(54.0f);
        }
        int i = ((iOe - iDip2Px) - iDip2Px2) - iDip2Px3;
        int iU0 = u0(true) + iDip2Px2;
        if (i > ((int) UIUtils.dip2Px(2.0f)) + iU0) {
            return c0sphD0.Oe() + c0sphD0.dc();
        }
        return c0sphD0.Oe() + c0sphD0.dc() + (iU0 - i) + ((int) UIUtils.dip2Px(2.0f));
    }

    public final void hidePanel() {
        String enName;
        C0U93 c0u93LIZLLL;
        setState(new ALambdaS28S0000100_29(SystemClock.elapsedRealtime(), 2));
        InterfaceC1369110lcg interfaceC1369110lcgB0 = B0();
        if (interfaceC1369110lcgB0 != null) {
            interfaceC1369110lcgB0.hide();
        }
        this.H.setValue(Boolean.FALSE);
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = N;
        ((InterfaceC429780GmT) c680150QfK.getValue(this, kPropertyArr[3])).zo0().LIZJ((C1369570ldQ) this.y.getValue());
        Q0().rV("filterPanel", false);
        this.K = false;
        Integer numValueOf = null;
        this.L = null;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.d.getValue(this, kPropertyArr[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.FilterPanel);
        }
        FilterBean filterBeanO0 = O0(this.q);
        if (filterBeanO0 != null) {
            enName = filterBeanO0.getEnName();
            numValueOf = Integer.valueOf(filterBeanO0.getId());
        } else {
            enName = null;
        }
        CreativeMonitorExperiment.LJII("adjust_filter_complete", new ALambdaS98S1200000_16(this, numValueOf, enName, 30));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final void onCancel() {
        String strNz;
        if (a1(C1367930lam.LIZJ(getState().LJI)) || U0()) {
            CreativeMonitorExperiment.LJII("cancel_filter", new ALambdaS900S0100000_16(this, 1019));
            int i = C1367940lan.LIZIZ[getState().LJIIIIZZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    Q0().rV("filterPanel", false);
                    C0SPH c0sphD0 = D0();
                    if (c0sphD0 != null) {
                        c0sphD0.YS0(true);
                    }
                    Q0().rV("filterPanel", true);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC1369110lcg interfaceC1369110lcgB0 = B0();
            if (interfaceC1369110lcgB0 == null || (strNz = interfaceC1369110lcgB0.Nz()) == null) {
                strNz = this.L;
            }
            int iA0 = A0();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hasEditInAdvanceEdit commitId ");
            sb.append(strNz);
            sb.append(" hasEdit ");
            sb.append(iA0);
            C1368180lbB.LIZIZ(StringBuilderCache.release(sb));
            if (StringExtKt.isNotNullOrEmpty(strNz) && iA0 != 0) {
                InterfaceC741680SwN interfaceC741680SwNR5 = Q0().r5();
                interfaceC741680SwNR5.getEditor().LIZ.LJIIJ(strNz);
                C680150QfK c680150QfK = this.c;
                KProperty<?>[] kPropertyArr = N;
                ((C0SMM) c680150QfK.getValue(this, kPropertyArr[1])).vY(interfaceC741680SwNR5, "filter_exit", DataBindingBizType.TYPE_FILTER);
                if (iA0 == 2 || iA0 == 3) {
                    ((C0SMM) this.c.getValue(this, kPropertyArr[1])).vY(interfaceC741680SwNR5, "filter_exit", DataBindingBizType.TYPE_ADJUSTMENT);
                }
                this.L = null;
                this.K = false;
            }
            hidePanel();
        }
    }

    public final InfiniFilterPanelCloseFunction F0(InfiniFilterApi.ShowPanelFrom showPanelFrom) {
        C692300Qyv c692300QyvY6;
        int i = C1367940lan.LIZJ[showPanelFrom.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return InfiniFilterPanelCloseFunction.CLOSE_FILTER_PANEL_ONLY;
            }
            throw new NoWhenBranchMatchedException();
        }
        C0SPH c0sphD0 = D0();
        if (c0sphD0 != null && (c692300QyvY6 = c0sphD0.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
            return InfiniFilterPanelCloseFunction.CLOSE_SEPARATE_APPLICATION_PAGE;
        }
        return InfiniFilterPanelCloseFunction.CLOSE_FILTER_PANEL_ONLY;
    }

    public final boolean a1(InfiniFilterSeparateApplicationBtnFunction infiniFilterSeparateApplicationBtnFunction) {
        int i = C1367940lan.LIZLLL[infiniFilterSeparateApplicationBtnFunction.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return k9();
            }
            throw new NoWhenBranchMatchedException();
        }
        return CreationReviewerExtKt.p(getCreationData());
    }

    @Override // X.C0UD2
    public final void LLLIZZ(InfiniComposer composer) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        for (PackComposer packComposer : composer.getPacks()) {
            FilterComposer filter = packComposer.getFilter();
            if (filter != null) {
                InfiniWindowsPreviewApi infiniWindowsPreviewApiQ0 = Q0();
                String uuid = packComposer.getUuid();
                if (uuid == null) {
                    uuid = "";
                }
                InterfaceC741680SwN interfaceC741680SwNWp0 = infiniWindowsPreviewApiQ0.wp0(uuid);
                if (interfaceC741680SwNWp0 != null) {
                    String filterId = filter.getFilterId();
                    if (filterId != null && filterId.length() != 0) {
                        C2268221DjV.LIZ().LJJZZI().LJI().LJIIL().LIZLLL().observe(this, new C702650RaW(new ALambdaS239S0300000_16(this, interfaceC741680SwNWp0, filter, 307)));
                    }
                    if (!getCreationData().fromDraft() && filter.getFilterId() != null) {
                        this.f13335m = filter.getFilterId();
                    }
                }
            }
        }
    }

    public final FilterBean O0(InterfaceC741680SwN interfaceC741680SwN) {
        InfiniPackData data;
        FilterModel filterModel;
        List list;
        Object obj = null;
        if (interfaceC741680SwN == null || (data = interfaceC741680SwN.getData()) == null || (filterModel = data.getFilterModel()) == null || (list = (List) N0().LJIIL().C9().getValue()) == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(filterModel.getEditFilterId(), String.valueOf(((FilterBean) next).getId()))) {
                obj = next;
                break;
            }
        }
        return (FilterBean) obj;
    }

    public final void z0(Function0<Unit> block) {
        InterfaceC741680SwN interfaceC741680SwN;
        Intrinsics.checkNotNullParameter(block, "block");
        if (getState().LJI == FilterApplyMode.ALL && (interfaceC741680SwN = this.q) != null && FilterExtKt.LJII(interfaceC741680SwN)) {
            Activity activityLJ = C2274291DtI.LJ(this);
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = C2274291DtI.LJ(this).getString(R.string.__res_0x7f111fda);
            c1drd.LIZ.LIZ = C2274291DtI.LJ(this).getString(R.string.__res_0x7f112118);
            c1drd.LIZ(C2274291DtI.LJ(this).getString(R.string.__res_0x7f110cca), new DialogInterface.OnClickListener() { // from class: X.0lcl
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                }
            });
            c1drd.LIZIZ(C2274291DtI.LJ(this).getString(R.string.__res_0x7f111e60), new ACListenerS552S0100000_28(block, 24));
            CreativeStyleDialogFactory.LIZ(activityLJ, 1226, c1drd).show();
            return;
        }
        block.invoke();
    }

    public final C1367660laL P0(FilterApplyMode filterApplyMode) {
        CharSequence text;
        boolean z;
        Boolean boolValueOf;
        InfiniFilterSeparateApplicationBtnFunction infiniFilterSeparateApplicationBtnFunctionLIZJ = C1367930lam.LIZJ(filterApplyMode);
        boolean zA1 = a1(infiniFilterSeparateApplicationBtnFunctionLIZJ);
        Activity activity = C2274291DtI.LJ(this);
        InterfaceC741680SwN interfaceC741680SwN = this.q;
        Intrinsics.checkNotNullParameter(infiniFilterSeparateApplicationBtnFunctionLIZJ, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = C1367920lal.LIZ[infiniFilterSeparateApplicationBtnFunctionLIZJ.ordinal()];
        Boolean boolValueOf2 = null;
        if (i != 1) {
            if (i == 2) {
                if (interfaceC741680SwN != null) {
                    boolValueOf = Boolean.valueOf(FilterExtKt.LJII(interfaceC741680SwN));
                } else {
                    boolValueOf = null;
                }
                if (C759160TjT.LIZLLL(boolValueOf)) {
                    text = " 已分段应用";
                } else {
                    text = " 分段应用";
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            text = activity.getResources().getText(R.string.__res_0x7f11032b, "应用到全片");
            Intrinsics.checkNotNull(text);
        }
        InterfaceC741680SwN interfaceC741680SwN2 = this.q;
        if (interfaceC741680SwN2 != null) {
            boolValueOf2 = Boolean.valueOf(FilterExtKt.LJII(interfaceC741680SwN2));
        }
        int iLIZ = C1367930lam.LIZ(infiniFilterSeparateApplicationBtnFunctionLIZJ, C759160TjT.LIZLLL(boolValueOf2));
        int iLIZIZ = C1367930lam.LIZIZ(infiniFilterSeparateApplicationBtnFunctionLIZJ);
        if (!a1(infiniFilterSeparateApplicationBtnFunctionLIZJ) && !U0()) {
            z = true;
        } else {
            z = false;
        }
        return new C1367660laL(zA1, iLIZ, iLIZIZ, text, infiniFilterSeparateApplicationBtnFunctionLIZJ, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z0(java.lang.Long r7) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterUIComponent.Z0(java.lang.Long):void");
    }

    public final void s0(EventMapBuilder eventMapBuilder) {
        boolean zAreEqual;
        C692300Qyv c692300QyvY6;
        C0SPH c0sphD0 = D0();
        int i = 0;
        if (c0sphD0 != null && (c692300QyvY6 = c0sphD0.Y6()) != null) {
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
            if (getState().LJIILJJIL == InfiniFilterApi.ShowPanelFrom.EDIT_PAGE && getState().LJI == FilterApplyMode.SEPARATE) {
                i = 1;
            }
            eventMapBuilder.appendParam("is_segmented_edit", i);
        }
    }

    public final int u0(boolean z) throws Resources.NotFoundException {
        int iDip2Px;
        int iDip2Px2;
        int iDip2Px3;
        float fDip2Px;
        int dimensionPixelSize;
        Resources resources = C2274291DtI.LJ(this).getResources();
        if (z) {
            try {
                iDip2Px = resources.getDimensionPixelSize(R.dimen.__res_0x7f0701be);
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.fi.inf10", "cal3filpanhe", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                iDip2Px = (int) UIUtils.dip2Px(44.0f);
            }
        } else {
            iDip2Px = 0;
        }
        int iDip2Px4 = (int) UIUtils.dip2Px(40.0f);
        try {
            iDip2Px2 = resources.getDimensionPixelSize(R.dimen.__res_0x7f0701b9);
        } catch (Resources.NotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.fi.inf10", "cal3filpanhe", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            iDip2Px2 = (int) UIUtils.dip2Px(87.0f);
        }
        try {
            if (!getState().LJII.LIZ) {
                iDip2Px3 = resources.getDimensionPixelSize(R.dimen.__res_0x7f0701b3);
            } else {
                iDip2Px3 = resources.getDimensionPixelSize(R.dimen.__res_0x7f0701b4);
            }
        } catch (Resources.NotFoundException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.fi.inf10", "cal3filpanhe", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            iDip2Px3 = (int) UIUtils.dip2Px(44.0f);
        }
        try {
            if (z) {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f0701ab);
            } else {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f0701aa);
            }
        } catch (Resources.NotFoundException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.fi.inf10", "cal3filpanhe", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            if (z) {
                fDip2Px = UIUtils.dip2Px(215.0f);
            } else {
                fDip2Px = UIUtils.dip2Px(171.0f);
            }
            dimensionPixelSize = (int) fDip2Px;
        }
        return Math.max(iDip2Px + iDip2Px4 + iDip2Px2 + iDip2Px3, dimensionPixelSize);
    }

    public static FilterBean E0(InterfaceC741680SwN interfaceC741680SwN, String slotId) {
        InfiniPackData data;
        Object next;
        if (interfaceC741680SwN == null || (data = interfaceC741680SwN.getData()) == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Iterator<T> it = data.getFilterList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((FilterModel) next).getSlotId(), slotId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FilterModel filterModel = (FilterModel) next;
        if (filterModel == null) {
            return null;
        }
        return FilterExtKt.LJIIIIZZ(filterModel);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean T0(com.ss.android.ugc.aweme.filter.FilterBean r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "slotId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r1 = "try_fix_filter_apply_anr"
            r0 = 31744(0x7c00, float:4.4483E-41)
            r2 = 1
            boolean r0 = r3.getBooleanValue(r2, r1, r0, r2)
            r1 = 0
            r3 = 0
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.getCreationData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.p(r0)
            if (r0 == 0) goto L84
            X.0SwN r0 = r6.q
            if (r0 == 0) goto L99
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r0 = r0.getEditor()
            if (r0 == 0) goto L99
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor r0 = r0.LJIIIIZZ()
            if (r0 == 0) goto L99
            java.lang.Float r5 = r0.LJLLLLLL(r8)
        L34:
            com.ss.android.ugc.aweme.filter.FilterBean r0 = r6.s
            if (r0 == 0) goto L82
            int r0 = r0.getId()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L40:
            if (r7 == 0) goto L4a
            int r0 = r7.getId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L4a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
            if (r0 == 0) goto L5e
            java.lang.Object r0 = r6.getState()
            X.0lad r0 = (X.C1367840lad) r0
            float r0 = r0.LJIIJJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 != 0) goto L64
        L5e:
            if (r7 != 0) goto L68
            com.ss.android.ugc.aweme.filter.FilterBean r0 = r6.s
            if (r0 != 0) goto L68
        L64:
            boolean r0 = r6.F
            if (r0 == 0) goto Ld0
        L68:
            r6.F = r1
            X.0RzN r3 = X.C718060RzN.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "hasFilterChange: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "adv-filter"
            X.C1G59.LJII(r3, r0, r1)
            return r2
        L82:
            r4 = r3
            goto L40
        L84:
            X.0SwN r0 = r6.q
            if (r0 == 0) goto L99
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            if (r0 == 0) goto L99
            com.ss.ugc.aweme.creative.FilterModel r0 = r0.getFilterModel()
            if (r0 == 0) goto L99
            java.lang.Float r5 = r0.getFilterIntensity()
            goto L34
        L99:
            r5 = r3
            goto L34
        L9b:
            X.0SwN r0 = r6.q
            if (r0 == 0) goto Laf
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r0 = r0.getEditor()
            if (r0 == 0) goto Laf
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor r0 = r0.LJIIIIZZ()
            if (r0 == 0) goto Laf
            java.lang.Float r3 = r0.LJLLLLLL(r8)
        Laf:
            com.ss.android.ugc.aweme.filter.FilterBean r0 = r6.s
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto Lc5
            java.lang.Object r0 = r6.getState()
            X.0lad r0 = (X.C1367840lad) r0
            float r0 = r0.LJIIJJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto Lcb
        Lc5:
            if (r7 != 0) goto L68
            com.ss.android.ugc.aweme.filter.FilterBean r0 = r6.s
            if (r0 != 0) goto L68
        Lcb:
            boolean r0 = r6.F
            if (r0 == 0) goto Ld0
            goto L68
        Ld0:
            r2 = 0
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterUIComponent.T0(com.ss.android.ugc.aweme.filter.FilterBean, java.lang.String):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniFilterUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, C0SMM.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.i = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC1369110lcg.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC771640U8p.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC771650U8q.class);
        this.n = new C694510R5y<>();
        this.o = C680170QfM.LIZ(diContainer, InfiniBusinessRootApi.class);
        this.p = new C1367640laJ(false, 15);
        this.f13336t = true;
        this.u = new ALambdaS860S0100000_29(this, 958);
        this.v = new ALambdaS860S0100000_29(this, 960);
        this.w = "InfiniFilterUIComponent";
        C1367620laH c1367620laH = new C1367620laH();
        c1367620laH.LIZ(FilterItemIconStyle.Rect);
        c1367620laH.LIZIZ = true;
        c1367620laH.LJ = RecordRequestOptiPrefetchFilterNExp.LIZ();
        this.x = c1367620laH;
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 959));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(668));
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(667));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 583));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(293));
        this.D = new CompositeDisposable();
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(969));
        this.G = new MutableLiveData<>();
        this.H = new MutableLiveData<>(Boolean.FALSE);
        this.I = new MutableLiveData<>(FilterPanelTab.FILTER);
        this.f13334J = true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final void Sy(boolean z, InfiniFilterApi.ShowPanelFrom from) {
        boolean zAreEqual;
        FilterApplyMode filterApplyMode;
        boolean z2;
        C0U93 c0u93LIZLLL;
        C692300Qyv c692300QyvY6;
        String uuid;
        NLECommit nLECommitLIZLLL;
        C692300Qyv c692300QyvY62;
        Intrinsics.checkNotNullParameter(from, "from");
        if (z) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            setState(new ALambdaS913S0100000_29(from, 843));
            show();
            this.I.setValue(FilterPanelTab.FILTER);
            MutableLiveData<Boolean> mutableLiveData = this.H;
            Boolean bool = Boolean.TRUE;
            mutableLiveData.setValue(bool);
            boolean zAreEqual2 = false;
            this.K = false;
            C0SPH c0sphD0 = D0();
            if (c0sphD0 != null && (c692300QyvY62 = c0sphD0.Y6()) != null) {
                zAreEqual = Intrinsics.areEqual(c692300QyvY62.getValue(), bool);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                NLEBranch nLEBranchLJII = Q0().r5().getEditor().LIZ.LJII();
                if (nLEBranchLJII != null && (nLECommitLIZLLL = nLEBranchLJII.LIZLLL()) != null) {
                    uuid = nLECommitLIZLLL.getUUID();
                } else {
                    uuid = null;
                }
                this.L = uuid;
            }
            int i = C1367940lan.LIZJ[from.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    filterApplyMode = FilterApplyMode.SEPARATE;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                filterApplyMode = FilterApplyMode.ALL;
            }
            setState(new ALambdaS18S0300100_29(jElapsedRealtime, from, this, filterApplyMode, 3));
            InterfaceC1369110lcg interfaceC1369110lcgB0 = B0();
            if (interfaceC1369110lcgB0 != null && interfaceC1369110lcgB0.vQ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.M = z2;
            C1367640laJ c1367640laJ = this.p;
            C0SPH c0sphD02 = D0();
            if (c0sphD02 != null && (c692300QyvY6 = c0sphD02.Y6()) != null) {
                zAreEqual2 = Intrinsics.areEqual(c692300QyvY6.getValue(), bool);
            }
            boolean z3 = this.M;
            c1367640laJ.getClass();
            setState(new ALambdaS913S0100000_29(new C1367640laJ(true, true, zAreEqual2, z3), 838));
            setState(AFLambdaS387S0000000_29.get$arr$(316));
            this.F = true;
            Z0(null);
            if (CreationReviewerExtKt.p(getCreationData()) || C723980SLh.LIZ()) {
                if (getState().LIZIZ == null) {
                    setState(AFLambdaS387S0000000_29.get$arr$(317));
                }
                setState(new ALambdaS913S0100000_29(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F1F1F")), 831));
            }
            C680150QfK c680150QfK = this.e;
            KProperty<?>[] kPropertyArr = N;
            ((InterfaceC429780GmT) c680150QfK.getValue(this, kPropertyArr[3])).zo0().LIZIZ((C1369570ldQ) this.y.getValue());
            InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.d.getValue(this, kPropertyArr[2]);
            if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
                c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.FilterPanel);
            }
            if (!zAreEqual) {
                Q0().rV("filterPanel", true);
            }
            if (this.f13334J) {
                C1476405jT.LIZ.LIZ();
                return;
            }
            return;
        }
        hidePanel();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final void Ik(InterfaceC741680SwN pack, FilterBean filterBean, float f) {
        FilterModel filterModel;
        boolean z;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = pack.getEditor().LIZ.LJIIIZ().LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            C712910Rr4 c712910Rr4 = new C712910Rr4(FilterParamsNewType.COLOR, 2046);
            c712910Rr4.LJ = filterBean.getFilterFolder();
            c712910Rr4.LJFF = String.valueOf(filterBean.getId());
            String strLIZJ = C1369560ldP.LIZJ(filterBean);
            Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
            c712910Rr4.LJIIIIZZ = strLIZJ;
            c712910Rr4.LJIIIZ = f;
            c712910Rr4.LIZIZ = next.getUUID();
            arrayList.add(c712910Rr4);
            if (CreationModelRefactor.LIZ()) {
                int iLJII = C0SYF.LJII(filterBean, C2268221DjV.LIZ().LJJZZI().LJI().LJIIL());
                String strValueOf = String.valueOf(filterBean.getId());
                String enName = filterBean.getEnName();
                filterModel = new FilterModel(strValueOf, Boolean.TRUE, Float.valueOf(f), null, iLJII, filterBean.getResId(), enName, null, next.getUUID());
            } else {
                filterModel = new FilterModel(null, null, null, null, 0, null, null, null, null);
                filterModel.setFilter(C0SYF.LJII(filterBean, C2268221DjV.LIZ().LJJZZI().LJI().LJIIL()));
                filterModel.setEditFilterId(String.valueOf(filterBean.getId()));
                String enName2 = filterBean.getEnName();
                if (enName2 != null) {
                    filterModel.setEditFilterLabel(enName2);
                }
                filterModel.setSelectedFilterResId(filterBean.getResId());
                if (filterModel.getEditFilterId() != null) {
                    z = true;
                } else {
                    z = false;
                }
                filterModel.setEditedWithLightingFilter(Boolean.valueOf(z));
                filterModel.setFilterIntensity(Float.valueOf(f));
                filterModel.setSlotId(next.getUUID());
            }
            arrayList2.add(filterModel);
        }
        pack.getData().updateFilterList(arrayList2);
        pack.getEditor().LJIIIIZZ().LJJJIL(arrayList);
        this.G.setValue(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X0(X.InterfaceC741680SwN r10, com.ss.android.ugc.aweme.filter.FilterBean r11, float r12) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterUIComponent.X0(X.0SwN, com.ss.android.ugc.aweme.filter.FilterBean, float):void");
    }

    public final void t0(InterfaceC741680SwN pack, FilterBean filterBean, float f) {
        boolean zAreEqual;
        Object next;
        FilterModel filterModelLJIIIZ;
        C692300Qyv c692300QyvY6;
        Intrinsics.checkNotNullParameter(pack, "pack");
        C0SPH c0sphD0 = D0();
        boolean z = false;
        if (c0sphD0 != null && (c692300QyvY6 = c0sphD0.Y6()) != null) {
            zAreEqual = Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String slotUUID = I0();
        if (slotUUID == null) {
            slotUUID = Q0().r5().getEditor().LJIIJ().LJJLIIIIJ().LJJIJIIJI();
        }
        IFilterEditor iFilterEditorLJIIIIZZ = pack.getEditor().LJIIIIZZ();
        Object obj = null;
        if (filterBean == null) {
            if (zAreEqual) {
                Iterator<T> it = iFilterEditorLJIIIIZZ.LJJIIJZLJL().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next2 = it.next();
                    if (Intrinsics.areEqual(((C712910Rr4) next2).LIZIZ, slotUUID)) {
                        if (next2 != null) {
                            iFilterEditorLJIIIIZZ.LL(slotUUID);
                            this.K = true;
                        }
                    }
                }
                Iterator<T> it2 = pack.getData().getFilterList().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next3 = it2.next();
                    if (Intrinsics.areEqual(((FilterModel) next3).getSlotId(), slotUUID)) {
                        obj = next3;
                        break;
                    }
                }
                FilterModel filterModel = (FilterModel) obj;
                if (filterModel != null) {
                    pack.getData().removeFilter(filterModel);
                    return;
                }
                return;
            }
            iFilterEditorLJIIIIZZ.LLIIJI();
            pack.getData().clearFilterList();
            return;
        }
        Lazy lazy = AdvKevaHelper.LIZ;
        AdvKevaHelper.LIZLLL(f, String.valueOf(filterBean.getId()));
        setState(new ALambdaS9S0000001_29(f, 3));
        if (zAreEqual) {
            Intrinsics.checkNotNullParameter(slotUUID, "slotUUID");
            C712910Rr4 c712910Rr4 = new C712910Rr4(FilterParamsNewType.COLOR, 2046);
            c712910Rr4.LJ = filterBean.getFilterFolder();
            c712910Rr4.LJFF = String.valueOf(filterBean.getId());
            String strLIZJ = C1369560ldP.LIZJ(filterBean);
            Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
            c712910Rr4.LJIIIIZZ = strLIZJ;
            c712910Rr4.LJIIIZ = f;
            c712910Rr4.LIZIZ = slotUUID;
            Iterator<T> it3 = pack.getEditor().LJIIIIZZ().LJJIIJZLJL().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (Intrinsics.areEqual(((C712910Rr4) next).LIZIZ, slotUUID)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C712910Rr4 c712910Rr42 = (C712910Rr4) next;
            if (c712910Rr42 != null && FilterExtKt.LJI(c712910Rr42, c712910Rr4)) {
                return;
            }
            Bb0();
            this.K = true;
            pack.getEditor().LJIIIIZZ().LJLJJLL(c712910Rr4);
            Iterator<T> it4 = pack.getData().getFilterList().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next4 = it4.next();
                if (Intrinsics.areEqual(((FilterModel) next4).getSlotId(), slotUUID)) {
                    obj = next4;
                    break;
                }
            }
            FilterModel filterModel2 = (FilterModel) obj;
            if (filterModel2 != null) {
                if (CreationModelRefactor.LIZ()) {
                    pack.getData().replaceFilter(filterModel2.copy(String.valueOf(filterBean.getId()), Boolean.TRUE, Float.valueOf(f), filterModel2.filterLocalPath, C0SYF.LJII(filterBean, C2268221DjV.LIZ().LJJZZI().LJI().LJIIL()), filterBean.getResId(), filterBean.getEnName(), filterModel2.editFilterName, slotUUID));
                    return;
                }
                filterModel2.setFilter(C0SYF.LJII(filterBean, C2268221DjV.LIZ().LJJZZI().LJI().LJIIL()));
                filterModel2.setEditFilterId(String.valueOf(filterBean.getId()));
                String enName = filterBean.getEnName();
                if (enName != null) {
                    filterModel2.setEditFilterLabel(enName);
                }
                filterModel2.setSelectedFilterResId(filterBean.getResId());
                if (filterModel2.getEditFilterId() != null) {
                    z = true;
                }
                filterModel2.setEditedWithLightingFilter(Boolean.valueOf(z));
                filterModel2.setFilterIntensity(Float.valueOf(f));
                filterModel2.setSlotId(slotUUID);
                return;
            }
            if (CreationModelRefactor.LIZ()) {
                FilterModel filterModelLJIIIZ2 = FilterExtKt.LJIIIZ(filterBean, f);
                filterModelLJIIIZ = filterModelLJIIIZ2.copy(filterModelLJIIIZ2.editFilterId, filterModelLJIIIZ2.editedWithLightingFilter, filterModelLJIIIZ2.filterIntensity, filterModelLJIIIZ2.filterLocalPath, filterModelLJIIIZ2.filter, filterModelLJIIIZ2.selectedFilterResId, filterModelLJIIIZ2.editFilterLabel, filterModelLJIIIZ2.editFilterName, slotUUID);
            } else {
                filterModelLJIIIZ = FilterExtKt.LJIIIZ(filterBean, f);
                filterModelLJIIIZ.setSlotId(slotUUID);
            }
            pack.getData().addFilter(filterModelLJIIIZ);
            return;
        }
        Ik(pack, filterBean, f);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final void Uy(InterfaceC741680SwN pack, FilterBean filterBean, long j, boolean z) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(pack, "pack");
        C718060RzN c718060RzN = C718060RzN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id: ");
        if (filterBean != null) {
            numValueOf = Integer.valueOf(filterBean.getId());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1G59.LJII(c718060RzN, "setCurFilter", StringBuilderCache.release(sb));
        if (getState().LJI == FilterApplyMode.SEPARATE) {
            String strI0 = I0();
            if (strI0 == null) {
                strI0 = pack.getEditor().LJIIJ().LJJLIIIIJ().LJJIJIIJI();
            }
            FilterBean filterBeanE0 = E0(pack, strI0);
            if (filterBean != null && !Intrinsics.areEqual(filterBean, filterBeanE0)) {
                W0(pack, filterBean, j, z, Boolean.FALSE);
                return;
            }
            return;
        }
        if (filterBean == null || Intrinsics.areEqual(filterBean, O0(pack))) {
            return;
        }
        W0(pack, filterBean, j, z, Boolean.FALSE);
    }

    public final void W0(InterfaceC741680SwN interfaceC741680SwN, final FilterBean filterBean, long j, boolean z, Boolean bool) {
        String str;
        final int iLJII;
        final String name;
        EffectCategoryResponse effectCategoryResponseLIZ;
        if (filterBean != null) {
            if (this.s == null) {
                iLJII = -1;
            } else {
                iLJII = C0SYF.LJII(this.s, N0().LJIIL());
            }
            final int iLJII2 = C0SYF.LJII(filterBean, N0().LJIIL());
            if (iLJII != iLJII2) {
                FilterBean filterBean2 = this.s;
                final String name2 = null;
                if (filterBean2 == null || (effectCategoryResponseLIZ = C0SYF.LIZ(filterBean2, N0().LJIIL())) == null || (name = effectCategoryResponseLIZ.getName()) == null) {
                    name = "";
                }
                EffectCategoryResponse effectCategoryResponseLIZ2 = C0SYF.LIZ(filterBean, N0().LJIIL());
                if (effectCategoryResponseLIZ2 != null) {
                    name2 = effectCategoryResponseLIZ2.getName();
                }
                setState(new Function1<C1367840lad, C1367840lad>() { // from class: com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterUIComponent$setCurrentIndicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ C1367840lad invoke(C1367840lad c1367840lad) {
                        String name3;
                        boolean z2;
                        C692300Qyv c692300QyvY6;
                        int iOe;
                        C1367840lad setState = c1367840lad;
                        Intrinsics.checkNotNullParameter(setState, "$this$setState");
                        FilterBean filterBean3 = setState.LIZIZ;
                        String str2 = "";
                        if (filterBean3 == null || (name3 = filterBean3.getName()) == null) {
                            name3 = "";
                        }
                        C1367860laf c1367860laf = new C1367860laf(name3, name);
                        String name4 = filterBean.getName();
                        if (name4 != null) {
                            str2 = name4;
                        }
                        C1367860laf c1367860laf2 = new C1367860laf(str2, name2);
                        int iDc = 0;
                        if (iLJII < iLJII2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        InfiniFilterUIComponent infiniFilterUIComponent = this;
                        C0SPH c0sphD0 = infiniFilterUIComponent.D0();
                        if (c0sphD0 != null && (c692300QyvY6 = c0sphD0.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
                            int iIntValue = ((InfiniBusinessRootApi) infiniFilterUIComponent.o.getValue(infiniFilterUIComponent, InfiniFilterUIComponent.N[11])).getRootSize().getSecond().intValue();
                            C0SPH c0sphD02 = infiniFilterUIComponent.D0();
                            if (c0sphD02 != null) {
                                iOe = c0sphD02.Oe();
                            } else {
                                iOe = 0;
                            }
                            int i = iIntValue - iOe;
                            C0SPH c0sphD03 = infiniFilterUIComponent.D0();
                            if (c0sphD03 != null) {
                                iDc = c0sphD03.dc();
                            }
                            iDc = (i - iDc) / 2;
                        }
                        return C1367840lad.LIZ(setState, null, null, null, new C1367850lae(c1367860laf, c1367860laf2, z2, iDc), null, null, null, null, null, false, 0, 0.0f, null, null, null, null, null, 131063);
                    }
                });
            }
            V0(interfaceC741680SwN, filterBean, j, z, bool);
            str = "add_filter";
        } else {
            V0(interfaceC741680SwN, null, j, z, bool);
            str = "clear_filter";
        }
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) this.i.getValue(this, N[7]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.FILTER, str, new ALambdaS860S0100000_29(this, 961), null, C425660Gfp.LIZ(getCreationData()));
        }
    }

    public final void V0(InterfaceC741680SwN pack, FilterBean filterBean, long j, boolean z, Boolean bool) {
        float fLIZLLL;
        Float filterIntensity;
        String str;
        FilterModel filterModel;
        boolean z2;
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (CreationReviewerExtKt.p(getCreationData())) {
            fLIZLLL = FilterExtKt.LJ(pack, filterBean, I0());
        } else {
            FilterModel filterModel2 = pack.getData().getFilterModel();
            if (filterModel2 != null && (filterIntensity = filterModel2.getFilterIntensity()) != null) {
                fLIZLLL = filterIntensity.floatValue();
            } else if (filterBean != null) {
                fLIZLLL = C0S6L.LIZLLL(filterBean, (C0S2Q) this.C.getValue(), (C720740S8v) this.B.getValue());
            } else {
                fLIZLLL = 0.8f;
            }
        }
        if (filterBean != null) {
            if (!CreationReviewerExtKt.p(getCreationData())) {
                if (CreationModelRefactor.LIZ()) {
                    int iLJII = C0SYF.LJII(filterBean, C2268221DjV.LIZ().LJJZZI().LJI().LJIIL());
                    filterModel = new FilterModel(String.valueOf(filterBean.getId()), Boolean.TRUE, Float.valueOf(fLIZLLL), null, iLJII, filterBean.getResId(), filterBean.getEnName(), null, null);
                } else {
                    filterModel = new FilterModel(null, null, null, null, 0, null, null, null, null);
                    filterModel.setFilter(C0SYF.LJII(filterBean, C2268221DjV.LIZ().LJJZZI().LJI().LJIIL()));
                    filterModel.setEditFilterId(String.valueOf(filterBean.getId()));
                    String enName = filterBean.getEnName();
                    if (enName != null) {
                        filterModel.setEditFilterLabel(enName);
                    }
                    filterModel.setSelectedFilterResId(filterBean.getResId());
                    if (filterModel.getEditFilterId() != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    filterModel.setEditedWithLightingFilter(Boolean.valueOf(z2));
                    filterModel.setFilterIntensity(Float.valueOf(fLIZLLL));
                }
                pack.getData().setFilterModel(filterModel);
            }
            IFoundationAVService iFoundationAVServiceLIZ = AVServiceImpl.LIZ();
            if (iFoundationAVServiceLIZ != null) {
                iFoundationAVServiceLIZ.setLastStickerId(String.valueOf(filterBean.getId()), filterBean.getResId(), 31);
            }
            InterfaceC765180TtB applicationService = C2268221DjV.LIZ().getApplicationService();
            String contentType = getCreationData().getEditReportModel().getContentType();
            String enName2 = filterBean.getEnName();
            applicationService.getClass();
            ChooseFilterEvent chooseFilterEvent = new ChooseFilterEvent();
            chooseFilterEvent.LJIJJ = contentType;
            chooseFilterEvent.LJIJJLI = "mid_page";
            chooseFilterEvent.LJIL = enName2;
            chooseFilterEvent.post();
            if (bool != null) {
                if (bool.booleanValue()) {
                    str = "slide";
                } else {
                    str = "click";
                }
                CreativeMonitorExperiment.LJFF("select_filter", C0T61.LIZJ(getCreationData()), new ALambdaS98S1200000_16(this, str, filterBean, 31));
            }
        } else {
            pack.getData().setFilterModel(null);
        }
        setState(new ALambdaS502S0200000_29(this, filterBean, 157));
        this.s = filterBean;
        if (CreationReviewerExtKt.p(getCreationData())) {
            t0(pack, filterBean, fLIZLLL);
        } else {
            X0(pack, filterBean, fLIZLLL);
        }
        this.G.setValue(Unit.INSTANCE);
        setState(new ALambdaS913S0100000_29(this, 842));
        CreativeMonitorExperiment.LJII("tool_performance_edit_filter_apply", new ALambdaS0S0210201_16(SystemClock.elapsedRealtime(), j, filterBean, fLIZLLL, z, this, 0));
    }
}
