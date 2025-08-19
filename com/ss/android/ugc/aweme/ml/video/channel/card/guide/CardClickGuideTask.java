package com.ss.android.ugc.aweme.ml.video.channel.card.guide;

import X.AbstractC19823812aX;
import X.C112J;
import X.C1355200lGF;
import X.C15O1;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCardClickGuideEnable;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCardClickGuideMaxTimes;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class CardClickGuideTask extends AbstractC19823812aX<View> {
    public static final CardClickGuideTask b = new CardClickGuideTask();
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(221));

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    public static Keva LJFF() {
        return (Keva) c.getValue();
    }

    public final boolean LJII() {
        if (!((Boolean) MLChannelCardClickGuideEnable.LIZ.getValue()).booleanValue() || LJFF().getBoolean("ml_channel_card_click_guide_already_click", false) || LJFF().getInt("ml_channel_card_click_guide_show_times", 0) >= ((Number) MLChannelCardClickGuideMaxTimes.LIZ.getValue()).intValue() || System.currentTimeMillis() - LJFF().getLong("ml_channel_card_click_guide_last_show_time", 0L) <= 86400000) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) throws Throwable {
        Aweme awemeLJJLIIIJJI;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(context, "context");
        C15O1 c15o1 = (C15O1) PopViewManager.LIZLLL("ml_channel_card_click_guide_holder");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (c15o1 != null) {
            awemeLJJLIIIJJI = c15o1.LJJLIIIJJI();
        } else {
            awemeLJJLIIIJJI = null;
        }
        if (LJII() && c15o1 != null && c15o1.isResumed()) {
            View itemView = c15o1.getItemView();
            if ((itemView instanceof ViewGroup) && (viewGroup = (ViewGroup) itemView) != null) {
                int i = LJFF().getInt("ml_channel_card_click_guide_show_times", 0);
                LJFF().storeLong("ml_channel_card_click_guide_last_show_time", System.currentTimeMillis());
                LJFF().storeInt("ml_channel_card_click_guide_show_times", i + 1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d25cb, viewGroup, true);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.rf__res_0x7f0a7399);
                DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = (DuxGuestureGuideLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.p9o);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i2r);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = viewGroup.getWidth();
                        layoutParams.height = viewGroup.getHeight();
                    }
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new CardClickGuideTask$showPopView$2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, duxGuestureGuideLottieAnimationView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewGroup, awemeLJJLIIIJJI, null), 3, null);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(MLVideoCommonMobExtentionsKt.LJFF(awemeLJJLIIIJJI, "homepage_mediumvideo"));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_click_guide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.card.guide.CardClickGuideTask", "com.ss.android.ugc.aweme.ml.video.channel.card.guide.CardClickGuideTask", "mobGuideShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
            }
        } else if (awemeLJJLIIIJJI != null) {
            C1355200lGF.LIZIZ(awemeLJJLIIIJJI, false);
            return null;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static void LJI(final ViewGroup viewGroup, final Aweme aweme) {
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0lCV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.rf__res_0x7f0a7399);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        Aweme aweme2 = aweme;
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                        if (aweme2 != null) {
                            C1355200lGF.LIZIZ(aweme2, false);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
            });
        }
    }
}
