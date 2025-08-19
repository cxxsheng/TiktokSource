package com.ss.android.ugc.aweme.tools.infini.aiediting;

import com.ss.android.ugc.aweme.shortvideo.infini.utils.InfiniMobUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class AIImageExpandUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AIImageExpandUIComponent$sceneActions$1$1(Object obj) {
        super(0, obj, AIImageExpandUIComponent.class, "onCancelClick", "onCancelClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AIImageExpandUIComponent aIImageExpandUIComponent = (AIImageExpandUIComponent) this.receiver;
        aIImageExpandUIComponent.s0();
        InfiniMobUtils.Companion.EventBuilder eventBuilderLIZ = InfiniMobUtils.Companion.LIZ(aIImageExpandUIComponent.getCreationData());
        eventBuilderLIZ.LIZJ();
        eventBuilderLIZ.LIZ();
        eventBuilderLIZ.LIZIZ();
        InfiniMobUtils.Companion.EventBuilder.LIZLLL(eventBuilderLIZ);
        InfiniMobUtils.Companion.EventBuilder.LJIIIZ(eventBuilderLIZ);
        eventBuilderLIZ.LJ();
        eventBuilderLIZ.LJI(Long.valueOf(System.currentTimeMillis() - aIImageExpandUIComponent.g), "duration");
        eventBuilderLIZ.LJFF("click_ai_expand_cancel");
    }
}
