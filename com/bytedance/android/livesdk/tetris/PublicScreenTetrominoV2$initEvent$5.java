package com.bytedance.android.livesdk.tetris;

import com.bytedance.android.live.browser.jsbridge.event.OpenCommentPanelEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final /* synthetic */ class PublicScreenTetrominoV2$initEvent$5 extends FunctionReferenceImpl implements Function1<OpenCommentPanelEvent, Unit> {
    public PublicScreenTetrominoV2$initEvent$5(Object obj) {
        super(1, obj, PublicScreenTetrominoV2.class, "onOpenCommentPanelEvent", "onOpenCommentPanelEvent(Lcom/bytedance/android/live/browser/jsbridge/event/OpenCommentPanelEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(OpenCommentPanelEvent openCommentPanelEvent) {
        invoke2(openCommentPanelEvent);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(OpenCommentPanelEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PublicScreenTetrominoV2) this.receiver).onOpenCommentPanelEvent(p0);
    }
}
