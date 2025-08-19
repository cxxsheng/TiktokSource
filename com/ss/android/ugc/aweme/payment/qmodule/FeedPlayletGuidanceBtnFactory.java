package com.ss.android.ugc.aweme.payment.qmodule;

import X.C789902w2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.FeedAds2BtnPaymentBottomActionPresenter;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonType;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedPlayletGuidanceBtnFactory implements IFeedBottomBtnFactory {
    public static volatile FeedPlayletGuidanceBtnFactory LIZJ;
    public final C789902w2 LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.02w2
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "playlet_guidance";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
        }
    };

    public static FeedPlayletGuidanceBtnFactory LIZ() {
        if (LIZJ == null) {
            synchronized (FeedPlayletGuidanceBtnFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new FeedPlayletGuidanceBtnFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnProtocol getProtocol() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnBizModule createModule() {
        return new IFeedBottomBtnBizModule() { // from class: X.0u2D
            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final IFeedBottomBtnPresenter createPresenter(IFeedBottomBtnAbility ability) {
                Intrinsics.checkNotNullParameter(ability, "ability");
                return new FeedAds2BtnPaymentBottomActionPresenter(ability);
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final List<String> LIZ(QModel qModel) {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{BottomBarName.PLAYLET_BAR.getNameValue(), BottomBarName.PLAYLET.getNameValue()});
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final View createView(Context context, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                FrameLayout frameLayout = new FrameLayout(context);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout.getContext()), R.layout.__res_0x7f0d098f, frameLayout, true);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
            public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
                Aweme aweme;
                EntertainmentUIConfig entertainmentUIConfig;
                List<EntertainmentButtonInfo> list;
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                if (!Intrinsics.areEqual(videoItemParams.getEventType(), "playlet") && (aweme = videoItemParams.getAweme()) != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.guidanceButtons) != null) {
                    for (Object obj : list) {
                        EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) obj;
                        if (entertainmentButtonInfo.type == CeButtonType.BUTTON_TYPE_GUIDE_WATCH_ALL_BOTTOM.getValue() || entertainmentButtonInfo.type == CeButtonType.BUTTON_TYPE_GUIDE_WATCH_ALL_BLOCK_BOTTOM.getValue()) {
                            if (obj != null) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        String eventType = feedParams.getEventType();
        if (!Intrinsics.areEqual(eventType, "homepage_hot") && !Intrinsics.areEqual(eventType, "homepage_fresh") && !Intrinsics.areEqual(eventType, "homepage_follow") && !Intrinsics.areEqual(eventType, "homepage_playlet_stream") && !Intrinsics.areEqual(eventType, "playlet_center_page_stream") && !Intrinsics.areEqual(eventType, "homepage_familiar")) {
            return false;
        }
        return true;
    }
}
