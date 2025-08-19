package com.ss.android.ugc.aweme.im.business.sharemergepage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager", f = "ShareMergeDataManager.kt", i = {0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5}, l = {227, 229, 231, 232, 233, 234, 235}, m = "requestMsgList", n = {"this", "this", "it", "this", "it", "this", "it", "this", "it", "this", "it"}, s = {"L$0", "L$0", "L$2", "L$0", "L$2", "L$0", "L$2", "L$0", "L$2", "L$0", "L$2"})
/* loaded from: classes6.dex */
public final class ShareMergeDataManager$requestMsgList$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareMergeDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMergeDataManager$requestMsgList$1(ShareMergeDataManager shareMergeDataManager, Continuation<? super ShareMergeDataManager$requestMsgList$1> continuation) {
        super(continuation);
        this.this$0 = shareMergeDataManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIIZZ(0, null, this);
    }
}
