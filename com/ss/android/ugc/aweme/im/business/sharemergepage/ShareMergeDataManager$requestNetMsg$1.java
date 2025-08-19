package com.ss.android.ugc.aweme.im.business.sharemergepage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager", f = "ShareMergeDataManager.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {297}, m = "requestNetMsg$suspendImpl", n = {"$this", "needNetMsgIds", "localData", "itemList", "netMsg", "hasDataCache", "requestTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "J$0"})
/* loaded from: classes6.dex */
public final class ShareMergeDataManager$requestNetMsg$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareMergeDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMergeDataManager$requestNetMsg$1(ShareMergeDataManager shareMergeDataManager, Continuation<? super ShareMergeDataManager$requestNetMsg$1> continuation) {
        super(continuation);
        this.this$0 = shareMergeDataManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ShareMergeDataManager.LJIIJJI(this.this$0, null, null, null, false, this);
    }
}
