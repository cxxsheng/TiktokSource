package com.ss.android.ugc.aweme.lvideo.filter;

import X.C2398509Lg;
import X.InterfaceC2398009Lb;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lvideo.filter.ResultType;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterFragment$observeUIState$1$3", f = "TheaterFilterFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TheaterFilterFragment$observeUIState$1$3 extends SuspendLambda implements Function2<C2398509Lg, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ TheaterFilterFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterFilterFragment$observeUIState$1$3(TheaterFilterFragment theaterFilterFragment, Continuation<? super TheaterFilterFragment$observeUIState$1$3> continuation) {
        super(2, continuation);
        this.this$0 = theaterFilterFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TheaterFilterFragment$observeUIState$1$3 theaterFilterFragment$observeUIState$1$3 = new TheaterFilterFragment$observeUIState$1$3(this.this$0, continuation);
        theaterFilterFragment$observeUIState$1$3.L$0 = obj;
        return theaterFilterFragment$observeUIState$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C2398509Lg c2398509Lg, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c2398509Lg, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final C2398509Lg c2398509Lg = (C2398509Lg) this.L$0;
            ListAdapter listAdapter = (ListAdapter) this.this$0.p.getValue();
            List<InterfaceC2398009Lb> list = c2398509Lg.LIZIZ;
            final TheaterFilterFragment theaterFilterFragment = this.this$0;
            listAdapter.submitList(list, new Runnable() { // from class: X.09Lf
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
                @Override // java.lang.Runnable
                public final void run() {
                    if (c2398509Lg.LIZ == ResultType.REFRESH && theaterFilterFragment._$_findCachedViewById(R.id.recycler_view) != null) {
                        ((RecyclerView) theaterFilterFragment._$_findCachedViewById(R.id.recycler_view)).scrollToPosition(0);
                        if (((OScrollStateHelper) theaterFilterFragment.q.getValue()).d != null) {
                            ((OScrollStateHelper) theaterFilterFragment.q.getValue()).LIZLLL(CardContextState.TriggerReason.INIT);
                        }
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = Unit.INSTANCE;
                        }
                        callScope.getCallResult();
                    }
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
