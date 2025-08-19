package com.bytedance.bdp.app.interactgame.biz.ui.container.loading;

import X.C0XNL;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.interactgame.biz.ui.container.loading.InteractLoadingView;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBarHelper;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomDrawableConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomLaunchViewConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.view.refresh.NewMiniappRefreshHeaderView;
import com.tt.miniapphost.util.TimeMeter;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractLoadingView extends RelativeLayout {
    public final String a;
    public TimeMeter b;
    public boolean c;
    public RelativeLayout d;
    public FrameLayout e;
    public BdpTitleBar f;
    public ImageView g;
    public TextView h;
    public NewMiniappRefreshHeaderView i;
    public RoundedImageView j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f7412m;
    public BdpAppContext n;
    public BdpCustomUiConfig o;
    public volatile boolean p;

    public final BdpTitleBar getTitleBar() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        NewMiniappRefreshHeaderView newMiniappRefreshHeaderView = this.i;
        if (newMiniappRefreshHeaderView != null) {
            Intrinsics.checkNotNull(newMiniappRefreshHeaderView);
            newMiniappRefreshHeaderView.setVisibility(4);
            this.i = null;
        }
    }

    public final long getShowLoadingBgDelayTime() {
        BdpAppContext bdpAppContext = this.n;
        Intrinsics.checkNotNull(bdpAppContext);
        JSONObject jSONObject = SettingsDAO.getJSONObject(bdpAppContext.getApplicationContext(), Settings.BDP_SHOW_LOADING_BG);
        if (jSONObject == null) {
            return PageSessionHandleDelay.DEFAULT;
        }
        return jSONObject.optLong("delay_time", PageSessionHandleDelay.DEFAULT);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        BdpCustomLaunchViewConfig bdpCustomLaunchViewConfig;
        super.onAttachedToWindow();
        BdpCustomUiConfig customUiConfig = BdpCustomUiConfig.getCustomUiConfig();
        this.o = customUiConfig;
        if (customUiConfig != null) {
            Intrinsics.checkNotNull(customUiConfig);
            BdpCustomDrawableConfig bdpCustomDrawableConfig = customUiConfig.getBdpCustomDrawableConfig();
            BdpCustomUiConfig bdpCustomUiConfig = this.o;
            Intrinsics.checkNotNull(bdpCustomUiConfig);
            final BdpCustomLaunchViewConfig bdpCustomLaunchViewConfig2 = bdpCustomUiConfig.getBdpCustomLaunchViewConfig();
            if (bdpCustomDrawableConfig != null && bdpCustomLaunchViewConfig2 != null) {
                ThreadUtil.runOnUIThread(new Runnable() { // from class: X.0J7E
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View appLaunchLoadingView = bdpCustomLaunchViewConfig2.getAppLaunchLoadingView();
                        if (appLaunchLoadingView != null) {
                            InteractLoadingView interactLoadingView = this;
                            interactLoadingView.c = true;
                            RelativeLayout relativeLayout = interactLoadingView.d;
                            Intrinsics.checkNotNull(relativeLayout);
                            relativeLayout.setVisibility(4);
                            InteractLoadingView interactLoadingView2 = this;
                            interactLoadingView2.i = null;
                            FrameLayout frameLayout = interactLoadingView2.e;
                            Intrinsics.checkNotNull(frameLayout);
                            frameLayout.setVisibility(0);
                            if (appLaunchLoadingView.getParent() != null) {
                                ViewParent parent = appLaunchLoadingView.getParent();
                                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, appLaunchLoadingView);
                            }
                            FrameLayout frameLayout2 = this.e;
                            Intrinsics.checkNotNull(frameLayout2);
                            frameLayout2.addView(appLaunchLoadingView);
                            return;
                        }
                        InteractLoadingView interactLoadingView3 = this;
                        interactLoadingView3.c = false;
                        RelativeLayout relativeLayout2 = interactLoadingView3.d;
                        Intrinsics.checkNotNull(relativeLayout2);
                        relativeLayout2.setVisibility(0);
                        FrameLayout frameLayout3 = this.e;
                        Intrinsics.checkNotNull(frameLayout3);
                        frameLayout3.setVisibility(4);
                        RoundedImageView roundedImageView = this.j;
                        Intrinsics.checkNotNull(roundedImageView);
                        ViewTreeObserver viewTreeObserver = roundedImageView.getViewTreeObserver();
                        final InteractLoadingView interactLoadingView4 = this;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0J7I
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                RoundedImageView roundedImageView2 = interactLoadingView4.j;
                                Intrinsics.checkNotNull(roundedImageView2);
                                if (roundedImageView2.getMeasuredHeight() != 0) {
                                    RoundedImageView roundedImageView3 = interactLoadingView4.j;
                                    Intrinsics.checkNotNull(roundedImageView3);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(roundedImageView3.getViewTreeObserver(), this);
                                    InteractLoadingView interactLoadingView5 = interactLoadingView4;
                                    BdpAppContext bdpAppContext = interactLoadingView5.n;
                                    Intrinsics.checkNotNull(bdpAppContext);
                                    interactLoadingView5.LIZ(bdpAppContext.getAppInfo());
                                }
                            }
                        });
                    }
                });
            }
        }
        NewMiniappRefreshHeaderView newMiniappRefreshHeaderView = this.i;
        if (newMiniappRefreshHeaderView != null) {
            Intrinsics.checkNotNull(newMiniappRefreshHeaderView);
            newMiniappRefreshHeaderView.startAnimation(350);
        }
        BdpCustomUiConfig customUiConfig2 = BdpCustomUiConfig.getCustomUiConfig();
        if (customUiConfig2 == null || (bdpCustomLaunchViewConfig = customUiConfig2.getBdpCustomLaunchViewConfig()) == null) {
            return;
        }
        bdpCustomLaunchViewConfig.getLaunchLoadingListener();
    }

    public final void setLoadStartTime(TimeMeter timeMeter) {
        this.b = timeMeter;
    }

    public final void setTitleBar(BdpTitleBar bdpTitleBar) {
        this.f = bdpTitleBar;
    }

    public final void LIZ(final IAppInfo appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        if (!this.c) {
            ThreadUtil.runOnUIThread(new Runnable() { // from class: X.0J7G
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(-723466);
                    float microAppLogoCornerRadiusRatio = BdpCustomUiConfig.getMicroAppLogoCornerRadiusRatio();
                    Intrinsics.checkNotNull(this.a.j);
                    RoundedImageView roundedImageView = this.a.j;
                    Intrinsics.checkNotNull(roundedImageView);
                    roundedImageView.setCornerRadius((int) (microAppLogoCornerRadiusRatio * r0.getHeight()));
                    if (!TextUtils.isEmpty(appInfo.getIcon())) {
                        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(appInfo.getIcon());
                        bdpLoadImageOptions.placeholder(gradientDrawable);
                        bdpLoadImageOptions.into(this.a.j);
                        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.a.getContext(), bdpLoadImageOptions);
                    } else {
                        RoundedImageView roundedImageView2 = this.a.j;
                        Intrinsics.checkNotNull(roundedImageView2);
                        if (roundedImageView2.getDrawable() == null) {
                            RoundedImageView roundedImageView3 = this.a.j;
                            Intrinsics.checkNotNull(roundedImageView3);
                            roundedImageView3.setImageDrawable(gradientDrawable);
                        }
                    }
                    if (!TextUtils.isEmpty(appInfo.getAppName())) {
                        TextView textView = this.a.k;
                        Intrinsics.checkNotNull(textView);
                        textView.setText(appInfo.getAppName());
                    }
                    final InteractLoadingView interactLoadingView = this.a;
                    BdpAppContext bdpAppContext = interactLoadingView.n;
                    Intrinsics.checkNotNull(bdpAppContext);
                    Application applicationContext = bdpAppContext.getApplicationContext();
                    JSONObject jSONObject = SettingsDAO.getJSONObject(applicationContext, Settings.BDP_LAUNCH_LOADING_CONFIG, Settings.LaunchLoadingConfig.HOST_TIP_ICON);
                    if (jSONObject != null) {
                        String strOptString = jSONObject.optString("micro_app", "");
                        if (!TextUtils.isEmpty(strOptString)) {
                            BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions(strOptString);
                            bdpLoadImageOptions2.into(interactLoadingView.f7412m);
                            bdpLoadImageOptions2.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0J7J
                                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                                public final void onFail(Exception e) {
                                    Intrinsics.checkNotNullParameter(e, "e");
                                }

                                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                                public final void onSuccess() {
                                    final InteractLoadingView interactLoadingView2 = interactLoadingView;
                                    ThreadUtil.runOnUIThread(new Runnable() { // from class: X.0J7K
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ImageView imageView = interactLoadingView2.f7412m;
                                            Intrinsics.checkNotNull(imageView);
                                            imageView.setVisibility(0);
                                        }
                                    });
                                }
                            });
                            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(applicationContext, bdpLoadImageOptions2);
                        }
                    }
                    final InteractLoadingView interactLoadingView2 = this.a;
                    IAppInfo iAppInfo = appInfo;
                    BdpAppContext bdpAppContext2 = interactLoadingView2.n;
                    Intrinsics.checkNotNull(bdpAppContext2);
                    JSONObject jSONObject2 = SettingsDAO.getJSONObject(bdpAppContext2.getApplicationContext(), Settings.BDP_SHOW_LOADING_BG);
                    if (jSONObject2 != null && jSONObject2.optInt("tmg_show_loading_bg_enable", 0) != 0 && !TextUtils.isEmpty(iAppInfo.getLoadingBg())) {
                        BdpLoadImageOptions bdpLoadImageOptions3 = new BdpLoadImageOptions(iAppInfo.getLoadingBg());
                        bdpLoadImageOptions3.into(interactLoadingView2.g);
                        bdpLoadImageOptions3.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0J7H
                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                            public final void onSuccess() {
                                long millisAfterStart;
                                TimeMeter timeMeter = interactLoadingView2.b;
                                if (timeMeter != null) {
                                    Intrinsics.checkNotNull(timeMeter);
                                    millisAfterStart = timeMeter.getMillisAfterStart();
                                } else {
                                    millisAfterStart = 0;
                                }
                                long jMax = Math.max(0L, interactLoadingView2.getShowLoadingBgDelayTime() - millisAfterStart);
                                final InteractLoadingView interactLoadingView3 = interactLoadingView2;
                                ThreadUtil.runOnUIThread(new Runnable() { // from class: X.0J7F
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (interactLoadingView3.getVisibility() != 0) {
                                            return;
                                        }
                                        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                                        alphaAnimation.setDuration(500L);
                                        ImageView imageView = interactLoadingView3.g;
                                        Intrinsics.checkNotNull(imageView);
                                        imageView.startAnimation(alphaAnimation);
                                        ImageView imageView2 = interactLoadingView3.g;
                                        Intrinsics.checkNotNull(imageView2);
                                        imageView2.setVisibility(0);
                                        TextView textView2 = interactLoadingView3.k;
                                        Intrinsics.checkNotNull(textView2);
                                        textView2.setTextColor(-1);
                                        TextView textView3 = interactLoadingView3.h;
                                        if (textView3 != null) {
                                            Intrinsics.checkNotNull(textView3);
                                            textView3.setTextColor(-1);
                                        }
                                    }
                                }, jMax);
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                            public final void onFail(Exception e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                BdpLogger.e(interactLoadingView2.a, e);
                            }
                        });
                        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(interactLoadingView2.getContext(), bdpLoadImageOptions3);
                    }
                }
            }, false);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ui.con.loa5.InteractLoadingView", "com_bytedance_bdp_app_interactgame_biz_ui_container_loading_InteractLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (!this.c) {
            int i = getContext().getResources().getConfiguration().orientation;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nkx);
            TextView textView = this.k;
            Intrinsics.checkNotNull(textView);
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            if (i == 1) {
                layoutParams2.removeRule(3);
                layoutParams2.addRule(2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getId());
            } else {
                layoutParams2.removeRule(2);
                layoutParams2.addRule(3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getId());
                ImageView imageView = this.f7412m;
                Intrinsics.checkNotNull(imageView);
                ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(getContext(), 67.0f);
                ImageView imageView2 = this.f7412m;
                Intrinsics.checkNotNull(imageView2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, marginLayoutParams);
            }
            TextView textView2 = this.k;
            Intrinsics.checkNotNull(textView2);
            textView2.requestLayout();
        }
        return super.onApplyWindowInsets(windowInsets);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractLoadingView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "InteractLoadingView";
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1d70, this);
        this.d = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nlo);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nl9);
        BdpTitleBar.Companion companion = BdpTitleBar.Companion;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "launchLoadingView.context");
        AFLambdaS364S0000000_11 aFLambdaS364S0000000_11 = AFLambdaS364S0000000_11.get$arr$(7);
        companion.getClass();
        BdpTitleBar bdpTitleBarLIZ = BdpTitleBar.Companion.LIZ(context2, false, aFLambdaS364S0000000_11);
        bdpTitleBarLIZ.setLeftViewState(BdpTitleBar.LeftViewState.NONE);
        bdpTitleBarLIZ.setCapsuleContainerVisibility(((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).isTitleBarMoreMenuVisible());
        bdpTitleBarLIZ.setRightViewFeedbackVisibility(false);
        this.f = bdpTitleBarLIZ;
        Intrinsics.checkNotNull(bdpTitleBarLIZ);
        addView(bdpTitleBarLIZ.getRootView());
        BdpTitleBarHelper bdpTitleBarHelper = BdpTitleBarHelper.INSTANCE;
        Context context3 = getContext();
        BdpTitleBar bdpTitleBar = this.f;
        Intrinsics.checkNotNull(bdpTitleBar);
        BdpTitleBar rootView = bdpTitleBar.getRootView();
        BdpTitleBar bdpTitleBar2 = this.f;
        Intrinsics.checkNotNull(bdpTitleBar2);
        bdpTitleBarHelper.configTitleBarWithHeight(context3, rootView, bdpTitleBar2.getStatusBarContainer());
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout != null) {
            this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.nnr);
            if (!BdpManager.getInst().isDebugMode() && !Intrinsics.areEqual("local_test", BdpAppInfoUtil.getInstance().getChannel())) {
                NewMiniappRefreshHeaderView newMiniappRefreshHeaderView = (NewMiniappRefreshHeaderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.q2u);
                this.i = newMiniappRefreshHeaderView;
                Intrinsics.checkNotNull(newMiniappRefreshHeaderView);
                newMiniappRefreshHeaderView.setVisibility(0);
            } else {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.nlv);
                this.h = textView;
                Intrinsics.checkNotNull(textView);
                textView.setVisibility(0);
            }
            this.j = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.nns);
            this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.nkl);
            this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.nlw);
            this.f7412m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.nl__res_0x7f0a5b69);
        }
        BdpTitleBar bdpTitleBar3 = this.f;
        if (bdpTitleBar3 != null) {
            Intrinsics.checkNotNull(bdpTitleBar3);
            BdpTitleBar bdpTitleBar4 = this.f;
            Intrinsics.checkNotNull(bdpTitleBar4);
            bdpTitleBar3.setConfig(BdpTitleBar.TitleBarConfig.copy$default(bdpTitleBar4.getConfig(), null, null, new ALambdaS895S0100000_11(this, 10), null, null, null, null, null, null, null, 1019, null));
        }
    }
}
