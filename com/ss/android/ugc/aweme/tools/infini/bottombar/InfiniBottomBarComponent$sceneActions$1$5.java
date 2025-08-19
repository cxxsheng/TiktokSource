package com.ss.android.ugc.aweme.tools.infini.bottombar;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniBottomBarComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function1<Function0<? extends Pair<? extends Pair<? extends Integer, ? extends Integer>, ? extends Pair<? extends Integer, ? extends Integer>>>, Unit> {
    public InfiniBottomBarComponent$sceneActions$1$5(Object obj) {
        super(1, obj, InfiniBottomBarComponent.class, "quickPublishBtnLocationAndSize", "quickPublishBtnLocationAndSize(Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Pair<? extends Pair<? extends Integer, ? extends Integer>, ? extends Pair<? extends Integer, ? extends Integer>>> function0) {
        invoke2((Function0<Pair<Pair<Integer, Integer>, Pair<Integer, Integer>>>) function0);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Function0<Pair<Pair<Integer, Integer>, Pair<Integer, Integer>>> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InfiniBottomBarComponent) this.receiver).h = p0;
    }
}
