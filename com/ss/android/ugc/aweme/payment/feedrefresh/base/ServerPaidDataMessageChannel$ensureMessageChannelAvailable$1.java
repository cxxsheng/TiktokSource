package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$ensureMessageChannelAvailable$1", f = "ServerPaidDataMessageChannel.kt", i = {0, 0}, l = {104, 113, 114}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u242", "this_$iv"}, s = {"L$0", "L$1"})
/* loaded from: classes45.dex */
public final class ServerPaidDataMessageChannel$ensureMessageChannelAvailable$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $onChannelAvailable;
    public final /* synthetic */ ILiveOuterService $outerService;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerPaidDataMessageChannel$ensureMessageChannelAvailable$1(ILiveOuterService iLiveOuterService, Function0<Unit> function0, Continuation<? super ServerPaidDataMessageChannel$ensureMessageChannelAvailable$1> continuation) {
        super(2, continuation);
        this.$outerService = iLiveOuterService;
        this.$onChannelAvailable = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ServerPaidDataMessageChannel$ensureMessageChannelAvailable$1(this.$outerService, this.$onChannelAvailable, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$ensureMessageChannelAvailable$1$2", f = "ServerPaidDataMessageChannel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$ensureMessageChannelAvailable$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $onChannelAvailable;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onChannelAvailable = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$onChannelAvailable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ALog.i("ServerPaidDataMessageChannel", "ensureMessageChannelAvailable: do onChannelAvailable");
                this.$onChannelAvailable.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0086 A[RETURN] */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r5 = 3
            r7 = 2
            r3 = 0
            if (r0 == 0) goto L3a
            r8 = 1
            if (r0 == r8) goto L18
            if (r0 == r7) goto L70
            if (r0 != r5) goto L87
            kotlin.ResultKt.throwOnFailure(r10)
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            java.lang.Object r2 = r9.L$2
            com.ss.aweme.paas.CallResult r2 = (com.ss.aweme.paas.CallResult) r2
            java.lang.Object r1 = r9.L$1
            com.ss.aweme.paas.CallScope r1 = (com.ss.aweme.paas.CallScope) r1
            java.lang.Object r6 = r9.L$0
            com.ss.aweme.paas.CallScope r6 = (com.ss.aweme.paas.CallScope) r6
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r0 = r10.booleanValue()
            if (r0 != 0) goto L32
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L32:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r2.value = r0
            r1.setHasMatched(r8)
            goto L45
        L3a:
            kotlin.ResultKt.throwOnFailure(r10)
            com.ss.aweme.paas.CallScope r6 = new com.ss.aweme.paas.CallScope
            r6.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
        L45:
            boolean r0 = r6.getHasMatched()
            if (r0 != 0) goto L5a
            com.ss.aweme.paas.CallResult r2 = r6.getCallResult()
            java.lang.String r1 = "ServerPaidDataMessageChannel"
            java.lang.String r0 = "live is not a plugin"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r2.value = r0
        L5a:
            r6.getCallResult()
            com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel r1 = com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel.LIZ
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = r9.$outerService
            r9.L$0 = r3
            r9.L$1 = r3
            r9.L$2 = r3
            r9.label = r7
            java.lang.Object r0 = r1.LIZ(r0, r9)
            if (r0 != r4) goto L73
            return r4
        L70:
            kotlin.ResultKt.throwOnFailure(r10)
        L73:
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$ensureMessageChannelAvailable$1$2 r1 = new com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$ensureMessageChannelAvailable$1$2
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r9.$onChannelAvailable
            r1.<init>(r0, r3)
            r9.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r9)
            if (r0 != r4) goto L15
            return r4
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$ensureMessageChannelAvailable$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
