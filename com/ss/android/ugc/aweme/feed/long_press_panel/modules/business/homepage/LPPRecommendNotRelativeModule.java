package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPRecommendNotRelativeModule extends LongPressPanelAbsModule {
    public final LPPFeedbackAndControlSpace g = LPPFeedbackAndControlSpace.PRIORITY_NOT_RELATIVE;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPRecommendNotRelativeModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.e2("不感兴趣");
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082d08, false);
        longPressPanelCommonItemViewLIZ.f2();
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 443));
        return longPressPanelCommonItemViewLIZ;
    }
}
