package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common;

import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LoadMoreFrameLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public final /* synthetic */ class TeenBaseFeedStatusViewComponent$initViewModel$3 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public TeenBaseFeedStatusViewComponent$initViewModel$3(Object obj) {
        super(1, obj, TeenBaseFeedStatusViewComponent.class, "loadMoreLayoutLoadMoreResultObserve", "loadMoreLayoutLoadMoreResultObserve(Ljava/lang/Integer;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke2(num);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Integer num) {
        LoadMoreFrameLayout loadMoreFrameLayoutLLIIZ = ((TeenBaseFeedStatusViewComponent) this.receiver).LLIIZ();
        if (loadMoreFrameLayoutLLIIZ != null && num != null) {
            if (num.intValue() == 1) {
                DmtStatusView dmtStatusViewLIZIZ = loadMoreFrameLayoutLLIIZ.LIZIZ(true);
                if (dmtStatusViewLIZIZ != null) {
                    dmtStatusViewLIZIZ.showLoading();
                }
                loadMoreFrameLayoutLLIIZ.i = 0;
                if (loadMoreFrameLayoutLLIIZ.f12937m == -1) {
                    loadMoreFrameLayoutLLIIZ.f12937m = System.currentTimeMillis();
                    return;
                }
                return;
            }
            if (num.intValue() != 2 && num.intValue() != 0) {
                if (num.intValue() == -1) {
                    loadMoreFrameLayoutLLIIZ.LIZLLL();
                    return;
                } else {
                    if (num.intValue() != -2) {
                        return;
                    }
                    loadMoreFrameLayoutLLIIZ.LJ();
                    return;
                }
            }
            loadMoreFrameLayoutLLIIZ.LIZJ();
        }
    }
}
