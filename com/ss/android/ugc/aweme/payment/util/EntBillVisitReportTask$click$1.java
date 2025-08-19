package com.ss.android.ugc.aweme.payment.util;

import X.C1694510u5W;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.util.EntBillVisitReportTask$click$1", f = "PaymentTeaPerformance.kt", i = {0}, l = {366}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class EntBillVisitReportTask$click$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C1694510u5W this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntBillVisitReportTask$click$1(C1694510u5W c1694510u5W, Continuation<? super EntBillVisitReportTask$click$1> continuation) {
        super(2, continuation);
        this.this$0 = c1694510u5W;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EntBillVisitReportTask$click$1 entBillVisitReportTask$click$1 = new EntBillVisitReportTask$click$1(this.this$0, continuation);
        entBillVisitReportTask$click$1.L$0 = obj;
        return entBillVisitReportTask$click$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                long j = this.this$0.LJI;
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                C1694510u5W c1694510u5W = this.this$0;
                if (c1694510u5W.LJIIIIZZ == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("time out ");
                    sb.append(c1694510u5W.LJI);
                    sb.append("ms");
                    c1694510u5W.LIZIZ(101, StringBuilderCache.release(sb));
                }
            }
        } catch (CancellationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.uti.EntBillVisitReportTask$click$1", "invokeSuspend", "java/util/concurrent/CancellationException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("timeOutJob cacnel:");
            sb2.append(e.getMessage());
            ALog.d("PaymentTeaPerformance", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }
}
