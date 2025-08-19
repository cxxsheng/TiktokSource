package com.ss.android.ugc.aweme.fund.transfer.viewmodel;

import Y.AConsumerS100S0100000_13;
import com.ss.android.ugc.aweme.fund.transfer.api.TransferApi;
import com.ss.android.ugc.aweme.fund.transfer.model.GroupSplitBillInfoResponse;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.fund.transfer.viewmodel.GroupSplitBillViewModel$querySplitBillInfo$2", f = "GroupSplitBillViewModel.kt", i = {}, l = {BaseNotice.CREATOR}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GroupSplitBillViewModel$querySplitBillInfo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GroupSplitBillInfoResponse>, Object> {
    public final /* synthetic */ String $orderNo;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupSplitBillViewModel$querySplitBillInfo$2(String str, Continuation<? super GroupSplitBillViewModel$querySplitBillInfo$2> continuation) {
        super(2, continuation);
        this.$orderNo = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupSplitBillViewModel$querySplitBillInfo$2(this.$orderNo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GroupSplitBillInfoResponse> continuation) {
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
            String str = this.$orderNo;
            this.L$0 = str;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            TransferApi.LIZ.getClass();
            cancellableContinuationImpl.invokeOnCancellation(new ALambdaS888S0100000_4(TransferApi.Companion.LIZ().getGroupSplitBillInfo(str).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(cancellableContinuationImpl, (CancellableContinuation<? super GroupSplitBillInfoResponse>) 182), 35), new AConsumerS100S0100000_13((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.fund.transfer.viewmodel.GroupSplitBillViewModel$querySplitBillInfo$2$1$disposable$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    CancellableContinuation<GroupSplitBillInfoResponse> cancellableContinuation = cancellableContinuationImpl;
                    Intrinsics.checkNotNull(th2);
                    Object objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                    cancellableContinuation.resumeWith(objCreateFailure);
                    return Unit.INSTANCE;
                }
            }, 35)), 248));
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
