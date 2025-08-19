package com.ss.android.ugc.aweme.trends.collect;

import X.AbstractC1335980klF;
import X.C1335420kkL;
import X.C1335960klD;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.Lazy;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.trends.collect.TrendsCollectRequester$addCollectEnhance$disposable$1", f = "TrendsCollectRequester.kt", i = {0, 0}, l = {87, 99, 100}, m = "invokeSuspend", n = {"params", "paramsMaterial"}, s = {"L$0", "L$1"})
/* loaded from: classes22.dex */
public final class TrendsCollectRequester$addCollectEnhance$disposable$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $collect;
    public final /* synthetic */ C1335420kkL $collectData;
    public final /* synthetic */ Function2<Boolean, Exception, Unit> $fail;
    public final /* synthetic */ long $onStartRequestTime;
    public final /* synthetic */ Function2<Boolean, AbstractC1335980klF, Unit> $success;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ C1335960klD this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TrendsCollectRequester$addCollectEnhance$disposable$1(C1335420kkL c1335420kkL, C1335960klD c1335960klD, Function2<? super Boolean, ? super Exception, Unit> function2, boolean z, long j, Function2<? super Boolean, ? super AbstractC1335980klF, Unit> function22, Continuation<? super TrendsCollectRequester$addCollectEnhance$disposable$1> continuation) {
        super(2, continuation);
        this.$collectData = c1335420kkL;
        this.this$0 = c1335960klD;
        this.$fail = function2;
        this.$collect = z;
        this.$onStartRequestTime = j;
        this.$success = function22;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TrendsCollectRequester$addCollectEnhance$disposable$1(this.$collectData, this.this$0, this.$fail, this.$collect, this.$onStartRequestTime, this.$success, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.trends.collect.TrendsCollectRequester$addCollectEnhance$disposable$1$1", f = "TrendsCollectRequester.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.trends.collect.TrendsCollectRequester$addCollectEnhance$disposable$1$1, reason: invalid class name */
    /* loaded from: classes9.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $collect;
        public final /* synthetic */ C1335420kkL $collectData;
        public final /* synthetic */ Function2<Boolean, Exception, Unit> $fail;
        public final /* synthetic */ long $onStartRequestTime;
        public final /* synthetic */ Object $result;
        public final /* synthetic */ Function2<Boolean, AbstractC1335980klF, Unit> $success;
        public int label;
        public final /* synthetic */ C1335960klD this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Object obj, C1335960klD c1335960klD, Function2<? super Boolean, ? super Exception, Unit> function2, boolean z, C1335420kkL c1335420kkL, long j, Function2<? super Boolean, ? super AbstractC1335980klF, Unit> function22, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$result = obj;
            this.this$0 = c1335960klD;
            this.$fail = function2;
            this.$collect = z;
            this.$collectData = c1335420kkL;
            this.$onStartRequestTime = j;
            this.$success = function22;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$result, this.this$0, this.$fail, this.$collect, this.$collectData, this.$onStartRequestTime, this.$success, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.$result;
                C1335960klD c1335960klD = this.this$0;
                Function2<Boolean, Exception, Unit> function2 = this.$fail;
                boolean z = this.$collect;
                C1335420kkL c1335420kkL = this.$collectData;
                long j = this.$onStartRequestTime;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj2);
                if (thM1869exceptionOrNullimpl != null) {
                    c1335960klD.LIZLLL(function2, z, c1335420kkL, j, thM1869exceptionOrNullimpl);
                }
                C1335960klD c1335960klD2 = this.this$0;
                Function2<Boolean, AbstractC1335980klF, Unit> function22 = this.$success;
                boolean z2 = this.$collect;
                C1335420kkL c1335420kkL2 = this.$collectData;
                long j2 = this.$onStartRequestTime;
                if (Result.m1873isSuccessimpl(obj2)) {
                    c1335960klD2.getClass();
                    if (function22 != 0) {
                        function22.invoke(Boolean.valueOf(z2), obj2);
                    }
                    Lazy lazy = TrendsDetailMobUtils.LIZ;
                    TrendsDetailMobUtils.LJIILJJIL(c1335420kkL2, System.currentTimeMillis() - j2, ObjectExtKt.toInt(true));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0314 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 797
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.collect.TrendsCollectRequester$addCollectEnhance$disposable$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
