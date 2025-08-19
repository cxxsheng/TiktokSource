package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC1022050cau;
import X.C1021060cZJ;
import X.C1021970cam;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$retryShowBubble$2", f = "MsgReachHandler.kt", i = {0, 0}, l = {921}, m = "invokeSuspend", n = {"retryResultChannel", "tabStatusChangeListener"}, s = {"L$0", "L$1"})
/* loaded from: classes17.dex */
public final class MsgReachHandler$retryShowBubble$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AbstractC1022050cau>, Object> {
    public final /* synthetic */ Function2<C1021060cZJ, DismissReason, Unit> $bubbleDismissCallback;
    public final /* synthetic */ int $id;
    public final /* synthetic */ C1021970cam $newState;
    public final /* synthetic */ AbstractC1022050cau $originResult;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ MsgReachHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MsgReachHandler$retryShowBubble$2(AbstractC1022050cau abstractC1022050cau, MsgReachHandler msgReachHandler, C1021970cam c1021970cam, int i, Function2<? super C1021060cZJ, ? super DismissReason, Unit> function2, Continuation<? super MsgReachHandler$retryShowBubble$2> continuation) {
        super(2, continuation);
        this.$originResult = abstractC1022050cau;
        this.this$0 = msgReachHandler;
        this.$newState = c1021970cam;
        this.$id = i;
        this.$bubbleDismissCallback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MsgReachHandler$retryShowBubble$2 msgReachHandler$retryShowBubble$2 = new MsgReachHandler$retryShowBubble$2(this.$originResult, this.this$0, this.$newState, this.$id, this.$bubbleDismissCallback, continuation);
        msgReachHandler$retryShowBubble$2.L$0 = obj;
        return msgReachHandler$retryShowBubble$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AbstractC1022050cau> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$retryShowBubble$2$1", f = "MsgReachHandler.kt", i = {}, l = {922}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$retryShowBubble$2$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AbstractC1022050cau>, Object> {
        public final /* synthetic */ Channel<AbstractC1022050cau> $retryResultChannel;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Channel<AbstractC1022050cau> channel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$retryResultChannel = channel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$retryResultChannel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AbstractC1022050cau> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Channel<AbstractC1022050cau> channel = this.$retryResultChannel;
                this.label = 1;
                obj = channel.receive(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0112  */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, kotlinx.coroutines.channels.Channel] */
    /* JADX WARN: Type inference failed for: r4v4, types: [kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Type inference failed for: r4v5, types: [kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Type inference failed for: r4v6, types: [kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Type inference failed for: r4v8, types: [kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$retryShowBubble$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
