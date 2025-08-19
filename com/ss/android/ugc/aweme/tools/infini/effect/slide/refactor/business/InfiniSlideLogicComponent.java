package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business;

import X.AbstractC2274651Dts;
import X.C0GNE;
import X.C0SGT;
import X.C0SH7;
import X.C0SPH;
import X.C0U7G;
import X.C0U80;
import X.C0U83;
import X.C0U8I;
import X.C0U8N;
import X.C0U8O;
import X.C0U97;
import X.C0UA5;
import X.C0UAZ;
import X.C0UCM;
import X.C1029200cmR;
import X.C1879080ytD;
import X.C2268221DjV;
import X.C417920GKd;
import X.C425070Ges;
import X.C501510Jes;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C707310Ri2;
import X.C708970Rki;
import X.C771500U8b;
import X.C771540U8f;
import X.C772130UAm;
import X.InterfaceC691960QyN;
import X.InterfaceC700130RRo;
import X.InterfaceC725620SRp;
import X.InterfaceC730710Seg;
import X.InterfaceC731390Sfm;
import X.InterfaceC732090Sgu;
import X.InterfaceC740260Su5;
import X.InterfaceC741680SwN;
import X.InterfaceC771110U6o;
import X.InterfaceC771550U8g;
import X.InterfaceC771640U8p;
import X.InterfaceC771650U8q;
import Y.AObjectS288S0100000_18;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.jni.NPGenericClearType;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.experiment.EnableMultiEffectFollowShootConfig;
import com.ss.android.ugc.aweme.pixelplastic.aigc.AigcTemplateCacheManager;
import com.ss.android.ugc.aweme.property.ClearTemplateMemoryCacheOnDestroy;
import com.ss.android.ugc.aweme.property.EnableGenericTemplateImageToVideoMusic;
import com.ss.android.ugc.aweme.property.ToolsEditSlideNleListenerOptimize;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.model.GenericEffectPanelRecommendEvent;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.IGenericTemplateRepository;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.GenericTemplateMusicApplier;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.xray.feature.CreativeNPInjectParams;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelEnable;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.effect.EditorEffect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public abstract class InfiniSlideLogicComponent<API extends C0UA5> extends BaseSlideLogicComponent<API> implements C0UA5 {
    public static final /* synthetic */ KProperty<Object>[] V1;
    public final C680150QfK A;
    public final C680150QfK B;
    public final C680160QfL C;
    public boolean C1;
    public final C680160QfL D;
    public final C680160QfL E;
    public final C680160QfL F;
    public final C680160QfL G;
    public C0SPH H;
    public Effect H0;
    public final Lazy H1;
    public final C680160QfL I;

    /* renamed from: J, reason: collision with root package name */
    public final C680160QfL f13317J;
    public final C694510R5y<GenericEffectPanelRecommendEvent> K;
    public final MutableLiveData<Boolean> L;
    public String L0;
    public final C0U8N L1;
    public final C692300Qyv<Effect> M;
    public final C694510R5y<Effect> N;

    /* renamed from: O, reason: collision with root package name */
    public final C694510R5y<Boolean> f13318O;
    public final C694510R5y<Effect> P;
    public final Lazy P0;
    public final Lazy P1;
    public final C694510R5y<Unit> Q;
    public final C694510R5y<Boolean> R;
    public final MutableLiveData<Boolean> S;
    public boolean T;
    public final Lazy T1;
    public boolean U;
    public final Lazy V;
    public final Lazy V0;
    public InterfaceC741680SwN W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f13319X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f13320Y;
    public TaskStatus Z;
    public final Lazy b1;
    public final Lazy g1;
    public final Lazy p1;
    public final AbstractC2274651Dts u;
    public final Lazy u1;
    public final LifecycleOwner v;
    public final Lazy v1;
    public final C680160QfL w;
    public final C680160QfL x;
    public boolean x1;
    public final C680160QfL y;
    public final Function1<Effect, Boolean> y1;
    public final C680160QfL z;

    public void F4(C771540U8f c771540U8f) {
    }

    public List<InteractStickerStruct> LLD() {
        return null;
    }

    public IGenericTemplateRepository P0() {
        return null;
    }

    @Override // X.C0UA5
    public final MutableLiveData B8() {
        return this.S;
    }

    @Override // X.C0UAC
    public final Effect Ii0() {
        return this.H0;
    }

    @Override // X.C0UAC
    public final C694510R5y LJIIJ() {
        return this.N;
    }

    @Override // X.C0UAC
    public final C694510R5y LLLLLLJ() {
        return this.f13318O;
    }

    @Override // X.C0UAC
    public final C692300Qyv O3() {
        return this.M;
    }

    @Override // X.C0UAC
    public final C694510R5y e0() {
        return this.P;
    }

    @Override // X.C0UA5
    public final boolean e2() {
        return this.C1;
    }

    @Override // X.C0UA5
    public final C694510R5y o() {
        return this.R;
    }

    @Override // X.C0UA5
    public final InterfaceC700130RRo K0() {
        return B();
    }

    public final InterfaceC700130RRo B() {
        return (InterfaceC700130RRo) this.b1.getValue();
    }

    public final C771500U8b I0() {
        return (C771500U8b) this.v1.getValue();
    }

    public final InterfaceC771110U6o N0() {
        return (InterfaceC771110U6o) this.A.getValue(this, V1[4]);
    }

    public final C0U80 O0() {
        return (C0U80) this.B.getValue(this, V1[5]);
    }

    public final C0U8O Q0() {
        return (C0U8O) this.z.getValue(this, V1[3]);
    }

    public final C0U8I T0() {
        return (C0U8I) this.f13317J.getValue(this, V1[18]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent, X.C0UAC
    public final void cancelEffect() {
        z().LJFF(C708970Rki.LIZ(null, null, null, 7));
    }

    @Override // X.C0UA5
    public final InterfaceC691960QyN z() {
        return (InterfaceC691960QyN) this.p1.getValue();
    }

    public final SlideGenericTemplateModel U0() {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        InterfaceC741680SwN interfaceC741680SwN = this.W;
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null) {
            return editPageEffectData.getSlideGenericTemplateModel();
        }
        return null;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (!EditorPerfOptSwitch.LIZ().getSliceSlipBottomStickerLoadMusicPanelOpt()) {
            C501510Jes.LIZ(100L, new ALambdaS849S0100000_18(this, (InfiniSlideLogicComponent<C0UA5>) 620));
        }
    }

    @Override // X.C0UA5
    public final void C0() {
        this.x1 = true;
        this.R.LJI(Boolean.TRUE);
        BaseSlideLogicComponent.D0(this, true, false, null, false, 62);
        C707310Ri2 c707310Ri2WB0 = wB0();
        if (!((ArrayList) c707310Ri2WB0.LJII).isEmpty()) {
            List<SlipEffect> list = c707310Ri2WB0.LJII;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof C0UAZ)) {
                        return;
                    }
                }
            }
        }
        this.j.LJI(Unit.INSTANCE);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent, com.bytedance.als.LogicComponent
    public void onDestroy() {
        super.onDestroy();
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        appGenericTemplateService.LJJIL();
        if (ClearTemplateMemoryCacheOnDestroy.LIZ()) {
            C2268221DjV.LIZ().LJJJLZIJ();
            appGenericTemplateService.LJIJI(NPGenericClearType.Memory);
        }
        C2268221DjV.LIZ().LJJJLZIJ();
        appGenericTemplateService.LJIILLIIL();
        if (ToolsEditSlideNleListenerOptimize.LIZ()) {
            InterfaceC741680SwN interfaceC741680SwNR5 = this.W;
            if (interfaceC741680SwNR5 == null) {
                interfaceC741680SwNR5 = x0().r5();
            }
            interfaceC741680SwNR5.getEditor().LJIJJ.invoke().LJIIJ().L0((INLEListenerCommon) this.P1.getValue());
        }
        C1879080ytD.LIZ = null;
        ((LinkedHashMap) C425070Ges.LIZ).clear();
        C425070Ges.LIZIZ.clear();
        C425070Ges.LIZJ.clear();
        C425070Ges.LIZLLL.clear();
        AigcTemplateCacheManager.LIZ().clear();
        this.H = null;
    }

    @Override // X.C0UA5
    public final void LLJLILLLLZIIL() {
        Iterator<Asset> it = O0().PM().iterator();
        int i = 0;
        while (it.hasNext()) {
            Asset next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Asset asset = next;
            InterfaceC741680SwN interfaceC741680SwNR5 = this.W;
            if (interfaceC741680SwNR5 == null) {
                interfaceC741680SwNR5 = x0().r5();
            }
            int i3 = 0;
            for (Object obj : interfaceC741680SwNR5.getEditor().LJIIJ().LLJ()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) obj;
                String first = interfaceC732090Sgu.getResourceInfo().getFirst();
                C2268221DjV.LIZ().LJJJLZIJ();
                AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
                if (!StringsKt__StringsJVMKt.startsWith(first, CreativeNPInjectParams.LJIIIZ, true) && FileUtils.LIZJ(first)) {
                    String localId = asset.getLocalId();
                    Intrinsics.checkNotNullExpressionValue(localId, "getLocalId(...)");
                    interfaceC732090Sgu.LJIJI(localId, "infiniSlideLogicComponent");
                }
                i3 = i4;
            }
            i = i2;
        }
    }

    public void X0() {
        x0().Ph().observe(this, new AObjectS288S0100000_18(this, 72));
        x0().L40().observe(this, new C1029200cmR(new ALambdaS902S0100000_18(this, (InfiniSlideLogicComponent<C0UA5>) 590)));
        if (((this instanceof InfiniSlideGenericTemplateComponent) || EditGenericEffectPanelEnable.LIZ()) && !CreationReviewerExtKt.LLLLLJIL(getCreationData())) {
            x0().Ec().observe(this, new C1029200cmR(new ALambdaS902S0100000_18(this, (InfiniSlideLogicComponent<C0UA5>) 591)));
        }
        if (CreationReviewerExtKt.LLLLII(getCreationData())) {
            this.L.observe(this, new C1029200cmR(new ALambdaS902S0100000_18(this, (InfiniSlideLogicComponent<C0UA5>) 592)));
        }
        O0().CK().observe(this, new AObjectS288S0100000_18(this, 73));
        O0().W9().observe(this, new AObjectS288S0100000_18(this, 74));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "effectMusicConsumeApi", "getEffectMusicConsumeApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/music/EffectMusicConsumeApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "infiniGenericEffectApi", "getInfiniGenericEffectApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/panel/InfiniGenericEffectApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "effectApplyFeatureAdaptApi", "getEffectApplyFeatureAdaptApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/adapt/EffectApplyFeatureAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "genericEffectCoreApi", "getGenericEffectCoreApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/slide/refactor/business/GenericEffectCoreApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "infiniModeChangeApi", "getInfiniModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "infiniPlayControlApi", "getInfiniPlayControlApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniPlayControlApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "filterRestoreApi", "getFilterRestoreApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterRestoreApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "adjustmentRestoreApi", "getAdjustmentRestoreApi()Lcom/ss/android/ugc/aweme/tools/infini/adjust/InfiniAdjustmentRestoreApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "genericTemplateMusicApi", "getGenericTemplateMusicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/IGenericTemplateMusicApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "cKTemplateApplyApi", "getCKTemplateApplyApi()Lcom/ss/android/ugc/aweme/tools/infini/applytemplate/component/ICKTemplateApplyApi;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(InfiniSlideLogicComponent.class, "slideAigcUgcFusionApi", "getSlideAigcUgcFusionApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/ugcFusion/ISlideAigcUgcFusionApi;", 0);
        Reflection.property1(propertyReference1Impl19);
        V1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19};
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x022d A[PHI: r1
      0x022d: PHI (r1v3 boolean) = (r1v2 boolean), (r1v26 boolean) binds: [B:16:0x003a, B:22:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W0() {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent.W0():void");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent, X.C0UAC
    public final EditInsertPropConfig oj1() {
        EditorComposer infiniEditor;
        EditorEffect effect;
        Boolean autoOpenPanel;
        String propId;
        boolean autoApply;
        boolean autoOpenPanel2;
        if (!CreationReviewerExtKt.LLLLII(getCreationData())) {
            return null;
        }
        if (getCreationData().fromDraft()) {
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            if (!UnifyAIGCEffectConfig.LJFF(getCreationData())) {
                return null;
            }
        }
        EditInsertPropParam editInsertPropParam = getCreationData().getRecordPropModel().getEditInsertPropParam();
        if (editInsertPropParam == null) {
            return null;
        }
        boolean zBooleanValue = true;
        if (CreationReviewerExtKt.LLLLL(getCreationData())) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (CreationReviewerExtKt.y(getCreationData())) {
                propId = editInsertPropParam.getPropId();
                if (!editInsertPropParam.getCustomPropIds().isEmpty()) {
                    arrayList.addAll(editInsertPropParam.getCustomPropIds());
                } else {
                    arrayList.add(propId);
                }
                if (((C0U97) EnableMultiEffectFollowShootConfig.LIZIZ.getValue()).LIZLLL() && EnableMultiEffectFollowShootConfig.LIZIZ()) {
                    arrayList.addAll(editInsertPropParam.getInsertEditPropIds());
                    if (!editInsertPropParam.getInsertTemplateIds().isEmpty()) {
                        arrayList2.addAll(editInsertPropParam.getInsertTemplateIds());
                    }
                }
            } else {
                if (!editInsertPropParam.getInsertEditPropIds().isEmpty()) {
                    List<String> insertEditPropIds = editInsertPropParam.getInsertEditPropIds();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : insertEditPropIds) {
                        if (!Intrinsics.areEqual(obj, editInsertPropParam.getPropId())) {
                            arrayList3.add(obj);
                        }
                    }
                    arrayList.addAll(arrayList3);
                }
                if (!editInsertPropParam.getInsertTemplateIds().isEmpty()) {
                    arrayList2.addAll(editInsertPropParam.getInsertTemplateIds());
                }
                propId = "";
            }
            List listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : listDistinct) {
                if (!StringsKt__StringsKt.isBlank((String) obj2)) {
                    arrayList4.add(obj2);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
            if (!(!mutableList.isEmpty()) && !(!arrayList2.isEmpty())) {
                return null;
            }
            if ((!editInsertPropParam.getInsertEditPropIds().isEmpty()) && (!mutableList.isEmpty()) && editInsertPropParam.getInsertEditPropIds().contains(mutableList.get(0)) && !Intrinsics.areEqual(mutableList.get(0), editInsertPropParam.getPropId())) {
                autoApply = editInsertPropParam.getAutoApply();
                autoOpenPanel2 = editInsertPropParam.getAutoOpenPanel();
            } else {
                autoApply = true;
                autoOpenPanel2 = true;
            }
            if ((!editInsertPropParam.getInsertTemplateIds().isEmpty()) && (true ^ arrayList2.isEmpty()) && editInsertPropParam.getInsertTemplateIds().contains(arrayList2.get(0))) {
                autoApply = editInsertPropParam.getAutoApply();
                autoOpenPanel2 = editInsertPropParam.getAutoOpenPanel();
            }
            Pair pair = new Pair(Boolean.valueOf(autoOpenPanel2), Boolean.valueOf(autoApply));
            boolean zBooleanValue2 = ((Boolean) pair.getFirst()).booleanValue();
            boolean zBooleanValue3 = ((Boolean) pair.getSecond()).booleanValue();
            EditInsertPropConfig editInsertPropConfig = new EditInsertPropConfig(propId, zBooleanValue2, zBooleanValue3, mutableList, arrayList2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("propId:");
            sb.append(propId);
            sb.append(" autoApply:");
            sb.append(zBooleanValue2);
            sb.append(" effectList:");
            sb.append(mutableList);
            sb.append(" templateList:");
            sb.append(arrayList2);
            sb.append(" autoOpen:");
            sb.append(zBooleanValue3);
            C417920GKd.LJI("EditInsertConfig", StringBuilderCache.release(sb));
            return editInsertPropConfig;
        }
        String propId2 = editInsertPropParam.getPropId();
        List<String> customPropIds = editInsertPropParam.getCustomPropIds();
        Creation creation = getCreationData().getCreation();
        if (creation != null && (infiniEditor = creation.getInfiniEditor()) != null && (effect = infiniEditor.getEffect()) != null && (autoOpenPanel = effect.getAutoOpenPanel()) != null) {
            zBooleanValue = autoOpenPanel.booleanValue();
        }
        return new EditInsertPropConfig(propId2, true, zBooleanValue, (List) customPropIds, 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02cc A[PHI: r14
      0x02cc: PHI (r14v1 X.0Sgu) = (r14v0 X.0Sgu), (r14v2 X.0Sgu) binds: [B:91:0x02c8, B:41:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent, com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate() {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent.onCreate():void");
    }

    public final void V0(boolean z) {
        if (z) {
            InterfaceC771640U8p interfaceC771640U8p = (InterfaceC771640U8p) this.D.getValue(this, V1[12]);
            if (interfaceC771640U8p != null) {
                interfaceC771640U8p.XU0(null);
                return;
            }
            return;
        }
        InterfaceC771640U8p interfaceC771640U8p2 = (InterfaceC771640U8p) this.D.getValue(this, V1[12]);
        if (interfaceC771640U8p2 == null) {
            return;
        }
        interfaceC771640U8p2.ej0();
    }

    public final void a1(String value) {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC741680SwN interfaceC741680SwN = this.W;
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            editPageSlideEffectMobModel.setEffectUUidInNle(value);
        }
        this.L0 = value;
    }

    public final void YD0(Effect effect) {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InfiniPackData data2;
        InfiniEditEffectData editPageEffectData2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        if (!GenericTemplateExtKt.isGenericTemplate(effect)) {
            InterfaceC741680SwN interfaceC741680SwN = this.W;
            if (interfaceC741680SwN != null && (data2 = interfaceC741680SwN.getData()) != null && (editPageEffectData2 = data2.getEditPageEffectData()) != null && (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) != null) {
                editPageSlideEffectMobModel2.setEffect(effect);
            }
        } else {
            InterfaceC741680SwN interfaceC741680SwN2 = this.W;
            if (interfaceC741680SwN2 != null && (data = interfaceC741680SwN2.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                editPageSlideEffectMobModel.setEffect(null);
            }
        }
        this.H0 = effect;
        this.i.LJI(new C772130UAm(effect));
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0195  */
    @Override // com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void B0(long r16) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent.B0(long):void");
    }

    @Override // X.C0UA5
    public final void LJJJJL(float f, boolean z) {
        O0().LJJJJL(f, z);
    }

    public static final <API extends C0UA5> void Z0(InfiniSlideLogicComponent<API> infiniSlideLogicComponent, AVMusic aVMusic) {
        CKGenericTemplateModel genericTemplateModel;
        float fY4;
        long j;
        GenericTemplate genericTemplate;
        InterfaceC741680SwN interfaceC741680SwNR5 = infiniSlideLogicComponent.W;
        if (interfaceC741680SwNR5 == null) {
            interfaceC741680SwNR5 = infiniSlideLogicComponent.x0().r5();
        }
        Effect effect = infiniSlideLogicComponent.H0;
        if (effect != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) != null) {
            genericTemplateModel = genericTemplate.getGenericTemplateModel();
        } else {
            genericTemplateModel = null;
        }
        if (EnableGenericTemplateImageToVideoMusic.LIZ() && genericTemplateModel != null && C0U83.LJ(genericTemplateModel)) {
            if (aVMusic != null) {
                j = aVMusic.duration;
            } else {
                j = 5000;
            }
            GenericTemplateMusicApplier.LIZ(interfaceC741680SwNR5, genericTemplateModel, j);
        }
        if (infiniSlideLogicComponent.getCreationData().getEditorData().getAudioData().getMusicModel().getVoiceVolumeDisable()) {
            return;
        }
        if (VolumeAdjustmentOpt.LIZ() && !CreationReviewerExtKt.LLIILII(infiniSlideLogicComponent.getCreationData())) {
            return;
        }
        PackEditorRuntime editor = interfaceC741680SwNR5.getEditor();
        if (aVMusic == null) {
            fY4 = infiniSlideLogicComponent.O0().Y4();
        } else {
            fY4 = 0.0f;
        }
        editor.LJI().f5(fY4);
        if (VolumeAdjustmentOpt.LIZ()) {
            GenericTemplateMusicApplier.LJFF(interfaceC741680SwNR5.getData(), fY4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSlideLogicComponent(LifecycleOwner lifecycleOwner, ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.u = parentScene;
        this.v = lifecycleOwner;
        this.w = C680170QfM.LIZIZ(this.a, InterfaceC771550U8g.class);
        this.x = C680170QfM.LIZIZ(this.a, InfiniMusicPanelComponentApi.class);
        this.y = C680170QfM.LIZIZ(this.a, InterfaceC725620SRp.class);
        this.z = C680170QfM.LIZIZ(this.a, C0U8O.class);
        this.A = C680170QfM.LIZ(this.a, InterfaceC771110U6o.class);
        this.B = C680170QfM.LIZ(this.a, C0U80.class);
        C680170QfM.LIZIZ(this.a, C0GNE.class);
        C680170QfM.LIZIZ(this.a, InterfaceC731390Sfm.class);
        C680170QfM.LIZIZ(this.a, InterfaceC740260Su5.class);
        this.C = C680170QfM.LIZIZ(this.a, C0UCM.class);
        C680170QfM.LIZIZ(this.a, InterfaceC730710Seg.class);
        C680170QfM.LIZ(this.a, EditStickerAdaptApi.class);
        this.D = C680170QfM.LIZIZ(this.a, InterfaceC771640U8p.class);
        this.E = C680170QfM.LIZIZ(this.a, InterfaceC771650U8q.class);
        this.F = C680170QfM.LIZIZ(this.a, C0SGT.class);
        this.G = C680170QfM.LIZIZ(this.a, C0SH7.class);
        C680170QfM.LIZIZ(this.a, C0U7G.class);
        this.I = C680170QfM.LIZIZ(this.a, InfiniMusicPreloadApi.class);
        this.f13317J = C680170QfM.LIZIZ(this.a, C0U8I.class);
        this.K = new C694510R5y<>();
        this.L = new MutableLiveData<>();
        this.M = new C692300Qyv<>(null);
        this.N = new C694510R5y<>();
        this.f13318O = new C694510R5y<>();
        this.P = new C694510R5y<>();
        this.Q = new C694510R5y<>();
        this.R = new C694510R5y<>();
        this.S = new MutableLiveData<>();
        this.T = true;
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, (InfiniSlideLogicComponent<C0UA5>) 621));
        this.L0 = "";
        this.P0 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(604));
        this.V0 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(605));
        this.b1 = LazyKt__LazyJVMKt.lazy(new ALambdaS534S0200000_9((InfiniSlideLogicComponent) this, (InfiniSlideLogicComponent<C0UA5>) diContainer, (ObjectContainer) 99));
        this.g1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, (InfiniSlideLogicComponent<C0UA5>) 614));
        this.p1 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS849S0100000_18(this, (InfiniSlideLogicComponent<C0UA5>) 623));
        this.u1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, (InfiniSlideLogicComponent<C0UA5>) 615));
        this.v1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, (InfiniSlideLogicComponent<C0UA5>) 613));
        this.y1 = new ALambdaS902S0100000_18(this, (InfiniSlideLogicComponent<C0UA5>) 596);
        this.H1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, (InfiniSlideLogicComponent<C0UA5>) 622));
        this.L1 = new C0U8N(this);
        this.P1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, (InfiniSlideLogicComponent<C0UA5>) 618));
        this.T1 = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, (InfiniSlideLogicComponent<C0UA5>) 616));
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x02bf A[PHI: r10
      0x02bf: PHI (r10v3 java.lang.String) = (r10v0 java.lang.String), (r10v4 java.lang.String) binds: [B:83:0x02bd, B:81:0x02ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02cb A[PHI: r10
      0x02cb: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String), (r10v3 java.lang.String) binds: [B:83:0x02bd, B:85:0x02c3, B:87:0x02c9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0UAC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void BI0(java.lang.String r86, boolean r87, boolean r88) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent.BI0(java.lang.String, boolean, boolean):void");
    }
}
