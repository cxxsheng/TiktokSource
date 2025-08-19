package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.creative;

import X.C1349450l6y;
import X.C21629519e6;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.creator.config.CreatorClassSettings;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LPPCreatorClassFeedbackModule extends LongPressPanelAbsModule {
    public final LPPFeedbackAndControlSpace g = LPPFeedbackAndControlSpace.PRIORITY_CREATOR_COURSE_FEEDBACK;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 233));

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPCreatorClassFeedbackModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.h.getValue() == null || C21629519e6.LJJJJLL(getAweme())) {
            return 8;
        }
        C1349450l6y c1349450l6y = (C1349450l6y) CreatorClassSettings.LIZIZ.getValue();
        if (c1349450l6y == null || (strLIZ = c1349450l6y.LIZ()) == null) {
            strLIZ = "";
        }
        if (strLIZ.length() == 0) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.e2("课程反馈");
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082b0f, false);
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS501S0200000_28(context, this, 23));
        return longPressPanelCommonItemViewLIZ;
    }
}
