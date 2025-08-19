package com.bytedance.ies.ugc.aweme.hunter.component.video.quick;

import X.C1328230kYk;
import X.C2227308hI;
import X.C871930Y2i;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class HunterOnFeedPresenter extends QPresenter {
    public C1328230kYk a;
    public SmartImageView b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
    }

    public final ViewGroup T() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.zj7);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) {
            return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        return null;
    }

    @Subscribe
    public final void onVideoPlayerEvent(C871930Y2i event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ == 5) {
            String str2 = event.LJFF;
            C1328230kYk c1328230kYk = this.a;
            if (c1328230kYk != null) {
                str = c1328230kYk.a;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str2, str)) {
                UtilityKotlinExtentionsKt.LJIIZILJ(SettingsManager.getInstance().getIntValue("forward_post_play_alpha_anim_duration", 80), false, false, new ALambdaS859S0100000_28(this, 25));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1328230kYk c1328230kYk;
        Aweme aweme;
        String str;
        EventBusWrapper.register(this);
        UrlModel originCover = null;
        if (qModel instanceof C1328230kYk) {
            c1328230kYk = (C1328230kYk) qModel;
        } else {
            c1328230kYk = null;
        }
        this.a = c1328230kYk;
        if (c1328230kYk != null && (str = c1328230kYk.c) != null) {
            View viewLJII = CommonFeedService.LIZ().LJII(str);
            if (viewLJII != null && !Intrinsics.areEqual(viewLJII.getParent(), T())) {
                ViewGroup viewGroupT = T();
                if (viewGroupT != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupT);
                }
                ViewExtensionsKt.LJIIIZ(viewLJII);
                viewLJII.setVisibility(0);
                ViewGroup viewGroupT2 = T();
                if (viewGroupT2 != null) {
                    viewGroupT2.setAlpha(0.0f);
                }
                ViewGroup viewGroupT3 = T();
                if (viewGroupT3 != null) {
                    viewGroupT3.addView(viewLJII, -1, -1);
                }
            }
        } else {
            ViewGroup viewGroupT4 = T();
            if (viewGroupT4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupT4);
            }
        }
        C1328230kYk c1328230kYk2 = this.a;
        if (c1328230kYk2 != null && (aweme = c1328230kYk2.b) != null) {
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.e_5_res_0x7f0a26b6);
            this.b = smartImageView;
            if (smartImageView != null) {
                smartImageView.setVisibility(0);
                Video video = aweme.getVideo();
                if (video != null) {
                    originCover = video.getOriginCover();
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(originCover));
                lightenImageRequestBuilderLoad.callerId("HunterOnFeedPresenter");
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            }
        }
    }
}
