package com.ss.android.ugc.gamora.recorder.aicreation;

import com.ss.android.ugc.aweme.property.LoraPortraitSupportManage;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public AICreationComponent$sceneActions$1$3(Object obj) {
        super(0, obj, AICreationComponent.class, "loadPortraitModel", "loadPortraitModel()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AICreationComponent aICreationComponent = (AICreationComponent) this.receiver;
        aICreationComponent.getClass();
        if (LoraPortraitSupportManage.LIZ()) {
            LoraPortraitFetcherKt.LIZIZ(FetchPortraitScene.HotOnSelectTab, new AICreationComponent$loadPortraitModel$1(aICreationComponent));
        }
    }
}
