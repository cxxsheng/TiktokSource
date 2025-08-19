package com.ss.android.ugc.aweme.im.search.repository;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.search.repository.SearchRepository", f = "SearchRepository.kt", i = {}, l = {290}, m = "queryFromServer", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SearchRepository$queryFromServer$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SearchRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchRepository$queryFromServer$1(SearchRepository searchRepository, Continuation<? super SearchRepository$queryFromServer$1> continuation) {
        super(continuation);
        this.this$0 = searchRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
