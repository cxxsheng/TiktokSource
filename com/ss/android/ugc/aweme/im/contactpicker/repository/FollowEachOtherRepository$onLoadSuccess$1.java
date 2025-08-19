package com.ss.android.ugc.aweme.im.contactpicker.repository;

import X.C0FDT;
import X.C0FDV;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.repository.FollowEachOtherRepository$onLoadSuccess$1", f = "FollowEachOtherRepository.kt", i = {}, l = {BaseNotice.CREATOR}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FollowEachOtherRepository$onLoadSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $hasMore;
    public final /* synthetic */ List<IMContact> $list;
    public int label;
    public final /* synthetic */ FollowEachOtherRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowEachOtherRepository$onLoadSuccess$1(FollowEachOtherRepository followEachOtherRepository, List<IMContact> list, boolean z, Continuation<? super FollowEachOtherRepository$onLoadSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = followEachOtherRepository;
        this.$list = list;
        this.$hasMore = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FollowEachOtherRepository$onLoadSuccess$1(this.this$0, this.$list, this.$hasMore, continuation);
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
            FollowEachOtherRepository followEachOtherRepository = this.this$0;
            MutableStateFlow<C0FDV> mutableStateFlow = followEachOtherRepository.c;
            C0FDT c0fdt = new C0FDT(false, followEachOtherRepository.b.LIZ(), this.$list, this.$hasMore);
            this.label = 1;
            if (mutableStateFlow.emit(c0fdt, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
