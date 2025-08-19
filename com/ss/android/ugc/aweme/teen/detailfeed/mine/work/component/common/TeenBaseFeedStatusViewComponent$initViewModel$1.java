package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common;

import X.C1304880jx5;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public final /* synthetic */ class TeenBaseFeedStatusViewComponent$initViewModel$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public TeenBaseFeedStatusViewComponent$initViewModel$1(Object obj) {
        super(1, obj, TeenBaseFeedStatusViewComponent.class, "statusViewRefreshResultObserve", "statusViewRefreshResultObserve(Ljava/lang/Integer;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke2(num);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Integer num) {
        DmtStatusView dmtStatusView;
        TeenBaseFeedStatusViewComponent teenBaseFeedStatusViewComponent = (TeenBaseFeedStatusViewComponent) this.receiver;
        C1304880jx5.LIZ((DmtStatusView) teenBaseFeedStatusViewComponent.d.getValue(), num);
        if (num != null && num.intValue() == 0 && (dmtStatusView = (DmtStatusView) teenBaseFeedStatusViewComponent.d.getValue()) != null) {
            dmtStatusView.setLoadSucceed();
        }
    }
}
