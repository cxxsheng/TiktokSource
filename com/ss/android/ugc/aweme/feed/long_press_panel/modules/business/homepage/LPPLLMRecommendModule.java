package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.llm.exp.LLMInteractiveRecommendSetting;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelRemoveRightArrowExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPLLMRecommendModule extends LongPressPanelAbsModule {
    public final LPPFeedbackAndControlSpace g;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPLLMRecommendModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    public LPPLLMRecommendModule() {
        LPPFeedbackAndControlSpace lPPFeedbackAndControlSpace;
        int iLJIIJJI = LLMInteractiveRecommendSetting.LIZ().LJIIJJI();
        if (iLJIIJJI != 1) {
            if (iLJIIJJI != 3) {
                lPPFeedbackAndControlSpace = LPPFeedbackAndControlSpace.PRIORITY_LLM_RECOMMEND_DEFAULT;
            } else {
                lPPFeedbackAndControlSpace = LPPFeedbackAndControlSpace.PRIORITY_LLM_RECOMMEND_LOW;
            }
        } else {
            lPPFeedbackAndControlSpace = LPPFeedbackAndControlSpace.PRIORITY_LLM_RECOMMEND_HIGH;
        }
        this.g = lPPFeedbackAndControlSpace;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJIL().b);
        Aweme aweme = LJIL().getAweme();
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = LJIL().getAweme();
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_reco_assistant", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPLLMRecommendModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPLLMRecommendModule", "onShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(params.b, "homepage_hot")) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f0814f6, true);
        String str = "推荐助手";
        String stringValue = ABManager.getInstance().getStringValue(true, "llm_panel_text", 31744, "推荐助手");
        if (stringValue != null) {
            str = stringValue;
        }
        longPressPanelCommonItemViewLIZ.e2(str);
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 434));
        longPressPanelCommonItemViewLIZ.P1(new ALambdaS493S0200000_20(context, this, 51));
        View arrowTailImageView = longPressPanelCommonItemViewLIZ.getArrowTailImageView();
        if (arrowTailImageView != null) {
            if (LongPressPanelRemoveRightArrowExp.LIZ()) {
                i = 8;
            } else {
                i = 0;
            }
            arrowTailImageView.setVisibility(i);
        }
        return longPressPanelCommonItemViewLIZ;
    }
}
