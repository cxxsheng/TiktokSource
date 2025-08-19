package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.initiative;

import X.C0UYV;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.InitiativeLoadType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.initiative.InitiativeLoadMorePresenter$initComponent$1$2", f = "InitiativeLoadMorePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class InitiativeLoadMorePresenter$initComponent$1$2 extends SuspendLambda implements Function2<InitiativeLoadType, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InitiativeLoadMorePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitiativeLoadMorePresenter$initComponent$1$2(InitiativeLoadMorePresenter initiativeLoadMorePresenter, Continuation<? super InitiativeLoadMorePresenter$initComponent$1$2> continuation) {
        super(2, continuation);
        this.this$0 = initiativeLoadMorePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InitiativeLoadMorePresenter$initComponent$1$2 initiativeLoadMorePresenter$initComponent$1$2 = new InitiativeLoadMorePresenter$initComponent$1$2(this.this$0, continuation);
        initiativeLoadMorePresenter$initComponent$1$2.L$0 = obj;
        return initiativeLoadMorePresenter$initComponent$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InitiativeLoadType initiativeLoadType, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(initiativeLoadType, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int i = C0UYV.LIZ[((InitiativeLoadType) this.L$0).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (!this.this$0.v0().isLoadLatest() && this.this$0.v0().hasPre()) {
                            EzListViewModel.loadLatest$default(this.this$0.v0(), false, 0, 3, null);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!this.this$0.v0().isLoadMore() && this.this$0.v0().hasNext()) {
                    EzListViewModel.loadMore$default(this.this$0.v0(), false, 0, 3, null);
                }
            } else if (!this.this$0.v0().isRefresh() && !this.this$0.v0().hasPre() && !this.this$0.v0().hasNext()) {
                EzListViewModel.refresh$default(this.this$0.v0(), false, 1, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
