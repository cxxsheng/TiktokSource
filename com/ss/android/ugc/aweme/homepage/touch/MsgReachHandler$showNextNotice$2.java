package com.ss.android.ugc.aweme.homepage.touch;

import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler;
import com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$showNextNotice$2", f = "MsgReachHandler.kt", i = {0, 0, 2, 2, 2}, l = {1311, 983, 1321, 993, 1015, 1020, 1025}, m = "invokeSuspend", n = {"nextEntity", "$this$withLock_u24default$iv", "$this$withContext", "nextEntity", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
/* loaded from: classes17.dex */
public final class MsgReachHandler$showNextNotice$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MsgReachHandler.MsgReachNextSignal $from;
    public final /* synthetic */ int $id;
    public final /* synthetic */ ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> $triggerNext;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ MsgReachHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachHandler$showNextNotice$2(int i, MsgReachHandler.MsgReachNextSignal msgReachNextSignal, MsgReachHandler msgReachHandler, ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> conflatedEventBus, Continuation<? super MsgReachHandler$showNextNotice$2> continuation) {
        super(2, continuation);
        this.$id = i;
        this.$from = msgReachNextSignal;
        this.this$0 = msgReachHandler;
        this.$triggerNext = conflatedEventBus;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MsgReachHandler$showNextNotice$2 msgReachHandler$showNextNotice$2 = new MsgReachHandler$showNextNotice$2(this.$id, this.$from, this.this$0, this.$triggerNext, continuation);
        msgReachHandler$showNextNotice$2.L$0 = obj;
        return msgReachHandler$showNextNotice$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0278 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$showNextNotice$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
