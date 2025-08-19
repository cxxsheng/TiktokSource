package com.ss.android.ugc.aweme.im.contactpicker.repository;

import X.C0FDU;
import X.C0FDV;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.repository.FansRepository$loadData$2$1", f = "FansRepository.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FansRepository$loadData$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isFirstPage;
    public final /* synthetic */ Throwable $it;
    public int label;
    public final /* synthetic */ FansRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FansRepository$loadData$2$1(FansRepository fansRepository, Throwable th, boolean z, Continuation<? super FansRepository$loadData$2$1> continuation) {
        super(2, continuation);
        this.this$0 = fansRepository;
        this.$it = th;
        this.$isFirstPage = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FansRepository$loadData$2$1(this.this$0, this.$it, this.$isFirstPage, continuation);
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
            MutableStateFlow<C0FDV> mutableStateFlow = this.this$0.d;
            C0FDU c0fdu = new C0FDU(this.$it, !this.$isFirstPage);
            this.label = 1;
            if (mutableStateFlow.emit(c0fdu, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
