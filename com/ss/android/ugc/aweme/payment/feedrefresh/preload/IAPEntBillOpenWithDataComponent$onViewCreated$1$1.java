package com.ss.android.ugc.aweme.payment.feedrefresh.preload;

import X.C1573880qwx;
import com.ss.android.ugc.aweme.payment.experiment.PlayletInnerEntBillUsePopupInject;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent$onViewCreated$1$1", f = "IAPEntBillOpenWithDataComponent.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class IAPEntBillOpenWithDataComponent$onViewCreated$1$1 extends SuspendLambda implements Function2<C1573880qwx, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ IAPEntBillOpenWithDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAPEntBillOpenWithDataComponent$onViewCreated$1$1(IAPEntBillOpenWithDataComponent iAPEntBillOpenWithDataComponent, Continuation<? super IAPEntBillOpenWithDataComponent$onViewCreated$1$1> continuation) {
        super(2, continuation);
        this.this$0 = iAPEntBillOpenWithDataComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IAPEntBillOpenWithDataComponent$onViewCreated$1$1 iAPEntBillOpenWithDataComponent$onViewCreated$1$1 = new IAPEntBillOpenWithDataComponent$onViewCreated$1$1(this.this$0, continuation);
        iAPEntBillOpenWithDataComponent$onViewCreated$1$1.L$0 = obj;
        return iAPEntBillOpenWithDataComponent$onViewCreated$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1573880qwx c1573880qwx, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1573880qwx, continuation)).invokeSuspend(Unit.INSTANCE);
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
            C1573880qwx c1573880qwx = (C1573880qwx) this.L$0;
            if (!PlayletInnerEntBillUsePopupInject.LIZIZ()) {
                return Unit.INSTANCE;
            }
            IAPEntBillOpenWithDataComponent iAPEntBillOpenWithDataComponent = this.this$0;
            this.label = 1;
            if (iAPEntBillOpenWithDataComponent.LJLIL(c1573880qwx, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
