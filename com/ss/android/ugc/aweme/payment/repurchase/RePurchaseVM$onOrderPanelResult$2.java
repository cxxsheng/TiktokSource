package com.ss.android.ugc.aweme.payment.repurchase;

import X.AnonymousClass0993;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM$onOrderPanelResult$2", f = "RePurchaseVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class RePurchaseVM$onOrderPanelResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ long $endTime;
    public final /* synthetic */ Ref.IntRef $errorCode;
    public final /* synthetic */ Ref.ObjectRef<String> $errorMsg;
    public final /* synthetic */ Function1<String, Unit> $onFailed;
    public final /* synthetic */ long $requestStartTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RePurchaseVM$onOrderPanelResult$2(Aweme aweme, long j, long j2, Ref.IntRef intRef, Ref.ObjectRef<String> objectRef, Function1<? super String, Unit> function1, Continuation<? super RePurchaseVM$onOrderPanelResult$2> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.$endTime = j;
        this.$requestStartTime = j2;
        this.$errorCode = intRef;
        this.$errorMsg = objectRef;
        this.$onFailed = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RePurchaseVM$onOrderPanelResult$2(this.$aweme, this.$endTime, this.$requestStartTime, this.$errorCode, this.$errorMsg, this.$onFailed, continuation);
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
            AnonymousClass0993.LIZIZ(this.$aweme, false, this.$endTime - this.$requestStartTime, Boxing.boxInt(this.$errorCode.element), this.$errorMsg.element);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onOrderPanelResult requestCount 0, error=");
            sb.append(this.$errorMsg.element);
            sb.append(" errorCode=");
            sb.append(this.$errorCode.element);
            ALog.e("RePurchaseVM", StringBuilderCache.release(sb));
            this.$onFailed.invoke(this.$errorMsg.element);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
