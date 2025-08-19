package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C421110GWk;
import com.bytedance.als.ui.UIStateComponent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationAddKeywordsPanelComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<List<? extends C421110GWk>, Unit> {
    public AICreationAddKeywordsPanelComponent$sceneActions$1$4(Object obj) {
        super(1, obj, AICreationAddKeywordsPanelComponent.class, "setInitialKeywords", "setInitialKeywords(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends C421110GWk> list) {
        invoke2((List<C421110GWk>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<C421110GWk> list) {
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        uIStateComponent.setState(new ALambdaS893S0100000_9((List) list, 308));
    }
}
