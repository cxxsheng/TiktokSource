package com.bytedance.android.livesdk.vscore_impl.paidlive.scene;

import X.AbstractC909630Zfa;
import X.C07VM;
import X.C07W4;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final /* synthetic */ class BasePaidScene$createStateMachine$1 extends FunctionReferenceImpl implements Function1<AbstractC909630Zfa<? extends PaidSceneState, ? extends C07VM, ? extends C07W4>, Unit> {
    public BasePaidScene$createStateMachine$1(Object obj) {
        super(1, obj, BasePaidScene.class, "onStateTransition", "onStateTransition(Lcom/bytedance/android/live/core/utils/StateMachine$Transition;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC909630Zfa<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> abstractC909630Zfa) {
        invoke2(abstractC909630Zfa);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC909630Zfa<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((BasePaidScene) this.receiver).LJJIIZ(p0);
    }
}
