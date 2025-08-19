package com.ss.android.ugc.aweme.tools.infini.effect.ai.strategy;

import X.AbstractC418020GKn;
import X.C1G59;
import X.C416440GEl;
import X.C418030GKo;
import X.C418040GKp;
import X.C418050GKq;
import X.C418540GMn;
import X.InterfaceC418000GKl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.loading.AIGCRenderStrategy;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InfiniAICreationPipelineStrategy implements InterfaceC418000GKl {
    public final CreationData LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC418000GKl
    public final AIGCRenderStrategy LIZIZ() {
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        return UnifyAIGCEffectConfig.LJII(this.LIZ);
    }

    public InfiniAICreationPipelineStrategy(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = creationData;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 432));
    }

    @Override // X.InterfaceC418000GKl
    public final AbstractC418020GKn LIZ(EditPageSlideEffectMobModel aiCreationEffectModel, Effect effect) {
        boolean z;
        Boolean boolValueOf;
        String effect_id;
        Intrinsics.checkNotNullParameter(aiCreationEffectModel, "aiCreationEffectModel");
        String effect_source_id = null;
        UnifyAIGCEffectConfig.LIZ.getClass();
        if (!UnifyAIGCEffectConfig.LJIILLIIL(aiCreationEffectModel, null, false, false) && !UnifyAIGCEffectConfig.LJIJI(aiCreationEffectModel, false)) {
            z = false;
        } else {
            z = true;
        }
        boolean zLJIILIIL = UnifyAIGCEffectConfig.LJIILIIL(aiCreationEffectModel);
        C416440GEl c416440GEl = C416440GEl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dependEffectMsg: ");
        sb.append(zLJIILIIL);
        sb.append(" isChildEffect: ");
        if (effect != null) {
            boolValueOf = Boolean.valueOf(C418540GMn.LJJIJIIJIL(effect));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" effect: ");
        if (effect != null) {
            effect_id = effect.getEffect_id();
        } else {
            effect_id = null;
        }
        sb.append(effect_id);
        sb.append("  sourceId: ");
        if (effect != null) {
            effect_source_id = effect.getEffect_source_id();
        }
        sb.append(effect_source_id);
        C1G59.LJIILIIL(c416440GEl, StringBuilderCache.release(sb));
        if (!AigcRefactorMultiModeEnable.LIZ() && !zLJIILIIL) {
            if (!z) {
                if (effect != null) {
                    if (!C418540GMn.LJJJJIZL(effect)) {
                        C418540GMn.LJJJJIZL(effect);
                    }
                }
                return C418040GKp.LIZ;
            }
            return C418050GKq.LIZ;
        }
        if (effect != null && C418540GMn.LJJJJIZL(effect) && zLJIILIIL) {
            return C418030GKo.LIZ;
        }
        if (z || (effect != null && C418540GMn.LJJJJIZL(effect) && !zLJIILIIL)) {
            return C418050GKq.LIZ;
        }
        return C418040GKp.LIZ;
    }
}
