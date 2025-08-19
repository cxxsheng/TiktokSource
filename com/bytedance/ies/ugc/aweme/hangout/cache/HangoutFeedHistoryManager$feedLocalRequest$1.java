package com.bytedance.ies.ugc.aweme.hangout.cache;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager", f = "HangoutFeedHistoryManager.kt", i = {}, l = {118}, m = "feedLocalRequest", n = {}, s = {})
/* loaded from: classes36.dex */
public final class HangoutFeedHistoryManager$feedLocalRequest$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ HangoutFeedHistoryManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HangoutFeedHistoryManager$feedLocalRequest$1(HangoutFeedHistoryManager hangoutFeedHistoryManager, Continuation<? super HangoutFeedHistoryManager$feedLocalRequest$1> continuation) {
        super(continuation);
        this.this$0 = hangoutFeedHistoryManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
