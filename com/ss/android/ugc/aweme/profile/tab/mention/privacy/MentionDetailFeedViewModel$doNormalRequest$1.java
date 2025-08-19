package com.ss.android.ugc.aweme.profile.tab.mention.privacy;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab.mention.privacy.MentionDetailFeedViewModel", f = "MentionDetailFeedViewModel.kt", i = {0, 0}, l = {24}, m = "doNormalRequest", n = {"this", "t"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class MentionDetailFeedViewModel$doNormalRequest$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MentionDetailFeedViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionDetailFeedViewModel$doNormalRequest$1(MentionDetailFeedViewModel mentionDetailFeedViewModel, Continuation<? super MentionDetailFeedViewModel$doNormalRequest$1> continuation) {
        super(continuation);
        this.this$0 = mentionDetailFeedViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Qr0(null, this);
    }
}
