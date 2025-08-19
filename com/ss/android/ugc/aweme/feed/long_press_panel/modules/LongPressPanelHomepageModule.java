package com.ss.android.ugc.aweme.feed.long_press_panel.modules;

import X.C1090680eNb;
import X.C1091160eON;
import X.C13E4;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileTabLongPressPanelExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPRootSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.LongPressPanelConfigModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.LongPressPanelFeedbackControlModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.LongPressPanelInteractiveModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.LongPressPanelShareModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.article.LongPressPanelArticleFeedbackControlModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.article.LongPressPanelArticleShareModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.close_friend_moment.LongPressPanelCloseFriendMomentConfigModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.close_friend_moment.LongPressPanelCloseFriendMomentFCModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.dpp.LongPressPanelDPPFCModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.dpp.LongPressPanelDPPShareModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.LongPressPanelHardAdActionModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.LongPressPanelHardAdFeedbackModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPPastMemoryRootModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hot_spot_rank.LongPressPanelHotSpotRankFCModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.live.LongPressPanelLive1stModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.live.LongPressPanelLive2ndModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.msg_fake.LongPressPanelMsgFakeFCModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.playable_ad.LongPressPanelPlayableAdActionModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.preview_card.LPPPreviewFeedbackControlModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.preview_card.LongPressPanelConfigFilterModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.profile_public_tab.LongPressPanelPublicTabConfigModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.profile_public_tab.LongPressPanelPublicTabFCModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.profile_tab.LongPressPanelProfileFeedbackControlModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.related_video.LongPressPanelConfigModuleInRelatedVideo;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.related_video.LongPressPanelFeedbackModuleInRelatedVideo;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.related_video.LongPressPanelShareModuleInRelatedVideo;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.social.LongPressPanelStrangeStoryModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.spu_card.LongPressPanelLifeFollowSpuCardModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect.LPPTemplateEffectFCModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelHomepageModule extends LongPressPanelAbsModule {
    public final View g;
    public final LPPRootSpace h;

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelHomepageModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final List<QUIModule> LJJIJLIJ() {
        AwemeRawAd awemeRawAdLIZIZ;
        ArrayList arrayList = new ArrayList();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p3n);
        switch (C1091160eON.LIZ[LJIL().j.ordinal()]) {
            case 1:
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                arrayList.add(new LongPressPanelInteractiveModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p3a);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                arrayList.add(new LongPressPanelHardAdFeedbackModule((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, AwemeRawAdExtensions.LIZIZ(LJIL().getAweme()), LJIJJLI(), LJIL()));
                Aweme aweme = LJIL().getAweme();
                if ((aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isSimilarAdShowing()) || C13E4.LIZJ(LJIL().getAweme(), LJIL().b)) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p2__res_0x7f0a6aa9);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                    arrayList.add(new LongPressPanelHardAdActionModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, LJIJJLI(), LJIL()));
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p3u);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                arrayList.add(new LongPressPanelShareModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p29);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                arrayList.add(new LongPressPanelFeedbackControlModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p27);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                arrayList.add(new LongPressPanelConfigModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, LJIJJLI(), LJIL()));
                return arrayList;
            case 2:
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                arrayList.add(new LongPressPanelInteractiveModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p3u);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
                arrayList.add(new LongPressPanelArticleShareModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p29);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
                arrayList.add(new LongPressPanelArticleFeedbackControlModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p27);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
                arrayList.add(new LongPressPanelConfigModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, LJIJJLI(), LJIL()));
                return arrayList;
            case 3:
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                arrayList.add(new LongPressPanelInteractiveModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p3u);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
                arrayList.add(new LongPressPanelShareModuleInRelatedVideo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p29);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
                arrayList.add(new LongPressPanelFeedbackModuleInRelatedVideo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p27);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
                arrayList.add(new LongPressPanelConfigModuleInRelatedVideo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, LJIJJLI(), LJIL()));
                return arrayList;
            case 4:
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                arrayList.add(new LongPressPanelInteractiveModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p3w);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
                arrayList.add(new LongPressPanelStrangeStoryModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, LJIJJLI(), LJIL()));
                return arrayList;
            case 5:
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                arrayList.add(new LongPressPanelInteractiveModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p27);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
                arrayList.add(new LongPressPanelLifeFollowSpuCardModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, LJIJJLI(), LJIL()));
                return arrayList;
            case 6:
                if (Intrinsics.areEqual(LJIL().G, Boolean.TRUE)) {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    arrayList.add(new LongPressPanelInteractiveModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJIJJLI(), LJIL()));
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p3p);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
                arrayList.add(new LongPressPanelLive1stModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p3q);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
                arrayList.add(new LongPressPanelLive2ndModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, LJIJJLI(), LJIL()));
                return arrayList;
            case 7:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p29);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
                arrayList.add(new LongPressPanelPlayableAdActionModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, LJIJJLI(), LJIL()));
                return arrayList;
            case 8:
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                arrayList.add(new LongPressPanelInteractiveModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p3u);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
                arrayList.add(new LongPressPanelDPPShareModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p29);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
                arrayList.add(new LongPressPanelDPPFCModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, LJIJJLI(), LJIL()));
                return arrayList;
            case 9:
                if (!Intrinsics.areEqual(LJIL().LIZJ(), "prop_list")) {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    arrayList.add(new LongPressPanelInteractiveModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJIJJLI(), LJIL()));
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p2__res_0x7f0a6aa9);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
                arrayList.add(new LongPressPanelHardAdActionModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p29);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
                arrayList.add(new LPPPreviewFeedbackControlModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p27);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
                arrayList.add(new LongPressPanelConfigFilterModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p3u);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, "findViewById(...)");
                arrayList.add(new LongPressPanelShareModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, LJIJJLI(), LJIL()));
                return arrayList;
            case 10:
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                arrayList.add(new LongPressPanelInteractiveModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJIJJLI(), LJIL()));
                arrayList.add(new LPPPastMemoryRootModule(this.g, LJIJJLI(), LJIL()));
                return arrayList;
            case 11:
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                arrayList.add(new LongPressPanelInteractiveModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p3u);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24, "findViewById(...)");
                arrayList.add(new LongPressPanelShareModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p29);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25, "findViewById(...)");
                arrayList.add(new LongPressPanelProfileFeedbackControlModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25, LJIJJLI(), LJIL()));
                if (ProfileTabLongPressPanelExp.LIZ()) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p27);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26, "findViewById(...)");
                    arrayList.add(new LongPressPanelPublicTabConfigModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26, LJIJJLI(), LJIL()));
                    return arrayList;
                }
                return arrayList;
            case 12:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p3a);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27, "findViewById(...)");
                arrayList.add(new LongPressPanelHardAdFeedbackModule((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27, AwemeRawAdExtensions.LIZIZ(LJIL().getAweme()), LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p2__res_0x7f0a6aa9);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28, "findViewById(...)");
                arrayList.add(new LongPressPanelHardAdActionModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p29);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29, "findViewById(...)");
                arrayList.add(new LongPressPanelFeedbackControlModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29, LJIJJLI(), LJIL()));
                return arrayList;
            case 13:
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                arrayList.add(new LongPressPanelInteractiveModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p29);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30, "findViewById(...)");
                arrayList.add(new LongPressPanelHotSpotRankFCModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30, LJIJJLI(), LJIL()));
                return arrayList;
            case 14:
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                arrayList.add(new LongPressPanelInteractiveModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p29);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31, "findViewById(...)");
                arrayList.add(new LongPressPanelFeedbackControlModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31, LJIJJLI(), LJIL()));
                return arrayList;
            case 15:
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                arrayList.add(new LongPressPanelInteractiveModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p29);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32, "findViewById(...)");
                arrayList.add(new LongPressPanelMsgFakeFCModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32, LJIJJLI(), LJIL()));
                return arrayList;
            case 16:
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                arrayList.add(new LongPressPanelInteractiveModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p29);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33, "findViewById(...)");
                arrayList.add(new LongPressPanelCloseFriendMomentFCModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p27);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34, "findViewById(...)");
                arrayList.add(new LongPressPanelCloseFriendMomentConfigModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34, LJIJJLI(), LJIL()));
                return arrayList;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p29);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35, "findViewById(...)");
                arrayList.add(new LPPTemplateEffectFCModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35, LJIJJLI(), LJIL()));
                return arrayList;
            case 18:
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                arrayList.add(new LongPressPanelInteractiveModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p3u);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36, "findViewById(...)");
                arrayList.add(new LongPressPanelShareModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById37 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p29);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById37, "findViewById(...)");
                arrayList.add(new LongPressPanelPublicTabFCModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById37, LJIJJLI(), LJIL()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById38 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p27);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById38, "findViewById(...)");
                arrayList.add(new LongPressPanelPublicTabConfigModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById38, LJIJJLI(), LJIL()));
                return arrayList;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LongPressPanelHomepageModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
        this.h = LPPRootSpace.HOMEPAGE;
    }
}
