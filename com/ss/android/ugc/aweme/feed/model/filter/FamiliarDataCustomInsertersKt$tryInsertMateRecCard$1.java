package com.ss.android.ugc.aweme.feed.model.filter;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertersKt", f = "FamiliarDataCustomInserters.kt", i = {0}, l = {60, 71}, m = "tryInsertMateRecCard", n = {"chain"}, s = {"L$0"})
/* loaded from: classes17.dex */
public final class FamiliarDataCustomInsertersKt$tryInsertMateRecCard$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public FamiliarDataCustomInsertersKt$tryInsertMateRecCard$1(Continuation<? super FamiliarDataCustomInsertersKt$tryInsertMateRecCard$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FamiliarDataCustomInsertersKt.LIZIZ(null, this);
    }
}
