package com.ss.android.ugc.aweme.longervideo.landscape.split.presenter;

import X.C383960Eul;
import X.C847780X7l;
import android.view.ViewGroup;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitListBasePresenter$addObserver$2", f = "SplitListBasePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SplitListBasePresenter$addObserver$2 extends SuspendLambda implements Function2<C383960Eul<LandscapeFeedItem>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SplitListBasePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitListBasePresenter$addObserver$2(SplitListBasePresenter splitListBasePresenter, Continuation<? super SplitListBasePresenter$addObserver$2> continuation) {
        super(2, continuation);
        this.this$0 = splitListBasePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SplitListBasePresenter$addObserver$2 splitListBasePresenter$addObserver$2 = new SplitListBasePresenter$addObserver$2(this.this$0, continuation);
        splitListBasePresenter$addObserver$2.L$0 = obj;
        return splitListBasePresenter$addObserver$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C383960Eul<LandscapeFeedItem> c383960Eul, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c383960Eul, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C383960Eul c383960Eul = (C383960Eul) this.L$0;
            this.this$0.X();
            int i = C847780X7l.LIZ[c383960Eul.LIZJ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        SmartRefreshLayout smartRefreshLayout = this.this$0.c;
                        if (smartRefreshLayout != null) {
                            smartRefreshLayout.LJIILJJIL(false);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    SmartRefreshLayout smartRefreshLayout2 = this.this$0.c;
                    if (smartRefreshLayout2 != null) {
                        smartRefreshLayout2.finishRefresh(false);
                    }
                }
            } else {
                ViewGroup viewGroup = this.this$0.g;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
