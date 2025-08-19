package com.ss.android.ugc.aweme.im.contactpicker.repository;

import X.C0FDT;
import X.C0FDV;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.repository.NotFollowGroupOwnerRepository$loadData$1$1$5", f = "NotFollowGroupOwnerRepository.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NotFollowGroupOwnerRepository$loadData$1$1$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NotFollowGroupOwnerRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotFollowGroupOwnerRepository$loadData$1$1$5(NotFollowGroupOwnerRepository notFollowGroupOwnerRepository, Continuation<? super NotFollowGroupOwnerRepository$loadData$1$1$5> continuation) {
        super(2, continuation);
        this.this$0 = notFollowGroupOwnerRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotFollowGroupOwnerRepository$loadData$1$1$5(this.this$0, continuation);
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
            NotFollowGroupOwnerRepository notFollowGroupOwnerRepository = this.this$0;
            MutableStateFlow<C0FDV> mutableStateFlow = notFollowGroupOwnerRepository.f;
            C0FDT c0fdt = new C0FDT(false, CollectionsKt___CollectionsKt.toList(notFollowGroupOwnerRepository.h), this.this$0.h, false);
            this.label = 1;
            if (mutableStateFlow.emit(c0fdt, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
