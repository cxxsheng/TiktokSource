package com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node;

import X.AbstractC1405970ma8;
import X.C1402430mUQ;
import X.C1405580mZV;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node.MomentGroupDataNode$scheduleEngine$1$fetchData$result$1", f = "MomentGroupDataNode.kt", i = {}, l = {209, 216}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class MomentGroupDataNode$scheduleEngine$1$fetchData$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AbstractC1405970ma8<C1402430mUQ>>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MomentGroupDataNode$scheduleEngine$1 this$0;
    public final /* synthetic */ C1405580mZV this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentGroupDataNode$scheduleEngine$1$fetchData$result$1(MomentGroupDataNode$scheduleEngine$1 momentGroupDataNode$scheduleEngine$1, C1405580mZV c1405580mZV, Continuation<? super MomentGroupDataNode$scheduleEngine$1$fetchData$result$1> continuation) {
        super(2, continuation);
        this.this$0 = momentGroupDataNode$scheduleEngine$1;
        this.this$1 = c1405580mZV;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MomentGroupDataNode$scheduleEngine$1$fetchData$result$1 momentGroupDataNode$scheduleEngine$1$fetchData$result$1 = new MomentGroupDataNode$scheduleEngine$1$fetchData$result$1(this.this$0, this.this$1, continuation);
        momentGroupDataNode$scheduleEngine$1$fetchData$result$1.L$0 = obj;
        return momentGroupDataNode$scheduleEngine$1$fetchData$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AbstractC1405970ma8<C1402430mUQ>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7 A[EDGE_INSN: B:53:0x00b7->B:36:0x00b7 BREAK  A[LOOP:0: B:29:0x00a5->B:55:0x00a5], SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node.MomentGroupDataNode$scheduleEngine$1$fetchData$result$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
