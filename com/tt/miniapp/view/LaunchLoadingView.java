package com.tt.miniapp.view;

import X.C0XNL;
import android.app.Activity;
import android.app.Application;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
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
import com.bytedance.bdp.serviceapi.hostimpl.helo.BdpHeloFeedBackAppInfo;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.easteregg.EasterEggService;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.feedback.FeedbackService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.view.refresh.NewMiniappRefreshHeaderView;
import com.tt.miniapphost.util.TimeMeter;
import defpackage.v2;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class LaunchLoadingView extends RelativeLayout {
    public volatile boolean isShowingError;
    public View launchLoadingRoot;
    public final BdpAppContext mAppContext;
    public RelativeLayout mDefaultLoadingContainer;
    public NewMiniappRefreshHeaderView mDownloadProgressRefreshView;
    public TextView mDownloadProgressTv;
    public TextView mFailMsgTv;
    public ImageView mHostIcon;
    public FrameLayout mHostLoadingContainer;
    public RoundedImageView mIconImg;
    public LaunchLoadingIconBorderView mIconImgBorder;
    public String mIconUrl;
    public int mLastProcess;
    public TimeMeter mLoadStartTime;
    public ImageView mLoadingBgImageView;
    public TextView mNameTv;
    public volatile boolean mProgressOnLocalTest;
    public String mStrName;
    public TextView mTTWebViewTipsTv;
    public boolean mUsingHostLoading;
    public DuxVacantView mVacantView;
    public BdpTitleBar titleBar;

    public boolean com_tt_miniapp_view_LaunchLoadingView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void customUpdateViews(IAppInfo iAppInfo) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_LaunchLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public boolean isShowingError() {
        return this.isShowingError;
    }

    public void showTTWebViewTips() {
        BdpPool.runOnMainQuickly(new Runnable() { // from class: com.tt.miniapp.view.LaunchLoadingView.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchLoadingView launchLoadingView = LaunchLoadingView.this;
                if (launchLoadingView.mDownloadProgressTv == null) {
                    launchLoadingView.mDownloadProgressTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(launchLoadingView.mDefaultLoadingContainer, R.id.nlv);
                    LaunchLoadingView.this.mDownloadProgressTv.setText("0%");
                }
                LaunchLoadingView.this.mDownloadProgressTv.setVisibility(0);
                NewMiniappRefreshHeaderView newMiniappRefreshHeaderView = LaunchLoadingView.this.mDownloadProgressRefreshView;
                if (newMiniappRefreshHeaderView != null) {
                    newMiniappRefreshHeaderView.setVisibility(8);
                }
                LaunchLoadingView launchLoadingView2 = LaunchLoadingView.this;
                if (launchLoadingView2.mTTWebViewTipsTv == null) {
                    launchLoadingView2.mTTWebViewTipsTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(launchLoadingView2.mDefaultLoadingContainer, R.id.q73);
                    LaunchLoadingView launchLoadingView3 = LaunchLoadingView.this;
                    launchLoadingView3.mTTWebViewTipsTv.setText(launchLoadingView3.getContext().getString(R.string.__res_0x7f115b30));
                }
                LaunchLoadingView.this.mTTWebViewTipsTv.setVisibility(0);
            }
        });
    }

    private void feignHostLoadingView() {
        BdpCustomUiConfig customUiConfig = BdpCustomUiConfig.getCustomUiConfig();
        if (customUiConfig == null) {
            return;
        }
        BdpCustomDrawableConfig bdpCustomDrawableConfig = customUiConfig.getBdpCustomDrawableConfig();
        final BdpCustomLaunchViewConfig bdpCustomLaunchViewConfig = customUiConfig.getBdpCustomLaunchViewConfig();
        if (bdpCustomDrawableConfig != null && bdpCustomLaunchViewConfig != null) {
            BdpPool.runOnMainQuickly(new Runnable() { // from class: com.tt.miniapp.view.LaunchLoadingView.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    View appLaunchLoadingView = bdpCustomLaunchViewConfig.getAppLaunchLoadingView();
                    if (appLaunchLoadingView != null) {
                        LaunchLoadingView launchLoadingView = LaunchLoadingView.this;
                        launchLoadingView.mUsingHostLoading = true;
                        launchLoadingView.mDefaultLoadingContainer.setVisibility(4);
                        LaunchLoadingView launchLoadingView2 = LaunchLoadingView.this;
                        launchLoadingView2.mDownloadProgressRefreshView = null;
                        launchLoadingView2.mHostLoadingContainer.setVisibility(0);
                        if (appLaunchLoadingView.getParent() != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) appLaunchLoadingView.getParent(), appLaunchLoadingView);
                        }
                        LaunchLoadingView.this.mHostLoadingContainer.addView(appLaunchLoadingView);
                        return;
                    }
                    LaunchLoadingView launchLoadingView3 = LaunchLoadingView.this;
                    launchLoadingView3.mUsingHostLoading = false;
                    launchLoadingView3.mDefaultLoadingContainer.setVisibility(0);
                    LaunchLoadingView.this.mHostLoadingContainer.setVisibility(4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(LaunchLoadingView.this.mIconImg.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tt.miniapp.view.LaunchLoadingView.1.1
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public void onGlobalLayout() {
                            if (LaunchLoadingView.this.mIconImg.getMeasuredHeight() != 0) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(LaunchLoadingView.this.mIconImg.getViewTreeObserver(), this);
                                LaunchLoadingView launchLoadingView4 = LaunchLoadingView.this;
                                launchLoadingView4.updateViews(launchLoadingView4.mAppContext.getAppInfo());
                            }
                        }
                    });
                }
            });
        }
    }

    public void dismissTTWebViewTips() {
        TextView textView = this.mDownloadProgressTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.mTTWebViewTipsTv;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public long getShowLoadingBgDelayTime() {
        JSONObject jSONObject = SettingsDAO.getJSONObject(this.mAppContext.getApplicationContext(), Settings.BDP_SHOW_LOADING_BG);
        if (jSONObject == null) {
            return PageSessionHandleDelay.DEFAULT;
        }
        return jSONObject.optLong("delay_time", PageSessionHandleDelay.DEFAULT);
    }

    public boolean isTmgShowLoadingBgEnable() {
        JSONObject jSONObject = SettingsDAO.getJSONObject(this.mAppContext.getApplicationContext(), Settings.BDP_SHOW_LOADING_BG);
        if (jSONObject != null && jSONObject.optInt("tmg_show_loading_bg_enable", 0) != 0) {
            return true;
        }
        return false;
    }

    public void keepIconLoading() {
        this.mHostLoadingContainer.setBackgroundColor(0);
        this.mDefaultLoadingContainer.setBackgroundColor(0);
        setBackgroundColor(0);
        this.launchLoadingRoot.setBackgroundColor(0);
    }

    public void onClickExitApp() {
        ((LaunchScheduler) this.mAppContext.getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, "launch_loading_view");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        NewMiniappRefreshHeaderView newMiniappRefreshHeaderView = this.mDownloadProgressRefreshView;
        if (newMiniappRefreshHeaderView != null) {
            newMiniappRefreshHeaderView.setVisibility(4);
            this.mDownloadProgressRefreshView = null;
        }
        dismissTTWebViewTips();
    }

    public void hideRightViewWhenFloat() {
        BdpTitleBar bdpTitleBar;
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null && ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle() && (bdpTitleBar = this.titleBar) != null) {
            bdpTitleBar.setCapsuleContainerVisibility(false);
            bdpTitleBar.setFeedbackIconVisibility(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        BdpCustomLaunchViewConfig bdpCustomLaunchViewConfig;
        BdpCustomLaunchViewConfig.LaunchLoadingListener launchLoadingListener;
        super.onAttachedToWindow();
        feignHostLoadingView();
        NewMiniappRefreshHeaderView newMiniappRefreshHeaderView = this.mDownloadProgressRefreshView;
        if (newMiniappRefreshHeaderView != null) {
            newMiniappRefreshHeaderView.startAnimation(350);
        }
        BdpCustomUiConfig customUiConfig = BdpCustomUiConfig.getCustomUiConfig();
        if (customUiConfig != null && (bdpCustomLaunchViewConfig = customUiConfig.getBdpCustomLaunchViewConfig()) != null && (launchLoadingListener = bdpCustomLaunchViewConfig.getLaunchLoadingListener()) != null) {
            launchLoadingListener.onLoadingStart(new BdpCustomLaunchViewConfig.ILaunchLoadingController() { // from class: com.tt.miniapp.view.LaunchLoadingView.7
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomLaunchViewConfig.ILaunchLoadingController
                public void tryFinishAppAndRemoveTask() {
                    ((LaunchScheduler) LaunchLoadingView.this.mAppContext.getService(LaunchScheduler.class)).tryFinishApp(202, ExitReason.OTHERS, "finished custom launch view");
                }
            });
        }
    }

    public void onClickRestartApp() {
        this.mAppContext.getAppInfo();
        Event.builder("mp_restart_miniapp", this.mAppContext, null, null).flush();
        ((LaunchAppService) this.mAppContext.getService(LaunchAppService.class)).restartApp(false, "launch fail");
    }

    public void feedbackClick() {
        Event.Builder builder = Event.builder("mp_feedback_click", this.mAppContext, null, null);
        builder.kv("entrance", "load_failed");
        builder.flush();
        IAppInfo appInfo = this.mAppContext.getAppInfo();
        BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
        Activity currentActivity = this.mAppContext.getCurrentActivity();
        if ((bdpMiniAppService != null && bdpMiniAppService.feedbackIntercept(currentActivity, new BdpHeloFeedBackAppInfo(appInfo.getAppId(), appInfo.getType(), appInfo.getAppName(), appInfo.getVersion(), appInfo.getVersionType()))) || currentActivity == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, ((FeedbackService) this.mAppContext.getService(FeedbackService.class)).createFeedBackActivityIntent(currentActivity));
    }

    private void initView() {
        this.launchLoadingRoot = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q32);
        RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nlo);
        this.mDefaultLoadingContainer = relativeLayout;
        this.mHostLoadingContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nl9);
        BdpTitleBar bdpTitleBarInitLoadingTitleBar = SubPageTitleBarKt.initLoadingTitleBar(this);
        this.titleBar = bdpTitleBarInitLoadingTitleBar;
        addView(bdpTitleBarInitLoadingTitleBar.getRootView());
        BdpTitleBarHelper.INSTANCE.configTitleBarWithHeight(getContext(), bdpTitleBarInitLoadingTitleBar.getRootView(), bdpTitleBarInitLoadingTitleBar.getStatusBarContainer());
        hideRightViewWhenFloat();
        this.mLoadingBgImageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.nnr);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.nkl);
        this.mNameTv = textView;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
        layoutParams.bottomMargin = (int) UIUtils.dip2Px(this.mAppContext.getApplicationContext(), 60.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mNameTv, layoutParams);
        this.mFailMsgTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.nlw);
        this.mHostIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.nl__res_0x7f0a5b69);
        LaunchLoadingIconBorderView launchLoadingIconBorderView = (LaunchLoadingIconBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.q4s);
        this.mIconImgBorder = launchLoadingIconBorderView;
        launchLoadingIconBorderView.setVisibility(0);
        RoundedImageView roundedImageView = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.q4t);
        this.mIconImg = roundedImageView;
        roundedImageView.setIsOval(true);
        this.mIconImg.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1618231e"));
        this.mIconImg.setBorderWidth(UIUtils.dip2Px(this.mAppContext.getApplicationContext(), 0.5f));
        this.mIconImg.setVisibility(0);
        this.mVacantView = (DuxVacantView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.q8k);
    }

    public void setLoadStartTime(TimeMeter timeMeter) {
        this.mLoadStartTime = timeMeter;
    }

    public void updateViews(final IAppInfo iAppInfo) {
        if (!this.mUsingHostLoading) {
            ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.view.LaunchLoadingView.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LaunchLoadingIconBorderView launchLoadingIconBorderView = LaunchLoadingView.this.mIconImgBorder;
                    if (launchLoadingIconBorderView != null) {
                        launchLoadingIconBorderView.startAnimation();
                    }
                    RoundedImageView roundedImageView = LaunchLoadingView.this.mIconImg;
                    roundedImageView.setCornerRadius((int) (BdpCustomUiConfig.getMicroAppLogoCornerRadiusRatio() * roundedImageView.getHeight()));
                    if (!TextUtils.isEmpty(iAppInfo.getIcon())) {
                        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(iAppInfo.getIcon());
                        bdpLoadImageOptions.placeholder(R.drawable.__res_0x7f0809d5);
                        bdpLoadImageOptions.into(roundedImageView);
                        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(LaunchLoadingView.this.getContext(), bdpLoadImageOptions);
                        LaunchLoadingView.this.mIconUrl = iAppInfo.getIcon();
                    } else if (roundedImageView.getDrawable() == null) {
                        roundedImageView.setImageResource(R.drawable.__res_0x7f0809d5);
                    }
                    if (!TextUtils.isEmpty(iAppInfo.getAppName())) {
                        LaunchLoadingView.this.mNameTv.setText(iAppInfo.getAppName());
                        LaunchLoadingView.this.mStrName = iAppInfo.getAppName();
                    }
                    LaunchLoadingView.this.showHostTipIfNeed(iAppInfo);
                    LaunchLoadingView.this.showLoadingBgIfNeed(iAppInfo);
                    LaunchLoadingView.this.customUpdateViews(iAppInfo);
                }
            }, false);
        }
    }

    public LaunchLoadingView(MiniAppContext miniAppContext) {
        super(miniAppContext.getApplicationContext());
        this.mLastProcess = 0;
        this.mAppContext = miniAppContext;
        LayoutInflater.from(miniAppContext.getApplicationContext()).inflate(R.layout.__res_0x7f0d24e7, this);
        initView();
    }

    public void showLoadingBgIfNeed(IAppInfo iAppInfo) {
        if (isTmgShowLoadingBgEnable() && !TextUtils.isEmpty(iAppInfo.getLoadingBg())) {
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(iAppInfo.getLoadingBg());
            bdpLoadImageOptions.into(this.mLoadingBgImageView);
            bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: com.tt.miniapp.view.LaunchLoadingView.3
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public void onSuccess() {
                    long millisAfterStart;
                    TimeMeter timeMeter = LaunchLoadingView.this.mLoadStartTime;
                    if (timeMeter != null) {
                        millisAfterStart = timeMeter.getMillisAfterStart();
                    } else {
                        millisAfterStart = 0;
                    }
                    ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.view.LaunchLoadingView.3.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (LaunchLoadingView.this.getVisibility() != 0) {
                                return;
                            }
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(500L);
                            LaunchLoadingView.this.mLoadingBgImageView.startAnimation(alphaAnimation);
                            LaunchLoadingView.this.mLoadingBgImageView.setVisibility(0);
                            LaunchLoadingView.this.mNameTv.setTextColor(-1);
                            LaunchLoadingView launchLoadingView = LaunchLoadingView.this;
                            if (launchLoadingView.mDownloadProgressTv != null && launchLoadingView.mProgressOnLocalTest) {
                                LaunchLoadingView.this.mDownloadProgressTv.setTextColor(-1);
                            }
                            ((LoadStateManager) LaunchLoadingView.this.mAppContext.getService(LoadStateManager.class)).setLoadingBgState("define");
                        }
                    }, Math.max(0L, LaunchLoadingView.this.getShowLoadingBgDelayTime() - millisAfterStart));
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public void onFail(Exception exc) {
                    BdpLogger.e("LaunchLoadingView", exc);
                }
            });
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (!this.mUsingHostLoading) {
            int i = getContext().getResources().getConfiguration().orientation;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nkx);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mNameTv.getLayoutParams();
            if (i == 1) {
                layoutParams.removeRule(3);
                layoutParams.addRule(2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getId());
            } else {
                layoutParams.removeRule(2);
                layoutParams.addRule(3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getId());
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mHostIcon.getLayoutParams();
                marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(getContext(), 67.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mHostIcon, marginLayoutParams);
            }
            this.mNameTv.requestLayout();
        }
        return super.onApplyWindowInsets(windowInsets);
    }

    public void showHostTipIfNeed(IAppInfo iAppInfo) {
        Application applicationContext = this.mAppContext.getApplicationContext();
        JSONObject jSONObject = SettingsDAO.getJSONObject(applicationContext, Settings.BDP_LAUNCH_LOADING_CONFIG, Settings.LaunchLoadingConfig.HOST_TIP_ICON);
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("micro_app", "");
        if (!TextUtils.isEmpty(strOptString)) {
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(strOptString);
            bdpLoadImageOptions.into(this.mHostIcon);
            bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: com.tt.miniapp.view.LaunchLoadingView.4
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public void onFail(Exception exc) {
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public void onSuccess() {
                    ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.view.LaunchLoadingView.4.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            LaunchLoadingView.this.mHostIcon.setVisibility(0);
                        }
                    });
                }
            });
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(applicationContext, bdpLoadImageOptions);
        }
    }

    public void updateProcessTvOnTTWebTips(final int i, final int i2) {
        BdpPool.runOnMainQuickly(new Runnable() { // from class: com.tt.miniapp.view.LaunchLoadingView.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                TextView textView;
                if (!LaunchLoadingView.this.isShowingError && (textView = LaunchLoadingView.this.mDownloadProgressTv) != null) {
                    textView.setVisibility(i);
                    LaunchLoadingView launchLoadingView = LaunchLoadingView.this;
                    if (launchLoadingView.mLastProcess < i2) {
                        TextView textView2 = launchLoadingView.mDownloadProgressTv;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(i2);
                        sb.append("%");
                        textView2.setText(StringBuilderCache.release(sb));
                        LaunchLoadingView.this.mLastProcess = i2;
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateProgressTv$0(int i, int i2) {
        LaunchLoadingIconBorderView launchLoadingIconBorderView;
        if (!this.isShowingError && (launchLoadingIconBorderView = this.mIconImgBorder) != null) {
            launchLoadingIconBorderView.setVisibility(i);
            this.mIconImgBorder.setProgress(i2);
        }
    }

    public static boolean com_tt_miniapp_view_LaunchLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LaunchLoadingView launchLoadingView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(launchLoadingView.com_tt_miniapp_view_LaunchLoadingView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, launchLoadingView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.lau19", "com_tt_miniapp_view_LaunchLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void updateProgressTv(final int i, final int i2) {
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("启动loading进度：");
            sb.append(i2);
            sb.append("%");
            BdpLogger.d("LaunchLoadingView", StringBuilderCache.release(sb));
        }
        if (!this.isShowingError && this.mIconImgBorder != null && !this.mUsingHostLoading) {
            BdpPool.runOnMainQuickly(new Runnable() { // from class: X.0J7N
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$updateProgressTv$0(i, i2);
                }
            });
        }
    }

    public void showFailMessage(final String str, boolean z, final boolean z2) {
        if (!this.mUsingHostLoading) {
            this.mAppContext.getLog().i("LaunchLoadingView", "#showFailMessage");
            ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.view.LaunchLoadingView.8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LaunchLoadingView.this.isShowingError = true;
                    LaunchLoadingView.this.setBackgroundColor(-1);
                    LaunchLoadingView.this.mDefaultLoadingContainer.setBackgroundColor(-1);
                    LaunchLoadingView launchLoadingView = LaunchLoadingView.this;
                    if (launchLoadingView.mDownloadProgressTv != null && launchLoadingView.mProgressOnLocalTest) {
                        LaunchLoadingView.this.mDownloadProgressTv.setVisibility(4);
                    }
                    NewMiniappRefreshHeaderView newMiniappRefreshHeaderView = LaunchLoadingView.this.mDownloadProgressRefreshView;
                    if (newMiniappRefreshHeaderView != null) {
                        newMiniappRefreshHeaderView.pauseAnimation();
                        LaunchLoadingView.this.mDownloadProgressRefreshView.setVisibility(4);
                    }
                    LaunchLoadingView.this.dismissTTWebViewTips();
                    LaunchLoadingView.this.mNameTv.setVisibility(4);
                    String str2 = LaunchLoadingView.this.mStrName;
                    if (!TextUtils.isEmpty(str2)) {
                        LaunchLoadingView.this.mVacantView.getTitleView().setText(str2);
                    } else {
                        LaunchLoadingView.this.mVacantView.getTitleView().setText("小程序");
                    }
                    LaunchLoadingView.this.mVacantView.getTitleView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    LaunchLoadingView.this.mVacantView.getDescView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    LaunchLoadingView.this.mVacantView.getDescView().setMaxLines(2);
                    LaunchLoadingView.this.mVacantView.getDescView().setEllipsize(TextUtils.TruncateAt.END);
                    LaunchLoadingView.this.mVacantView.getDescView().setText(str);
                    LaunchLoadingView.this.mIconImg.setVisibility(4);
                    LaunchLoadingIconBorderView launchLoadingIconBorderView = LaunchLoadingView.this.mIconImgBorder;
                    if (launchLoadingIconBorderView != null) {
                        launchLoadingIconBorderView.setVisibility(4);
                        LaunchLoadingView.this.mIconImgBorder.clearAnimation();
                    }
                    String str3 = LaunchLoadingView.this.mIconUrl;
                    if (!TextUtils.isEmpty(str3)) {
                        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(str3);
                        bdpLoadImageOptions.placeholder(R.drawable.__res_0x7f0809d5);
                        bdpLoadImageOptions.into(LaunchLoadingView.this.mVacantView.getStatusImageView());
                        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(LaunchLoadingView.this.getContext(), bdpLoadImageOptions);
                    } else {
                        LaunchLoadingView launchLoadingView2 = LaunchLoadingView.this;
                        launchLoadingView2.mVacantView.setStatusImage(ResourcesCompat.getDrawable(launchLoadingView2.getResources(), R.drawable.__res_0x7f0809d5, LaunchLoadingView.this.getContext().getTheme()));
                    }
                    LaunchLoadingView.this.mVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
                    LaunchLoadingView.this.mVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
                    LaunchLoadingView.this.mVacantView.setVisibility(0);
                    if (LaunchLoadingView.this.mVacantView.getBtnView() instanceof Button) {
                        DuxButton btnView = LaunchLoadingView.this.mVacantView.getBtnView();
                        btnView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                        if (z2) {
                            btnView.setText("重试");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btnView, new View.OnClickListener() { // from class: com.tt.miniapp.view.LaunchLoadingView.8.1
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    com_tt_miniapp_view_LaunchLoadingView$8$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                                }

                                public void com_tt_miniapp_view_LaunchLoadingView$8$1__onClick$___twin___(View view) {
                                    LaunchLoadingView.this.onClickRestartApp();
                                }

                                public static void com_tt_miniapp_view_LaunchLoadingView$8$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        com_tt_miniapp_view_LaunchLoadingView$8$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                                    } else {
                                        OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                                        com_tt_miniapp_view_LaunchLoadingView$8$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                                    }
                                }

                                public static void com_tt_miniapp_view_LaunchLoadingView$8$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                                    String simpleName;
                                    anonymousClass1.com_tt_miniapp_view_LaunchLoadingView$8$1__onClick$___twin___(view);
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(anonymousClass1.toString());
                                            sb.append(',');
                                            if (view == null) {
                                                simpleName = null;
                                            } else {
                                                simpleName = view.getClass().getSimpleName();
                                            }
                                            sb.append(simpleName);
                                            sb.append(',');
                                            sb.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.tt.m.v.LaunchLoadingView$8$1", "com_tt_miniapp_view_LaunchLoadingView$8$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                        } else {
                            btnView.setText("关闭");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btnView, new View.OnClickListener() { // from class: com.tt.miniapp.view.LaunchLoadingView.8.2
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    com_tt_miniapp_view_LaunchLoadingView$8$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                                }

                                public void com_tt_miniapp_view_LaunchLoadingView$8$2__onClick$___twin___(View view) {
                                    LaunchLoadingView.this.onClickExitApp();
                                }

                                public static void com_tt_miniapp_view_LaunchLoadingView$8$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        com_tt_miniapp_view_LaunchLoadingView$8$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                                    } else {
                                        OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                                        com_tt_miniapp_view_LaunchLoadingView$8$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                                    }
                                }

                                public static void com_tt_miniapp_view_LaunchLoadingView$8$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                                    String simpleName;
                                    anonymousClass2.com_tt_miniapp_view_LaunchLoadingView$8$2__onClick$___twin___(view);
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(anonymousClass2.toString());
                                            sb.append(',');
                                            if (view == null) {
                                                simpleName = null;
                                            } else {
                                                simpleName = view.getClass().getSimpleName();
                                            }
                                            sb.append(simpleName);
                                            sb.append(',');
                                            sb.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.tt.m.v.LaunchLoadingView$8$2", "com_tt_miniapp_view_LaunchLoadingView$8$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LaunchLoadingView.this.mVacantView.getStatusImageView(), new MultipleTimesClickListener(10, 300L) { // from class: com.tt.miniapp.view.LaunchLoadingView.8.3
                        @Override // com.tt.miniapp.view.MultipleTimesClickListener
                        public void onMultipleClick(View view) {
                            ((EasterEggService) LaunchLoadingView.this.mAppContext.getService(EasterEggService.class)).openEasterPage(LaunchLoadingView.this.getContext(), LaunchLoadingView.this.mAppContext);
                        }
                    });
                    JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_stability_config");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bdp_stability_config：");
                    sb.append(settings);
                    BdpLogger.d("LaunchLoadingView", StringBuilderCache.release(sb));
                    if (settings != null && settings.optBoolean("show_error_page_feedback")) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("使用遇到问题？点击反馈");
                        spannableStringBuilder.setSpan(new StyleSpan(1), 7, 11, 33);
                        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.tt.miniapp.view.LaunchLoadingView.8.4
                            @Override // android.text.style.ClickableSpan
                            public void onClick(View view) {
                                LaunchLoadingView.this.feedbackClick();
                            }

                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                            public void updateDrawState(TextPaint textPaint) {
                                super.updateDrawState(textPaint);
                                textPaint.setUnderlineText(false);
                                textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF04498D"));
                            }
                        }, 7, 11, 33);
                        TextView solutionEntranceView = LaunchLoadingView.this.mVacantView.getSolutionEntranceView();
                        solutionEntranceView.setText(spannableStringBuilder);
                        solutionEntranceView.setMovementMethod(LinkMovementMethod.getInstance());
                        solutionEntranceView.setHighlightColor(0);
                        solutionEntranceView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
                    }
                }
            });
        }
    }
}
