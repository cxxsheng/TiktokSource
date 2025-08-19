package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C0GV3;
import X.C0GV4;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationCreatePanelComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<C0GV3, Unit> {
    public AICreationCreatePanelComponent$sceneActions$1$1(Object obj) {
        super(1, obj, AICreationCreatePanelComponent.class, "selectArtStyle", "selectArtStyle(Lcom/ss/android/ugc/aweme/servicimpl/aicreation/model/ArtStyleEffectWrapper$ArtStyleEffect;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0GV3 c0gv3) {
        invoke2(c0gv3);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0GV3 c0gv3) {
        String effect_id;
        Effect effect;
        AICreationCreatePanelComponent aICreationCreatePanelComponent = (AICreationCreatePanelComponent) this.receiver;
        aICreationCreatePanelComponent.f12227m.setValue(c0gv3);
        aICreationCreatePanelComponent.setState(new ALambdaS893S0100000_9(c0gv3, 313));
        String str = aICreationCreatePanelComponent.z0().LIZIZ;
        String str2 = aICreationCreatePanelComponent.z0().LIZJ;
        if (c0gv3 != null && (effect = c0gv3.LIZ) != null) {
            effect_id = effect.getEffect_id();
        } else {
            effect_id = null;
        }
        List<C0GV4> list = aICreationCreatePanelComponent.getState().LIZ;
        if (!(c0gv3 instanceof C0GV4)) {
            c0gv3 = null;
        }
        AIGCMobUtils.LJJIJIL(CollectionsKt___CollectionsKt.indexOf((List<? extends C0GV3>) list, c0gv3) + 1, str, str2, effect_id);
    }
}
