package com.ss.android.ugc.aweme.im.business.sharemergepage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.sharemergepage.CopyRequestShareMergeDataManager", f = "CopyShareMergeDataManager.kt", i = {0, 0, 0, 0}, l = {54}, m = "requestNetMsg", n = {"this", "allList", "localIds", "requestTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes6.dex */
public final class CopyRequestShareMergeDataManager$requestNetMsg$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CopyRequestShareMergeDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopyRequestShareMergeDataManager$requestNetMsg$1(CopyRequestShareMergeDataManager copyRequestShareMergeDataManager, Continuation<? super CopyRequestShareMergeDataManager$requestNetMsg$1> continuation) {
        super(continuation);
        this.this$0 = copyRequestShareMergeDataManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJ(null, null, null, false, this);
    }
}
