package com.ss.android.ugc.aweme.im.contactpicker.repository;

import X.C0FDU;
import X.C0FDV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.repository.InactiveMembersRepository$loadData$2$1", f = "InactiveMembersRepository.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class InactiveMembersRepository$loadData$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isLoadingMore;
    public final /* synthetic */ Throwable $throwable;
    public int label;
    public final /* synthetic */ InactiveMembersRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InactiveMembersRepository$loadData$2$1(InactiveMembersRepository inactiveMembersRepository, Throwable th, boolean z, Continuation<? super InactiveMembersRepository$loadData$2$1> continuation) {
        super(2, continuation);
        this.this$0 = inactiveMembersRepository;
        this.$throwable = th;
        this.$isLoadingMore = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InactiveMembersRepository$loadData$2$1(this.this$0, this.$throwable, this.$isLoadingMore, continuation);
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
            this.this$0.l = false;
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InactiveMembersRepository request error: ");
            sb.append(this.$throwable);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            MutableStateFlow<C0FDV> mutableStateFlow = this.this$0.h;
            C0FDU c0fdu = new C0FDU(this.$throwable, this.$isLoadingMore);
            this.label = 1;
            if (mutableStateFlow.emit(c0fdu, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
