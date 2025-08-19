package com.ss.android.ugc.aweme.tools.infini.aienhance.panel;

import androidx.lifecycle.LifecycleOwnerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes6.dex */
public /* synthetic */ class AiEnhancePanelComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public AiEnhancePanelComponent$sceneActions$1$3(Object obj) {
        super(0, obj, AiEnhancePanelComponent.class, "sure", "sure()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AiEnhancePanelComponent aiEnhancePanelComponent = (AiEnhancePanelComponent) this.receiver;
        aiEnhancePanelComponent.getClass();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(aiEnhancePanelComponent), null, null, new AiEnhancePanelComponent$sure$1(aiEnhancePanelComponent, null), 3, null);
    }
}
