package com.bytedance.android.livesdk.tetris;

import X.C1587360rIh;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes27.dex */
public final /* synthetic */ class PublicScreenTetrominoV2$initEvent$2 extends FunctionReferenceImpl implements Function1<C1587360rIh, Unit> {
    public PublicScreenTetrominoV2$initEvent$2(Object obj) {
        super(1, obj, PublicScreenTetrominoV2.class, "onDialogExpandEvent", "onDialogExpandEvent(Lcom/bytedance/android/livesdk/chatroom/event/DialogExpandEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1587360rIh c1587360rIh) {
        invoke2(c1587360rIh);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1587360rIh c1587360rIh) {
        ((PublicScreenTetrominoV2) this.receiver).onDialogExpandEvent(c1587360rIh);
    }
}
