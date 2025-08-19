package com.ss.android.ugc.aweme.ad.feed.miniapp;

import X.C146D;
import X.C14HE;
import X.C21401518iQ;
import X.C501040Je7;
import X.C920003bv;
import X.C951690alQ;
import X.InterfaceC944310aZW;
import Y.ACListenerS56S0200000_44;
import Y.ACListenerS81S0100000_44;
import Y.ARunnableS380S0100000_44;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.feed.miniapp.MiniAppCardComponent;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.miniapp.card.CardAnimationUtils;
import com.ss.android.ugc.aweme.miniapp.card.MicroAppVideoCardView;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppDataUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MiniAppCardComponent extends BaseAdFeedComponent {
    public ViewGroup A;
    public boolean B;
    public MicroAppVideoCardView C;
    public final long D;
    public final long E;
    public RelativeLayout F;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.MiniAppCard;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        MicroAppVideoCardView microAppVideoCardView = this.C;
        if (microAppVideoCardView != null) {
            microAppVideoCardView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        ViewGroup viewGroup = this.A;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        MicroAppVideoCardView microAppVideoCardView = this.C;
        if (microAppVideoCardView != null) {
            microAppVideoCardView.setAlpha(0.0f);
            microAppVideoCardView.setVisibility(8);
            microAppVideoCardView.setTranslationX(0.0f);
            microAppVideoCardView.setTranslationY(0.0f);
        }
        this.B = false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        this.A = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.bh4);
        Context context = this.a.getContext();
        RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.y__res_0x7f0a0443);
        if (relativeLayout == null) {
            return;
        }
        this.F = relativeLayout;
        MicroAppVideoCardView microAppVideoCardView = (MicroAppVideoCardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.qy4);
        this.C = microAppVideoCardView;
        if (microAppVideoCardView == null) {
            MicroAppVideoCardView microAppVideoCardView2 = new MicroAppVideoCardView(context);
            microAppVideoCardView2.setVisibility(8);
            microAppVideoCardView2.setId(R.id.qy4);
            SceneContextHookUtil.setViewInvokePoint(microAppVideoCardView2, "com.ss.android.ugc.aweme.ad.feed.miniapp.MiniAppCardComponent.onBind()");
            this.C = microAppVideoCardView2;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) UIUtils.dip2Px(context, 256.0f), (int) UIUtils.dip2Px(context, 108.0f));
            layoutParams.addRule(20, -1);
            layoutParams.addRule(9, -1);
            layoutParams.addRule(12, -1);
            layoutParams.setMarginStart((int) UIUtils.dip2Px(context, 16.0f));
            layoutParams.leftMargin = (int) UIUtils.dip2Px(context, 16.0f);
            layoutParams.bottomMargin = (int) UIUtils.dip2Px(context, this.E);
            RelativeLayout relativeLayout2 = this.F;
            if (relativeLayout2 != null) {
                relativeLayout2.addView(this.C, layoutParams);
            }
        }
        MicroAppVideoCardView microAppVideoCardView3 = this.C;
        if (microAppVideoCardView3 != null) {
            microAppVideoCardView3.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        MicroAppVideoCardView microAppVideoCardView = this.C;
        if (microAppVideoCardView != null) {
            microAppVideoCardView.setInCleanMode(command.LIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppCardComponent(C146D provider) {
        FragmentActivity activity;
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.D = 270L;
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        Fragment fragment = provider.getFragment();
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        c14he.getClass();
        this.E = C14HE.LJIIIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        int waitTime;
        super.LJJJJI(str);
        Aweme aweme = this.a.getAweme();
        if (MiniAppDataUtils.LIZIZ(aweme)) {
            waitTime = aweme.getMicroAppInfo().getMiniAppCard().getWaitTime();
        } else {
            waitTime = 0;
        }
        LJJLIIIJJIZ(str);
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null) {
            adFeedPlayerVM.Yk1(new C501040Je7(str, 1000 * waitTime, 0, new ALambdaS970S0100000_33(this, 9), null, 20), true);
        }
    }

    public final void LJJLIIIJJIZ(String str) {
        FeedItemFragmentVM feedItemFragmentVM;
        QArchLiveData<String> qArchLiveData;
        String imageUrl;
        String title;
        String imageUrl2;
        MicroAppVideoCardView microAppVideoCardView = this.C;
        if (microAppVideoCardView != null) {
            C146D c146d = this.a;
            microAppVideoCardView.a = false;
            microAppVideoCardView.i = c146d;
            Aweme aweme = c146d.getAweme();
            if (aweme != null) {
                String text = "";
                if (!MiniAppDataUtils.LIZIZ(aweme)) {
                    imageUrl = "";
                } else {
                    imageUrl = aweme.getMicroAppInfo().getMiniAppCard().getImageUrl();
                }
                if (!TextUtils.isEmpty(imageUrl)) {
                    AnimatedImageView animatedImageView = microAppVideoCardView.d;
                    if (!MiniAppDataUtils.LIZIZ(aweme)) {
                        imageUrl2 = "";
                    } else {
                        imageUrl2 = aweme.getMicroAppInfo().getMiniAppCard().getImageUrl();
                    }
                    FrescoHelper.bindImage((RemoteImageView) animatedImageView, imageUrl2);
                }
                DmtTextView dmtTextView = microAppVideoCardView.e;
                if (aweme.getMicroAppInfo() == null) {
                    title = "";
                } else {
                    title = aweme.getMicroAppInfo().getTitle();
                }
                dmtTextView.setText(title);
                DmtTextView dmtTextView2 = microAppVideoCardView.g;
                if (MiniAppDataUtils.LIZIZ(aweme)) {
                    text = aweme.getMicroAppInfo().getMiniAppCard().getText();
                }
                dmtTextView2.setText(text);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(microAppVideoCardView.f, new ACListenerS56S0200000_44(microAppVideoCardView, aweme, 9));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(microAppVideoCardView.c, new ACListenerS56S0200000_44(microAppVideoCardView, aweme, 10));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(microAppVideoCardView.h, new ACListenerS81S0100000_44(microAppVideoCardView, 28));
            }
        }
        this.B = false;
        MicroAppVideoCardView microAppVideoCardView2 = this.C;
        if (microAppVideoCardView2 != null) {
            microAppVideoCardView2.setOnClickCloseListener(new MicroAppVideoCardView.OnClickCloseListener() { // from class: X.19A9
                @Override // com.ss.android.ugc.aweme.miniapp.card.MicroAppVideoCardView.OnClickCloseListener
                public final void onClickClose() {
                    final MiniAppCardComponent miniAppCardComponent = this.LIZ;
                    MicroAppVideoCardView microAppVideoCardView3 = miniAppCardComponent.C;
                    if (microAppVideoCardView3 != null) {
                        microAppVideoCardView3.a = false;
                        CardAnimationUtils.LIZ(microAppVideoCardView3.getTranslationX(), -(microAppVideoCardView3.getWidth() + ((ViewGroup.MarginLayoutParams) microAppVideoCardView3.getLayoutParams()).leftMargin), microAppVideoCardView3);
                        microAppVideoCardView3.animate().alpha(0.0f).withStartAction(new ARunnableS380S0100000_44(microAppVideoCardView3, 84)).setDuration(200L).withEndAction(new ARunnableS380S0100000_44(microAppVideoCardView3, 85)).start();
                    }
                    miniAppCardComponent.a.LJIIIIZZ(2, null).postDelayed(new Runnable() { // from class: X.19AA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MicroAppVideoCardView microAppVideoCardView4 = miniAppCardComponent.C;
                            Intrinsics.checkNotNull(microAppVideoCardView4);
                            microAppVideoCardView4.setVisibility(8);
                            ViewGroup viewGroup = miniAppCardComponent.A;
                            viewGroup.setVisibility(0);
                            C2128408Fj.LIZIZ(viewGroup, 150L, 0.0f, 1.0f);
                        }
                    }, miniAppCardComponent.D);
                }
            });
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true);
        if (viewModelProviderLIZ != null && (feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class)) != null && (qArchLiveData = feedItemFragmentVM.P1) != null) {
            qArchLiveData.setValue(str);
        }
    }
}
