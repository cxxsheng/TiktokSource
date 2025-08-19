package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common;

import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public final /* synthetic */ class TeenBaseFeedViewPagerComponent$initViewModel$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public TeenBaseFeedViewPagerComponent$initViewModel$1(Object obj) {
        super(1, obj, TeenBaseFeedViewPagerComponent.class, "handleSelectPlayedPosInAwemeList", "handleSelectPlayedPosInAwemeList(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        TeenBaseFeedViewPagerComponent teenBaseFeedViewPagerComponent = (TeenBaseFeedViewPagerComponent) this.receiver;
        VerticalViewPager verticalViewPagerLLILLL = teenBaseFeedViewPagerComponent.LLILLL();
        if (verticalViewPagerLLILLL != null && verticalViewPagerLLILLL.getCurrentItem() == i) {
            teenBaseFeedViewPagerComponent.onPageSelected(i);
            return;
        }
        VerticalViewPager verticalViewPagerLLILLL2 = teenBaseFeedViewPagerComponent.LLILLL();
        if (verticalViewPagerLLILLL2 == null) {
            return;
        }
        verticalViewPagerLLILLL2.w = false;
        verticalViewPagerLLILLL2.LJJII(i, false, false, 0);
    }
}
