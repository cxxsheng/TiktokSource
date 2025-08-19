package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.request.VerifyPaidVideoRequest;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager$verifyPaidVideoToServer$1", f = "PaidVideoVerifyManager.kt", i = {}, l = {NitaOptAB.OPEN_ALL, 128}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PaidVideoVerifyManager$verifyPaidVideoToServer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ Aweme $aweme;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidVideoVerifyManager$verifyPaidVideoToServer$1(Aweme aweme, String str, Continuation<? super PaidVideoVerifyManager$verifyPaidVideoToServer$1> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.$aid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaidVideoVerifyManager$verifyPaidVideoToServer$1(this.$aweme, this.$aid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = VerifyPaidVideoRequest.LIZ;
            Aweme aweme = this.$aweme;
            this.label = 1;
            obj = VerifyPaidVideoRequest.LIZ(aweme);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Flow flow = (Flow) obj;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(flow, this.$aid);
        this.label = 2;
        if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* renamed from: com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager$verifyPaidVideoToServer$1$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ String a;
        public final /* synthetic */ Flow<Result<BaseResponse>> b;

        public AnonymousClass1(Flow flow, String str) {
            this.a = str;
            this.b = flow;
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x00c9  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            /*
                r11 = this;
                boolean r0 = r13 instanceof com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager$verifyPaidVideoToServer$1$1$emit$1
                if (r0 == 0) goto Lc9
                r4 = r13
                com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager$verifyPaidVideoToServer$1$1$emit$1 r4 = (com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager$verifyPaidVideoToServer$1$1$emit$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto Lc9
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r1 = r4.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r8 = 0
                r9 = 2
                r5 = 1
                if (r0 == 0) goto L31
                if (r0 == r5) goto L29
                if (r0 != r9) goto Ld0
                kotlin.ResultKt.throwOnFailure(r1)
            L26:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L29:
                java.lang.Object r0 = r4.L$0
                com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager$verifyPaidVideoToServer$1$1 r0 = (com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager$verifyPaidVideoToServer$1.AnonymousClass1) r0
                kotlin.ResultKt.throwOnFailure(r1)
                goto Lae
            L31:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlin.Result r12 = (kotlin.Result) r12
                java.lang.Object r0 = r12.m1875unboximpl()
                boolean r0 = kotlin.Result.m1873isSuccessimpl(r0)
                java.lang.String r2 = "PaidVideoVerifyManager"
                if (r0 == 0) goto L73
                com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager r0 = com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager.INSTANCE
                java.lang.String r1 = r11.a
                r0.getClass()
                com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager.LIZ()
                java.util.HashSet<java.lang.String> r0 = com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager.LIZJ
                r0.add(r1)
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "付费视频核销成功 aid="
                r1.append(r0)
                java.lang.String r0 = r11.a
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.android.agilelogger.ALog.i(r2, r0)
                java.util.HashMap<java.lang.String, java.lang.Integer> r1 = com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager.LIZIZ
                java.lang.String r0 = r11.a
                r1.remove(r0)
                r0 = 0
                com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager.LIZ = r0
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L73:
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "付费视频核销失败 3s后重试 aid="
                r1.append(r0)
                java.lang.String r0 = r11.a
                r1.append(r0)
                r0 = 32
                r1.append(r0)
                java.lang.Object r0 = r12.m1875unboximpl()
                java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
                if (r0 == 0) goto Lab
                java.lang.String r0 = r0.getMessage()
            L94:
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.android.agilelogger.ALog.i(r2, r0)
                r4.L$0 = r11
                r4.label = r5
                r0 = 3000(0xbb8, double:1.482E-320)
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r4)
                if (r0 != r3) goto Lad
                return r3
            Lab:
                r0 = r8
                goto L94
            Lad:
                r0 = r11
            Lae:
                kotlinx.coroutines.flow.Flow<kotlin.Result<com.ss.android.ugc.aweme.base.api.BaseResponse>> r5 = r0.b
                r6 = 1
                r10 = r8
                kotlinx.coroutines.flow.Flow r2 = kotlinx.coroutines.flow.FlowKt.retry$default(r5, r6, r8, r9, r10)
                X.098j r1 = new X.098j
                java.lang.String r0 = r0.a
                r1.<init>()
                r4.L$0 = r8
                r4.label = r9
                java.lang.Object r0 = r2.collect(r1, r4)
                if (r0 != r3) goto L26
                return r3
            Lc9:
                com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager$verifyPaidVideoToServer$1$1$emit$1 r4 = new com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager$verifyPaidVideoToServer$1$1$emit$1
                r4.<init>(r11, r13)
                goto L12
            Ld0:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager$verifyPaidVideoToServer$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
