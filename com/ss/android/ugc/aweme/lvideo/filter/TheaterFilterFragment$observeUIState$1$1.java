package com.ss.android.ugc.aweme.lvideo.filter;

import X.C2398609Lh;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterFragment$observeUIState$1$1", f = "TheaterFilterFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TheaterFilterFragment$observeUIState$1$1 extends SuspendLambda implements Function2<PageStatus, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ TheaterFilterFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterFilterFragment$observeUIState$1$1(TheaterFilterFragment theaterFilterFragment, Continuation<? super TheaterFilterFragment$observeUIState$1$1> continuation) {
        super(2, continuation);
        this.this$0 = theaterFilterFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TheaterFilterFragment$observeUIState$1$1 theaterFilterFragment$observeUIState$1$1 = new TheaterFilterFragment$observeUIState$1$1(this.this$0, continuation);
        theaterFilterFragment$observeUIState$1$1.L$0 = obj;
        return theaterFilterFragment$observeUIState$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PageStatus pageStatus, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(pageStatus, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int i = C2398609Lh.LIZ[((PageStatus) this.L$0).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ((DmtStatusView) this.this$0._$_findCachedViewById(R.id.uje)).showError();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    ((DmtStatusView) this.this$0._$_findCachedViewById(R.id.uje)).reset();
                }
            } else {
                ((DmtStatusView) this.this$0._$_findCachedViewById(R.id.uje)).showLoading();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
