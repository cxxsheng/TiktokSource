package com.bytedance.android.livesdk.tetris;

import X.C1577860r3N;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final /* synthetic */ class PublicScreenTetrominoV2$initEvent$1 extends FunctionReferenceImpl implements Function1<C1577860r3N, Unit> {
    public PublicScreenTetrominoV2$initEvent$1(Object obj) {
        super(1, obj, PublicScreenTetrominoV2.class, "onChangeTextMessageVisEvent", "onChangeTextMessageVisEvent(Lcom/bytedance/android/livesdk/interactivity/service/visibility/ChangeVisibilityEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1577860r3N c1577860r3N) {
        invoke2(c1577860r3N);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1577860r3N p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PublicScreenTetrominoV2) this.receiver).onChangeTextMessageVisEvent(p0);
    }
}
