package com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.feed;

import X.C0W1N;
import X.C1690660tzJ;
import X.C19376010kV;
import X.C19376110kW;
import X.C19377710km;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.ShareRecommendFrequency;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeedShareBackFlowHintComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedShareBackFlowHintComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedShareBackFlowHintComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
    }

    public final void LJJZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("trigger_scene", "reflow");
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("reflow_rec_notice_bar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.feed.FeedShareBackFlowHintComponent", "com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.feed.FeedShareBackFlowHintComponent", "mob", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        String str = C19376010kV.LIZIZ;
        if (C19376110kW.LIZ().LIZ.getInt("BACK_FLOW_HINT_SHOWN_COUNT", 0) < ((ShareRecommendFrequency.ShareRecommendFrequencyConfig) ShareRecommendFrequency.LIZIZ.getValue()).getReflowCountLimit() && C0W1N.LIZIZ.LIZ(0, "key_can_be_searched_by_share") == 0 && AccountProxyService.userService().isLogin()) {
            Keva keva = C19376110kW.LIZ().LIZ;
            keva.storeInt("BACK_FLOW_HINT_SHOWN_COUNT", keva.getInt("BACK_FLOW_HINT_SHOWN_COUNT", 0) + 1);
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            Activity topActivity = ActivityStack.getTopActivity();
            Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(topActivity, C19377710km.LIZIZ);
            builder.setOutsideTouchable(false);
            builder.setDuration(((ShareRecommendFrequency.ShareRecommendFrequencyConfig) r3.getValue()).getSnackBarDuration() * 1000);
            builder.setRightAction(new ALambdaS922S0100000_38(this, 122));
            builder.setLeftTextAttrs(new ALambdaS922S0100000_38(this, 124));
            builder.setLeftIconAttrs(AFLambdaS377S0000000_19.get$arr$(283));
            builder.setRightIconAttrs(AFLambdaS353S0000000_1.get$arr$(79));
            builder.setUseButtonStyleAtEnd(true);
            builder.build().show();
            LJJZ("show");
        }
    }
}
