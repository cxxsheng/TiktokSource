package com.ss.android.ugc.aweme.tools.infini.filter.feature.logic;

import X.C0SMM;
import X.C0SPH;
import X.C1367950lao;
import X.C1370690lfE;
import X.C2274291DtI;
import X.C512760Jx1;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C712910Rr4;
import X.InterfaceC1369110lcg;
import X.InterfaceC1369120lch;
import X.InterfaceC1369210lcq;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import Y.AObjectS289S0100000_29;
import android.content.res.Resources;
import androidx.lifecycle.LiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEBranch;
import com.bytedance.ies.nle.editor_jni.NLECommit;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterPanelCloseFunction;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.android.editor.core.listener.ActionType;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class FilterAdvanceComponent extends LogicComponent<InterfaceC1369210lcq> implements InterfaceC1882870yzK, InterfaceC1369210lcq, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public String h;
    public List<C712910Rr4> i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "FilterAdvanceComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InfiniWindowsPreviewApi A0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, j[1]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.b.getValue(this, j[0]);
    }

    public final InterfaceC1369110lcg t0() {
        return (InterfaceC1369110lcg) this.g.getValue(this, j[5]);
    }

    public final C0SPH u0() {
        return (C0SPH) this.f.getValue(this, j[4]);
    }

    public final InterfaceC1369120lch z0() {
        return (InterfaceC1369120lch) this.e.getValue(this, j[3]);
    }

    @Override // X.InterfaceC1369210lcq
    public final void Bb0() {
        boolean zAreEqual;
        C692300Qyv c692300QyvY6;
        C0SPH c0sphU0 = u0();
        if (c0sphU0 != null && (c692300QyvY6 = c0sphU0.Y6()) != null) {
            zAreEqual = Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (CreationReviewerExtKt.p(getCreationData()) && zAreEqual) {
            A0().mj(C1370690lfE.LIZIZ);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C692300Qyv c692300QyvY6;
        LiveData<Boolean> liveDataLIZLLL;
        super.onCreate();
        InterfaceC1369120lch interfaceC1369120lchZ0 = z0();
        if (interfaceC1369120lchZ0 != null && (liveDataLIZLLL = interfaceC1369120lchZ0.LIZLLL()) != null) {
            liveDataLIZLLL.observe(this, new C512760Jx1(new ALambdaS913S0100000_29(this, 850)));
        }
        C0SPH c0sphU0 = u0();
        if (c0sphU0 != null && (c692300QyvY6 = c0sphU0.Y6()) != null) {
            c692300QyvY6.observe(this, new AObjectS289S0100000_29(this, 42));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FilterAdvanceComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FilterAdvanceComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FilterAdvanceComponent.class, "dataBindingApi", "getDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FilterAdvanceComponent.class, "filterUIApi", "getFilterUIApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/ui/FilterUIApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FilterAdvanceComponent.class, "advEditorApi", "getAdvEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(FilterAdvanceComponent.class, "adjustmentApi", "getAdjustmentApi()Lcom/ss/android/ugc/aweme/tools/infini/adjust/InfiniAdjustmentApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final InfiniFilterPanelCloseFunction x0() {
        InfiniFilterApi.ShowPanelFrom showPanelFromLJJLIIIJLJLI;
        C692300Qyv c692300QyvY6;
        InterfaceC1369120lch interfaceC1369120lchZ0 = z0();
        if (interfaceC1369120lchZ0 == null || (showPanelFromLJJLIIIJLJLI = interfaceC1369120lchZ0.LJJLIIIJLJLI()) == null) {
            showPanelFromLJJLIIIJLJLI = InfiniFilterApi.ShowPanelFrom.EDIT_PAGE;
        }
        int i = C1367950lao.LIZIZ[showPanelFromLJJLIIIJLJLI.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return InfiniFilterPanelCloseFunction.CLOSE_FILTER_PANEL_ONLY;
            }
            throw new NoWhenBranchMatchedException();
        }
        C0SPH c0sphU0 = u0();
        if (c0sphU0 != null && (c692300QyvY6 = c0sphU0.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
            return InfiniFilterPanelCloseFunction.CLOSE_SEPARATE_APPLICATION_PAGE;
        }
        return InfiniFilterPanelCloseFunction.CLOSE_FILTER_PANEL_ONLY;
    }

    @Override // X.InterfaceC1369210lcq
    public final void LLLIIIL() {
        boolean z;
        boolean z2;
        CreativeMonitorExperiment.LJII("save_filter", new ALambdaS913S0100000_29(this, 849));
        int i = C1367950lao.LIZ[x0().ordinal()];
        if (i != 1) {
            if (i == 2) {
                A0().rV("filterPanel", false);
                C0SPH c0sphU0 = u0();
                if (c0sphU0 != null) {
                    c0sphU0.YS0(false);
                }
                A0().rV("filterPanel", true);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        List<C712910Rr4> listLJJIIJZLJL = A0().r5().getEditor().LJIIIIZZ().LJJIIJZLJL();
        if (this.i.size() == listLJJIIJZLJL.size() && this.i.containsAll(listLJJIIJZLJL)) {
            z = false;
        } else {
            z = true;
        }
        InterfaceC1369110lcg interfaceC1369110lcgT0 = t0();
        if (interfaceC1369110lcgT0 != null && interfaceC1369110lcgT0.qo0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && z) {
            A0().r5().getEditor().LJIIZILJ().LJLZ(null, null, ActionType.SAVE_FILTER_ADJUSTMENT.getNameId());
        } else {
            InterfaceC1369110lcg interfaceC1369110lcgT02 = t0();
            if (interfaceC1369110lcgT02 != null && interfaceC1369110lcgT02.qo0()) {
                A0().r5().getEditor().LJIIZILJ().LJLZ(null, null, ActionType.SAVE_ADJUSTMENT.getNameId());
            } else if (z) {
                A0().r5().getEditor().LJIIZILJ().LJLZ(null, null, ActionType.SAVE_FILTER.getNameId());
            }
        }
        InterfaceC1369120lch interfaceC1369120lchZ0 = z0();
        if (interfaceC1369120lchZ0 == null) {
            return;
        }
        interfaceC1369120lchZ0.hidePanel();
    }

    @Override // X.InterfaceC1369210lcq
    public final int Rh() throws Resources.NotFoundException {
        int iDip2Px;
        int iDip2Px2;
        int iDip2Px3;
        C0SPH c0sphU0 = u0();
        if (c0sphU0 == null) {
            return 0;
        }
        int iOe = c0sphU0.Oe() + c0sphU0.dc();
        try {
            iDip2Px = C2274291DtI.LJ(this).getResources().getDimensionPixelSize(R.dimen.__res_0x7f0700ea);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.fi.fea.log1.FilterAdvanceComponent", "gtarbotaremar2fofilpan", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            iDip2Px = (int) UIUtils.dip2Px(48.0f);
        }
        try {
            iDip2Px2 = C2274291DtI.LJ(this).getResources().getDimensionPixelSize(R.dimen.__res_0x7f0700ed);
        } catch (Resources.NotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.fi.fea.log1.FilterAdvanceComponent", "gtarbotaremar2fofilpan", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            iDip2Px2 = (int) UIUtils.dip2Px(20.0f);
        }
        try {
            iDip2Px3 = C2274291DtI.LJ(this).getResources().getDimensionPixelSize(R.dimen.__res_0x7f0700eb);
        } catch (Resources.NotFoundException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.fi.fea.log1.FilterAdvanceComponent", "gtarbotaremar2fofilpan", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            iDip2Px3 = (int) UIUtils.dip2Px(54.0f);
        }
        int i = ((iOe - iDip2Px) - iDip2Px2) - iDip2Px3;
        int iDip2Px4 = ((int) UIUtils.dip2Px(227.0f)) + iDip2Px2;
        if (i > ((int) UIUtils.dip2Px(2.0f)) + iDip2Px4) {
            return c0sphU0.Oe() + c0sphU0.dc();
        }
        return c0sphU0.Oe() + c0sphU0.dc() + (iDip2Px4 - i) + ((int) UIUtils.dip2Px(2.0f));
    }

    @Override // X.InterfaceC1369210lcq
    public final void onCancel() {
        String uuid;
        NLECommit nLECommitLIZLLL;
        CreativeMonitorExperiment.LJII("cancel_filter", new ALambdaS896S0100000_12(this, 1051));
        int i = C1367950lao.LIZ[x0().ordinal()];
        if (i != 1) {
            if (i == 2) {
                A0().rV("filterPanel", false);
                C0SPH c0sphU0 = u0();
                if (c0sphU0 != null) {
                    c0sphU0.YS0(true);
                }
                A0().rV("filterPanel", true);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC741680SwN interfaceC741680SwNR5 = A0().r5();
        NLEBranch nLEBranchLJII = interfaceC741680SwNR5.getEditor().LIZ.LJII();
        if (nLEBranchLJII != null && (nLECommitLIZLLL = nLEBranchLJII.LIZLLL()) != null) {
            uuid = nLECommitLIZLLL.getUUID();
        } else {
            uuid = null;
        }
        if (StringExtKt.isNotNullOrEmpty(this.h) && !Intrinsics.areEqual(uuid, this.h)) {
            interfaceC741680SwNR5.getEditor().LIZ.LJIIJ(this.h);
            C680150QfK c680150QfK = this.d;
            KProperty<?>[] kPropertyArr = j;
            ((C0SMM) c680150QfK.getValue(this, kPropertyArr[2])).vY(interfaceC741680SwNR5, "filter_exit", DataBindingBizType.TYPE_FILTER);
            InterfaceC1369110lcg interfaceC1369110lcgT0 = t0();
            if (interfaceC1369110lcgT0 != null && interfaceC1369110lcgT0.qo0()) {
                ((C0SMM) this.d.getValue(this, kPropertyArr[2])).vY(interfaceC741680SwNR5, "filter_exit", DataBindingBizType.TYPE_ADJUSTMENT);
            }
        }
        InterfaceC1369120lch interfaceC1369120lchZ0 = z0();
        if (interfaceC1369120lchZ0 == null) {
            return;
        }
        interfaceC1369120lchZ0.hidePanel();
    }

    public FilterAdvanceComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZ(diContainer, C0SMM.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC1369120lch.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC1369110lcg.class);
        this.i = CollectionsKt__CollectionsKt.emptyList();
    }

    public final void s0(EventMapBuilder eventMapBuilder) {
        boolean zAreEqual;
        InfiniFilterApi.ShowPanelFrom showPanelFromLJJLIIIJLJLI;
        C692300Qyv c692300QyvY6;
        C0SPH c0sphU0 = u0();
        int i = 0;
        if (c0sphU0 != null && (c692300QyvY6 = c0sphU0.Y6()) != null) {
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
            InterfaceC1369120lch interfaceC1369120lchZ0 = z0();
            if (interfaceC1369120lchZ0 != null) {
                showPanelFromLJJLIIIJLJLI = interfaceC1369120lchZ0.LJJLIIIJLJLI();
            } else {
                showPanelFromLJJLIIIJLJLI = null;
            }
            if (showPanelFromLJJLIIIJLJLI == InfiniFilterApi.ShowPanelFrom.EDIT_PAGE) {
                i = 1;
            }
            eventMapBuilder.appendParam("is_segmented_edit", i);
        }
    }
}
