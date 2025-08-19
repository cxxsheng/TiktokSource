package com.ss.android.ugc.aweme.sticker;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.InteractStickerServiceImpl", f = "InteractStickerServiceImpl.kt", i = {}, l = {74}, m = "getFlashMobDetailData", n = {}, s = {})
/* loaded from: classes13.dex */
public final class InteractStickerServiceImpl$getFlashMobDetailData$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InteractStickerServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractStickerServiceImpl$getFlashMobDetailData$1(InteractStickerServiceImpl interactStickerServiceImpl, Continuation<? super InteractStickerServiceImpl$getFlashMobDetailData$1> continuation) {
        super(continuation);
        this.this$0 = interactStickerServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(0L, null, this);
    }
}
