package com.ss.android.ugc.aweme.qrcode.userqr;

import X.C0LXS;
import androidx.lifecycle.MutableLiveData;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.userqr.QRPageViewModel$load$1$3$1", f = "QRPageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class QRPageViewModel$load$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Throwable $it;
    public int label;
    public final /* synthetic */ QRPageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRPageViewModel$load$1$3$1(QRPageViewModel qRPageViewModel, Throwable th, Continuation<? super QRPageViewModel$load$1$3$1> continuation) {
        super(2, continuation);
        this.this$0 = qRPageViewModel;
        this.$it = th;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QRPageViewModel$load$1$3$1(this.this$0, this.$it, continuation);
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
            MutableLiveData<Result<C0LXS>> mutableLiveData = this.this$0.d;
            Throwable runtimeException = this.$it;
            if (runtimeException == null) {
                runtimeException = new RuntimeException("getQRCodeFailed");
            }
            Object objCreateFailure = ResultKt.createFailure(runtimeException);
            Result.m1866constructorimpl(objCreateFailure);
            mutableLiveData.postValue(Result.m1865boximpl(objCreateFailure));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
