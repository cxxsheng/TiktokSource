package com.ss.android.ugc.aweme.im.business.sharemergepage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.sharemergepage.CopyInlineRequestShareMergeDataManager", f = "CopyShareMergeDataManager.kt", i = {0, 0, 0, 0, 0, 1}, l = {156, 171}, m = "requestNetMsg$suspendImpl", n = {"$this", "needNetMsgIds", "localData", "itemList", "hasDataCache", "inlineMsgs"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0"})
/* loaded from: classes6.dex */
public final class CopyInlineRequestShareMergeDataManager$requestNetMsg$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CopyInlineRequestShareMergeDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopyInlineRequestShareMergeDataManager$requestNetMsg$1(CopyInlineRequestShareMergeDataManager copyInlineRequestShareMergeDataManager, Continuation<? super CopyInlineRequestShareMergeDataManager$requestNetMsg$1> continuation) {
        super(continuation);
        this.this$0 = copyInlineRequestShareMergeDataManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return CopyInlineRequestShareMergeDataManager.LJIILIIL(this.this$0, null, null, null, false, this);
    }
}
