package com.ss.android.ugc.aweme.tools.infini.applytemplate.async;

import X.C0GQE;
import X.C0GYJ;
import X.C0U7G;
import X.C1748690vUu;
import X.C416920GGh;
import X.C418330GLs;
import X.C418870GNu;
import X.C425040Gep;
import X.C425060Ger;
import X.C428420GkH;
import X.C428460GkL;
import X.C428480GkN;
import X.C428490GkO;
import X.C545170LJo;
import X.C635802Th;
import X.C680150QfK;
import X.C680170QfM;
import X.C761040TmV;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC417940GKf;
import X.InterfaceC418790GNm;
import X.InterfaceC419010GOi;
import X.InterfaceC425450GfU;
import X.InterfaceC428450GkK;
import X.InterfaceC680210QfQ;
import X.InterfaceC740260Su5;
import Y.AObjectS282S0100000_9;
import Y.AObserverS241S0100000_9;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.INPPreprocessAIGCCallback;
import com.bytedance.creationkit.jni.NPAIGCRequestInfo;
import com.bytedance.creationkit.jni.NPAIGCSlotInfo;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.ies.nle.editor_jni.NELMappingAIType;
import com.bytedance.ies.nle.editor_jni.NLEPreprocessResource;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.pixelplastic.aigc.AigcRetryState;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateCacheGcc;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateInfoGCC;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateUpdatePackInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.template.ToolsAigcPortraitTemplateUpdateClip;
import com.ss.android.ugc.aweme.template.ToolsNonPortraitAigcTemplateFollowApplyWhenAigcFail;
import com.ss.android.ugc.aweme.template.ToolsProcessTemplateHideLoadingWhenSwitch;
import com.ss.android.ugc.aweme.toolbar.AILivePhotoEditToolbarExperiment;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.logic.AigcAsyncTemplateAIProcessCache;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.logic.AigcAsyncTemplateConsumeDurationLogic;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.logic.AigcAsyncTemplateDraftLogic;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt;
import com.ss.android.ugc.aweme.tools.infini.livephoto.AIGCLivePhotoLoadingState;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticAigcInfo;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class AigcTemplateAsyncComponent extends LogicComponent<InterfaceC428450GkK> implements InterfaceC680210QfQ, InterfaceC428450GkK, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final AObjectS282S0100000_9 e;
    public final AigcTemplateAsyncComponent f;
    public final Lazy g;
    public boolean h;
    public final AObserverS241S0100000_9 i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13174m;
    public Function1<? super Boolean, Unit> n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1 s;

    /* renamed from: t, reason: collision with root package name */
    public String f13175t;
    public C0GQE u;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "AigcTemplateAsyncComponent";
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InterfaceC417940GKf A0() {
        return (InterfaceC417940GKf) this.b.getValue(this, v[0]);
    }

    @Override // X.InterfaceC428450GkK
    public final InterfaceC418790GNm LS() {
        return (InterfaceC418790GNm) this.r.getValue();
    }

    @Override // X.InterfaceC428450GkK
    public final boolean Oc() {
        return ((AigcAsyncTemplateDraftLogic) this.f13174m.getValue()).LIZLLL();
    }

    @Override // X.InterfaceC428450GkK
    public final boolean T60() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, v[2]);
    }

    public final C428420GkH x0() {
        return (C428420GkH) this.l.getValue();
    }

    public final List<C0GQE> z0() {
        return (List) this.o.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AigcTemplateAsyncComponent.class, "unifyAIGCEditLoadingApi", "getUnifyAIGCEditLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AigcTemplateAsyncComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AigcTemplateAsyncComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((InterfaceC740260Su5) this.c.getValue(this, v[1])).eO().LIZ(this.e);
        z0().clear();
        ((Map) this.p.getValue()).clear();
        AigcAsyncTemplateAIProcessCache aigcAsyncTemplateAIProcessCache = (AigcAsyncTemplateAIProcessCache) this.q.getValue();
        if (aigcAsyncTemplateAIProcessCache != null) {
            ((ConcurrentHashMap) aigcAsyncTemplateAIProcessCache.LIZ.getValue()).clear();
        }
        if (this.i != null && this.a.LIZLLL(C0U7G.class)) {
            whenReadyOrThrowInternal(this.a, C0U7G.class, new ALambdaS893S0100000_9(this, 769));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        long jLongValue;
        PixelPlasticAigcInfo pixelPlasticAigcInfo;
        Long templateConsumeDuration;
        super.onResume();
        String strLIZLLL = ToolsUtilKt.LIZLLL(getCreationData());
        if (!this.h && C1748690vUu.LIZ(strLIZLLL) && !getCreationData().fromDraft()) {
            AigcAsyncTemplateConsumeDurationLogic aigcAsyncTemplateConsumeDurationLogic = (AigcAsyncTemplateConsumeDurationLogic) this.k.getValue();
            PixelPlasticModel pixelPlasticModel = getCreationData().getPixelPlasticModel();
            if (pixelPlasticModel != null && (pixelPlasticAigcInfo = pixelPlasticModel.getPixelPlasticAigcInfo()) != null && (templateConsumeDuration = pixelPlasticAigcInfo.getTemplateConsumeDuration()) != null) {
                jLongValue = templateConsumeDuration.longValue();
            } else {
                jLongValue = -1;
            }
            aigcAsyncTemplateConsumeDurationLogic.getClass();
            if (C1748690vUu.LIZ(strLIZLLL) && jLongValue > 0) {
                ((ConcurrentHashMap) aigcAsyncTemplateConsumeDurationLogic.LIZ.getValue()).put(strLIZLLL, Long.valueOf(jLongValue));
            }
            this.f13175t = strLIZLLL;
            E0(strLIZLLL);
            this.h = true;
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        AigcTemplateInfoGCC aigcTemplateInfo;
        super.onCreate();
        ((InterfaceC740260Su5) this.c.getValue(this, v[1])).eO().observe(this, this.e);
        C428490GkO c428490GkO = (C428490GkO) this.j.getValue();
        c428490GkO.getClass();
        if (!((Boolean) ToolsAigcPortraitTemplateUpdateClip.LIZ.getValue()).booleanValue()) {
            ToolsUtilKt.LJI("registerTemplateForAIPortraitTemplate tools_aigc_portrait_template_update_clip = false");
        } else {
            CreationData creationData = c428490GkO.LIZ();
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            PixelPlasticAigcInfo pixelPlasticAigcInfoLJFF = ToolsUtilKt.LJFF(creationData);
            if ((pixelPlasticAigcInfoLJFF != null && pixelPlasticAigcInfoLJFF.getAigcPortraitTemplate()) || c428490GkO.LIZ().fromDraft()) {
                C761040TmV.LIZ = (Map) c428490GkO.g.getValue();
                Object objLJII = c428490GkO.a.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                ((InterfaceC419010GOi) objLJII).IE0(C0U7G.class, new ALambdaS893S0100000_9(c428490GkO, 772));
            }
        }
        ((Boolean) this.g.getValue()).booleanValue();
        if (getCreationData().fromDraft()) {
            C428420GkH c428420GkHX0 = x0();
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) c428420GkHX0.LIZIZ.getEditorData().getPackData());
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (aigcTemplateInfo = slideGenericTemplateModel.getAigcTemplateInfo()) != null) {
                List<AigcTemplateCacheGcc> aigcCache = aigcTemplateInfo.getAigcCache();
                if (aigcCache != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : aigcCache) {
                        AigcTemplateCacheGcc aigcTemplateCacheGcc = (AigcTemplateCacheGcc) obj;
                        if (C1748690vUu.LIZIZ(aigcTemplateCacheGcc.getAigcCacheList()) && C1748690vUu.LIZ(aigcTemplateCacheGcc.getTemplateId())) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        AigcTemplateCacheGcc aigcTemplateCacheGcc2 = (AigcTemplateCacheGcc) it.next();
                        List<AigcItem> aigcCacheList = aigcTemplateCacheGcc2.getAigcCacheList();
                        if (aigcCacheList != null) {
                            for (AigcItem aigcItem : aigcCacheList) {
                                if (aigcItem != null) {
                                    String templateId = aigcTemplateCacheGcc2.getTemplateId();
                                    if (templateId == null) {
                                        templateId = "";
                                    }
                                    C425040Gep.LIZ(templateId, aigcItem);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("recoverCacheFromDraft aigc cache: ");
                                    sb.append(aigcTemplateCacheGcc2.getTemplateId());
                                    sb.append(' ');
                                    sb.append(aigcItem);
                                    ToolsUtilKt.LJI(StringBuilderCache.release(sb));
                                }
                            }
                        }
                    }
                }
                List<AigcTemplateUpdatePackInfo> updatePackInfoList = aigcTemplateInfo.getUpdatePackInfoList();
                if (updatePackInfoList != null) {
                    c428420GkHX0.LIZJ.LIZIZ().addAll(updatePackInfoList);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("recoverCacheFromDraft  updatePackBindInfoList ");
                    sb2.append(updatePackInfoList);
                    ToolsUtilKt.LJI(StringBuilderCache.release(sb2));
                }
            }
        }
        if (this.i != null && this.a.LIZLLL(C0U7G.class)) {
            whenReadyOrThrowInternal(this.a, C0U7G.class, new ALambdaS893S0100000_9(this, CameraPositionConfigMaxFrameSize.DEFAULT));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B0(AigcClickType aigcClickType) {
        AIGCLoadingEnum aIGCLoadingEnum;
        C418330GLs c418330GLsLIZLLL = A0().LLLLJI().LIZLLL();
        if (c418330GLsLIZLLL != null) {
            aIGCLoadingEnum = c418330GLsLIZLLL.LIZIZ;
        } else {
            aIGCLoadingEnum = null;
        }
        AIGCLoadingEnum aIGCLoadingEnum2 = AIGCLoadingEnum.AIGC_EXIT;
        if (aIGCLoadingEnum != aIGCLoadingEnum2) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS534S0200000_9(this, new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, aIGCLoadingEnum2, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (0 == true ? 1 : 0), aigcClickType, (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (C416920GGh) (0 == true ? 1 : 0), 1981), 64));
        }
    }

    public final void D0(String str) {
        if (str.length() == 0) {
            return;
        }
        Iterator<T> it = z0().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C0GQE) next).LJFF(), str)) {
                if (next != null) {
                    z0().remove(next);
                }
            }
        }
        AigcAsyncTemplateAIProcessCache aigcAsyncTemplateAIProcessCache = (AigcAsyncTemplateAIProcessCache) this.q.getValue();
        if (aigcAsyncTemplateAIProcessCache != null && str.length() != 0) {
            ((ConcurrentHashMap) aigcAsyncTemplateAIProcessCache.LIZ.getValue()).remove(str);
        }
    }

    public AigcTemplateAsyncComponent(ObjectContainer diContainer) {
        AObserverS241S0100000_9 aObserverS241S0100000_9;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC417940GKf.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC740260Su5.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = new AObjectS282S0100000_9(this, 5);
        this.f = this;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 335));
        if (((Boolean) ToolsProcessTemplateHideLoadingWhenSwitch.LIZ.getValue()).booleanValue()) {
            aObserverS241S0100000_9 = new AObserverS241S0100000_9(this, 2);
        } else {
            aObserverS241S0100000_9 = null;
        }
        this.i = aObserverS241S0100000_9;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 331));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(719));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 330));
        this.f13174m = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 329));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(718));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(OpenOptimizeTakePhotoMaxW.OPTION_W));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(717));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 327));
    }

    @Override // X.InterfaceC428450GkK
    public final void AZ(AigcClickType clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideLoading try clickType:");
        sb.append(clickType.getValue());
        ToolsUtilKt.LJI(StringBuilderCache.release(sb));
        AIGCLoadingEnum aIGCLoadingEnum = null;
        this.f13175t = null;
        this.u = null;
        this.n = null;
        ((Map) this.p.getValue()).clear();
        C418330GLs c418330GLsLIZLLL = A0().LLLLJI().LIZLLL();
        if (c418330GLsLIZLLL != null) {
            aIGCLoadingEnum = c418330GLsLIZLLL.LIZIZ;
        }
        if (aIGCLoadingEnum == AIGCLoadingEnum.AIGC_EXIT) {
            if (getCreationData().fromDraft() && clickType == AigcClickType.NEXT) {
                ((AigcAsyncTemplateDraftLogic) this.f13174m.getValue()).LJI();
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hideLoading really clickType:");
        sb2.append(clickType.getValue());
        ToolsUtilKt.LJI(StringBuilderCache.release(sb2));
        B0(clickType);
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS534S0200000_9(this, clickType, 63));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E0(String str) {
        AIGCLoadingEnum aIGCLoadingEnum;
        InterfaceC425450GfU interfaceC425450GfU;
        MutableLiveData<AIGCLivePhotoLoadingState> mutableLiveDataWt0;
        C418330GLs c418330GLsLIZLLL = A0().LLLLJI().LIZLLL();
        if (c418330GLsLIZLLL != null) {
            aIGCLoadingEnum = c418330GLsLIZLLL.LIZIZ;
        } else {
            aIGCLoadingEnum = null;
        }
        AIGCLoadingEnum aIGCLoadingEnum2 = AIGCLoadingEnum.AIGC_PROGRESS;
        if (aIGCLoadingEnum == aIGCLoadingEnum2) {
            return;
        }
        if (str.length() != 0 && Intrinsics.areEqual(str, this.f13175t)) {
            ToolsUtilKt.LJI("showInProcessLoading");
            AILivePhotoEditToolbarExperiment aILivePhotoEditToolbarExperiment = AILivePhotoEditToolbarExperiment.LIZ;
            if (AILivePhotoEditToolbarExperiment.LIZIZ() && (interfaceC425450GfU = (InterfaceC425450GfU) ObjectContainerExtensionsKt.LIZ(this.a, InterfaceC425450GfU.class)) != null && (mutableLiveDataWt0 = interfaceC425450GfU.Wt0()) != null) {
                C635802Th.LIZ(mutableLiveDataWt0, AIGCLivePhotoLoadingState.CANCEL);
            }
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS534S0200000_9(this, new C418330GLs(UnifyAIGCLoadingSceneDisplay.TEMPLATE, aIGCLoadingEnum2, "", (String) null, (String) (0 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (0 == true ? 1 : 0), (AigcClickType) (0 == true ? 1 : 0), (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (C416920GGh) (0 == true ? 1 : 0), 2040), 64));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showInProcessLoading cq templateId:");
        sb.append(str);
        sb.append(" processingId:");
        sb.append(this.f13175t);
        ToolsUtilKt.LJI(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void t0(AigcTemplateAsyncComponent aigcTemplateAsyncComponent, boolean z) {
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AigcTemplateAsyncComponent] aigcAsyncFail showErrorLoading supportRetry:");
        sb.append(z);
        ToolsUtilKt.LJI(StringBuilderCache.release(sb));
        UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay = UnifyAIGCLoadingSceneDisplay.TEMPLATE;
        AIGCLoadingEnum aIGCLoadingEnum = AIGCLoadingEnum.AIGC_ERROR;
        String str = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        if (z) {
            unifyAIGCEditLoadingRetryState = UnifyAIGCEditLoadingRetryState.RETRY;
        } else {
            unifyAIGCEditLoadingRetryState = UnifyAIGCEditLoadingRetryState.NULL;
        }
        C418330GLs c418330GLs = new C418330GLs(unifyAIGCLoadingSceneDisplay, aIGCLoadingEnum, str, (String) (objArr6 == true ? 1 : 0), (String) (objArr5 == true ? 1 : 0), unifyAIGCEditLoadingRetryState, (AigcClickType) (objArr4 == true ? 1 : 0), (AICreationTaskInfo) (objArr3 == true ? 1 : 0), (Function0) (objArr2 == true ? 1 : 0), (C416920GGh) (objArr == true ? 1 : 0), 2012);
        aigcTemplateAsyncComponent.getClass();
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS534S0200000_9(aigcTemplateAsyncComponent, c418330GLs, 64));
    }

    public final void s0(C425060Ger c425060Ger, String str, C428480GkN c428480GkN, AigcAsyncTemplateEnterType aigcAsyncTemplateEnterType) {
        Object objCreateFailure;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AigcTemplateAsyncComponent] aigcAsyncFail enterType:");
        sb.append(aigcAsyncTemplateEnterType);
        sb.append(" processID:");
        sb.append(this.f13175t);
        sb.append(" error:");
        sb.append(c425060Ger.LIZ);
        ToolsUtilKt.LJI(StringBuilderCache.release(sb));
        if (str.length() != 0 && Intrinsics.areEqual(str, this.f13175t)) {
            CreationData creationData = getCreationData();
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            PixelPlasticAigcInfo pixelPlasticAigcInfoLJFF = ToolsUtilKt.LJFF(creationData);
            if (pixelPlasticAigcInfoLJFF != null && pixelPlasticAigcInfoLJFF.getAigcBlockingUI() && (pixelPlasticAigcInfoLJFF.getAigcPortraitTemplate() || !((Boolean) ToolsNonPortraitAigcTemplateFollowApplyWhenAigcFail.LIZ.getValue()).booleanValue())) {
                int i = c425060Ger.LIZJ;
                if (i == AigcRetryState.CAN_RETRY_AIGC_REQUEST.getValue()) {
                    t0(this, true);
                } else if (i == AigcRetryState.SDK_ERROR_NO_RETRY.getValue()) {
                    t0(this, false);
                }
            } else {
                ToolsUtilKt.LJI("[AigcTemplateAsyncComponent] aigcAsyncFail exitLoadingCallback");
                if (c428480GkN == null && (this.f13175t == null || (c428480GkN = (C428480GkN) ((Map) this.p.getValue()).get(str)) == null)) {
                    ToolsUtilKt.LJI("[AigcTemplateAsyncComponent] 【WTF】 aigcAsyncFail tempRequestParamList is null");
                } else {
                    try {
                        for (C428460GkL c428460GkL : c428480GkN.LIZ) {
                            INPPreprocessAIGCCallback iNPPreprocessAIGCCallback = c428460GkL.LIZJ;
                            String requestID = c428460GkL.LIZ.getRequestID();
                            String templateID = c428460GkL.LIZ.getTemplateID();
                            NPError nPError = new NPError();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("aigc error, ");
                            sb2.append(c425060Ger.LIZ);
                            nPError.setMsg(StringBuilderCache.release(sb2));
                            iNPPreprocessAIGCCallback.onFailure(requestID, templateID, nPError);
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.applytemplate.asy.AigcTemplateAsyncComponent", "aigcAsyncFail$aigcErrorButApplyTemplate", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
                AZ(AigcClickType.TEMPLATE_AIGC_ERROR);
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS534S0200000_9(c425060Ger, this, 62));
            }
            D0(str);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[AigcTemplateAsyncComponent] aigcAsyncFail templateId:");
        sb3.append(str);
        sb3.append(" processingId:");
        sb3.append(this.f13175t);
        C545170LJo.LIZ(StringBuilderCache.release(sb3));
    }

    public final void u0(boolean z, String str, List<AigcSlotParams> list, C428480GkN c428480GkN, C0GQE c0gqe, AigcAsyncTemplateEnterType aigcAsyncTemplateEnterType) {
        Object obj;
        String str2;
        Map<String, Object> map;
        Object next;
        Object objValueOf;
        String preAigcResult;
        AigcItem aigcItem;
        String preAigcTextResult;
        AigcItem aigcItem2;
        String presetKeyId;
        AigcItem aigcItem3;
        C0GYJ c0gyjLIZ;
        List<AigcSlotParams> listLJFF = list;
        C428480GkN c428480GkN2 = c428480GkN;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AigcTemplateAsyncComponent] aigcAsyncSuccess start processID:");
        sb.append(this.f13175t);
        sb.append(" enterType:");
        sb.append(aigcAsyncTemplateEnterType);
        ToolsUtilKt.LJI(StringBuilderCache.release(sb));
        int i = 0;
        if (str.length() != 0 && Intrinsics.areEqual(str, this.f13175t)) {
            if (c428480GkN2 == null && (this.f13175t == null || (c428480GkN2 = (C428480GkN) ((Map) this.p.getValue()).get(str)) == null)) {
                ToolsUtilKt.LJI("[AigcTemplateAsyncComponent] 【WTF】 aigcAsyncFail 2 tempRequestParamList:null");
                return;
            }
            if (!z) {
                if (c0gqe != null && (c0gyjLIZ = c0gqe.LIZ()) != null) {
                    listLJFF = c0gyjLIZ.LJFF();
                } else {
                    listLJFF = null;
                }
            }
            try {
                int i2 = 0;
                for (Object obj2 : c428480GkN2.LIZ) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C428460GkL c428460GkL = (C428460GkL) obj2;
                    NPAIGCRequestInfo nPAIGCRequestInfo = c428460GkL.LIZ;
                    INPPreprocessAIGCCallback iNPPreprocessAIGCCallback = c428460GkL.LIZJ;
                    ArrayList<NPAIGCSlotInfo> arrayList = c428460GkL.LIZIZ;
                    if (arrayList != null && listLJFF != null && !listLJFF.isEmpty()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[AigcTemplateAsyncComponent] aigcAsyncSuccess success 4-");
                        sb2.append(i2);
                        ToolsUtilKt.LJI(StringBuilderCache.release(sb2));
                        String requestID = nPAIGCRequestInfo.getRequestID();
                        String templateID = nPAIGCRequestInfo.getTemplateID();
                        ArrayList<NLEPreprocessResource> arrayList2 = new ArrayList<>();
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator<NPAIGCSlotInfo> it = arrayList.iterator();
                        int i4 = 0;
                        while (it.hasNext()) {
                            NPAIGCSlotInfo next2 = it.next();
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            NPAIGCSlotInfo nPAIGCSlotInfo = next2;
                            String keyID = nPAIGCSlotInfo.getKeyID();
                            if (keyID == null && (keyID = nPAIGCSlotInfo.getPreAIGCID()) == null && (keyID = nPAIGCSlotInfo.getPreAIGCPath()) == null) {
                                keyID = "";
                            }
                            Iterator<T> it2 = listLJFF.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    List<AigcItem> aigcItems = ((AigcSlotParams) next).getAigcItems();
                                    if (aigcItems != null && (aigcItem3 = (AigcItem) CollectionsKt___CollectionsKt.getOrNull(aigcItems, i)) != null) {
                                        presetKeyId = aigcItem3.getPresetKeyId();
                                    } else {
                                        presetKeyId = null;
                                    }
                                    if (Intrinsics.areEqual(presetKeyId, keyID)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            AigcSlotParams aigcSlotParams = (AigcSlotParams) next;
                            if (aigcSlotParams != null) {
                                NLEPreprocessResource nLEPreprocessResource = new NLEPreprocessResource();
                                String keyID2 = nPAIGCSlotInfo.getKeyID();
                                if (keyID2 == null && (keyID2 = nPAIGCSlotInfo.getPreAIGCID()) == null && (keyID2 = nPAIGCSlotInfo.getPreAIGCPath()) == null) {
                                    keyID2 = "";
                                }
                                nLEPreprocessResource.LIZLLL(keyID2);
                                NLEResourceNode nLEResourceNode = new NLEResourceNode();
                                if (nPAIGCSlotInfo.getAIType() == NELMappingAIType.Image2text) {
                                    List<AigcItem> aigcItems2 = aigcSlotParams.getAigcItems();
                                    if (aigcItems2 == null || (aigcItem2 = (AigcItem) CollectionsKt___CollectionsKt.getOrNull(aigcItems2, 0)) == null || (preAigcTextResult = aigcItem2.getPreAigcTextResult()) == null) {
                                        preAigcTextResult = "";
                                    }
                                    nLEPreprocessResource.LJFF(preAigcTextResult);
                                } else {
                                    List<AigcItem> aigcItems3 = aigcSlotParams.getAigcItems();
                                    if (aigcItems3 == null || (aigcItem = (AigcItem) CollectionsKt___CollectionsKt.getOrNull(aigcItems3, 0)) == null || (preAigcResult = aigcItem.getPreAigcResult()) == null) {
                                        preAigcResult = "";
                                    }
                                    nLEResourceNode.LJIILJJIL(preAigcResult);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("[AigcTemplateAsyncComponent]  aigcAsyncSuccess success 5-");
                                sb3.append(i4);
                                sb3.append(" keyID:");
                                sb3.append(nLEPreprocessResource.LIZIZ());
                                sb3.append(" resourceFile:");
                                sb3.append(nLEResourceNode.LJ());
                                sb3.append(" stringValue:");
                                sb3.append(nLEPreprocessResource.LIZJ());
                                sb3.append(" resourceType:");
                                sb3.append(nPAIGCSlotInfo.getAIType());
                                ToolsUtilKt.LJI(StringBuilderCache.release(sb3));
                                nLEPreprocessResource.LJ(nLEResourceNode);
                                objValueOf = Boolean.valueOf(arrayList2.add(nLEPreprocessResource));
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("[AigcTemplateAsyncComponent]  【WTF】aigcAsyncSuccess fail 5-");
                                sb4.append(i4);
                                sb4.append(" keyID:");
                                sb4.append(keyID);
                                sb4.append(" result:null");
                                ToolsUtilKt.LJI(StringBuilderCache.release(sb4));
                                objValueOf = Unit.INSTANCE;
                            }
                            arrayList3.add(objValueOf);
                            i4 = i5;
                            i = 0;
                        }
                        iNPPreprocessAIGCCallback.onSuccess(requestID, templateID, arrayList2);
                        String templateID2 = nPAIGCRequestInfo.getTemplateID();
                        Intrinsics.checkNotNullExpressionValue(templateID2, "getTemplateID(...)");
                        D0(templateID2);
                    } else {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("[AigcTemplateAsyncComponent]【WTF】 aigcAsyncSuccess 3-");
                        sb5.append(i2);
                        sb5.append(" cache:");
                        sb5.append(z);
                        sb5.append(" sdkSlotInfo:");
                        sb5.append(arrayList);
                        sb5.append("slotsTemp:");
                        sb5.append(listLJFF);
                        sb5.append(" param:");
                        sb5.append(c428460GkL);
                        ToolsUtilKt.LJI(StringBuilderCache.release(sb5));
                    }
                    i2 = i3;
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.applytemplate.asy.AigcTemplateAsyncComponent", "aigcAsyncSuccess", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (!z) {
                C418870GNu c418870GNu = x0().LIZLLL;
                if (c418870GNu != null && (map = c418870GNu.LIZ) != null) {
                    obj = map.get("original_prop_id");
                } else {
                    obj = null;
                }
                if (!(obj instanceof String) || (str2 = (String) obj) == null) {
                    str2 = "default";
                }
                InfiniAIStickerMobExtKt.LJIIL("video_shoot_page", str2, "ai_mv", x0().LIZ());
                return;
            }
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("[AigcTemplateAsyncComponent] aigcAsyncSuccess 1 templateId:");
        sb6.append(str);
        sb6.append(" processingId:");
        sb6.append(this.f13175t);
        ToolsUtilKt.LJI(StringBuilderCache.release(sb6));
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c3  */
    @Override // X.InterfaceC428450GkK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1 JH(androidx.lifecycle.LifecycleOwner r26, X.C0GPW r27, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r28, com.ss.android.ugc.aweme.sticker.template.GenericTemplate r29, X.InterfaceC1876150yoU r30, kotlin.jvm.functions.Function2 r31, boolean r32, X.C0U6Q r33) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcTemplateAsyncComponent.JH(androidx.lifecycle.LifecycleOwner, X.0GPW, com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.ss.android.ugc.aweme.sticker.template.GenericTemplate, X.0yoU, kotlin.jvm.functions.Function2, boolean, X.0U6Q):com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1");
    }
}
