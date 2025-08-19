package com.ss.android.ugc.aweme.shortvideo.payment;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.payment.view.PaymentSettingHistoryItemAdapter;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog$initHistoryData$1$1$1", f = "PaymentSettingConnectHistoryDialog.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes21.dex */
public final class PaymentSettingConnectHistoryDialog$initHistoryData$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PaymentSettingConnectHistoryDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentSettingConnectHistoryDialog$initHistoryData$1$1$1(PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog, Continuation<? super PaymentSettingConnectHistoryDialog$initHistoryData$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = paymentSettingConnectHistoryDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentSettingConnectHistoryDialog$initHistoryData$1$1$1(this.this$0, continuation);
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
            if (Intrinsics.areEqual(this.this$0.mCurrentRequestingCursor, this.this$0.mCursor)) {
                return Unit.INSTANCE;
            }
            PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog = this.this$0;
            this.label = 1;
            obj = paymentSettingConnectHistoryDialog.loadAwemeData(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<? extends Aweme> list = (List) obj;
        PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog2 = this.this$0;
        PaymentSettingHistoryItemAdapter paymentSettingHistoryItemAdapter = paymentSettingConnectHistoryDialog2.mAdapter;
        if (paymentSettingHistoryItemAdapter != null) {
            paymentSettingHistoryItemAdapter.LLLLIL(list, paymentSettingConnectHistoryDialog2.mHasMore);
        }
        return Unit.INSTANCE;
    }
}
