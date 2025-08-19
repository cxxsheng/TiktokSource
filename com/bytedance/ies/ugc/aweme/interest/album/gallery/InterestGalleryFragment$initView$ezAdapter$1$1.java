package com.bytedance.ies.ugc.aweme.interest.album.gallery;

import X.C565400Lzj;
import X.C847680X7b;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestGalleryFragment$initView$ezAdapter$1$1", f = "InterestGalleryFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class InterestGalleryFragment$initView$ezAdapter$1$1 extends SuspendLambda implements Function2<EzPagingEvent.Success<C565400Lzj>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C847680X7b $this_apply;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestGalleryFragment$initView$ezAdapter$1$1(C847680X7b c847680X7b, Continuation<? super InterestGalleryFragment$initView$ezAdapter$1$1> continuation) {
        super(2, continuation);
        this.$this_apply = c847680X7b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InterestGalleryFragment$initView$ezAdapter$1$1(this.$this_apply, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EzPagingEvent.Success<C565400Lzj> success, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(success, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EzListViewModel ezListViewModel = this.$this_apply.e;
            if (ezListViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ezListViewModel = null;
            }
            if (ezListViewModel.size() > 0) {
                LLLLLL(true, true);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
