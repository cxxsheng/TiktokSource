package com.ss.android.ugc.aweme.innerpush.handler;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.MockMarketingInnerPushContent;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.banner.widget.MarketingMockPushWidget;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MarketingMockPushHandler extends LocalBaseInnerPushHandler {
    public static final MarketingMockPushHandler INSTANCE = new MarketingMockPushHandler();

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public String businessType() {
        return "mock_marketing_biz";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public String imcGroup() {
        return "mock_marketing_group";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public String imcType() {
        return "mock_marketing_type";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public long templateID() {
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public String templateTag() {
        return "mock_marketing_tag";
    }

    @JvmStatic
    public static final void tryShowMarketingMockPush(MockMarketingInnerPushContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing()) {
            return;
        }
        MarketingMockPushHandler marketingMockPushHandler = INSTANCE;
        marketingMockPushHandler.addInnerPushRequest(new InnerPushRequest(marketingMockPushHandler.businessType(), InnerPushPriority.Priority70, new BannerWindowConfig(new MarketingMockPushWidget(marketingMockPushHandler), content, "mock_marketing_biz"), KickInnerPushPolicy.ReplaceOwn, null, AFLambdaS346S0000000_48.get$arr$(363)));
    }
}
