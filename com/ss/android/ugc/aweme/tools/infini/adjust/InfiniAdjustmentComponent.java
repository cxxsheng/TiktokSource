package com.ss.android.ugc.aweme.tools.infini.adjust;

import X.AbstractC1368080lb1;
import X.AbstractC2274651Dts;
import X.C0GDR;
import X.C0K3F;
import X.C0R62;
import X.C0SPH;
import X.C1367660laL;
import X.C1367960lap;
import X.C1368100lb3;
import X.C1368150lb8;
import X.C1368180lbB;
import X.C1369130lci;
import X.C1369140lcj;
import X.C1369150lck;
import X.C1370690lfE;
import X.C2268221DjV;
import X.C425660Gfp;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C712910Rr4;
import X.C759160TjT;
import X.InterfaceC1369110lcg;
import X.InterfaceC1386040m3z;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC428000Gjb;
import X.InterfaceC680210QfQ;
import X.InterfaceC731710SgI;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import Y.AObjectS289S0100000_29;
import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.nle.editor_jni.NLEBranch;
import com.bytedance.ies.nle.editor_jni.NLECommit;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.payload.EnableDynamicPayloadAdjust;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.SlotAdjustment;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParams;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterApplyMode;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterSeparateApplicationBtnFunction;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import defpackage.b2;
import defpackage.c2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS98S0110000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class InfiniAdjustmentComponent extends UISlotComponent<InterfaceC1369110lcg, InfiniAdjustmentScene, C1367960lap, C1368100lb3> implements InterfaceC1369110lcg, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] K;
    public final Lazy A;
    public final Function0<C1367960lap> B;
    public final Function0<C1368100lb3> C;
    public AbstractC1368080lb1 D;
    public float E;
    public InterfaceC428000Gjb F;
    public InterfaceC1386040m3z G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public float f13127J;
    public final ObjectContainer a;
    public final Lazy b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680150QfK i;
    public AdjustmentData j;
    public AdjustmentData k;
    public AdjustmentData l;

    /* renamed from: m, reason: collision with root package name */
    public List<AdjustmentData> f13128m;
    public List<SlotAdjustment> n;
    public List<SlotAdjustment> o;
    public String p;
    public String q;
    public final MutableLiveData<Boolean> r;
    public final MutableLiveData<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f13129t;
    public InterfaceC741680SwN u;
    public InterfaceC741680SwN v;
    public String w;
    public boolean x;
    public c2 y;
    public FilterApplyMode z;

    @Override // com.bytedance.als.ui.UIStateComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniAdjustmentComponent";
    }

    @Override // X.InterfaceC1369110lcg
    public final String Nz() {
        return this.q;
    }

    @Override // X.InterfaceC1369110lcg
    public final MutableLiveData SN() {
        return this.s;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1367960lap> getDefaultStates() {
        return this.B;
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
    public final Function0<C1368100lb3> getSceneActions() {
        return this.C;
    }

    @Override // X.InterfaceC1369110lcg
    public final MutableLiveData nh0() {
        return this.f13129t;
    }

    public final void cE() {
        InterfaceC1386040m3z interfaceC1386040m3z = this.G;
        if (interfaceC1386040m3z != null) {
            interfaceC1386040m3z.dismiss();
        }
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        super.hide();
        cE();
    }

    public final C0SPH B0() {
        return (C0SPH) this.e.getValue(this, K[2]);
    }

    public final InfiniFilterApi E0() {
        return (InfiniFilterApi) this.d.getValue(this, K[1]);
    }

    public final Keva F0() {
        return (Keva) this.b.getValue();
    }

    public final InfiniWindowsPreviewApi N0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, K[0]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.g.getValue(this, K[4]);
    }

    public final String D0() {
        String str = this.w;
        if (str == null) {
            return N0().r5().getEditor().LJIIJ().LJJLIIIIJ().LJJIJIIJI();
        }
        return str;
    }

    public final boolean b1() {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        InterfaceC741680SwN interfaceC741680SwN = this.u;
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
            return slideGenericTemplateModel.getUseGenericTemplate();
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C1368180lbB.LIZIZ = false;
        C2268221DjV.LIZ().LJJZZI().LJI().LJIJJ();
    }

    @Override // X.InterfaceC1369110lcg
    public final boolean qo0() {
        List<SlotAdjustment> slotAdjustment;
        InfiniPackData data;
        List<SlotAdjustment> list = this.n;
        InterfaceC741680SwN interfaceC741680SwN = this.u;
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null) {
            slotAdjustment = data.getSlotAdjustment();
        } else {
            slotAdjustment = null;
        }
        return !Intrinsics.areEqual(list, slotAdjustment);
    }

    public final boolean t0() {
        if (!Intrinsics.areEqual(this.y, C1369130lci.LIZ) && !Intrinsics.areEqual(this.y, C1369150lck.LIZ)) {
            return false;
        }
        return true;
    }

    public final void A0() {
        if (!(!((ArrayList) C1368180lbB.LIZ).isEmpty())) {
            setState(AFLambdaS387S0000000_29.get$arr$(ReportExperiment.MASK_REPORT));
        }
        C1368180lbB.LIZ((C0GDR) this.A.getValue(), new ALambdaS913S0100000_29(this, 605), new ALambdaS913S0100000_29(this, 606));
    }

    public final boolean P0() {
        Boolean boolValueOf;
        InfiniPackData data;
        if (k9()) {
            InterfaceC741680SwN interfaceC741680SwN = this.u;
            if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null) {
                boolValueOf = Boolean.valueOf(InfiniPackDataReviewerExtKt.LJJJJI(data));
            } else {
                boolValueOf = null;
            }
            if (C759160TjT.LIZLLL(boolValueOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean k9() {
        Boolean boolValueOf;
        InfiniPackData data;
        PackEditorRuntime editor;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        CreationData creationData = getCreationData();
        InterfaceC741680SwN interfaceC741680SwN = this.u;
        boolean z = false;
        if (interfaceC741680SwN != null && (editor = interfaceC741680SwN.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null && iNLEMainTrackEditorRuntimeLJIIJ.getClipCount() > 1) {
            z = true;
        }
        InterfaceC741680SwN interfaceC741680SwN2 = this.u;
        if (interfaceC741680SwN2 != null && (data = interfaceC741680SwN2.getData()) != null) {
            boolValueOf = Boolean.valueOf(InfiniPackDataReviewerExtKt.LJJJJLL(data));
        } else {
            boolValueOf = null;
        }
        return CreationReviewerExtKt.LLJJL(creationData, z, boolValueOf);
    }

    public final void pause() {
        C692300Qyv c692300QyvY6;
        C0SPH c0sphB0 = B0();
        if (c0sphB0 != null && (c692300QyvY6 = c0sphB0.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
            N0().mj(C1370690lfE.LIZIZ);
        }
    }

    @Override // X.InterfaceC1369110lcg
    public final boolean vQ() {
        int i = F0().getInt("ADJUSTMENT_TAG", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAdjustmentTag: showTimes:");
        sb.append(i);
        C1368180lbB.LIZIZ(StringBuilderCache.release(sb));
        if (i >= 2) {
            return false;
        }
        F0().storeInt("ADJUSTMENT_TAG", i + 1);
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAdjustmentComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAdjustmentComponent.class, "filterApi", "getFilterApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAdjustmentComponent.class, "advEditorApi", "getAdvEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniAdjustmentComponent.class, "imageTemplateApi", "getImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniAdjustmentComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniAdjustmentComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniAdjustmentComponent.class, "project", "getProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl7);
        K = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public final void T0() {
        List<SlotAdjustment> arrayList;
        String uuid;
        NLECommit nLECommitLIZLLL;
        InfiniPackData data;
        List<SlotAdjustment> slotAdjustment;
        InterfaceC741680SwN interfaceC741680SwN = this.u;
        if (interfaceC741680SwN == null || (data = interfaceC741680SwN.getData()) == null || (slotAdjustment = data.getSlotAdjustment()) == null || (arrayList = C1368150lb8.LIZ(slotAdjustment)) == null) {
            arrayList = new ArrayList<>();
        }
        this.n = arrayList;
        Q0(this.u);
        N0().r5().getEditor().LIZ.LIZJ();
        NLEBranch nLEBranchLJII = N0().r5().getEditor().LIZ.LJII();
        if (nLEBranchLJII != null && (nLECommitLIZLLL = nLEBranchLJII.LIZLLL()) != null) {
            uuid = nLECommitLIZLLL.getUUID();
        } else {
            uuid = null;
        }
        this.q = uuid;
    }

    public final void Z0() {
        PackEditorRuntime editor;
        INLEFilterTypeEffectsEditorRuntime iNLEFilterTypeEffectsEditorRuntimeLJIIIZ;
        PackEditorRuntime editor2;
        IAdjustmentEditor iAdjustmentEditorLIZJ;
        PackEditorRuntime editor3;
        IAdjustmentEditor iAdjustmentEditorLIZJ2;
        if (CreationReviewerExtKt.LLJJJJLIIL(getCreationData())) {
            if (t0()) {
                InterfaceC741680SwN interfaceC741680SwN = this.u;
                if (interfaceC741680SwN != null && (editor3 = interfaceC741680SwN.getEditor()) != null && (iAdjustmentEditorLIZJ2 = editor3.LIZJ()) != null) {
                    iAdjustmentEditorLIZJ2.LJLL(D0(), !this.x);
                    return;
                }
                return;
            }
            InterfaceC741680SwN interfaceC741680SwN2 = this.u;
            if (interfaceC741680SwN2 == null || (editor2 = interfaceC741680SwN2.getEditor()) == null || (iAdjustmentEditorLIZJ = editor2.LIZJ()) == null) {
                return;
            }
            iAdjustmentEditorLIZJ.LJJJJLI(!this.x);
            return;
        }
        InterfaceC741680SwN interfaceC741680SwN3 = this.u;
        if (interfaceC741680SwN3 == null || (editor = interfaceC741680SwN3.getEditor()) == null || (iNLEFilterTypeEffectsEditorRuntimeLJIIIZ = editor.LJIIIZ()) == null) {
            return;
        }
        iNLEFilterTypeEffectsEditorRuntimeLJIIIZ.LLJI(!this.x);
    }

    public final void x0() {
        if (((Boolean) EnableDynamicPayloadAdjust.LIZ.getValue()).booleanValue()) {
            if (N0().Yh().getValue() != null) {
                Long value = N0().Yh().getValue();
                if (value != null && value.longValue() == 0) {
                    return;
                }
            } else {
                return;
            }
        }
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) this.h.getValue(this, K[5]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.FILTER, "adjustment_changed", new ALambdaS860S0100000_29(this, 789), null, C425660Gfp.LIZ(getCreationData()));
        }
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y<TaskStatus> c694510R5yFZ0;
        C692300Qyv c692300QyvY6;
        LiveData<Boolean> liveDataLIZLLL;
        super.onCreate();
        N0().Yh().observe(this, new C0K3F(new ALambdaS913S0100000_29(this, 608)));
        N0().Ec().observe(this, new C0K3F(new ALambdaS913S0100000_29(this, 609)));
        N0().L40().observe(this, new C0K3F(new ALambdaS913S0100000_29(this, 610)));
        InfiniFilterApi infiniFilterApiE0 = E0();
        if (infiniFilterApiE0 != null && (liveDataLIZLLL = infiniFilterApiE0.LIZLLL()) != null) {
            liveDataLIZLLL.observe(this, new C0K3F(new ALambdaS913S0100000_29(this, 611)));
        }
        C0SPH c0sphB0 = B0();
        if (c0sphB0 != null && (c692300QyvY6 = c0sphB0.Y6()) != null) {
            c692300QyvY6.observe(this, new AObjectS289S0100000_29(this, 27));
        }
        InterfaceC731710SgI interfaceC731710SgI = (InterfaceC731710SgI) this.f.getValue(this, K[3]);
        if (interfaceC731710SgI != null && (c694510R5yFZ0 = interfaceC731710SgI.FZ0()) != null) {
            c694510R5yFZ0.observe(this, new AObjectS289S0100000_29(this, 28));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u0() {
        /*
            r6 = this;
            boolean r0 = r6.t0()
            r5 = 0
            r3 = 0
            if (r0 == 0) goto L7d
            java.lang.String r0 = r6.D0()
            if (r0 == 0) goto L57
            X.0SwN r0 = r6.u
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            if (r0 == 0) goto L54
            java.util.List r0 = r0.getSlotAdjustment()
            if (r0 == 0) goto L54
            java.util.Iterator r4 = r0.iterator()
        L22:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L7b
            java.lang.Object r2 = r4.next()
            r0 = r2
            com.ss.android.ugc.aweme.shortvideo.infini.SlotAdjustment r0 = (com.ss.android.ugc.aweme.shortvideo.infini.SlotAdjustment) r0
            java.lang.String r1 = r0.getSlotId()
            java.lang.String r0 = r6.D0()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L22
        L3d:
            com.ss.android.ugc.aweme.shortvideo.infini.SlotAdjustment r2 = (com.ss.android.ugc.aweme.shortvideo.infini.SlotAdjustment) r2
            if (r2 == 0) goto L54
            java.util.List r1 = r2.getAdjustmentDataList()
            if (r1 == 0) goto L54
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L62
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L62
        L54:
            r3 = 1
        L55:
            r3 = r3 ^ 1
        L57:
            kotlin.jvm.internal.ALambdaS37S0010000_29 r1 = new kotlin.jvm.internal.ALambdaS37S0010000_29
            r0 = 9
            r1.<init>(r3, r0)
            r6.setState(r1)
            return
        L62:
            java.util.Iterator r1 = r1.iterator()
        L66:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L54
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData) r0
            float r0 = r0.getIntensity()
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto L55
            goto L66
        L7b:
            r2 = 0
            goto L3d
        L7d:
            X.0SwN r0 = r6.u
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            if (r0 == 0) goto L9a
            java.util.List r1 = r0.getSlotAdjustment()
            if (r1 == 0) goto L9a
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto La8
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto La8
        L9a:
            r3 = 1
        L9b:
            r2 = r3 ^ 1
            kotlin.jvm.internal.ALambdaS37S0010000_29 r1 = new kotlin.jvm.internal.ALambdaS37S0010000_29
            r0 = 9
            r1.<init>(r2, r0)
            r6.setState(r1)
            return
        La8:
            java.util.Iterator r2 = r1.iterator()
        Lac:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.shortvideo.infini.SlotAdjustment r0 = (com.ss.android.ugc.aweme.shortvideo.infini.SlotAdjustment) r0
            java.util.List r1 = r0.getAdjustmentDataList()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto Lca
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lca
            goto Lac
        Lca:
            java.util.Iterator r1 = r1.iterator()
        Lce:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData) r0
            float r0 = r0.getIntensity()
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto L9b
            goto Lce
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentComponent.u0():void");
    }

    public final void W0(C1367660laL c1367660laL) {
        setState(new ALambdaS913S0100000_29(c1367660laL, 616));
    }

    public final void U0(AdjustmentData adjustmentData) {
        this.j = adjustmentData;
        setState(new ALambdaS502S0200000_29(this, adjustmentData, 103));
        this.k = adjustmentData;
        this.v = this.u;
        pause();
    }

    public final void a1(boolean z) {
        this.j = null;
        AdjustmentData adjustmentData = this.k;
        if (adjustmentData != null) {
            setState(new ALambdaS98S0110000_29(z, adjustmentData, 4));
        }
    }

    @Override // X.InterfaceC1369110lcg
    public final void Nw0(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        V0(true);
        if (t0()) {
            W0(I0(FilterApplyMode.SEPARATE));
        } else {
            W0(I0(FilterApplyMode.ALL));
        }
    }

    public final boolean X0(InfiniFilterSeparateApplicationBtnFunction infiniFilterSeparateApplicationBtnFunction) {
        int i = C0R62.LIZ[infiniFilterSeparateApplicationBtnFunction.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return k9();
            }
            throw new NoWhenBranchMatchedException();
        }
        CreationData creationData = getCreationData();
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return CreationReviewerExtKt.s(creationData);
    }

    @Override // X.InterfaceC1369110lcg
    public final void S41(InterfaceC741680SwN interfaceC741680SwN) {
        PackEditorRuntime editor;
        INLEFilterTypeEffectsEditorRuntime iNLEFilterTypeEffectsEditorRuntimeLJIIIZ;
        InfiniPackData data;
        List<SlotAdjustment> slotAdjustment;
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (slotAdjustment = data.getSlotAdjustment()) != null) {
            Iterator<T> it = slotAdjustment.iterator();
            while (it.hasNext()) {
                Iterator<T> it2 = ((SlotAdjustment) it.next()).getAdjustmentDataList().iterator();
                while (it2.hasNext()) {
                    ((AdjustmentData) it2.next()).setIntensity(0.0f);
                }
            }
        }
        InterfaceC741680SwN interfaceC741680SwN2 = this.u;
        if (interfaceC741680SwN2 != null && (editor = interfaceC741680SwN2.getEditor()) != null && (iNLEFilterTypeEffectsEditorRuntimeLJIIIZ = editor.LJIIIZ()) != null) {
            iNLEFilterTypeEffectsEditorRuntimeLJIIIZ.LLIIL();
        }
    }

    public static void Q0(InterfaceC741680SwN interfaceC741680SwN) {
        String uuid;
        List<SlotAdjustment> slotAdjustment;
        InfiniPackData data;
        List<SlotAdjustment> slotAdjustment2;
        String name;
        InfiniPackData data2;
        InfiniPackData data3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("printPackDataAdjustment 给 pack: ");
        if (interfaceC741680SwN != null && (data3 = interfaceC741680SwN.getData()) != null) {
            uuid = data3.getUuid();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        sb.append(' ');
        if (interfaceC741680SwN != null && (data2 = interfaceC741680SwN.getData()) != null) {
            slotAdjustment = data2.getSlotAdjustment();
        } else {
            slotAdjustment = null;
        }
        sb.append(slotAdjustment);
        sb.append(' ');
        sb.append(Log.getStackTraceString(new Throwable()));
        C1368180lbB.LIZIZ(StringBuilderCache.release(sb));
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (slotAdjustment2 = data.getSlotAdjustment()) != null) {
            for (SlotAdjustment slotAdjustment3 : slotAdjustment2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("printPackDataAdjustment slotId: ");
                sb2.append(slotAdjustment3.getSlotId());
                C1368180lbB.LIZIZ(StringBuilderCache.release(sb2));
                for (AdjustmentData adjustmentData : slotAdjustment3.getAdjustmentDataList()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("printPackDataAdjustment: ");
                    FilterBean filterBean = adjustmentData.getFilterBean();
                    if (filterBean != null) {
                        name = filterBean.getName();
                    } else {
                        name = null;
                    }
                    sb3.append(name);
                    sb3.append(' ');
                    sb3.append(adjustmentData.getIntensity());
                    C1368180lbB.LIZIZ(StringBuilderCache.release(sb3));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1367660laL I0(com.ss.android.ugc.aweme.tools.infini.filter.FilterApplyMode r12) {
        /*
            r11 = this;
            com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterSeparateApplicationBtnFunction r9 = X.C1367930lam.LIZJ(r12)
            boolean r5 = r11.X0(r9)
            android.app.Activity r4 = X.C2274291DtI.LJ(r11)
            X.0SwN r2 = r11.u
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int[] r1 = X.C1367920lal.LIZ
            int r0 = r9.ordinal()
            r1 = r1[r0]
            r0 = 1
            r3 = 0
            if (r1 == r0) goto L87
            r0 = 2
            if (r1 != r0) goto L98
            if (r2 == 0) goto L85
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r2.getData()
            if (r0 == 0) goto L85
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJJJI(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L37:
            boolean r0 = X.C759160TjT.LIZLLL(r0)
            if (r0 == 0) goto L82
            java.lang.String r8 = " 已分段应用"
        L3f:
            X.0SwN r0 = r11.u
            if (r0 == 0) goto L80
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            if (r0 == 0) goto L80
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJJJI(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L51:
            boolean r0 = X.C759160TjT.LIZLLL(r0)
            int r6 = X.C1367930lam.LIZ(r9, r0)
            int r7 = X.C1367930lam.LIZIZ(r9)
            boolean r0 = r11.X0(r9)
            if (r0 != 0) goto L7e
            com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi r0 = r11.E0()
            if (r0 == 0) goto L71
            boolean r0 = r0.k9()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
        L71:
            boolean r0 = X.C098S.LIZ(r3)
            if (r0 == 0) goto L7e
            r10 = 1
        L78:
            X.0laL r4 = new X.0laL
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r4
        L7e:
            r10 = 0
            goto L78
        L80:
            r0 = r3
            goto L51
        L82:
            java.lang.String r8 = " 分段应用"
            goto L3f
        L85:
            r0 = r3
            goto L37
        L87:
            android.content.res.Resources r2 = r4.getResources()
            r1 = 2131821355(0x7f11032b, float:1.927545E38)
            java.lang.String r0 = "应用到全片"
            java.lang.CharSequence r8 = r2.getText(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            goto L3f
        L98:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentComponent.I0(com.ss.android.ugc.aweme.tools.infini.filter.FilterApplyMode):X.0laL");
    }

    public final void s0(EventMapBuilder eventMapBuilder) {
        boolean zAreEqual;
        C692300Qyv c692300QyvY6;
        C0SPH c0sphB0 = B0();
        if (c0sphB0 != null && (c692300QyvY6 = c0sphB0.Y6()) != null) {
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
            eventMapBuilder.appendParam("is_segmented_edit", Intrinsics.areEqual(this.y, C1369150lck.LIZ) ? 1 : 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V0(boolean r12) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentComponent.V0(boolean):void");
    }

    public final void O0(AdjustmentData adjustmentData, Throwable th) {
        String name;
        StringBuilder sb = StringBuilderCache.get();
        FilterBean filterBean = adjustmentData.getFilterBean();
        if (filterBean != null) {
            name = filterBean.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(" download failed: ");
        sb.append(th);
        C1368180lbB.LIZIZ(StringBuilderCache.release(sb));
        adjustmentData.setState(FilterState.FILTER_STATE_DOWNLOAD_FAILED);
        setState(new ALambdaS913S0100000_29(adjustmentData, 614));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAdjustmentComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(612));
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniFilterApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.f13128m = CollectionsKt__CollectionsKt.emptyList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        Boolean bool = Boolean.FALSE;
        this.r = new MutableLiveData<>(bool);
        this.s = new MutableLiveData<>(bool);
        this.f13129t = new MutableLiveData<>(bool);
        this.y = C1369140lcj.LIZ;
        this.z = FilterApplyMode.ALL;
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(611));
        this.B = AFLambdaS327S0000000_29.get$arr$(610);
        this.C = new ALambdaS860S0100000_29(this, 792);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    @Override // X.InterfaceC1369110lcg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void HA(boolean r7, com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi.ShowPanelFrom r8) {
        /*
            r6 = this;
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            if (r7 == 0) goto La
            r6.show()
        La:
            kotlin.jvm.internal.ALambdaS37S0010000_29 r1 = new kotlin.jvm.internal.ALambdaS37S0010000_29
            r0 = 11
            r1.<init>(r7, r0)
            r6.setState(r1)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r6.r
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            r1.setValue(r0)
            java.lang.String r3 = "clip_edit_page"
            java.lang.String r5 = "video_edit_page"
            r4 = 1
            if (r7 == 0) goto L9f
            X.0laL r1 = new X.0laL
            r0 = 62
            r1.<init>(r0)
            r6.W0(r1)
            com.bytedance.keva.Keva r2 = r6.F0()
            java.lang.String r1 = "ADJUSTMENT_TAG"
            r0 = 2
            r2.storeInt(r1, r0)
            r6.pause()
            boolean r0 = r6.t0()
            if (r0 == 0) goto L44
            r6.T0()
        L44:
            com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData r0 = r6.j
            r2 = 0
            if (r0 == 0) goto L9d
            float r0 = r0.getIntensity()
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
        L51:
            r0 = 0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L7a
            X.0SwN r0 = r6.u
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            if (r0 == 0) goto L9b
            java.lang.String r1 = r0.getUuid()
        L66:
            X.0SwN r0 = r6.v
            if (r0 == 0) goto L74
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            if (r0 == 0) goto L74
            java.lang.String r2 = r0.getUuid()
        L74:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 != 0) goto L7d
        L7a:
            r6.a1(r4)
        L7d:
            r6.A0()
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r2 = r6.getCreationData()
            boolean r0 = r6.t0()
            if (r0 != 0) goto L8b
            r3 = r5
        L8b:
            c2 r1 = r6.y
            X.0lci r0 = X.C1369130lci.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r1 = r0 ^ 1
            java.lang.String r0 = "调节"
            com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt.LJJIII(r2, r0, r3, r1)
            return
        L9b:
            r1 = r2
            goto L66
        L9d:
            r1 = r2
            goto L51
        L9f:
            r6.cE()
            r6.pause()
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r2 = r6.getCreationData()
            boolean r0 = r6.t0()
            if (r0 != 0) goto Lb0
            r3 = r5
        Lb0:
            c2 r1 = r6.y
            X.0lci r0 = X.C1369130lci.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r1 = r0 ^ 1
            java.lang.String r0 = "滤镜"
            com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt.LJJIII(r2, r0, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.adjust.InfiniAdjustmentComponent.HA(boolean, com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi$ShowPanelFrom):void");
    }

    @Override // X.InterfaceC1369110lcg
    public final void T91(InterfaceC741680SwN interfaceC741680SwN, AdjustmentData adjustment) {
        String name;
        Integer numValueOf;
        InfiniPackData data;
        List<SlotAdjustment> slotAdjustment;
        PackEditorRuntime editor;
        Intrinsics.checkNotNullParameter(adjustment, "adjustment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addToPackIfNeeded 添加 ");
        FilterBean filterBean = adjustment.getFilterBean();
        IAdjustmentEditor iAdjustmentEditorLIZJ = null;
        if (filterBean != null) {
            name = filterBean.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(' ');
        FilterBean filterBean2 = adjustment.getFilterBean();
        if (filterBean2 != null) {
            numValueOf = Integer.valueOf(filterBean2.getId());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append(adjustment.getIntensity());
        C1368180lbB.LIZIZ(StringBuilderCache.release(sb));
        if (interfaceC741680SwN != null && (editor = interfaceC741680SwN.getEditor()) != null) {
            iAdjustmentEditorLIZJ = editor.LIZJ();
        }
        List<InterfaceC732090Sgu> listLLJ = N0().r5().getEditor().LJIIJ().LLJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLJ, 10));
        Iterator<T> it = listLLJ.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC732090Sgu) it.next()).LJJIJIIJI());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (slotAdjustment = data.getSlotAdjustment()) != null) {
                C1368150lb8.LIZIZ(slotAdjustment, str, adjustment);
            }
        }
        C712910Rr4 c712910Rr4LIZIZ = b2.LIZIZ(adjustment.getFilterBean(), adjustment.getIntensity());
        if (c712910Rr4LIZIZ != null && iAdjustmentEditorLIZJ != null) {
            iAdjustmentEditorLIZJ.LLILLL(arrayList, c712910Rr4LIZIZ);
        }
        Q0(interfaceC741680SwN);
    }

    public final void z0(InterfaceC741680SwN interfaceC741680SwN, AdjustmentData adjustmentData) {
        boolean z;
        String str;
        Object next;
        List<AdjustmentData> adjustmentDataList;
        if (CreationReviewerExtKt.LLJJJJLIIL(getCreationData()) && this.z == FilterApplyMode.SEPARATE) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String strLJJIJIIJI = N0().r5().getEditor().LJIIJ().LJJLIIIIJ().LJJIJIIJI();
            Iterator<T> it = interfaceC741680SwN.getData().getSlotAdjustment().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((SlotAdjustment) next).getSlotId(), strLJJIJIIJI)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SlotAdjustment slotAdjustment = (SlotAdjustment) next;
            if (slotAdjustment != null && (adjustmentDataList = slotAdjustment.getAdjustmentDataList()) != null) {
                Iterator<T> it2 = adjustmentDataList.iterator();
                while (it2.hasNext()) {
                    ((AdjustmentData) it2.next()).setIntensity(0.0f);
                }
            }
            interfaceC741680SwN.getEditor().LIZJ().LJIL(strLJJIJIIJI);
        } else {
            if (CreationReviewerExtKt.LLJJJJLIIL(getCreationData())) {
                Iterator<T> it3 = interfaceC741680SwN.getData().getSlotAdjustment().iterator();
                while (it3.hasNext()) {
                    Iterator<T> it4 = ((SlotAdjustment) it3.next()).getAdjustmentDataList().iterator();
                    while (it4.hasNext()) {
                        ((AdjustmentData) it4.next()).setIntensity(0.0f);
                    }
                }
                interfaceC741680SwN.getEditor().LIZJ().LJJJ();
            } else {
                S41(interfaceC741680SwN);
            }
            W0(I0(FilterApplyMode.ALL));
        }
        a1(true);
        U0(adjustmentData);
        V0(false);
        u0();
        x0();
        if (t0()) {
            this.s.setValue(Boolean.TRUE);
        }
        CreationData creationData = getCreationData();
        if (t0()) {
            str = "clip_edit_page";
        } else {
            str = "video_edit_page";
        }
        AdvancedEditMobHelperKt.LJIILL(creationData, str, !Intrinsics.areEqual(this.y, C1369130lci.LIZ));
    }

    @Override // X.InterfaceC1369110lcg
    public final void iH(InterfaceC741680SwN interfaceC741680SwN, AdjustmentData adjustment, boolean z) {
        boolean z2;
        PackEditorRuntime editor;
        INLEFilterTypeEffectsEditorRuntime iNLEFilterTypeEffectsEditorRuntimeLJIIIZ;
        InfiniPackData data;
        List<SlotAdjustment> slotAdjustment;
        Intrinsics.checkNotNullParameter(adjustment, "adjustment");
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (slotAdjustment = data.getSlotAdjustment()) != null) {
            C1368150lb8.LIZIZ(slotAdjustment, interfaceC741680SwN.getData().getUuid(), adjustment);
        }
        FilterBean filterBean = adjustment.getFilterBean();
        float intensity = adjustment.getIntensity();
        if (!z && !b1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        FilterParams filterParamsLIZ = b2.LIZ(filterBean, z2, intensity);
        if (interfaceC741680SwN != null && (editor = interfaceC741680SwN.getEditor()) != null && (iNLEFilterTypeEffectsEditorRuntimeLJIIIZ = editor.LJIIIZ()) != null) {
            iNLEFilterTypeEffectsEditorRuntimeLJIIIZ.LLILL(filterParamsLIZ);
        }
        Q0(interfaceC741680SwN);
    }
}
