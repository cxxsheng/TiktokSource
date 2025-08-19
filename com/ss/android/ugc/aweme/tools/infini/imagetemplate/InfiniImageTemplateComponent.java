package com.ss.android.ugc.aweme.tools.infini.imagetemplate;

import X.AbstractC2274651Dts;
import X.C08VT;
import X.C0SMM;
import X.C0SPM;
import X.C0U02;
import X.C0U05;
import X.C0U81;
import X.C0UCH;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2311131FRs;
import X.C512840Jx9;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C729760Sd9;
import X.C731840SgV;
import X.C734810SlI;
import X.C759160TjT;
import X.InterfaceC1882870yzK;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC677140QaT;
import X.InterfaceC731710SgI;
import X.InterfaceC740260Su5;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.InfiniImageTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniImageTemplateComponent extends UIGroupLogicComponent<InterfaceC731710SgI> implements InterfaceC731710SgI, InterfaceC677140QaT, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] H;
    public final MutableLiveData A;
    public final int B;
    public String C;
    public String D;
    public final Map<InterfaceC741680SwN, Boolean> E;
    public final Lazy F;
    public final Lazy G;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, C0U05> f13392m;
    public final C680150QfK n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public AbstractC2274651Dts s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13393t;
    public final String u;
    public final Lazy v;
    public final C694510R5y<ArrayList<String>> w;
    public final Lazy x;
    public final Lazy y;
    public final MutableLiveData<Boolean> z;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.B;
    }

    @Override // X.InterfaceC731710SgI
    public final C694510R5y ER0() {
        return this.w;
    }

    @Override // X.InterfaceC677140QaT
    public final InfiniWindowsPreviewApi.SwitchBuz LLLIIL() {
        return InfiniWindowsPreviewApi.SwitchBuz.IMAGE_TEMPLE;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.u;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC731710SgI
    public final void cancel() {
        this.z.setValue(Boolean.FALSE);
    }

    public final InterfaceC756950Tfu D0() {
        return (InterfaceC756950Tfu) this.l.getValue(this, H[2]);
    }

    public final C0U02 E0() {
        return (C0U02) this.x.getValue();
    }

    public final InfiniWindowsPreviewApi F0() {
        return (InfiniWindowsPreviewApi) this.j.getValue(this, H[0]);
    }

    @Override // X.InterfaceC731710SgI
    public final void LJIILL() {
        C0U02 c0u02E0 = E0();
        if (c0u02E0 != null) {
            c0u02E0.LJIILL();
        }
    }

    @Override // X.InterfaceC731710SgI
    public final void LJJIFFI() {
        C0U02 c0u02E0 = E0();
        if (c0u02E0 != null) {
            c0u02E0.LJJIFFI();
        }
    }

    @Override // X.InterfaceC731710SgI
    public final boolean U() {
        C0U02 c0u02E0 = E0();
        if (c0u02E0 != null) {
            return c0u02E0.U();
        }
        return false;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.k.getValue(this, H[1]);
    }

    @Override // X.InterfaceC677140QaT
    public final InfiniWindowsPreviewApi.SwitchToModel x() {
        if (D0().LJJIJIIJIL()) {
            return InfiniWindowsPreviewApi.SwitchToModel.ASYNC;
        }
        return InfiniWindowsPreviewApi.SwitchToModel.SYNC;
    }

    @Override // X.InterfaceC731710SgI
    public final C694510R5y<TaskStatus> FZ0() {
        C694510R5y<TaskStatus> c694510R5yEO;
        InterfaceC740260Su5 interfaceC740260Su5 = (InterfaceC740260Su5) this.r.getValue(this, H[7]);
        if (interfaceC740260Su5 == null || (c694510R5yEO = interfaceC740260Su5.eO()) == null) {
            return (C694510R5y) this.v.getValue();
        }
        return c694510R5yEO;
    }

    @Override // X.InterfaceC731710SgI
    public final int getMarginTop() {
        C734810SlI c734810SlIXr;
        C0U02 c0u02E0 = E0();
        if (c0u02E0 != null && (c734810SlIXr = c0u02E0.Xr()) != null) {
            return c734810SlIXr.LJFF;
        }
        return 0;
    }

    @Override // X.InterfaceC731710SgI
    public final Float getOffsetX() {
        C734810SlI c734810SlIXr;
        C0U02 c0u02E0 = E0();
        if (c0u02E0 != null && (c734810SlIXr = c0u02E0.Xr()) != null) {
            return Float.valueOf(c734810SlIXr.LIZ);
        }
        return null;
    }

    @Override // X.InterfaceC731710SgI
    public final Float getScale() {
        float fFloatValue;
        Float scale;
        C0U02 c0u02E0 = E0();
        if (c0u02E0 != null && (scale = c0u02E0.getScale()) != null) {
            fFloatValue = scale.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        return Float.valueOf(fFloatValue);
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        INLEPlayer iNLEPlayerLIZLLL;
        super.onDestroy();
        InfiniMultiNLEHelper infiniMultiNLEHelperLJIL = F0().r5().LJIL();
        if (infiniMultiNLEHelperLJIL != null && (iNLEPlayerLIZLLL = infiniMultiNLEHelperLJIL.LIZLLL()) != null) {
            iNLEPlayerLIZLLL.L0((INLEListenerCommon) this.F.getValue());
        }
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        InfiniMultiNLEHelper infiniMultiNLEHelperLJIL = F0().r5().LJIL();
        if (infiniMultiNLEHelperLJIL != null) {
            INLEPlayer iNLEPlayerLIZLLL = infiniMultiNLEHelperLJIL.LIZLLL();
            if (iNLEPlayerLIZLLL != null) {
                iNLEPlayerLIZLLL.L0((INLEListenerCommon) this.F.getValue());
            }
            INLEPlayer iNLEPlayerLIZLLL2 = infiniMultiNLEHelperLJIL.LIZLLL();
            if (iNLEPlayerLIZLLL2 != null) {
                iNLEPlayerLIZLLL2.P0((INLEListenerCommon) this.F.getValue());
            }
        }
        ((InterfaceC429780GmT) this.n.getValue(this, H[3])).h80().LIZIZ((InterfaceC429660GmH) this.G.getValue());
        F0().Yh().observe(this, new C512840Jx9(new ALambdaS902S0100000_18(this, 679)));
        F0().GF().observe(this, new C08VT() { // from class: X.0U04
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C0U07 c0u07 = (C0U07) obj;
                if (!this.a.f13392m.isEmpty()) {
                    Object value = null;
                    Object key = null;
                    for (Map.Entry entry : ((LinkedHashMap) this.a.f13392m).entrySet()) {
                        if (((C0U05) entry.getValue()).LIZJ && c0u07.LJIIIIZZ() >= ((C0U05) entry.getValue()).LIZ && c0u07.LJIIIIZZ() < ((C0U05) entry.getValue()).LIZIZ) {
                            key = entry.getKey();
                            value = entry.getValue();
                        }
                    }
                    C0U05 c0u05 = (C0U05) value;
                    if (c0u05 != null) {
                        InfiniImageTemplateComponent infiniImageTemplateComponent = this.a;
                        CreativeMonitorExperiment.LJII("tools_perf_template_refresh_fps", new ALambdaS491S0200000_18(c0u05, c0u07, 237));
                        TypeIntrinsics.asMutableMap(infiniImageTemplateComponent.f13392m).remove(key);
                    }
                }
            }
        });
        F0().GI0(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniImageTemplateComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniImageTemplateComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniImageTemplateComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniImageTemplateComponent.class, "activityEventDispatchApi", "getActivityEventDispatchApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniImageTemplateComponent.class, "infiniThumpApi", "getInfiniThumpApi()Lcom/ss/android/ugc/aweme/tools/infini/thumb/InfiniThumbsApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniImageTemplateComponent.class, "infiniProgressBarApi", "getInfiniProgressBarApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniImageTemplateComponent.class, "dataBindingApi", "getDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniImageTemplateComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        H = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        Boolean boolValueOf;
        Set<String> set;
        super.onResume();
        if (Intrinsics.areEqual(this.A.getValue(), Boolean.TRUE)) {
            C680160QfL c680160QfL = this.o;
            KProperty<?>[] kPropertyArr = H;
            C0UCH c0uch = (C0UCH) c680160QfL.getValue(this, kPropertyArr[4]);
            if (c0uch != null) {
                c0uch.mZ("multi_templace_replace", true, true);
            }
            InfiniProgressBarApi infiniProgressBarApi = (InfiniProgressBarApi) this.p.getValue(this, kPropertyArr[5]);
            if (infiniProgressBarApi != null) {
                infiniProgressBarApi.hide();
            }
        }
        if (this.f13393t) {
            C0SPM c0spm = (C0SPM) F0().WL().getValue();
            if (c0spm != null && (set = c0spm.LIZIZ) != null) {
                boolValueOf = Boolean.valueOf(set.contains("INFINI_TEMPLATE_FOCUS"));
            } else {
                boolValueOf = null;
            }
            boolean zLIZLLL = C759160TjT.LIZLLL(boolValueOf);
            if (zLIZLLL) {
                F0().rV("INFINI_TEMPLATE_FOCUS", false);
            }
            F0().j70(F0().r5(), false, true, true, false, false, null, InfiniWindowsPreviewApi.PackFrom.INFINI_MULTI_PIXEL_TEMPLATE_REPLACE_IMAGE);
            if (zLIZLLL) {
                F0().rV("INFINI_TEMPLATE_FOCUS", true);
            }
            this.f13393t = false;
        }
        VideoEditPageMobHelper.LIZ = C2268221DjV.LIZ().LJJIIJ().LJJJI(null, getCreationData());
    }

    @Override // X.InterfaceC731710SgI
    public void onTemplatesApplyEvent(ArrayList<String> templateIds) {
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
        this.w.LJI(templateIds);
    }

    @Override // X.InterfaceC731710SgI
    public final void Nb1(C729760Sd9 mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        show();
        C0U02 c0u02E0 = E0();
        if (c0u02E0 != null) {
            c0u02E0.jl0(mobParams);
        }
        this.z.setValue(Boolean.TRUE);
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        this.s = childComponentsContainer;
        C2274291DtI.LIZIZ(childComponentsContainer, true, new ALambdaS902S0100000_18(this, 677), 1);
        AlsDSLKt.LIZIZ(childComponentsContainer, new ALambdaS902S0100000_18(childComponentsContainer, 678));
    }

    @Override // X.InterfaceC731710SgI
    public final void Ge(GenericTemplate genericTemplate, InterfaceC741680SwN interfaceC741680SwN) {
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        C0U02 c0u02E0 = E0();
        if (c0u02E0 != null) {
            c0u02E0.Ge(genericTemplate, interfaceC741680SwN);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniImageTemplateComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene, diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = C680170QfM.LIZ(this.b, InfiniWindowsPreviewApi.class);
        this.k = C680170QfM.LIZ(this.b, CreationData.class);
        this.l = C680170QfM.LIZ(this.b, InterfaceC756950Tfu.class);
        this.f13392m = new LinkedHashMap();
        this.n = C680170QfM.LIZ(this.b, InterfaceC429780GmT.class);
        this.o = C680170QfM.LIZIZ(this.b, C0UCH.class);
        this.p = C680170QfM.LIZIZ(this.b, InfiniProgressBarApi.class);
        this.q = C680170QfM.LIZIZ(this.b, C0SMM.class);
        this.r = C680170QfM.LIZIZ(this.b, InterfaceC740260Su5.class);
        this.u = "InfiniImageTemplateComponent";
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(636));
        new C694510R5y();
        this.w = new C694510R5y<>();
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 702));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS543S0200000_18(diContainer, this, 68));
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(Boolean.FALSE);
        this.z = mutableLiveData;
        this.A = mutableLiveData;
        this.B = R.layout.__res_0x7f0d2e28;
        this.E = new LinkedHashMap();
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 703));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 701));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    @Override // X.InterfaceC731710SgI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V2(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "stickerUuid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "packUuid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5.D = r6
            r5.C = r7
            X.0Tfu r0 = r5.D0()
            java.util.List r0 = r0.LJJIJLIJ()
            java.util.Iterator r2 = r0.iterator()
        L1a:
            boolean r0 = r2.hasNext()
            r4 = 0
            if (r0 == 0) goto L96
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0SwN r0 = (X.InterfaceC741680SwN) r0
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            java.lang.String r0 = r0.getUuid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L1a
        L36:
            X.0SwN r1 = (X.InterfaceC741680SwN) r1
            if (r1 == 0) goto L93
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r1.getData()
            if (r0 == 0) goto L93
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r0.getEditPageEffectData()
            if (r0 == 0) goto L93
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r3 = r0.getSlideGenericTemplateModel()
            if (r3 == 0) goto L94
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r3.getEffect()
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.toGenericTemplate(r0)
            if (r0 == 0) goto L5e
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r0.getGenericTemplateModel()
            if (r0 != 0) goto L6a
        L5e:
            java.lang.String r1 = r3.getGenericTemplateStr()
        L62:
            java.lang.Class<com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel> r0 = com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = (com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel) r0
        L6a:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r2 = r5.getCreationData()
            java.lang.String r1 = r0.getTemplate_id()
            if (r3 == 0) goto L78
            java.lang.String r4 = r3.getCategoryName()
        L78:
            java.lang.String r0 = r0.getTitle()
            com.ss.android.ugc.aweme.note.NoteMobUtils.LJ(r2, r1, r4, r0)
            com.ss.android.ugc.aweme.tools.infini.imagetemplate.album.InfinPixelTemplateReplaceEnterAlbumAction r2 = new com.ss.android.ugc.aweme.tools.infini.imagetemplate.album.InfinPixelTemplateReplaceEnterAlbumAction
            android.app.Activity r1 = X.C2274291DtI.LJ(r5)
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.getCreationData()
            r2.<init>(r1, r0)
            r2.LIZ()
            r0 = 1
            r5.f13393t = r0
            return
        L93:
            r3 = r4
        L94:
            r1 = r4
            goto L62
        L96:
            r1 = r4
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.imagetemplate.InfiniImageTemplateComponent.V2(java.lang.String, java.lang.String):void");
    }

    @Override // X.InterfaceC731710SgI
    public final void HF0(BaseSticker baseSticker, boolean z) {
        String uuid;
        String uuid2;
        Effect effect;
        int size;
        boolean z2;
        int i;
        SlideGenericTemplateModel slideGenericTemplateModel;
        if (InfiniPackDataReviewerExtKt.LJJIJIL(F0().r5().getData())) {
            if (z) {
                C2311131FRs.LIZIZ(getCreationData(), "note_drag_image_template");
                if (baseSticker == null || (uuid2 = baseSticker.k) == null) {
                    uuid2 = F0().r5().getData().getUuid();
                }
                if (((LinkedHashMap) this.f13392m).get(uuid2) != null) {
                    Object obj = ((LinkedHashMap) this.f13392m).get(uuid2);
                    Intrinsics.checkNotNull(obj);
                    this.f13392m.put(uuid2, C0U05.LIZ((C0U05) obj, System.currentTimeMillis(), 0L, false, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
                    return;
                }
                InfiniEditEffectData editPageEffectData = F0().r5().getData().getEditPageEffectData();
                String template_id = null;
                if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
                    effect = slideGenericTemplateModel.getEffect();
                } else {
                    effect = null;
                }
                if (!(effect instanceof GenericTemplate)) {
                    return;
                }
                GenericTemplate genericTemplate = (GenericTemplate) effect;
                CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
                if (genericTemplateModel != null) {
                    template_id = genericTemplateModel.getTemplate_id();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<PixelRequireMaterial> listLJIILL = ExtensionKt.LJIILL(genericTemplate.getGenericTemplateModel());
                if (listLJIILL != null) {
                    size = ((ArrayList) listLJIILL).size();
                } else {
                    size = 1;
                }
                List<PixelRequireMaterial> listLJIILL2 = ExtensionKt.LJIILL(genericTemplate.getGenericTemplateModel());
                if (listLJIILL2 != null && ((ArrayList) listLJIILL2).size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zLIZ = C0U81.LIZ(effect);
                if (baseSticker != null && baseSticker.LJJLI() != 29) {
                    if (C731840SgV.LIZ(baseSticker)) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                } else {
                    i = 2;
                }
                this.f13392m.put(uuid2, new C0U05(jCurrentTimeMillis, template_id, size, z2, zLIZ, i, 22));
                return;
            }
            AVPerformanceMonitor.LJIL("note_drag_image_template");
            if (baseSticker == null || (uuid = baseSticker.k) == null) {
                uuid = F0().r5().getData().getUuid();
            }
            C0U05 c0u05 = (C0U05) ((LinkedHashMap) this.f13392m).get(uuid);
            if (c0u05 == null) {
                return;
            }
            this.f13392m.put(uuid, C0U05.LIZ(c0u05, 0L, System.currentTimeMillis(), true, 505));
        }
    }
}
