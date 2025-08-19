package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.processor;

import X.C0G78;
import X.C0RYS;
import X.C0UAZ;
import X.C2301161EvX;
import X.C2301191Eva;
import X.C2306291F9c;
import X.C699860RQn;
import X.C707510RiM;
import X.C758490TiO;
import X.C772060UAf;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEffect;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateType;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class InfiniDataFilterProcessor extends C707510RiM {
    public final CreationData LIZIZ;
    public final EditInsertPropConfig LIZJ;
    public final Function1<Effect, Boolean> LIZLLL;
    public final Function1<Effect, Boolean> LJ;

    @Override // X.C707510RiM
    public final boolean LIZIZ(SlipEffect slipEffect) {
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        if (LJFF(slipEffect) && !(slipEffect instanceof C0UAZ) && !LIZLLL(C2306291F9c.LIZ(slipEffect))) {
            return false;
        }
        return true;
    }

    @Override // X.C707510RiM
    public final boolean LIZJ(SlipEffect slipEffect) {
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        if (LJFF(slipEffect) && !LIZLLL(C2306291F9c.LIZ(slipEffect))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0TiO] */
    public final boolean LJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<String> allRecordShowPropIds = this.LIZIZ.getRecordPropModel().getAllRecordShowPropIds();
        final Function1<Effect, Boolean> function1 = this.LJ;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C772060UAf(this.LIZLLL), new EffectFilterRegistry.FilterLogic(function1) { // from class: X.0UAg
            public final Function1<Effect, Boolean> LIZIZ;

            @Override // com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry.FilterLogic
            public final Function1<Effect, Boolean> LIZ() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super("livephoto_template", function1);
                Intrinsics.checkNotNullParameter(function1, "filter");
                this.LIZIZ = function1;
            }
        });
        if (CreationReviewerExtKt.LLLLLZIL(this.LIZIZ)) {
            final C0RYS c0rys = new C0RYS();
            listMutableListOf.add(new C772060UAf(new ALambdaS893S0100000_9((C758490TiO) new C0G78(c0rys) { // from class: X.0TiO
                public final C0RYS LIZ;

                {
                    Intrinsics.checkNotNullParameter(c0rys, "toolMusicExtraParser");
                    this.LIZ = c0rys;
                }

                @Override // X.C0G78
                public final boolean LIZ(Effect sticker, String category) {
                    GenericTemplate genericTemplate;
                    CKGenericTemplateModel genericTemplateModel;
                    Intrinsics.checkNotNullParameter(category, "category");
                    Intrinsics.checkNotNullParameter(sticker, "sticker");
                    if (sticker instanceof GenericTemplate) {
                        genericTemplate = (GenericTemplate) sticker;
                    } else {
                        genericTemplate = null;
                    }
                    if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && genericTemplateModel.getType() == GenericTemplateType.LokiEffect.getIndex()) {
                        C0RYS c0rys2 = this.LIZ;
                        String strLIZIZ = C765280TtL.LIZIZ(sticker);
                        c0rys2.getClass();
                        if (C0RYS.LIZ(strLIZIZ) != null) {
                            return true;
                        }
                    }
                    if (this.LIZ.LIZIZ(sticker.getEffectId(), sticker.getSdkExtra()) != null) {
                        return true;
                    }
                    return false;
                }
            }, 920)));
        }
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        if (UnifyAIGCEffectConfig.LJFF(this.LIZIZ)) {
            final ALambdaS482S0200000_9 aLambdaS482S0200000_9 = new ALambdaS482S0200000_9(this, effect, ReportExperiment.MASK_REPORT);
            listMutableListOf.add(new EffectFilterRegistry.FilterLogic(aLambdaS482S0200000_9) { // from class: X.0UAe
                public final Function1<Effect, Boolean> LIZIZ;

                @Override // com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry.FilterLogic
                public final Function1<Effect, Boolean> LIZ() {
                    return this.LIZIZ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super("aigc_ugc_fusion", aLambdaS482S0200000_9);
                    Intrinsics.checkNotNullParameter(aLambdaS482S0200000_9, "filter");
                    this.LIZIZ = aLambdaS482S0200000_9;
                }
            });
        }
        return new EffectFilterRegistry(allRecordShowPropIds, listMutableListOf, this.LIZJ).LIZ(effect);
    }

    public final boolean LJFF(SlipEffect slipEffect) {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraEffect effect;
        Boolean filterBusiness;
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        Effect effectLIZ = C2306291F9c.LIZ(slipEffect);
        if (!C699860RQn.LJIIJJI(effectLIZ) && !LJ(effectLIZ) && ((creation = this.LIZIZ.getCreation()) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (effect = feature.getEffect()) == null || (filterBusiness = effect.getFilterBusiness()) == null || !filterBusiness.booleanValue() || !effectLIZ.isBusiness())) {
            return false;
        }
        return true;
    }

    public final boolean LIZLLL(Effect effect) {
        String effectId;
        CKGenericTemplateModel genericTemplateModel;
        Function0<SlipEffect> function0;
        SlipEffect slipEffectInvoke;
        Intrinsics.checkNotNullParameter(effect, "effect");
        ArrayList arrayList = new ArrayList();
        EditInsertPropConfig editInsertPropConfig = this.LIZJ;
        if (editInsertPropConfig != null) {
            if (editInsertPropConfig.getPropId().length() > 0) {
                arrayList.add(editInsertPropConfig.getPropId());
            }
            List<String> inheritPropList = editInsertPropConfig.getInheritPropList();
            if (inheritPropList != null && !inheritPropList.isEmpty()) {
                List<String> inheritPropList2 = editInsertPropConfig.getInheritPropList();
                Intrinsics.checkNotNull(inheritPropList2);
                arrayList.addAll(inheritPropList2);
            }
        }
        C2301161EvX c2301161EvX = this.LIZ.LIZLLL;
        if (c2301161EvX != null && (function0 = c2301161EvX.LJFF) != null && (slipEffectInvoke = function0.invoke()) != null && GenericEffectPanelModelKt.getModelId(C2306291F9c.LIZ(slipEffectInvoke)).length() > 0) {
            arrayList.add(GenericEffectPanelModelKt.getModelId(C2306291F9c.LIZ(slipEffectInvoke)));
        }
        if (GenericTemplateExtKt.isGenericTemplate(effect)) {
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
            if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (effectId = genericTemplateModel.getTemplate_id()) == null) {
                effectId = "";
            }
        } else {
            effectId = effect.getEffectId();
        }
        return arrayList.contains(effectId);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniDataFilterProcessor(CreationData creationData, C2301191Eva slideConfig, EditInsertPropConfig editInsertPropConfig, Function1<? super Effect, Boolean> templateOfGenericFilter) {
        super(slideConfig);
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        Intrinsics.checkNotNullParameter(templateOfGenericFilter, "templateOfGenericFilter");
        this.LIZIZ = creationData;
        this.LIZJ = editInsertPropConfig;
        this.LIZLLL = templateOfGenericFilter;
        this.LJ = new ALambdaS902S0100000_18(this, 601);
    }
}
