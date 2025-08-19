package com.ss.android.ugc.aweme.playable.feed.view;

import X.C0XNL;
import X.C1553830qQc;
import X.C19I4;
import X.C19I8;
import X.C19IA;
import X.C2227308hI;
import X.C930390aD4;
import Y.ACListenerS0S1200000_2;
import Y.ACListenerS56S0200000_44;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.playable.AdTag;
import com.ss.android.ugc.aweme.feed.model.playable.ButtonInfo;
import com.ss.android.ugc.aweme.feed.model.playable.TransformBarModel;
import com.ss.android.ugc.aweme.playable.feed.settings.FeedPlayableTransformBarClickSwitch;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes40.dex */
public final class PlayableTransformBarView extends ConstraintLayout {
    public Aweme a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final AwemeRawAd i;

    private final TextView getAdTagTextView() {
        return (TextView) this.e.getValue();
    }

    private final TextView getAppDescriptionTextView() {
        return (TextView) this.d.getValue();
    }

    private final SmartImageView getAppIconView() {
        return (SmartImageView) this.b.getValue();
    }

    private final TextView getAppNameTextView() {
        return (TextView) this.c.getValue();
    }

    private final PlayableDownloadBarView getDownloadBar() {
        return (PlayableDownloadBarView) this.g.getValue();
    }

    private final Button getLandPageButton() {
        return (Button) this.h.getValue();
    }

    public final BlurMaskRectView getBlurMaskRectView() {
        return (BlurMaskRectView) this.f.getValue();
    }

    public final void E1() {
        PlayableDownloadBarView downloadBar;
        PlayableDownloadBarView downloadBar2 = getDownloadBar();
        if (downloadBar2 != null && downloadBar2.getDownloadStatus() == 0 && (downloadBar = getDownloadBar()) != null) {
            downloadBar.LIZJ();
        }
    }

    public final void H1() {
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{getContext().getResources().getDrawable(R.drawable.__res_0x7f080be8), getContext().getResources().getDrawable(R.drawable.__res_0x7f080be7)});
        Button landPageButton = getLandPageButton();
        if (landPageButton != null) {
            landPageButton.setBackground(transitionDrawable);
        }
        transitionDrawable.setCrossFadeEnabled(true);
        transitionDrawable.startTransition(CameraPositionSearchWaitTime.DEFAULT);
    }

    public final void setAweme(Aweme aweme) {
        this.a = aweme;
    }

    private final void setAdTagTextView(String str) {
        TextView adTagTextView = getAdTagTextView();
        if (adTagTextView != null) {
            adTagTextView.setText(str);
        }
    }

    public final void I1(CoroutineScope coroutineScope) {
        if (coroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PlayableTransformBarView$startLandPageButtonHighLightAnimation$1(this, null), 3, null);
    }

    private final void setDownloadBar(AwemeRawAd awemeRawAd) {
        PlayableDownloadBarView downloadBar;
        PlayableDownloadBarView downloadBar2 = getDownloadBar();
        if (downloadBar2 != null) {
            downloadBar2.setVisibility(0);
        }
        PlayableDownloadBarView downloadBar3 = getDownloadBar();
        if (downloadBar3 != null) {
            downloadBar3.LIZIZ(0, awemeRawAd);
            downloadBar3.setProgressDrawable(downloadBar3.getContext().getResources().getDrawable(R.drawable.__res_0x7f08518e));
            downloadBar3.setDownloadDescriptionTextViewTextSize(13.0f);
        }
        PlayableDownloadBarView downloadBar4 = getDownloadBar();
        if (downloadBar4 != null && downloadBar4.getDownloadStatus() == 0 && (downloadBar = getDownloadBar()) != null) {
            downloadBar.setProcess(0);
        }
    }

    private final void setLandPageButton(AwemeRawAd awemeRawAd) {
        String landPageTitle;
        ButtonInfo buttonInfo;
        Button landPageButton = getLandPageButton();
        if (landPageButton != null) {
            landPageButton.setVisibility(0);
        }
        TransformBarModel transformBarModelLIZJ = C19I8.LIZJ(awemeRawAd);
        Button landPageButton2 = getLandPageButton();
        if (landPageButton2 != null) {
            if (transformBarModelLIZJ != null && (buttonInfo = transformBarModelLIZJ.getButtonInfo()) != null) {
                landPageTitle = buttonInfo.getLandPageTitle();
            } else {
                landPageTitle = null;
            }
            landPageButton2.setText(landPageTitle);
        }
        Button landPageButton3 = getLandPageButton();
        if (landPageButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(landPageButton3, new ACListenerS56S0200000_44(this, awemeRawAd, 5));
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableTransformBarView", "com_ss_android_ugc_aweme_playable_feed_view_PlayableTransformBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(AwemeRawAd awemeRawAd, String str) {
        boolean z = C19IA.LIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        C19IA.LJIILIIL = str;
        C19I4.LIZ.LIZIZ("click");
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("click", awemeRawAd.getClickTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
        IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLJIILIIL = AdRouterTaskFactoryServiceImpl.LJIILIIL();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Aweme aweme = this.a;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C19IA.LIZ());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        iAdRouterTaskFactoryServiceLJIILIIL.LJIIJJI(C1553830qQc.LIZ(aweme, awemeRawAd, "draw_ad", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), context).execute();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayableTransformBarView(Context context, AwemeRawAd awemeRawAd) {
        UrlModel icon;
        String title;
        String subtitle;
        AdTag adTag;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 508));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 509));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 507));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 506));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 512));
        this.i = awemeRawAd;
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2810, this);
        TransformBarModel transformBarModelLIZJ = C19I8.LIZJ(awemeRawAd);
        String title2 = null;
        if (transformBarModelLIZJ != null) {
            icon = transformBarModelLIZJ.getIcon();
        } else {
            icon = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(icon));
        lightenImageRequestBuilderLoad.callerId("TransformBarView");
        lightenImageRequestBuilderLoad.into(getAppIconView());
        lightenImageRequestBuilderLoad.display();
        SmartImageView appIconView = getAppIconView();
        if (appIconView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appIconView, new ACListenerS56S0200000_44(this, awemeRawAd, 7));
        }
        if (transformBarModelLIZJ != null) {
            title = transformBarModelLIZJ.getTitle();
        } else {
            title = null;
        }
        TextView appNameTextView = getAppNameTextView();
        if (appNameTextView != null) {
            appNameTextView.setText(title);
        }
        TextView appNameTextView2 = getAppNameTextView();
        if (appNameTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appNameTextView2, new ACListenerS56S0200000_44(this, awemeRawAd, 8));
        }
        if (transformBarModelLIZJ != null) {
            subtitle = transformBarModelLIZJ.getSubtitle();
        } else {
            subtitle = null;
        }
        TextView appDescriptionTextView = getAppDescriptionTextView();
        if (appDescriptionTextView != null) {
            appDescriptionTextView.setText(subtitle);
        }
        TextView appDescriptionTextView2 = getAppDescriptionTextView();
        if (appDescriptionTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appDescriptionTextView2, new ACListenerS56S0200000_44(this, awemeRawAd, 6));
        }
        if (transformBarModelLIZJ != null && (adTag = transformBarModelLIZJ.getAdTag()) != null) {
            title2 = adTag.getTitle();
        }
        setAdTagTextView(title2);
        if (Intrinsics.areEqual("app", awemeRawAd.getType())) {
            setDownloadBar(awemeRawAd);
        } else {
            setLandPageButton(awemeRawAd);
        }
        if (awemeRawAd.isFeedPlayable() && awemeRawAd.pricingType == 2 && Intrinsics.areEqual("web", awemeRawAd.getType()) && FeedPlayableTransformBarClickSwitch.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS0S1200000_2(this, awemeRawAd, 28));
        }
        SmartImageView appIconView2 = getAppIconView();
        if (appIconView2 != null) {
            ViewCompat.setAccessibilityDelegate(appIconView2, new AccessibilityDelegateCompat() { // from class: X.0Lx8
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(TextView.class.getName());
                }
            });
        }
    }
}
