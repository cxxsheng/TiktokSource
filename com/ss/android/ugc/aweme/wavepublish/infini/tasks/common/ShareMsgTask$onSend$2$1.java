package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.C755800Te3;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask$onSend$2$1", f = "ShareMsgTask.kt", i = {0, 1, 1, 2}, l = {184, 189, 211}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "result", "publishService"}, s = {"L$0", "L$0", "L$1", "L$0"})
/* loaded from: classes11.dex */
public final class ShareMsgTask$onSend$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<Boolean> $cont;
    public final /* synthetic */ C755800Te3 $infiniParam;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ ShareMsgTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShareMsgTask$onSend$2$1(C755800Te3 c755800Te3, ShareMsgTask shareMsgTask, Continuation<? super Boolean> continuation, Continuation<? super ShareMsgTask$onSend$2$1> continuation2) {
        super(2, continuation2);
        this.$infiniParam = c755800Te3;
        this.this$0 = shareMsgTask;
        this.$cont = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShareMsgTask$onSend$2$1 shareMsgTask$onSend$2$1 = new ShareMsgTask$onSend$2$1(this.$infiniParam, this.this$0, this.$cont, continuation);
        shareMsgTask$onSend$2$1.L$0 = obj;
        return shareMsgTask$onSend$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b4  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask$onSend$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
