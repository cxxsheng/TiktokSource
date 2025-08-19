package com.ss.android.ugc.aweme.tools.infini.aienhance.apply;

import X.C1G59;
import X.C500380Jd3;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C765390TtW;
import X.C767570Tx2;
import X.C768110Txu;
import X.C768130Txw;
import X.C768150Txy;
import X.InterfaceC1374430llG;
import X.InterfaceC1374460llJ;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC761440Tn9;
import X.InterfaceC764340Trp;
import X.InterfaceC768140Txx;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nlemedia.NLESurfaceFlag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.services.creative.ICreativeDebugService;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIImageRecoveryData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAiEnhanceData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.aienhance.model.AIEnhanceApplyResourceModel;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.CreativeAIEnhanceConfig;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.EnhanceBasicCommonConfig;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditor;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class AiEnhanceApplyComponent extends LogicComponent<InterfaceC1374430llG> implements InterfaceC1374430llG, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] C;
    public final MutableLiveData<Boolean> A;
    public final MutableLiveData<Boolean> B;
    public final ObjectContainer a;
    public final int b;
    public final Lazy c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final EnhanceBasicCommonConfig j;
    public PackEditor k;
    public C767570Tx2 l;

    /* renamed from: m, reason: collision with root package name */
    public String f13165m;
    public float n;
    public String o;
    public AIEnhanceApplyResourceModel p;
    public final Lazy q;
    public final String r;
    public final MutableLiveData<String> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<String> f13166t;
    public final MutableLiveData<String> u;
    public final C694510R5y<List<String>> v;
    public final C694510R5y<Integer> w;
    public final C694510R5y<Integer> x;
    public final C694510R5y<String> y;
    public final MutableLiveData<Boolean> z;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1374430llG
    public final C694510R5y Il() {
        return this.v;
    }

    @Override // X.InterfaceC1374430llG
    public final C694510R5y cq() {
        return this.w;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.r;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    @Override // X.InterfaceC1374430llG
    public final C694510R5y xB0() {
        return this.x;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, C[0]);
    }

    public final InfiniWindowsPreviewApi t0() {
        return (InfiniWindowsPreviewApi) this.h.getValue(this, C[4]);
    }

    @Override // X.InterfaceC1374430llG
    public final boolean m10() {
        return InfiniPackDataReviewerExtKt.LJJJ(t0().r5().getData());
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((ICreativeDebugService) ServiceManager.get().getService(ICreativeDebugService.class)).releaseNLERemoteEditTool();
        release();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AiEnhanceApplyComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AiEnhanceApplyComponent.class, "cropSupportDataApi", "getCropSupportDataApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/utils/CropSupportDataApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AiEnhanceApplyComponent.class, "aiEnhanceAnimationApi", "getAiEnhanceAnimationApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/animation/AiEnhanceAnimationApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AiEnhanceApplyComponent.class, "enhanceDataApi", "getEnhanceDataApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/apply/EditAiEnhanceDataApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AiEnhanceApplyComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AiEnhanceApplyComponent.class, "infiniAiEditConflictApi", "getInfiniAiEditConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        C = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.InterfaceC1374430llG
    public final void release() {
        NLEPlayerPublic nLEPlayerPublicLIZ;
        NLEPlayerPublic nLEPlayerPublicLIZ2;
        C767570Tx2 c767570Tx2 = this.l;
        if (c767570Tx2 != null && (nLEPlayerPublicLIZ2 = c767570Tx2.LIZ()) != null) {
            nLEPlayerPublicLIZ2.LLILLJJLI(NLESurfaceFlag.PREVIEW_DEFAULT);
        }
        C767570Tx2 c767570Tx22 = this.l;
        if (c767570Tx22 != null && (nLEPlayerPublicLIZ = c767570Tx22.LIZ()) != null) {
            nLEPlayerPublicLIZ.LLIL();
        }
        C767570Tx2 c767570Tx23 = this.l;
        if (c767570Tx23 != null) {
            ((NLEPlayerPublic) c767570Tx23.LIZ.LJIIIIZZ()).destroy();
        }
        this.l = null;
        this.k = null;
        this.f13165m = null;
        this.p = null;
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS835S0100000_4(this, 691));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02a3, code lost:
    
        if (r8.equals("image/jpeg") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02ac, code lost:
    
        if (r8.equals("image/jpg") != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x02ae, code lost:
    
        r9 = "jpg";
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0217, code lost:
    
        if (java.lang.Math.abs(r6 - r7) <= 10) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x026d  */
    @Override // X.InterfaceC1374430llG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String pq() {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent.pq():java.lang.String");
    }

    @Override // X.InterfaceC1374430llG
    public final void JZ(float f) {
        NLEPlayerPublic nLEPlayerPublicLIZ;
        List<Effect> list;
        INLEFilterTypeEffectsEditor iNLEFilterTypeEffectsEditorLJIIIZ;
        this.n = f;
        AIEnhanceApplyResourceModel aIEnhanceApplyResourceModel = this.p;
        if (aIEnhanceApplyResourceModel != null && (list = aIEnhanceApplyResourceModel.LIZIZ) != null) {
            for (Effect effect : list) {
                PackEditor packEditor = this.k;
                if (packEditor != null && (iNLEFilterTypeEffectsEditorLJIIIZ = packEditor.LJIIIZ()) != null) {
                    String effect_id = effect.getEffect_id();
                    String unzipPath = effect.getUnzipPath();
                    String str = this.f13165m;
                    Intrinsics.checkNotNull(str);
                    float f2 = this.n;
                    String lutFallbackTag = this.o;
                    if (lutFallbackTag == null) {
                        lutFallbackTag = AIEnhanceSwitch.LIZ().getLutFallbackTag();
                    }
                    iNLEFilterTypeEffectsEditorLJIIIZ.LJJ(effect_id, unzipPath, str, f2, lutFallbackTag);
                }
            }
        }
        C767570Tx2 c767570Tx2 = this.l;
        if (c767570Tx2 != null && (nLEPlayerPublicLIZ = c767570Tx2.LIZ()) != null) {
            nLEPlayerPublicLIZ.LLIL();
        }
        C765390TtW c765390TtW = C765390TtW.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[updateIntensityRuntime] intensity: ");
        sb.append(f);
        sb.append(" , enhanceOriginFilePath:");
        sb.append(this.f13165m);
        C1G59.LJIILIIL(c765390TtW, StringBuilderCache.release(sb));
    }

    public AiEnhanceApplyComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = 41;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 402));
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC764340Trp.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC1374460llJ.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC768140Txx.class);
        this.h = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        CreativeAIEnhanceConfig creativeAIEnhanceConfig = AIEnhanceSwitch.LIZ;
        this.j = AIEnhanceSwitch.LIZIZ(CreationReviewerExtKt.LLLZ(getCreationData()));
        this.n = r0.getDefaultStrength() / 100;
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(517));
        this.r = "AiEnhanceApplyComponent";
        this.s = new MutableLiveData<>();
        this.f13166t = new MutableLiveData<>();
        this.u = new MutableLiveData<>();
        this.v = new C694510R5y<>();
        this.w = new C694510R5y<>();
        this.x = new C694510R5y<>();
        this.y = new C694510R5y<>();
        Boolean bool = Boolean.FALSE;
        this.z = new MutableLiveData<>(bool);
        this.A = new MutableLiveData<>(bool);
        this.B = new MutableLiveData<>(bool);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    @Override // X.InterfaceC1374430llG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C50(kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$waitEffectReady$1
            if (r0 == 0) goto L82
            r6 = r9
            com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$waitEffectReady$1 r6 = (com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$waitEffectReady$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L82
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r7 = 1
            if (r0 == 0) goto L53
            if (r0 != r7) goto L88
            long r3 = r6.J$0
            kotlin.ResultKt.throwOnFailure(r1)
        L24:
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            X.0TtW r2 = X.C765390TtW.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[waitEffectReady] cost:"
            r1.append(r0)
            long r5 = r5 - r3
            r1.append(r5)
            java.lang.String r0 = " finally ready:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJI(r2, r0)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            return r0
        L53:
            kotlin.ResultKt.throwOnFailure(r1)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r8.z
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6b
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            return r0
        L6b:
            long r3 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$waitEffectReady$withTimeoutOrNull$1 r2 = new com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$waitEffectReady$withTimeoutOrNull$1
            r0 = 0
            r2.<init>(r8, r0)
            r6.J$0 = r3
            r6.label = r7
            r0 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r0, r2, r6)
            if (r1 != r5) goto L24
            return r5
        L82:
            com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$waitEffectReady$1 r6 = new com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$waitEffectReady$1
            r6.<init>(r8, r9)
            goto L12
        L88:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent.C50(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC1374430llG
    public final void dz(boolean z) {
        InfiniAiEnhanceData infiniAiEnhanceData;
        InterfaceC741680SwN interfaceC741680SwNR5 = t0().r5();
        AIImageRecoveryData recoveryData = interfaceC741680SwNR5.getData().getAiEnhanceData().getRecoveryData();
        if (recoveryData == null) {
            return;
        }
        t0().RC(InfiniWindowsPreviewApi.PackFrom.AI_ENHANCE, new ALambdaS491S0200000_18(interfaceC741680SwNR5, recoveryData, 124));
        InterfaceC732090Sgu interfaceC732090SguLJJLIIIIJ = interfaceC741680SwNR5.getEditor().LJIIJ().LJJLIIIIJ();
        interfaceC732090SguLJJLIIIIJ.LJJIIZ(recoveryData.getTransformDecoration());
        ClipGenericTemplateDecoration genericTemplateDecoration = recoveryData.getGenericTemplateDecoration();
        if (genericTemplateDecoration != null) {
            interfaceC732090SguLJJLIIIIJ.LJJIIZ(genericTemplateDecoration);
        }
        ClipTrimDecoration trimDecoration = recoveryData.getTrimDecoration();
        if (trimDecoration != null) {
            interfaceC732090SguLJJLIIIIJ.LJJIIZ(trimDecoration);
        }
        InfiniPackData data = interfaceC741680SwNR5.getData();
        if (z) {
            infiniAiEnhanceData = new InfiniAiEnhanceData(1, 0.0f, null, null, null, null, null, null);
        } else {
            infiniAiEnhanceData = new InfiniAiEnhanceData(1, -1.0f, null, null, null, null, null, null);
        }
        data.setAiEnhanceData(infiniAiEnhanceData);
        this.B.setValue(Boolean.FALSE);
        InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) this.i.getValue(this, C[5]);
        if (interfaceC761440Tn9 != null) {
            interfaceC761440Tn9.mF0(t0().r5(), InfiniAIEditConflictType.AI_ENHANCE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x0(kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$waitVEFirstFrameReady$1
            if (r0 == 0) goto L82
            r6 = r9
            com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$waitVEFirstFrameReady$1 r6 = (com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$waitVEFirstFrameReady$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L82
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r7 = 1
            if (r0 == 0) goto L53
            if (r0 != r7) goto L88
            long r3 = r6.J$0
            kotlin.ResultKt.throwOnFailure(r1)
        L24:
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            X.0TtW r2 = X.C765390TtW.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[waitVEFirstFrameReady] cost:"
            r1.append(r0)
            long r5 = r5 - r3
            r1.append(r5)
            java.lang.String r0 = " finally ready:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJI(r2, r0)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            return r0
        L53:
            kotlin.ResultKt.throwOnFailure(r1)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r8.A
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6b
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            return r0
        L6b:
            long r3 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$waitVEFirstFrameReady$withTimeoutOrNull$1 r2 = new com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$waitVEFirstFrameReady$withTimeoutOrNull$1
            r0 = 0
            r2.<init>(r8, r0)
            r6.J$0 = r3
            r6.label = r7
            r0 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r0, r2, r6)
            if (r1 != r5) goto L24
            return r5
        L82:
            com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$waitVEFirstFrameReady$1 r6 = new com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$waitVEFirstFrameReady$1
            r6.<init>(r8, r9)
            goto L12
        L88:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent.x0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s0(kotlin.coroutines.Continuation<? super java.lang.String> r15) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent.s0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC1374430llG
    public final void iL0(String path, AIEnhanceApplyResourceModel aIEnhanceApplyResourceModel) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (aIEnhanceApplyResourceModel != null) {
            this.f13165m = path;
            this.p = aIEnhanceApplyResourceModel;
        }
    }

    @Override // X.InterfaceC1374430llG
    public final Object OO(C768110Txu c768110Txu, ContinuationImpl continuationImpl) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strPq = pq();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        HashMap<String, Object> perfInfo = c768110Txu.LIZIZ;
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        perfInfo.put("get_origin_path_cost", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(safeContinuation, (Continuation<? super C768130Txw>) 403);
        ALambdaS849S0100000_18 aLambdaS849S0100000_182 = new ALambdaS849S0100000_18(safeContinuation, (Continuation<? super C768130Txw>) 404);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        HashMap<String, Object> perfInfo2 = c768110Txu.LIZIZ;
        Intrinsics.checkNotNullParameter(perfInfo2, "perfInfo");
        perfInfo2.put("wait_request_dispatch_cost", Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2));
        InterfaceC768140Txx interfaceC768140Txx = (InterfaceC768140Txx) this.g.getValue(this, C[3]);
        String creationId = getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        interfaceC768140Txx.HW0(new C768150Txy(creationId, strPq, c768110Txu.LIZIZ), new AiEnhanceApplyComponent$requestAipInternal$1(this, strPq, c768110Txu, jCurrentTimeMillis3, aLambdaS849S0100000_18, aLambdaS849S0100000_182));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return orThrow;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u0(android.graphics.Rect r9, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$getSceneCurrentFrame$1
            if (r0 == 0) goto L81
            r5 = r10
            com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$getSceneCurrentFrame$1 r5 = (com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$getSceneCurrentFrame$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L81
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r7 = 2
            r0 = 1
            r4 = 0
            if (r1 == 0) goto L3c
            if (r1 == r0) goto L30
            if (r1 != r7) goto L8f
            kotlin.ResultKt.throwOnFailure(r2)
        L26:
            if (r2 == 0) goto L87
            X.0TtW r1 = X.C765390TtW.LIZIZ
            java.lang.String r0 = "[getEditorCurrentFrame] success, second time"
            X.C1G59.LIZJ(r1, r0)
            return r2
        L30:
            java.lang.Object r9 = r5.L$1
            android.graphics.Rect r9 = (android.graphics.Rect) r9
            java.lang.Object r3 = r5.L$0
            com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent r3 = (com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent) r3
            kotlin.ResultKt.throwOnFailure(r2)
            goto L4d
        L3c:
            kotlin.ResultKt.throwOnFailure(r2)
            r5.L$0 = r8
            r5.L$1 = r9
            r5.label = r0
            java.lang.Object r0 = r8.x0(r5)
            if (r0 != r6) goto L4c
            return r6
        L4c:
            r3 = r8
        L4d:
            X.0Tx2 r0 = r3.l
            if (r0 == 0) goto L66
            com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic r0 = r0.LIZ
            com.bytedance.ies.nle.editor_jni.INLEMediaRuntime r1 = r0.LJI()
            X.0f03 r1 = (X.C1114520f03) r1
            if (r1 == 0) goto L66
            int r0 = r9.width()
            android.graphics.Bitmap r0 = r1.LJJIFFI(r0)
            if (r0 == 0) goto L66
            return r0
        L66:
            X.0TtW r1 = X.C765390TtW.LIZIZ
            java.lang.String r0 = "[getEditorCurrentFrame] error currDisplayImage is null, first time"
            X.C1G59.LJI(r1, r0)
            com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$getSceneCurrentFrame$currDisplayImageSecond$1 r2 = new com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$getSceneCurrentFrame$currDisplayImageSecond$1
            r2.<init>(r3, r9, r4)
            r5.L$0 = r4
            r5.L$1 = r4
            r5.label = r7
            r0 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r2 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r0, r2, r5)
            if (r2 != r6) goto L26
            return r6
        L81:
            com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$getSceneCurrentFrame$1 r5 = new com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$getSceneCurrentFrame$1
            r5.<init>(r8, r10)
            goto L12
        L87:
            X.0TtW r1 = X.C765390TtW.LIZIZ
            java.lang.String r0 = "[getEditorCurrentFrame] error currDisplayImage is null, second time"
            X.C1G59.LJI(r1, r0)
            return r4
        L8f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent.u0(android.graphics.Rect, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC1374430llG
    public final void kz(String originPath, Map<String, Object> perfInfo) {
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        if (AIEnhanceSwitch.LIZ().getDebugInfo() || Intrinsics.areEqual((Object) null, Boolean.TRUE)) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("originPath: ");
            sb2.append(originPath);
            sb.append(StringBuilderCache.release(sb2));
            sb.append('\n');
            sb.append("---------");
            sb.append('\n');
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("total_cost: ");
            sb3.append(perfInfo.get("total_cost"));
            sb.append(StringBuilderCache.release(sb3));
            sb.append('\n');
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("check_login_cost: ");
            sb4.append(perfInfo.get("check_login_cost"));
            sb.append(StringBuilderCache.release(sb4));
            sb.append('\n');
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("before_request_cost: ");
            sb5.append(perfInfo.get("before_request_cost"));
            sb.append(StringBuilderCache.release(sb5));
            sb.append('\n');
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("get_origin_path_cost: ");
            sb6.append(perfInfo.get("get_origin_path_cost"));
            sb.append(StringBuilderCache.release(sb6));
            sb.append('\n');
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("prepare_swipe_anim_cost: ");
            sb7.append(perfInfo.get("prepare_swipe_anim_cost"));
            sb.append(StringBuilderCache.release(sb7));
            sb.append('\n');
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("wait_request_dispatch_cost: ");
            sb8.append(perfInfo.get("wait_request_dispatch_cost"));
            sb.append(StringBuilderCache.release(sb8));
            sb.append('\n');
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("request_success_cost: ");
            sb9.append(perfInfo.get("request_success_cost"));
            sb.append(StringBuilderCache.release(sb9));
            sb.append('\n');
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("apply_resource_cost: ");
            sb10.append(perfInfo.get("apply_resource_cost"));
            sb.append(StringBuilderCache.release(sb10));
            sb.append('\n');
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("request_fail_cost: ");
            sb11.append(perfInfo.get("request_fail_cost"));
            sb.append(StringBuilderCache.release(sb11));
            sb.append('\n');
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("invoke_request_method_cost: ");
            sb12.append(perfInfo.get("invoke_request_method_cost"));
            sb.append(StringBuilderCache.release(sb12));
            sb.append('\n');
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("compile_replace_track_cost: ");
            sb13.append(perfInfo.get("compile_replace_track_cost"));
            sb.append(StringBuilderCache.release(sb13));
            sb.append('\n');
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("start_swipe_anim_cost: ");
            sb14.append(perfInfo.get("start_swipe_anim_cost"));
            sb.append(StringBuilderCache.release(sb14));
            sb.append('\n');
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append("wait_effect_cost: ");
            sb15.append(perfInfo.get("wait_effect_cost"));
            sb.append(StringBuilderCache.release(sb15));
            sb.append('\n');
            Iterator<T> it = perfInfo.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (StringsKt__StringsKt.contains((CharSequence) entry.getKey(), (CharSequence) "node", true) || StringsKt__StringsKt.contains((CharSequence) entry.getKey(), (CharSequence) "net", true) || StringsKt__StringsKt.contains((CharSequence) entry.getKey(), (CharSequence) "download_effect", true)) {
                    StringBuilder sb16 = StringBuilderCache.get();
                    sb16.append((String) entry.getKey());
                    sb16.append(": ");
                    sb16.append(entry.getValue());
                    sb.append(StringBuilderCache.release(sb16));
                    sb.append('\n');
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.u.setValue(string);
            C765390TtW c765390TtW = C765390TtW.LIZIZ;
            StringBuilder sb17 = StringBuilderCache.get();
            sb17.append("[setApplyPerfInfo] costInfo: ");
            sb17.append(string);
            ToolsLogUtil.i(c765390TtW, StringBuilderCache.release(sb17));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02d1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02d6  */
    @Override // X.InterfaceC1374430llG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mR0(java.lang.String r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instructions count: 923
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent.mR0(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // X.InterfaceC1374430llG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H61(android.view.SurfaceView r9, android.graphics.Rect r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent.H61(android.view.SurfaceView, android.graphics.Rect, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0183 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0184  */
    @Override // X.InterfaceC1374430llG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object kE(android.graphics.Rect r12, java.lang.String r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent.kE(android.graphics.Rect, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
