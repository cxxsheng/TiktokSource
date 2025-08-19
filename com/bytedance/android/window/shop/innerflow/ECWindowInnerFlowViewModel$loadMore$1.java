package com.bytedance.android.window.shop.innerflow;

import X.AbstractC547270LRq;
import X.C547290LRs;
import X.C547300LRt;
import X.C547310LRu;
import X.C547320LRv;
import X.InterfaceC547280LRr;
import com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRepo;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.window.shop.innerflow.ECWindowInnerFlowViewModel$loadMore$1", f = "ECWindowInnerFlowViewModel.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ECWindowInnerFlowViewModel$loadMore$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC547280LRr $callback;
    public int label;
    public final /* synthetic */ ECWindowInnerFlowViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowInnerFlowViewModel$loadMore$1(ECWindowInnerFlowViewModel eCWindowInnerFlowViewModel, InterfaceC547280LRr interfaceC547280LRr, Continuation<? super ECWindowInnerFlowViewModel$loadMore$1> continuation) {
        super(2, continuation);
        this.this$0 = eCWindowInnerFlowViewModel;
        this.$callback = interfaceC547280LRr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECWindowInnerFlowViewModel$loadMore$1(this.this$0, this.$callback, continuation);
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
            ECWindowInnerFlowRepo eCWindowInnerFlowRepo = (ECWindowInnerFlowRepo) this.this$0.f.getValue();
            this.label = 1;
            obj = eCWindowInnerFlowRepo.LIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AbstractC547270LRq abstractC547270LRq = (AbstractC547270LRq) obj;
        if (abstractC547270LRq instanceof C547310LRu) {
            this.$callback.LIZIZ((List) ((C547310LRu) abstractC547270LRq).LIZ);
        } else if (abstractC547270LRq instanceof C547290LRs) {
            this.$callback.onError();
        } else if (abstractC547270LRq instanceof C547320LRv) {
            this.$callback.LIZ();
        } else if (!(abstractC547270LRq instanceof C547300LRt)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
