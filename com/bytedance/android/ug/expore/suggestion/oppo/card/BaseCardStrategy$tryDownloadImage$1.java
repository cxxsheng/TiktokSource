package com.bytedance.android.ug.expore.suggestion.oppo.card;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy", f = "BaseCardStrategy.kt", i = {0, 0, 0, 1, 1, 1}, l = {108, 115}, m = "tryDownloadImage", n = {"this", "serviceCard", "itemMessage", "this", "serviceCard", "itemMessage"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes3.dex */
public final class BaseCardStrategy$tryDownloadImage$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BaseCardStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCardStrategy$tryDownloadImage$1(BaseCardStrategy baseCardStrategy, Continuation<? super BaseCardStrategy$tryDownloadImage$1> continuation) {
        super(continuation);
        this.this$0 = baseCardStrategy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIZ(null, null, this);
    }
}
