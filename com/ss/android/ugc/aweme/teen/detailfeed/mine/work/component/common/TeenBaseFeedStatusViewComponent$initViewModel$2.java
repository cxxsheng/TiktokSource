package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common;

import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public final /* synthetic */ class TeenBaseFeedStatusViewComponent$initViewModel$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public TeenBaseFeedStatusViewComponent$initViewModel$2(Object obj) {
        super(1, obj, TeenBaseFeedStatusViewComponent.class, "refreshLayoutRefreshResultObserve", "refreshLayoutRefreshResultObserve(Ljava/lang/Integer;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke2(num);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Integer num) {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout;
        TeenBaseFeedStatusViewComponent teenBaseFeedStatusViewComponent = (TeenBaseFeedStatusViewComponent) this.receiver;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = (DoubleBallSwipeRefreshLayout) teenBaseFeedStatusViewComponent.e.getValue();
        if (doubleBallSwipeRefreshLayout2 != null && doubleBallSwipeRefreshLayout2.isRefreshing() && (doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) teenBaseFeedStatusViewComponent.e.getValue()) != null) {
            doubleBallSwipeRefreshLayout.setRefreshing(false);
        }
    }
}
