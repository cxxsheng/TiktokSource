package com.bytedance.android.livesdk.tetris;

import com.bytedance.android.livesdk.event.ISendCommentEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final /* synthetic */ class PublicScreenTetrominoV2$initEvent$4 extends FunctionReferenceImpl implements Function1<ISendCommentEvent, Unit> {
    public PublicScreenTetrominoV2$initEvent$4(Object obj) {
        super(1, obj, PublicScreenTetrominoV2.class, "onSendCommentEvent", "onSendCommentEvent(Lcom/bytedance/android/livesdk/event/ISendCommentEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ISendCommentEvent iSendCommentEvent) {
        invoke2(iSendCommentEvent);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ISendCommentEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PublicScreenTetrominoV2) this.receiver).onSendCommentEvent(p0);
    }
}
