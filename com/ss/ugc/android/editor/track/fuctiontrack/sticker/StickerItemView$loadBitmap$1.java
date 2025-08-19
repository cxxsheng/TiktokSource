package com.ss.ugc.android.editor.track.fuctiontrack.sticker;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView", f = "StickerItemView.kt", i = {}, l = {378}, m = "loadBitmap", n = {}, s = {})
/* loaded from: classes6.dex */
public final class StickerItemView$loadBitmap$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ StickerItemView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerItemView$loadBitmap$1(StickerItemView stickerItemView, Continuation<? super StickerItemView$loadBitmap$1> continuation) {
        super(continuation);
        this.this$0 = stickerItemView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJII(null, null, 0, 0, this);
    }
}
