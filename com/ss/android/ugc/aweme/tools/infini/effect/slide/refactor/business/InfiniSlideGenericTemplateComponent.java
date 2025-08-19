package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business;

import X.AbstractC2274651Dts;
import X.C0GZN;
import X.C0TMU;
import X.C0U83;
import X.C0U8I;
import X.C0UAB;
import X.C0UAE;
import X.C0UAG;
import X.C0UAM;
import X.C0UAO;
import X.C0UAP;
import X.C0UB7;
import X.C0UCM;
import X.C1098190eZi;
import X.C2301191Eva;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C707210Rhs;
import X.C707310Ri2;
import X.C707390RiA;
import X.C707450RiG;
import X.C707460RiH;
import X.C707470RiI;
import X.C707480RiJ;
import X.C709040Rkp;
import X.C771540U8f;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC425450GfU;
import X.InterfaceC707270Rhy;
import X.InterfaceC764920Tsl;
import Y.AObjectS149S0100000_9;
import Y.AObjectS288S0100000_18;
import Y.AObjectS291S0100000_37;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.experiment.EnableMultiEffectFollowShootConfig;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.repository.params.MaterialFeatureSource;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.RecommendRefreshConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.PlaceHolderProcessor;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.IGenericTemplateRepository;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.livephoto.AIGCLivePhotoLoadingState;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditSlideSlipInsertTemplate;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.ui.InfiniSlideConfig;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.effect.EditorEffect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS194S1100000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class InfiniSlideGenericTemplateComponent extends InfiniSlideLogicComponent<C0UAB> implements C0UAB, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] s4;
    public final C680160QfL C2;
    public MaterialFeatureSource C3;
    public final C680160QfL G2;
    public final Lazy G3;
    public boolean H2;
    public final Map<String, Boolean> H3;
    public boolean P2;
    public String P3;
    public C0UAP T2;
    public final List<SlipEffect.SlipHotEffect> V2;
    public final Lazy V3;
    public final InfiniSlideGenericTemplateComponent b2;
    public final Lazy b4;
    public final String g2;
    public final Lazy k4;
    public final Lazy l4;
    public final Lazy m4;
    public final Lazy n4;
    public final List<SlipEffect.SlipHotEffect> o3;
    public final Lazy o4;
    public final Lazy p2;
    public final InfiniSlideGenericTemplateComponent$actionConfig$1 p4;
    public AObjectS149S0100000_9 q4;
    public boolean r4;
    public final C680150QfK u2;
    public final C680160QfL v2;
    public final C680160QfL x2;
    public final C680160QfL y2;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b2;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g2;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0UAC
    public final IActionConfig o4() {
        return this.p4;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent
    public final IGenericTemplateRepository P0() {
        return (IGenericTemplateRepository) this.l4.getValue();
    }

    public final boolean g1() {
        return ((Boolean) this.G3.getValue()).booleanValue();
    }

    public final C0UAG h1() {
        return (C0UAG) this.V3.getValue();
    }

    public final C0UAE i1() {
        return (C0UAE) this.u2.getValue(this, s4[0]);
    }

    @Override // X.C0UAC
    public final C2301191Eva sd() {
        return (C2301191Eva) this.m4.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent
    public final InfiniSlideConfig u0() {
        return (InfiniSlideConfig) this.n4.getValue();
    }

    @Override // X.C0UAC
    public final C707310Ri2 wB0() {
        return (C707310Ri2) this.o4.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent
    public final boolean F0() {
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        if (!UnifyAIGCEffectConfig.LJFF(getCreationData())) {
            return true;
        }
        return !UnifyAIGCEffectConfig.LIZLLL(getCreationData());
    }

    public final RecommendRefreshConfig d1() {
        String str = (String) this.p2.getValue();
        C0UAO c0uaoLIZLLL = C0UB7.LIZLLL(getCreationData());
        return new RecommendRefreshConfig(new ALambdaS194S1100000_18(c0uaoLIZLLL, str, 13), new ALambdaS849S0100000_18(c0uaoLIZLLL, 601), new ALambdaS849S0100000_18(c0uaoLIZLLL, 602), new ALambdaS849S0100000_18(c0uaoLIZLLL, 603), new ALambdaS849S0100000_18(c0uaoLIZLLL, 604));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSlideGenericTemplateComponent.class, "genericTemplateRecommendApi", "getGenericTemplateRecommendApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/slide/refactor/business/GenericTemplateRecommendApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSlideGenericTemplateComponent.class, "unifyLoadingApi", "getUnifyLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingUIComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSlideGenericTemplateComponent.class, "aiLivePhotoApi", "getAiLivePhotoApi()Lcom/ss/android/ugc/aweme/tools/infini/livephoto/InfiniAILivePhotoApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniSlideGenericTemplateComponent.class, "livePhotoApi", "getLivePhotoApi()Lcom/ss/android/ugc/aweme/tools/infini/livephoto/InfiniLivePhotoApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniSlideGenericTemplateComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniSlideGenericTemplateComponent.class, "aigcUgcFusionInsertApi", "getAigcUgcFusionInsertApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/ugcFusion/ISlideAigcUgcFusionApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        s4 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent, com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        List<String> templateList;
        SlideGenericTemplateModel slideGenericTemplateModelU0;
        MvMobModel mvMobModel;
        SlideGenericTemplateModel slideGenericTemplateModelU02;
        MvMobModel mvMobModel2;
        Creation creation;
        EditorComposer infiniEditor;
        EditorEffect effect;
        List<String> templateIds;
        BizData bizData;
        Map<String, String> coreTrackParams;
        super.onCreate();
        E0(h1());
        E0((C0UAM) this.k4.getValue());
        if (!EditSlideSlipInsertTemplate.LIZ() && !CreationReviewerExtKt.LLLLLILLIL(getCreationData())) {
            return;
        }
        if (EditSlideSlipInsertTemplate.LIZ() && (slideGenericTemplateModelU02 = U0()) != null && (mvMobModel2 = slideGenericTemplateModelU02.getMvMobModel()) != null && (creation = getCreationData().getCreation()) != null && (infiniEditor = creation.getInfiniEditor()) != null && (effect = infiniEditor.getEffect()) != null && (templateIds = effect.getTemplateIds()) != null) {
            String str = null;
            if (!templateIds.isEmpty()) {
                mvMobModel2.setFromSoftMvIds(templateIds);
                Creation creation2 = getCreationData().getCreation();
                if (creation2 != null && (bizData = creation2.getBizData()) != null && (coreTrackParams = bizData.getCoreTrackParams()) != null) {
                    str = coreTrackParams.get("from_soft_mv_source");
                }
                mvMobModel2.setFromSoftMvSource(str);
                return;
            }
        }
        if (!EnableMultiEffectFollowShootConfig.LIZIZ()) {
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            if (!UnifyAIGCEffectConfig.LJFF(getCreationData())) {
                return;
            }
        }
        EditInsertPropConfig editInsertPropConfigOj1 = oj1();
        if (editInsertPropConfigOj1 == null || (templateList = editInsertPropConfigOj1.getTemplateList()) == null || (slideGenericTemplateModelU0 = U0()) == null || (mvMobModel = slideGenericTemplateModelU0.getMvMobModel()) == null) {
            return;
        }
        mvMobModel.setFromSoftMvIds(templateList);
        mvMobModel.setFromSoftMvSource("video_insert");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent
    public final List<InterfaceC707270Rhy<SlipEffect>> s0() {
        C707460RiH c707460RiHKt;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PlaceHolderProcessor(10));
        arrayList.add(new C707210Rhs(B(), wB0(), new ALambdaS849S0100000_18(this, 589)));
        arrayList.add(new C707480RiJ());
        arrayList.add(new C707390RiA());
        arrayList.add(new C707470RiI());
        arrayList.add(new C709040Rkp(oj1(), wB0()));
        final EditEffectPanelPerfMonitor editEffectPanelPerfMonitorT0 = t0();
        final RecommendRefreshConfig recommendRefreshConfigD1 = d1();
        final boolean zG1 = g1();
        final boolean z = this.H2;
        final EditInsertPropConfig editInsertPropConfigOj1 = oj1();
        final List<SlipEffect.SlipHotEffect> list = this.V2;
        final C707310Ri2 c707310Ri2WB0 = wB0();
        arrayList.add(new InterfaceC707270Rhy<SlipEffect>(editEffectPanelPerfMonitorT0, recommendRefreshConfigD1, zG1, z, editInsertPropConfigOj1, list, c707310Ri2WB0) { // from class: X.0Rkn
            public final EditEffectPanelPerfMonitor LIZ;
            public final RecommendRefreshConfig LIZIZ;
            public final boolean LIZJ;
            public final boolean LIZLLL;
            public final EditInsertPropConfig LJ;
            public final List<SlipEffect.SlipHotEffect> LJFF;
            public final C707310Ri2 LJI;

            @Override // X.InterfaceC707270Rhy
            public final int getPriority() {
                return C707490RiK.LIZ();
            }

            @Override // X.InterfaceC707270Rhy
            public final C707430RiE LIZ(SlideDataProcessSession session, C707230Rhu chain) {
                boolean z2;
                int iIntValue;
                Function0<Integer> function0;
                Function0<Integer> function02;
                String effectId;
                String modelId;
                Effect effectLIZ;
                CKGenericTemplateModel genericTemplateModel;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(chain, "chain");
                String strInvoke = session.LIZ.LIZ.LJI.invoke();
                int iIntValue2 = 1;
                if (strInvoke != null && !StringsKt__StringsKt.isBlank(strInvoke)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean z3 = !z2;
                Collection collection = session.LJFF;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : collection) {
                    SlipEffect slipEffect = (SlipEffect) obj;
                    Effect effectLIZ2 = C2306291F9c.LIZ(slipEffect);
                    ArrayList arrayList3 = new ArrayList();
                    EditInsertPropConfig editInsertPropConfig = this.LJ;
                    if (editInsertPropConfig != null) {
                        String propId = editInsertPropConfig.getPropId();
                        if (propId != null && propId.length() != 0) {
                            arrayList3.add(editInsertPropConfig.getPropId());
                        }
                        List<String> inheritPropList = editInsertPropConfig.getInheritPropList();
                        if (inheritPropList != null && !inheritPropList.isEmpty()) {
                            List<String> inheritPropList2 = editInsertPropConfig.getInheritPropList();
                            Intrinsics.checkNotNull(inheritPropList2);
                            arrayList3.addAll(inheritPropList2);
                        }
                    }
                    if (GenericTemplateExtKt.isGenericTemplate(effectLIZ2)) {
                        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effectLIZ2);
                        if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (effectId = genericTemplateModel.getTemplate_id()) == null) {
                            effectId = "";
                        }
                    } else {
                        effectId = effectLIZ2.getEffectId();
                    }
                    if (!arrayList3.contains(effectId)) {
                        SlipEffect.SlipHotEffect slipHotEffect = this.LJI.LJIIIZ;
                        if (slipHotEffect != null && (effectLIZ = C2306291F9c.LIZ(slipHotEffect)) != null) {
                            modelId = GenericEffectPanelModelKt.getModelId(effectLIZ);
                        } else {
                            modelId = null;
                        }
                        if (!Intrinsics.areEqual(modelId, GenericEffectPanelModelKt.getModelId(C2306291F9c.LIZ(slipEffect)))) {
                            arrayList2.add(obj);
                        }
                    }
                }
                if (!z3) {
                    if (this.LJFF.isEmpty() && !this.LIZLLL && this.LIZJ) {
                        int size = arrayList2.size();
                        RecommendRefreshConfig recommendRefreshConfig = this.LIZIZ;
                        if (recommendRefreshConfig != null && (function02 = recommendRefreshConfig.LIZIZ) != null) {
                            iIntValue2 = function02.invoke().intValue();
                        }
                        List listSubList = arrayList2.subList(0, Math.min(size, iIntValue2));
                        RecommendRefreshConfig recommendRefreshConfig2 = this.LIZIZ;
                        if (recommendRefreshConfig2 != null && (function0 = recommendRefreshConfig2.LIZLLL) != null) {
                            iIntValue = function0.invoke().intValue();
                        } else {
                            iIntValue = 5;
                        }
                        int size2 = iIntValue - listSubList.size();
                        ArrayList arrayList4 = new ArrayList();
                        for (int i = 0; i < size2; i++) {
                            arrayList4.add(new C2301231Eve());
                        }
                        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("right data is realTopHots(size = ");
                        sb.append(listSubList.size());
                        sb.append(") + placeholderList(size = ");
                        sb.append(arrayList4.size());
                        sb.append(')');
                        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                        session.LJII.addAll(CollectionsKt___CollectionsKt.plus((Collection) listSubList, (Iterable) arrayList4));
                        this.LIZ.LJII.put("fake_time_stamp_default_list_render_end", String.valueOf(System.currentTimeMillis()));
                    } else {
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("right data is realHots, size = ");
                        sb2.append(arrayList2.size());
                        sb2.append(", genericTemplateEffects size = ");
                        sb2.append(this.LJFF.size());
                        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
                        session.LJII.addAll(arrayList2);
                        this.LIZ.LJII.put("count", String.valueOf(arrayList2.size()));
                        this.LIZ.LJII.put("fake_time_stamp_all_list_render_end", String.valueOf(System.currentTimeMillis()));
                        this.LIZ.LJIILJJIL(System.currentTimeMillis(), new LinkedHashMap());
                    }
                } else {
                    InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("It is not recommend scene, right data is realHots, size = ");
                    sb3.append(session.LJFF.size());
                    interfaceC699930RQuLJFF3.i(StringBuilderCache.release(sb3));
                    session.LJII.addAll(arrayList2);
                    this.LIZ.LJII.put("count", String.valueOf(session.LJFF.size()));
                    this.LIZ.LJII.put("fake_time_stamp_all_list_render_end", String.valueOf(System.currentTimeMillis()));
                    this.LIZ.LJIILJJIL(System.currentTimeMillis(), new LinkedHashMap());
                }
                return chain.LIZ(session);
            }

            {
                Intrinsics.checkNotNullParameter(editEffectPanelPerfMonitorT0, "editEffectPanelPerfMonitor");
                Intrinsics.checkNotNullParameter(list, "genericTemplateEffects");
                Intrinsics.checkNotNullParameter(c707310Ri2WB0, "infiniSlideDataManager");
                this.LIZ = editEffectPanelPerfMonitorT0;
                this.LIZIZ = recommendRefreshConfigD1;
                this.LIZJ = zG1;
                this.LIZLLL = z;
                this.LJ = editInsertPropConfigOj1;
                this.LJFF = list;
                this.LJI = c707310Ri2WB0;
            }
        });
        arrayList.add(this.b4.getValue());
        C0U8I c0u8i = (C0U8I) this.G2.getValue(this, s4[5]);
        if (c0u8i != null && (c707460RiHKt = c0u8i.kt()) != null) {
            arrayList.add(c707460RiHKt);
        }
        arrayList.add(new C707450RiG(oj1(), new ALambdaS902S0100000_18(this, 580)));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent
    public final void X0() {
        MutableLiveData<AIGCLivePhotoLoadingState> mutableLiveDataWt0;
        MutableLiveData mutableLiveDataOg;
        String localId;
        MutableLiveData mutableLiveDataDj;
        MutableLiveData mutableLiveDataOg2;
        super.X0();
        i1().SV0().observe(this, new AObjectS288S0100000_18(this, 69));
        i1().xe0().observe(this, new AObjectS288S0100000_18(this, 70));
        i1().Z9().observe(this, new AObjectS291S0100000_37(this, 2));
        i1().e10().observe(this, new AObjectS288S0100000_18(this, 71));
        if (C0TMU.LIZ(getCreationData())) {
            Asset asset = (Asset) CollectionsKt___CollectionsKt.firstOrNull((List) O0().PM());
            Integer numValueOf = null;
            if (asset != null) {
                localId = asset.getLocalId();
            } else {
                localId = null;
            }
            this.P3 = localId;
            C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init livePhotoRecommendMaterialId : ");
            sb.append(this.P3);
            sb.append(", pack mode: ");
            InfiniPackLivePhotoData livePhotoData = x0().r5().getData().getLivePhotoData();
            if (livePhotoData != null) {
                numValueOf = Integer.valueOf(livePhotoData.getMode());
            }
            sb.append(numValueOf);
            ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
            C680160QfL c680160QfL = this.y2;
            KProperty<?>[] kPropertyArr = s4;
            InterfaceC764920Tsl interfaceC764920Tsl = (InterfaceC764920Tsl) c680160QfL.getValue(this, kPropertyArr[3]);
            if (interfaceC764920Tsl != null && (mutableLiveDataOg2 = interfaceC764920Tsl.og()) != null) {
                mutableLiveDataOg2.observe(this, new C0GZN(new ALambdaS902S0100000_18(this, 585)));
            }
            InterfaceC764920Tsl interfaceC764920Tsl2 = (InterfaceC764920Tsl) this.y2.getValue(this, kPropertyArr[3]);
            if (interfaceC764920Tsl2 != null && (mutableLiveDataDj = interfaceC764920Tsl2.dj()) != null) {
                mutableLiveDataDj.observe(this, new C0GZN(new ALambdaS902S0100000_18(this, 586)));
            }
        }
        if (CreationReviewerExtKt.LJIIJJI(getCreationData(), false)) {
            C680160QfL c680160QfL2 = this.x2;
            KProperty<?>[] kPropertyArr2 = s4;
            InterfaceC425450GfU interfaceC425450GfU = (InterfaceC425450GfU) c680160QfL2.getValue(this, kPropertyArr2[2]);
            if (interfaceC425450GfU != null && (mutableLiveDataOg = interfaceC425450GfU.og()) != null) {
                mutableLiveDataOg.observe(this, new C0GZN(new ALambdaS902S0100000_18(this, 578)));
            }
            InterfaceC425450GfU interfaceC425450GfU2 = (InterfaceC425450GfU) this.x2.getValue(this, kPropertyArr2[2]);
            if (interfaceC425450GfU2 != null && (mutableLiveDataWt0 = interfaceC425450GfU2.Wt0()) != null) {
                mutableLiveDataWt0.observe(this, new C0GZN(new ALambdaS902S0100000_18(this, 579)));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent, com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent
    public final void B0(long j) {
        super.B0(j);
        if (!((Boolean) this.q.getValue()).booleanValue()) {
            W0();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent, X.C0UA5
    public final void F4(C771540U8f c771540U8f) {
        if (c771540U8f != null) {
            if (c771540U8f.LIZIZ) {
                h1().LJ(System.currentTimeMillis(), MaterialFeatureSource.Preset, c771540U8f);
                return;
            } else {
                h1().LIZLLL(c771540U8f);
                return;
            }
        }
        this.p4.LJJ();
    }

    public final void k1(boolean z) {
        this.r4 = z;
        if (!z) {
            Boolean value = this.L.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool) && wB0().LJII()) {
                this.L.setValue(bool);
            }
        }
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNeedRefresh = ");
        sb.append(this.r4);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
    }

    @Override // X.C0UAC
    public final void IZ(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C707310Ri2 c707310Ri2WB0 = wB0();
        c707310Ri2WB0.getClass();
        c707310Ri2WB0.LIZIZ = enterMethod;
        k1(true);
        if (!((ArrayList) this.V2).isEmpty()) {
            BaseSlideLogicComponent.D0(this, false, true, enterMethod, false, 57);
            k1(false);
        } else if (!((ArrayList) this.o3).isEmpty()) {
            BaseSlideLogicComponent.D0(this, false, true, enterMethod, false, 57);
            k1(false);
            if (!(!((ArrayList) this.V2).isEmpty())) {
                this.P2 = false;
                k1(true);
            }
        } else {
            ToolsLogUtil.i(ToolsLogBusiness.GenericTemplatePerfOpt.INSTANCE, "showSlideSlipStickerUI -- fetchStickerWithTimeMill");
            C0UAG.LIZJ(h1(), false, true, 3);
            this.P2 = false;
        }
        if (this.T) {
            i1().lU0();
            this.T = false;
        }
    }

    public final Bundle b1(Effect effect) {
        String strLJIIIIZZ;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        SlideGenericTemplateModel slideGenericTemplateModelU0 = U0();
        if (slideGenericTemplateModelU0 != null) {
            String str = "";
            if (effect == null || (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null) {
                strLJIIIIZZ = "";
            } else {
                strLJIIIIZZ = C0U83.LJIIIIZZ(genericTemplateModel);
            }
            if (StringExtKt.isNotNullOrEmpty(slideGenericTemplateModelU0.getFromMVId()) || strLJIIIIZZ.length() > 0) {
                Bundle bundle = new Bundle();
                String fromMVId = slideGenericTemplateModelU0.getFromMVId();
                if (fromMVId != null) {
                    str = fromMVId;
                }
                bundle.putString("from_mv_id", str);
                bundle.putString("mv_ability", strLJIIIIZZ);
                return bundle;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSlideGenericTemplateComponent(LifecycleOwner lifecycleOwner, ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(lifecycleOwner, diContainer, parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b2 = this;
        this.g2 = "InfiniSlideGenericTemplateComponent";
        this.p2 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(595));
        this.u2 = C680170QfM.LIZ(this.a, C0UAE.class);
        this.v2 = C680170QfM.LIZIZ(this.a, UnifyAIGCEditLoadingUIComponent.class);
        this.x2 = C680170QfM.LIZIZ(this.a, InterfaceC425450GfU.class);
        this.y2 = C680170QfM.LIZIZ(this.a, InterfaceC764920Tsl.class);
        this.C2 = C680170QfM.LIZIZ(this.a, C0UCM.class);
        this.G2 = C680170QfM.LIZIZ(this.a, C0U8I.class);
        this.P2 = true;
        this.V2 = new ArrayList();
        this.o3 = new ArrayList();
        this.C3 = MaterialFeatureSource.Preset;
        this.G3 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 591));
        this.H3 = new LinkedHashMap();
        this.V3 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 594));
        this.b4 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 592));
        this.k4 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 606));
        this.l4 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 600));
        this.m4 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 612));
        this.n4 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 590));
        this.o4 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 605));
        this.p4 = new InfiniSlideGenericTemplateComponent$actionConfig$1(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c1(com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideGenericTemplateComponent r12, com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest r13, boolean r14, int r15, com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData r16) {
        /*
            kotlin.jvm.internal.ALambdaS4S0211000_18 r6 = new kotlin.jvm.internal.ALambdaS4S0211000_18
            r11 = 2
            r10 = r15
            r9 = r14
            r7 = r13
            r8 = r12
            r6.<init>(r7, r8, r9, r10, r11)
            java.lang.String r0 = "tools_edit_generic_template_fetch_list_perf"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r6)
            kotlin.jvm.internal.ALambdaS20S0310000_9 r1 = new kotlin.jvm.internal.ALambdaS20S0310000_9
            r6 = 5
            r5 = r16
            r2 = r7
            r3 = r8
            r4 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.String r0 = "edit_slide_slip_receive_generic_templates"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r8.getCreationData()
            boolean r0 = r0.fromDraft()
            if (r0 != 0) goto Le6
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r8.U0()
            if (r0 == 0) goto Le6
            com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel r0 = r0.getMvMobModel()
            if (r0 == 0) goto Le6
            java.util.List r14 = r0.getFromSoftMvIds()
            java.lang.String r10 = r0.getFromSoftMvSource()
            java.util.List r7 = r0.getFromSoftMvIds()
            if (r5 == 0) goto Lb7
            java.util.HashMap r0 = r5.getData_map()
            if (r0 == 0) goto Lb7
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r1 = r0.iterator()
        L56:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L76
            java.lang.Object r0 = r1.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList r0 = (com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList) r0
            java.util.List r0 = r0.getTemplate()
            if (r0 != 0) goto L72
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L72:
            kotlin.collections.CollectionsKt.addAll(r2, r0)
            goto L56
        L76:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Lb7
            if (r7 == 0) goto Lb7
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto Lb7
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r2.iterator()
        L8d:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lb9
            java.lang.Object r4 = r5.next()
            r3 = r4
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r3 = (com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel) r3
            long r1 = r3.getType()
            int r0 = (int) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.LIZIZ(r0)
            if (r0 == 0) goto L8d
            java.lang.String r0 = r3.getTemplate_id()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r7, r0)
            if (r0 == 0) goto L8d
            r6.add(r4)
            goto L8d
        Lb7:
            r9 = 0
            goto Lbd
        Lb9:
            int r9 = r6.size()
        Lbd:
            java.lang.String r11 = "slide_bar"
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r8.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            if (r0 == 0) goto Lcf
            java.lang.String r12 = r0.getShootWay()
            if (r12 != 0) goto Ld1
        Lcf:
            java.lang.String r12 = ""
        Ld1:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r8.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()
            java.lang.String r13 = r0.getCreationId()
            if (r13 != 0) goto Le3
            java.lang.String r13 = X.C500380Jd3.LIZ()
        Le3:
            com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor.LJIIJJI(r9, r10, r11, r12, r13, r14)
        Le6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideGenericTemplateComponent.c1(com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideGenericTemplateComponent, com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest, boolean, int, com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData):void");
    }
}
