package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$handleLoraUgcCreateStyle$1", f = "AICreationQueueInfoActivity.kt", i = {1, 1}, l = {370, 372, 382}, m = "invokeSuspend", n = {"effect", "startTime"}, s = {"L$0", "J$0"})
/* loaded from: classes2.dex */
public final class AICreationQueueInfoActivity$handleLoraUgcCreateStyle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Float $deviceScore;
    public final /* synthetic */ String $stickerId;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ AICreationQueueInfoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueInfoActivity$handleLoraUgcCreateStyle$1(AICreationQueueInfoActivity aICreationQueueInfoActivity, String str, Float f, Continuation<? super AICreationQueueInfoActivity$handleLoraUgcCreateStyle$1> continuation) {
        super(2, continuation);
        this.this$0 = aICreationQueueInfoActivity;
        this.$stickerId = str;
        this.$deviceScore = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueInfoActivity$handleLoraUgcCreateStyle$1(this.this$0, this.$stickerId, this.$deviceScore, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ea  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$handleLoraUgcCreateStyle$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
