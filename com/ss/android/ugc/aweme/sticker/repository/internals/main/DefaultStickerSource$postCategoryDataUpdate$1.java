package com.ss.android.ugc.aweme.sticker.repository.internals.main;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource", f = "DefaultStickerSource.kt", i = {0, 0, 0, 0, 1}, l = {662, 537}, m = "postCategoryDataUpdate", n = {"this", "categoryEffectModel", "$this$withLock_u24default$iv", "forceUpdate", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0"})
/* loaded from: classes2.dex */
public final class DefaultStickerSource$postCategoryDataUpdate$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DefaultStickerSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultStickerSource$postCategoryDataUpdate$1(DefaultStickerSource defaultStickerSource, Continuation<? super DefaultStickerSource$postCategoryDataUpdate$1> continuation) {
        super(continuation);
        this.this$0 = defaultStickerSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJIIZ(null, false, this);
    }
}
