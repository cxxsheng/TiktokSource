package com.ss.android.ugc.aweme.im.business.sharemergepage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager", f = "ShareMergeDataManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {181, 188}, m = "getOriginData", n = {"this", "localData", "netMsg", "hasDataCache", "this", "localData", "netMsg", "hasDataCache"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0"})
/* loaded from: classes6.dex */
public final class ShareMergeDataManager$getOriginData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareMergeDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMergeDataManager$getOriginData$1(ShareMergeDataManager shareMergeDataManager, Continuation<? super ShareMergeDataManager$getOriginData$1> continuation) {
        super(continuation);
        this.this$0 = shareMergeDataManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(null, false, this);
    }
}
