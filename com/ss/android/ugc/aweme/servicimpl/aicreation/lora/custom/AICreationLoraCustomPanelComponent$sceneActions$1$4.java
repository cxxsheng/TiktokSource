package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom;

import X.C2274291DtI;
import android.app.Activity;
import com.ss.android.ugc.aweme.aicreation.AICreationLoraRefImgEnterAlbumAction;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationLoraCustomPanelComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    public AICreationLoraCustomPanelComponent$sceneActions$1$4(Object obj) {
        super(0, obj, AICreationLoraCustomPanelComponent.class, "clickRefImageEntry", "clickRefImageEntry()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String effectId;
        Effect effect;
        AICreationLoraCustomPanelComponent aICreationLoraCustomPanelComponent = (AICreationLoraCustomPanelComponent) this.receiver;
        String str = "lora_ai_main_page";
        Effect effect2 = null;
        if (!Intrinsics.areEqual(aICreationLoraCustomPanelComponent.t0().LJIIJJI, "lora_ai_main_page")) {
            if (Intrinsics.areEqual(aICreationLoraCustomPanelComponent.t0().LJIIJJI, "inspiration")) {
                str = "aigc_create_page";
            } else {
                str = null;
            }
        }
        Activity activityLJ = C2274291DtI.LJ(aICreationLoraCustomPanelComponent);
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParamsS0 = aICreationLoraCustomPanelComponent.s0();
        if (aICreationLoraCustomBusinessParamsS0 != null && (effect = aICreationLoraCustomBusinessParamsS0.f) != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParamsS02 = aICreationLoraCustomPanelComponent.s0();
        if (aICreationLoraCustomBusinessParamsS02 != null) {
            effect2 = aICreationLoraCustomBusinessParamsS02.f;
        }
        new AICreationLoraRefImgEnterAlbumAction(activityLJ, effectId, effect2, aICreationLoraCustomPanelComponent.getShortVideoContext(), aICreationLoraCustomPanelComponent.t0().LJIIIZ, str).LIZ();
    }
}
