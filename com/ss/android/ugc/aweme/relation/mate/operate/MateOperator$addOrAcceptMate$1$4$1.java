package com.ss.android.ugc.aweme.relation.mate.operate;

import X.InterfaceC19311910aA;
import X.RunnableC553580Lgf;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateResponse;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.relation.mate.operate.MateOperator$addOrAcceptMate$1$4$1", f = "MateOperator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MateOperator$addOrAcceptMate$1$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC19311910aA<AddMateResponse> $callback;
    public final /* synthetic */ Throwable $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateOperator$addOrAcceptMate$1$4$1(Throwable th, InterfaceC19311910aA<AddMateResponse> interfaceC19311910aA, Continuation<? super MateOperator$addOrAcceptMate$1$4$1> continuation) {
        super(2, continuation);
        this.$it = th;
        this.$callback = interfaceC19311910aA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateOperator$addOrAcceptMate$1$4$1(this.$it, this.$callback, continuation);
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
            Throwable th = this.$it;
            String str = "请求失败，请稍后重试";
            if (th instanceof ApiServerException) {
                String errorMsg = ((ApiServerException) th).getErrorMsg();
                if (errorMsg != null && errorMsg.length() > 0) {
                    str = errorMsg;
                }
                FamiliarFeedCommonExtensionsKt.LIZIZ(new RunnableC553580Lgf(str));
            } else {
                FamiliarFeedCommonExtensionsKt.LIZIZ(new RunnableC553580Lgf("请求失败，请稍后重试"));
            }
            InterfaceC19311910aA<AddMateResponse> interfaceC19311910aA = this.$callback;
            if (interfaceC19311910aA != null) {
                interfaceC19311910aA.onRequestFailed(this.$it);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
