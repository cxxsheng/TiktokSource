package com.ss.android.ugc.aweme.innerpush.banner.widget;

import X.C0XNL;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewMarketing;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.MockMarketingInnerPushContent;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MarketingMockPushWidget extends BaseBannerViewMarketing {
    public boolean com_ss_android_ugc_aweme_innerpush_banner_widget_MarketingMockPushWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewMarketing, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_innerpush_banner_widget_MarketingMockPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewMarketing
    public NormativeBannerMobParams providerMobParams() {
        NormativeBannerMobParams normativeBannerMobParams = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
        normativeBannerMobParams.getGeneralParams().put("mock_test_key", "mock_test_value");
        return normativeBannerMobParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarketingMockPushWidget(IInnerPushHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewMarketing
    public void bindBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof MockMarketingInnerPushContent)) {
            return;
        }
        MockMarketingInnerPushContent mockMarketingInnerPushContent = (MockMarketingInnerPushContent) content;
        setMarketingStyle(mockMarketingInnerPushContent.getStyle());
        setThemeColor(mockMarketingInnerPushContent.getThemeColor());
        setHeader(mockMarketingInnerPushContent.getHeader());
        setHeaderIcon(mockMarketingInnerPushContent.getHeaderIcon());
        setFullBg(mockMarketingInnerPushContent.getFullBg());
        setContentLeftBg(mockMarketingInnerPushContent.getContentLeftBg());
        setContentRightBg(mockMarketingInnerPushContent.getContentRightBg());
        setFrontTitleLeft(mockMarketingInnerPushContent.getFrontTitleLeft());
        setFrontTitleRight(mockMarketingInnerPushContent.getFrontTitleRight());
        setFrontDesc(mockMarketingInnerPushContent.getFrontDesc());
        setMainTitle(mockMarketingInnerPushContent.getMainTitle());
        setMainTitleIcon(mockMarketingInnerPushContent.getMainTitleIcon());
        setMainDesc(mockMarketingInnerPushContent.getMainDesc());
        setMainDescIcon(mockMarketingInnerPushContent.getMainDescIcon());
        setTailAction(mockMarketingInnerPushContent.getTailAction());
    }

    public static boolean com_ss_android_ugc_aweme_innerpush_banner_widget_MarketingMockPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MarketingMockPushWidget marketingMockPushWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(marketingMockPushWidget.com_ss_android_ugc_aweme_innerpush_banner_widget_MarketingMockPushWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, marketingMockPushWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.w.MarketingMockPushWidget", "com_ss_android_ugc_aweme_innerpush_banner_widget_MarketingMockPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
