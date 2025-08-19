package com.ss.android.ugc.aweme.tools.infini.effect.ai.ugcFusion;

import X.C0U7G;
import X.C0U80;
import X.C0U8H;
import X.C0U8I;
import X.C0U8O;
import X.C0UA8;
import X.C0UAC;
import X.C0UAZ;
import X.C1748690vUu;
import X.C1879550yty;
import X.C2122308Da;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2306291F9c;
import X.C417920GKd;
import X.C419430GPy;
import X.C428430GkI;
import X.C428650Gke;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C707460RiH;
import X.C761020TmT;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC417840GJv;
import X.InterfaceC680210QfQ;
import X.InterfaceC732090Sgu;
import X.InterfaceC761450TnA;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.jni.INPPreprocessAIGCCallback;
import com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate;
import com.bytedance.creationkit.jni.NPAIGCRequestInfo;
import com.bytedance.creationkit.jni.NPAIGCSlotInfo;
import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.creationkit.jni.NPDynamicSlotUtil;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPSlotExtraType;
import com.bytedance.creationkit.jni.NPTemplateInfoContext;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPreprocessResource;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCreationPicSlideAutoOpenConfig;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionOptimizeTransition;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionOtherSceneSlideAutoOpenConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.ugcFusion.InfiniSlideAigcUgcFusionComponent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS185S1100000_9;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS64S2100000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniSlideAigcUgcFusionComponent extends LogicComponent<C0U8I> implements InterfaceC680210QfQ, C0U8I, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] C;
    public String A;
    public final Lazy B;
    public final ObjectContainer a;
    public final InfiniSlideAigcUgcFusionComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public List<AigcMedia> f13294m;
    public AiGenerationTaskMediaEnum n;
    public List<AigcMedia> o;
    public UGCFusionPostProcessResource p;
    public List<UGCFusionPostProcessResource> q;
    public Effect r;
    public Effect s;

    /* renamed from: t, reason: collision with root package name */
    public Function1<? super Effect, Unit> f13295t;
    public Function1<? super Effect, Unit> u;
    public AICreationTaskInfo v;
    public final Lazy w;
    public String x;
    public final MutableLiveData<Boolean> y;
    public boolean z;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniSlideAigcUgcFusionComponent";
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final C0U80 B0() {
        return (C0U80) this.k.getValue(this, C[8]);
    }

    public final C0UA8 D0() {
        return (C0UA8) this.e.getValue(this, C[2]);
    }

    public final C0U8H E0() {
        return (C0U8H) this.h.getValue(this, C[5]);
    }

    public final InfiniWindowsPreviewApi F0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, C[1]);
    }

    public final PackEditorRuntime I0() {
        return F0().r5().getEditor();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, C[0]);
    }

    @Override // X.C0U8I
    public final C707460RiH kt() {
        return (C707460RiH) this.w.getValue();
    }

    public final C0UAC x0() {
        return (C0UAC) this.f.getValue(this, C[3]);
    }

    public final String A0() {
        AigcMedia aigcMedia;
        List<AigcMedia> list = this.f13294m;
        if (list != null && (aigcMedia = (AigcMedia) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
            return aigcMedia.getPath();
        }
        return null;
    }

    @Override // X.C0U8I
    public final Effect TR() {
        String type;
        if (this.r instanceof GenericTemplate) {
            return null;
        }
        UGCFusionPostProcessResource uGCFusionPostProcessResource = this.p;
        if (uGCFusionPostProcessResource != null) {
            type = uGCFusionPostProcessResource.getType();
        } else {
            type = null;
        }
        if (!Intrinsics.areEqual(type, "effect")) {
            return null;
        }
        return this.r;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C428650Gke.LIZ = this;
        if (this.a.LIZLLL(C0U7G.class)) {
            whenReadyOrThrowInternal(this.a, C0U7G.class, new ALambdaS902S0100000_18(this, 547));
        }
    }

    public final String z0() {
        AigcMedia aigcMedia;
        if (C1748690vUu.LIZ(this.x)) {
            return this.x;
        }
        List<AigcMedia> list = this.o;
        if (list != null && (aigcMedia = (AigcMedia) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
            return aigcMedia.getPath();
        }
        return null;
    }

    public final void N0() {
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum;
        List<AigcMedia> list;
        Function1<? super Effect, Unit> function1;
        List<UGCFusionPostProcessResource> list2;
        List<AigcMedia> list3 = this.f13294m;
        if (list3 == null || (aiGenerationTaskMediaEnum = this.n) == null || (list = this.o) == null || (function1 = this.f13295t) == null || (list2 = this.q) == null) {
            return;
        }
        E9(list3, aiGenerationTaskMediaEnum, list, function1, list2, this.s, this.v, this.u);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0GkI] */
    @Override // X.C0U8I
    public final C428430GkI qw0() {
        if (StringExtKt.isNotNullOrEmpty(A0()) && StringExtKt.isNotNullOrEmpty(z0())) {
            C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "createAigcUgcFusionHitAigcCacheDelete.");
            return new INPPreprocessAIGCDelegate() { // from class: X.0GkI
                @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
                public final void cancel(NPAIGCRequestInfo nPAIGCRequestInfo) {
                    C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "【AIGC】 AIGC Fusion cancel");
                }

                @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
                public final void start(NPAIGCRequestInfo nPAIGCRequestInfo) {
                    C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "【AIGC】 AIGC Fusion start");
                }

                @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
                public final void finish(NPAIGCRequestInfo nPAIGCRequestInfo, NPError nPError) {
                    C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "【AIGC】 AIGC Fusion finish");
                }

                @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
                public final boolean checkContentWithAlg(String str, String str2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("【AIGC】 AIGC Fusion checkContentWithAlg imagePath:");
                    sb.append(str);
                    C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", StringBuilderCache.release(sb));
                    return true;
                }

                @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
                public final void requesetAIGCResults(NPAIGCRequestInfo nPAIGCRequestInfo, ArrayList<NPAIGCSlotInfo> arrayList, INPPreprocessAIGCCallback iNPPreprocessAIGCCallback) {
                    NPAIGCSlotInfo nPAIGCSlotInfo;
                    String requestID;
                    C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "【AIGC】 AIGC Fusion requesetAIGCResults");
                    String templateID = null;
                    if (arrayList != null) {
                        nPAIGCSlotInfo = (NPAIGCSlotInfo) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                    } else {
                        nPAIGCSlotInfo = null;
                    }
                    InfiniSlideAigcUgcFusionComponent infiniSlideAigcUgcFusionComponent = this.LIZ;
                    String strZ0 = infiniSlideAigcUgcFusionComponent.A;
                    if ((strZ0 != null || (strZ0 = infiniSlideAigcUgcFusionComponent.z0()) != null) && strZ0.length() != 0 && nPAIGCSlotInfo != null) {
                        if (iNPPreprocessAIGCCallback != null) {
                            if (nPAIGCRequestInfo != null) {
                                requestID = nPAIGCRequestInfo.getRequestID();
                                templateID = nPAIGCRequestInfo.getTemplateID();
                            } else {
                                requestID = null;
                            }
                            ArrayList<NLEPreprocessResource> arrayList2 = new ArrayList<>();
                            NLEPreprocessResource nLEPreprocessResource = new NLEPreprocessResource();
                            String keyID = nPAIGCSlotInfo.getKeyID();
                            if (keyID == null && (keyID = nPAIGCSlotInfo.getPreAIGCID()) == null && (keyID = nPAIGCSlotInfo.getPreAIGCPath()) == null) {
                                keyID = "";
                            }
                            nLEPreprocessResource.LIZLLL(keyID);
                            NLEResourceNode nLEResourceNode = new NLEResourceNode();
                            nLEResourceNode.LJIILJJIL(strZ0);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("【AIGC】 AIGC Fusion requesetAIGCResults resourceFile:");
                            sb.append(strZ0);
                            C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", StringBuilderCache.release(sb));
                            nLEPreprocessResource.LJ(nLEResourceNode);
                            arrayList2.add(nLEPreprocessResource);
                            iNPPreprocessAIGCCallback.onSuccess(requestID, templateID, arrayList2);
                            return;
                        }
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("【AIGC】 AIGC Fusion WTF aigcPath:");
                    sb2.append(strZ0);
                    sb2.append(" firstSlot:");
                    sb2.append(nPAIGCSlotInfo);
                    C545170LJo.LIZ(StringBuilderCache.release(sb2));
                }
            };
        }
        return null;
    }

    @Override // X.C0U8I
    public final void yf1() {
        String name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyInsertPostEffect effectName:");
        Effect effect = this.r;
        if (effect != null) {
            name = effect.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", StringBuilderCache.release(sb));
        PackEditor.LIZ(I0());
        P0(A0());
        Function1<? super Effect, Unit> function1 = this.u;
        if (function1 != null) {
            Effect effect2 = this.r;
            Intrinsics.checkNotNull(effect2);
            function1.invoke(effect2);
        }
        I0().LIZIZ();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSlideAigcUgcFusionComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSlideAigcUgcFusionComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSlideAigcUgcFusionComponent.class, "infiniSlideApiComponent", "getInfiniSlideApiComponent()Lcom/ss/android/ugc/aweme/tools/infini/effect/slide/refactor/business/InfiniSlideApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniSlideAigcUgcFusionComponent.class, "baseSlideLogicApi", "getBaseSlideLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/slide/refactor/BaseSlideLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniSlideAigcUgcFusionComponent.class, "aIImageExpandApi", "getAIImageExpandApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/AIImageExpandApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniSlideAigcUgcFusionComponent.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniSlideAigcUgcFusionComponent.class, "infiniGenericEffectApi", "getInfiniGenericEffectApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/panel/InfiniGenericEffectApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniSlideAigcUgcFusionComponent.class, "unifyAIGCEditMainApi", "getUnifyAIGCEditMainApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditMainApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniSlideAigcUgcFusionComponent.class, "genericEffectCoreApi", "getGenericEffectCoreApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/slide/refactor/business/GenericEffectCoreApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        C = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    public static boolean O0(GenericTemplate genericTemplate) {
        String strLIZIZ;
        CKGenericTemplateModel genericTemplateModel;
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            strLIZIZ = C1879550yty.LIZIZ(genericTemplateModel);
        } else {
            strLIZIZ = null;
        }
        if (strLIZIZ == null || strLIZIZ.length() == 0) {
            return false;
        }
        NPTemplateInfoContext nPTemplateInfoContext = new NPTemplateInfoContext();
        nPTemplateInfoContext.setEnableCloneSlots(true);
        ArrayList<NPDynamicSlotInfo> nonRecommendDynamicSlotInfosFromSummary = NPDynamicSlotUtil.getNonRecommendDynamicSlotInfosFromSummary(strLIZIZ, nPTemplateInfoContext, NPSlotExtraType.NLE_SUMMARY);
        if (nonRecommendDynamicSlotInfosFromSummary == null || nonRecommendDynamicSlotInfosFromSummary.isEmpty() || nonRecommendDynamicSlotInfosFromSummary.size() <= 1) {
            return false;
        }
        return true;
    }

    @Override // X.C0U8I
    public final void RI0(Effect effect) {
        String name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeInsertPostEffect effectName:");
        Effect effect2 = this.r;
        if (effect2 != null) {
            name = effect2.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", StringBuilderCache.release(sb));
        PackEditor.LIZ(I0());
        s0(effect);
        I0().LIZIZ();
    }

    public final void s0(Effect effect) {
        InfiniEditEffectData editPageEffectData;
        Function1<? super Effect, Unit> function1 = this.f13295t;
        if (function1 != null) {
            function1.invoke(effect);
        }
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(getCreationData().getEditorData().getPackData(), 0);
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
            editPageEffectData.setMStickerID("");
            EditPageSlideEffectMobModel editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel();
            if (editPageSlideEffectMobModel != null) {
                editPageSlideEffectMobModel.setEffectListString(null);
            }
            StickerInfo stickerInfo = editPageEffectData.getStickerInfo();
            if (stickerInfo != null) {
                stickerInfo.setImprPosition(null);
            }
            StickerInfo stickerInfo2 = editPageEffectData.getStickerInfo();
            if (stickerInfo2 != null) {
                stickerInfo2.setPropSource(null);
            }
            StickerInfo stickerInfo3 = editPageEffectData.getStickerInfo();
            if (stickerInfo3 != null) {
                stickerInfo3.setRecId("");
            }
            editPageEffectData.setMStickerTabTypes("");
        }
    }

    public InfiniSlideAigcUgcFusionComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0UA8.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0UAC.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC761450TnA.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0U8O.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC417840GJv.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0U80.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, LivePhotoEditExperiments.DEFAULT));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 503));
        this.y = new MutableLiveData<>();
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 456));
    }

    public final void P0(String str) {
        String draftDirFilePath;
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePack start toPath:");
        sb.append(str);
        sb.append(" originPicPath:");
        sb.append(A0());
        sb.append(" aigcPicPath:");
        sb.append(z0());
        C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            PackEditorRuntime editor = F0().r5().getEditor();
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(getCreationData().getEditorData().getPackData(), 0);
            ArrayList<Asset> arrayListPM = null;
            if (infiniPackData != null && (originDataList = infiniPackData.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.getOrNull(originDataList, 0)) != null) {
                draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath();
            } else {
                draftDirFilePath = null;
            }
            if (Intrinsics.areEqual(draftDirFilePath, str)) {
                C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "updatePack return. originDataList already is done");
                return;
            }
            C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "updatePack start...");
            C2268221DjV.LIZ().LJIJ();
            CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS185S1100000_9(this, str, 16));
            editor.LJIIJ().LJJJJL(CollectionsKt__CollectionsKt.arrayListOf(ClipGenericTemplateDecoration.class));
            ClipGenericTemplateDecoration clipGenericTemplateDecorationLJIILIIL = editor.LJIIJ().LJJLIIIIJ().LJIILIIL();
            C761020TmT c761020TmT = new C761020TmT(C2274291DtI.LJ(this), getCreationData());
            C0U80 c0u80B0 = B0();
            if (c0u80B0 != null) {
                arrayListPM = c0u80B0.PM();
            }
            F0().RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS89S0400000_9(c761020TmT.LIZ(str, arrayListPM), this, clipGenericTemplateDecorationLJIILIIL, editor, 42));
        }
    }

    public final void t0(AICreationTaskInfo aICreationTaskInfo) {
        boolean z;
        boolean zBooleanValue;
        List<String> inheritPropList;
        EditInsertPropConfig editInsertPropConfigOj1;
        EditInsertPropConfig editInsertPropConfigOj12;
        InterfaceC417840GJv interfaceC417840GJv;
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        boolean z2 = true;
        List<String> templateList = null;
        if (UnifyAIGCEffectConfig.LJFF(getCreationData()) && this.a.LJIILIIL(null, C0U8H.class) != null) {
            z = true;
        } else {
            z = false;
        }
        if (((UnifyAIGCEffectConfig.LJ(getCreationData()) && z && AigcUgcFusionOptimizeTransition.LIZ()) || ((Boolean) this.B.getValue()).booleanValue()) && (interfaceC417840GJv = (InterfaceC417840GJv) this.j.getValue(this, C[7])) != null) {
            interfaceC417840GJv.ea0(aICreationTaskInfo);
        }
        if (UnifyAIGCEffectConfig.LIZJ(getCreationData())) {
            zBooleanValue = ((Boolean) AigcUgcFusionCreationPicSlideAutoOpenConfig.LIZ.getValue()).booleanValue();
        } else {
            zBooleanValue = ((Boolean) AigcUgcFusionOtherSceneSlideAutoOpenConfig.LIZ.getValue()).booleanValue();
        }
        C0UAC c0uacX0 = x0();
        if (c0uacX0 != null && (editInsertPropConfigOj12 = c0uacX0.oj1()) != null) {
            inheritPropList = editInsertPropConfigOj12.getInheritPropList();
        } else {
            inheritPropList = null;
        }
        if (!C1748690vUu.LIZIZ(inheritPropList)) {
            C0UAC c0uacX02 = x0();
            if (c0uacX02 != null && (editInsertPropConfigOj1 = c0uacX02.oj1()) != null) {
                templateList = editInsertPropConfigOj1.getTemplateList();
            }
            if (!C1748690vUu.LIZIZ(templateList)) {
                z2 = false;
            }
        }
        if (!zBooleanValue && !z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("autoOpenSlideSlip return, do not need auto open autoShowSlideSlipAB:");
            sb.append(zBooleanValue);
            sb.append(" followMultiEffect:");
            sb.append(z2);
            C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", StringBuilderCache.release(sb));
            return;
        }
        AICreationEditModel aICreationEditModelLJJIFFI = CreationReviewerExtKt.LJJIFFI(getCreationData());
        if (aICreationEditModelLJJIFFI != null && aICreationEditModelLJJIFFI.getAutoOpenedSlideSlip() && getCreationData().fromDraft()) {
            C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "autoOpenSlideSlip return, do not need auto open autoOpenedSlideSlip");
        } else {
            ThreadExtensionKt.LIZLLL(1000L, new ALambdaS849S0100000_18(this, 499));
        }
    }

    public final boolean u0(GenericTemplate genericTemplate) {
        String type;
        AigcMedia aigcMedia;
        AigcMedia aigcMedia2;
        if (!C2122308Da.LIZ(genericTemplate)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IllegalStateException chenqian.io checkInsertAigcTemplate template:");
            sb.append(genericTemplate);
            C417920GKd.LJI("checkInsertAigcTemplate", StringBuilderCache.release(sb));
            return false;
        }
        if (this.n != AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IllegalStateException chenqian.io checkInsertAigcTemplate mediaType:");
            sb2.append(this.n);
            C417920GKd.LJI("checkInsertAigcTemplate", StringBuilderCache.release(sb2));
            return false;
        }
        List<AigcMedia> list = this.f13294m;
        String type2 = null;
        if (list != null && (aigcMedia2 = list.get(0)) != null) {
            type = aigcMedia2.getType();
        } else {
            type = null;
        }
        if (!Intrinsics.areEqual(type, "image")) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("IllegalStateException chenqian.io originMedias:");
            sb3.append(this.f13294m);
            C417920GKd.LJI("checkInsertAigcTemplate", StringBuilderCache.release(sb3));
            return false;
        }
        List<AigcMedia> list2 = this.o;
        if (list2 != null && (aigcMedia = list2.get(0)) != null) {
            type2 = aigcMedia.getType();
        }
        if (!Intrinsics.areEqual(type2, "image")) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("IllegalStateException chenqian.io generatedResult:");
            sb4.append(this.o);
            C417920GKd.LJI("checkInsertAigcTemplate", StringBuilderCache.release(sb4));
            return false;
        }
        return true;
    }

    @Override // X.C0U8I
    public final SlipEffect UL(SlideDataProcessSession<SlipEffect> session) {
        EditInsertPropConfig editInsertPropConfigOj1;
        SlipEffect slipEffect;
        boolean z;
        String str;
        Object objFirstOrNull;
        Effect effectLIZ;
        Object objFirstOrNull2;
        Effect effectLIZ2;
        String template_id;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        String str2;
        Intrinsics.checkNotNullParameter(session, "session");
        AICreationEditModel aICreationEditModelLJJIFFI = CreationReviewerExtKt.LJJIFFI(getCreationData());
        if (aICreationEditModelLJJIFFI != null) {
            aICreationEditModelLJJIFFI.setAutoOpenedSlideSlip(true);
        }
        C0UAC c0uacX0 = x0();
        if (c0uacX0 != null && (editInsertPropConfigOj1 = c0uacX0.oj1()) != null) {
            AIGCUgcFusionToolsData aIGCUgcFusionToolsDataLIZ = C419430GPy.LIZ(getCreationData());
            if ((aIGCUgcFusionToolsDataLIZ == null || !Intrinsics.areEqual(aIGCUgcFusionToolsDataLIZ.getNeedGenerateSticker(), Boolean.TRUE)) && this.r != null && session.LJII.size() > 1) {
                C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "autoLandingSlipEffect followSlipEffect 1");
                slipEffect = (SlipEffect) CollectionsKt___CollectionsKt.getOrNull(session.LJII, 1);
            } else {
                C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "autoLandingSlipEffect followSlipEffect 0");
                slipEffect = (SlipEffect) CollectionsKt___CollectionsKt.getOrNull(session.LJII, 0);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("autoLandingSlipEffect followSlipEffect");
            sb.append(slipEffect);
            C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", StringBuilderCache.release(sb));
            List<String> templateList = editInsertPropConfigOj1.getTemplateList();
            if (templateList != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) templateList)) != null && StringExtKt.isNotNullOrEmpty(str2)) {
                z = true;
            } else {
                z = false;
            }
            String effectId = null;
            if (z) {
                List<String> templateList2 = editInsertPropConfigOj1.getTemplateList();
                if (templateList2 != null) {
                    objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) templateList2);
                } else {
                    objFirstOrNull2 = null;
                }
                if (slipEffect != null) {
                    effectLIZ2 = C2306291F9c.LIZ(slipEffect);
                } else {
                    effectLIZ2 = null;
                }
                if ((effectLIZ2 instanceof GenericTemplate) && (genericTemplate = (GenericTemplate) effectLIZ2) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                    template_id = genericTemplateModel.getTemplate_id();
                } else {
                    template_id = null;
                }
                if (Intrinsics.areEqual(objFirstOrNull2, template_id)) {
                    C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "autoLandingSlipEffect templateList ");
                    return slipEffect;
                }
            }
            List<String> inheritPropList = editInsertPropConfigOj1.getInheritPropList();
            if (inheritPropList != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) inheritPropList)) != null && StringExtKt.isNotNullOrEmpty(str)) {
                List<String> inheritPropList2 = editInsertPropConfigOj1.getInheritPropList();
                if (inheritPropList2 != null) {
                    objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) inheritPropList2);
                } else {
                    objFirstOrNull = null;
                }
                if (slipEffect != null && (effectLIZ = C2306291F9c.LIZ(slipEffect)) != null) {
                    effectId = effectLIZ.getEffectId();
                }
                if (Intrinsics.areEqual(objFirstOrNull, effectId)) {
                    C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "autoLandingSlipEffect inheritPropList ");
                    return slipEffect;
                }
            }
        }
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        if (UnifyAIGCEffectConfig.LJ(getCreationData())) {
            C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "autoLandingSlipEffect auto 0 effect");
            return (SlipEffect) CollectionsKt___CollectionsKt.getOrNull(session.LJII, 0);
        }
        C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "autoLandingSlipEffect auto cancel effect");
        return C0UAZ.LIZ;
    }

    public final void Q0(String str, String str2) {
        String strLJIJJ;
        String strLJIJJ2;
        ArrayList<Asset> arrayListPM;
        ArrayList<Asset> arrayListGN0;
        Asset asset;
        String strLJIJJ3;
        ArrayList<Asset> arrayListPM2;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        String strLJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePack start, multi clip, originPath:");
        sb.append(str);
        sb.append(",aigcPath:");
        sb.append(str2);
        C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", StringBuilderCache.release(sb));
        if (str2 != null && str2.length() != 0) {
            int clipCount = I0().LJIIJ().getClipCount();
            InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.getOrNull(I0().LJIIJ().LLJ(), 0);
            String strLJIJJ4 = null;
            if (interfaceC732090Sgu != null) {
                strLJIJJ = interfaceC732090Sgu.LJIJJ();
            } else {
                strLJIJJ = null;
            }
            InterfaceC732090Sgu interfaceC732090Sgu2 = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.getOrNull(I0().LJIIJ().LLJ(), 1);
            if (interfaceC732090Sgu2 != null) {
                strLJIJJ2 = interfaceC732090Sgu2.LJIJJ();
            } else {
                strLJIJJ2 = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("before update, clip path 1:");
            sb2.append(strLJIJJ);
            sb2.append(",clip path 2:");
            sb2.append(strLJIJJ2);
            C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", StringBuilderCache.release(sb2));
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = F0().r5().getEditor().LIZ.LJIIIZ().LJJJLL().LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            int i = 0;
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NLESegment nLESegmentLJJLIIIJILLIZJL = next.LJJLIIIJILLIZJL();
                if (nLESegmentLJJLIIIJILLIZJL != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL)) != null) {
                    NLEResourceAV aVFile = nLESegmentVideoDynamicCast.getAVFile();
                    if (aVFile != null) {
                        strLJ = aVFile.LJ();
                    } else {
                        strLJ = null;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("before update,nelModel,resourcePath");
                    sb3.append(i);
                    sb3.append(':');
                    sb3.append(strLJ);
                    C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", StringBuilderCache.release(sb3));
                }
                i = i2;
            }
            C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "updatePack start...");
            C2268221DjV.LIZ().LJIJ();
            CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS64S2100000_9(this, str2, str, 3));
            I0().LJIIJ().LJJJJL(CollectionsKt__CollectionsKt.arrayListOf(ClipGenericTemplateDecoration.class));
            C0U80 c0u80B0 = B0();
            if (c0u80B0 != null) {
                c0u80B0.PM();
            }
            C761020TmT c761020TmT = new C761020TmT(C2274291DtI.LJ(this), getCreationData());
            C0U80 c0u80B02 = B0();
            if (c0u80B02 != null) {
                arrayListPM = c0u80B02.PM();
            } else {
                arrayListPM = null;
            }
            ClipComposer clipComposerLIZ = c761020TmT.LIZ(str2, arrayListPM);
            if (str != null && str.length() != 0 && clipCount == 1) {
                C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "aigc to origin+aigc");
                C0U80 c0u80B03 = B0();
                if (c0u80B03 != null) {
                    arrayListPM2 = c0u80B03.PM();
                } else {
                    arrayListPM2 = null;
                }
                ClipComposer clipComposerLIZ2 = c761020TmT.LIZ(str, arrayListPM2);
                PackComposer packComposer = new PackComposer();
                packComposer.addClip(clipComposerLIZ);
                F0().RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS232S0300000_9(clipComposerLIZ2, this, packComposer, 92));
                C0U8H c0u8hE0 = E0();
                if (c0u8hE0 != null) {
                    c0u8hE0.t9(true);
                }
            } else if (clipCount == 2) {
                C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", "origin+aigc  to aigc ");
                F0().RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS482S0200000_9(this, clipComposerLIZ, 237));
                C0U8H c0u8hE02 = E0();
                if (c0u8hE02 != null && (arrayListGN0 = c0u8hE02.gN0()) != null && (asset = (Asset) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListGN0)) != null) {
                    InterfaceC732090Sgu interfaceC732090Sgu3 = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) I0().LJIIJ().LLJ());
                    String localId = asset.getLocalId();
                    Intrinsics.checkNotNullExpressionValue(localId, "getLocalId(...)");
                    interfaceC732090Sgu3.LJIJI(localId, "InfiniSlideAigcUgcFusionComponent");
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("updatePack error branch, clipCount:");
                sb4.append(clipCount);
                C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", StringBuilderCache.release(sb4));
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("after update, clip path 1:");
            InterfaceC732090Sgu interfaceC732090Sgu4 = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.getOrNull(I0().LJIIJ().LLJ(), 0);
            if (interfaceC732090Sgu4 != null) {
                strLJIJJ3 = interfaceC732090Sgu4.LJIJJ();
            } else {
                strLJIJJ3 = null;
            }
            sb5.append(strLJIJJ3);
            sb5.append(",clip path 2:");
            InterfaceC732090Sgu interfaceC732090Sgu5 = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.getOrNull(I0().LJIIJ().LLJ(), 1);
            if (interfaceC732090Sgu5 != null) {
                strLJIJJ4 = interfaceC732090Sgu5.LJIJJ();
            }
            sb5.append(strLJIJJ4);
            C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", StringBuilderCache.release(sb5));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01bc  */
    @Override // X.C0U8I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E9(java.util.List<com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia> r12, com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum r13, java.util.List<com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia> r14, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.effectmanager.effect.model.Effect, kotlin.Unit> r15, java.util.List<com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource> r16, com.ss.android.ugc.effectmanager.effect.model.Effect r17, com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo r18, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.effectmanager.effect.model.Effect, kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.ugcFusion.InfiniSlideAigcUgcFusionComponent.E9(java.util.List, com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum, java.util.List, kotlin.jvm.functions.Function1, java.util.List, com.ss.android.ugc.effectmanager.effect.model.Effect, com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo, kotlin.jvm.functions.Function1):void");
    }
}
