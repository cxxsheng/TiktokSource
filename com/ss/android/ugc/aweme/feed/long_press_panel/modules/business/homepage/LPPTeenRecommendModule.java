package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPTeenRecommendModule extends LongPressPanelAbsModule {
    public final String g;
    public LongPressPanelCommonItemView h;
    public final LPPFeedbackAndControlSpace i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPTeenRecommendModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        SmartCircleImageView iconImageView;
        TeenModeServiceProxy teenModeServiceProxy = TeenModeServiceProxy.INSTANCE;
        FragmentActivity fragmentActivityLIZIZ = LJIJ().LIZIZ();
        LongPressPanelCommonItemView longPressPanelCommonItemView = this.h;
        if (longPressPanelCommonItemView != null) {
            iconImageView = longPressPanelCommonItemView.getIconImageView();
        } else {
            iconImageView = null;
        }
        teenModeServiceProxy.onShowForLppTeenRecommend(fragmentActivityLIZIZ, iconImageView);
    }

    public LPPTeenRecommendModule(String titleText) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.g = titleText;
        this.i = LPPFeedbackAndControlSpace.PRIORITY_TEEN_RECOMMEND;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        this.h = longPressPanelCommonItemViewLIZ;
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082ea9, false);
        longPressPanelCommonItemViewLIZ.e2(this.g);
        longPressPanelCommonItemViewLIZ.f2();
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 451));
        return longPressPanelCommonItemViewLIZ;
    }
}
