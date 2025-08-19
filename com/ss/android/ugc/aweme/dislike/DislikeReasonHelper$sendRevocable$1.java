package com.ss.android.ugc.aweme.dislike;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Result;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.dislike.DislikeReasonHelper$sendRevocable$1", f = "DislikeReasonHelper.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DislikeReasonHelper$sendRevocable$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ Function0<Unit> $fail;
    public final /* synthetic */ Function0<Unit> $success;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DislikeReasonHelper$sendRevocable$1(String str, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super DislikeReasonHelper$sendRevocable$1> continuation) {
        super(2, continuation);
        this.$aid = str;
        this.$fail = function0;
        this.$success = function02;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DislikeReasonHelper$sendRevocable$1(this.$aid, this.$fail, this.$success, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flow(new DislikeReasonHelper$executeApiCall$1(this.$aid, null)), new DislikeReasonHelper$executeApiCall$2(null));
            final Function0<Unit> function0 = this.$fail;
            final Function0<Unit> function02 = this.$success;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.08vp
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                    Function0<Unit> function03;
                    String message;
                    Result result = (Result) obj2;
                    if (Result.m1872isFailureimpl(result.m1875unboximpl())) {
                        Function0<Unit> function04 = function0;
                        if (function04 != null) {
                            function04.invoke();
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(result.m1875unboximpl());
                        if (thM1869exceptionOrNullimpl == null || (message = thM1869exceptionOrNullimpl.getMessage()) == null) {
                            message = "error";
                        }
                        CrashlyticsWrapper.log(message);
                    } else if (Result.m1873isSuccessimpl(result.m1875unboximpl()) && (function03 = function02) != null) {
                        function03.invoke();
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
