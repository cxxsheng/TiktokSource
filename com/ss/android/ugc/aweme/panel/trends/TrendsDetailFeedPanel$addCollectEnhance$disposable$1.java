package com.ss.android.ugc.aweme.panel.trends;

import X.AbstractC1335980klF;
import X.C1339450kqq;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.panel.trends.TrendsDetailFeedPanel$addCollectEnhance$disposable$1", f = "TrendsDetailFeedPanel.kt", i = {0, 0}, l = {448, 460, 461}, m = "invokeSuspend", n = {"params", "paramsMaterial"}, s = {"L$0", "L$1"})
/* loaded from: classes22.dex */
public final class TrendsDetailFeedPanel$addCollectEnhance$disposable$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1339450kqq $defer;
    public final /* synthetic */ long $onMobLoadStartTime;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ TrendsDetailFeedPanel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsDetailFeedPanel$addCollectEnhance$disposable$1(TrendsDetailFeedPanel trendsDetailFeedPanel, long j, C1339450kqq c1339450kqq, Continuation<? super TrendsDetailFeedPanel$addCollectEnhance$disposable$1> continuation) {
        super(2, continuation);
        this.this$0 = trendsDetailFeedPanel;
        this.$onMobLoadStartTime = j;
        this.$defer = c1339450kqq;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TrendsDetailFeedPanel$addCollectEnhance$disposable$1(this.this$0, this.$onMobLoadStartTime, this.$defer, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.panel.trends.TrendsDetailFeedPanel$addCollectEnhance$disposable$1$1", f = "TrendsDetailFeedPanel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.panel.trends.TrendsDetailFeedPanel$addCollectEnhance$disposable$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ C1339450kqq $defer;
        public final /* synthetic */ long $onMobLoadStartTime;
        public final /* synthetic */ Object $result;
        public int label;
        public final /* synthetic */ TrendsDetailFeedPanel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Object obj, TrendsDetailFeedPanel trendsDetailFeedPanel, long j, C1339450kqq c1339450kqq, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$result = obj;
            this.this$0 = trendsDetailFeedPanel;
            this.$onMobLoadStartTime = j;
            this.$defer = c1339450kqq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$result, this.this$0, this.$onMobLoadStartTime, this.$defer, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.$result;
                TrendsDetailFeedPanel trendsDetailFeedPanel = this.this$0;
                long j = this.$onMobLoadStartTime;
                C1339450kqq c1339450kqq = this.$defer;
                if (Result.m1869exceptionOrNullimpl(obj2) != null) {
                    trendsDetailFeedPanel.M();
                    trendsDetailFeedPanel.P(0, j, true);
                    c1339450kqq.close();
                }
                TrendsDetailFeedPanel trendsDetailFeedPanel2 = this.this$0;
                long j2 = this.$onMobLoadStartTime;
                C1339450kqq c1339450kqq2 = this.$defer;
                if (Result.m1873isSuccessimpl(obj2)) {
                    trendsDetailFeedPanel2.Q(true, j2, (AbstractC1335980klF) obj2);
                    c1339450kqq2.close();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0316 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 799
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.panel.trends.TrendsDetailFeedPanel$addCollectEnhance$disposable$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
