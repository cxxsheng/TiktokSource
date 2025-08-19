package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C0GY5;
import com.bytedance.scene.navigation.NavigationScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationAddKeywordsPanelComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AICreationAddKeywordsPanelComponent$sceneActions$1$1(Object obj) {
        super(0, obj, AICreationAddKeywordsPanelComponent.class, "clickBack", "clickBack()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        NavigationScene navigationSceneLIZ = C0GY5.LIZ(((AICreationAddKeywordsPanelComponent) this.receiver).a);
        if (navigationSceneLIZ != null) {
            navigationSceneLIZ.onBackPressed();
        }
    }
}
