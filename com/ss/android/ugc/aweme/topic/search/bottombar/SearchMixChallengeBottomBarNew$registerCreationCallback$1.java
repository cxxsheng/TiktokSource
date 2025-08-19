package com.ss.android.ugc.aweme.topic.search.bottombar;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew", f = "SearchMixChallengeBottomBarNew.kt", i = {0, 1}, l = {192, 194}, m = "registerCreationCallback", n = {"this", "this"}, s = {"L$0", "L$0"})
/* loaded from: classes6.dex */
public final class SearchMixChallengeBottomBarNew$registerCreationCallback$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SearchMixChallengeBottomBarNew this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMixChallengeBottomBarNew$registerCreationCallback$1(SearchMixChallengeBottomBarNew searchMixChallengeBottomBarNew, Continuation<? super SearchMixChallengeBottomBarNew$registerCreationCallback$1> continuation) {
        super(continuation);
        this.this$0 = searchMixChallengeBottomBarNew;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(false, this);
    }
}
