package com.ss.android.ugc.aweme.mate.apply;

import X.C0G0D;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.apply.MateApplyFragment$observerLoadStatus$1", f = "MateApplyFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateApplyFragment$observerLoadStatus$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateApplyFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateApplyFragment$observerLoadStatus$1(MateApplyFragment mateApplyFragment, Continuation<? super MateApplyFragment$observerLoadStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = mateApplyFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateApplyFragment$observerLoadStatus$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Boolean boolBoxBoolean;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observeRefreshing, isRefreshing: ");
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.this$0.g;
            Boolean boolBoxBoolean2 = null;
            if (doubleBallSwipeRefreshLayout != null) {
                boolBoxBoolean = Boxing.boxBoolean(doubleBallSwipeRefreshLayout.isRefreshing());
            } else {
                boolBoxBoolean = null;
            }
            sb.append(boolBoxBoolean);
            RelationLog.i("Social_Friends_MateApplyFragment", StringBuilderCache.release(sb));
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.this$0.g;
            if (doubleBallSwipeRefreshLayout2 != null) {
                boolBoxBoolean2 = Boxing.boxBoolean(doubleBallSwipeRefreshLayout2.isRefreshing());
            }
            if (!C0G0D.LIZLLL(boolBoxBoolean2)) {
                this.this$0.CV(MateApplyListContainerState.LOADING);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
