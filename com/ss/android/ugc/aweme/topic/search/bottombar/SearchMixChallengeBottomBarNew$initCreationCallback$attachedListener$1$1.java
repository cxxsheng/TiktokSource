package com.ss.android.ugc.aweme.topic.search.bottombar;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew$initCreationCallback$attachedListener$1$1", f = "SearchMixChallengeBottomBarNew.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SearchMixChallengeBottomBarNew$initCreationCallback$attachedListener$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $attached;
    public int label;
    public final /* synthetic */ SearchMixChallengeBottomBarNew this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMixChallengeBottomBarNew$initCreationCallback$attachedListener$1$1(SearchMixChallengeBottomBarNew searchMixChallengeBottomBarNew, boolean z, Continuation<? super SearchMixChallengeBottomBarNew$initCreationCallback$attachedListener$1$1> continuation) {
        super(1, continuation);
        this.this$0 = searchMixChallengeBottomBarNew;
        this.$attached = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SearchMixChallengeBottomBarNew$initCreationCallback$attachedListener$1$1(this.this$0, this.$attached, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            SearchMixChallengeBottomBarNew searchMixChallengeBottomBarNew = this.this$0;
            boolean z = this.$attached;
            this.label = 1;
            if (searchMixChallengeBottomBarNew.LJ(z, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
