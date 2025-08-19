package com.tt.miniapp.base.ui.viewwindow;

import X.C0XNL;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.business.ui.BdpTitleBarService;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.titlebar.AppConfigHelper;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapp.util.NetUtil;
import com.tt.miniapp.util.ViewAttachObserver;
import com.tt.miniapp.view.refresh.NewMiniappRefreshHeaderView;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PkgLoadingView extends RelativeLayout {
    public static final Companion Companion = new Companion();
    public Callback callback;
    public Boolean isLightBackgroundPre;
    public final MiniAppContext mAppContext;
    public final RelativeLayout mContentContainer;
    public final Application mContext;
    public final TextView mErrorText;
    public final ImageView mIconView;
    public final NewMiniappRefreshHeaderView mLoadingAnimation;
    public final TextView mLoadingText;
    public BdpTitleBar mTitleBar;

    public interface Callback {
        void onClickBackButton();

        void onClickFeedbackButton();

        void onClickRetry();
    }

    public static final class Companion {
    }

    public static void android_widget_ImageView_fork_by_sceneContext_setId(ImageView imageView, int i) {
        imageView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(imageView, "com.tt.miniapp.base.ui.viewwindow.PkgLoadingView.initFailedView()");
    }

    public static void android_widget_TextView_fork_by_sceneContext_setId(TextView textView, int i) {
        textView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(textView, "com.tt.miniapp.base.ui.viewwindow.PkgLoadingView.initLoadingView()");
    }

    public static void com_tt_miniapp_view_refresh_NewMiniappRefreshHeaderView_fork_by_sceneContext_setId(NewMiniappRefreshHeaderView newMiniappRefreshHeaderView, int i) {
        newMiniappRefreshHeaderView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(newMiniappRefreshHeaderView, "com.tt.miniapp.base.ui.viewwindow.PkgLoadingView.initLoadingView()");
    }

    public boolean com_tt_miniapp_base_ui_viewwindow_PkgLoadingView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_base_ui_viewwindow_PkgLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final Callback getCallback() {
        return this.callback;
    }

    public final MiniAppContext getMAppContext() {
        return this.mAppContext;
    }

    public final Boolean isLightBackgroundPre() {
        return this.isLightBackgroundPre;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mLoadingAnimation.pauseAnimation();
    }

    private final void initView() throws Resources.NotFoundException {
        setGravity(1);
        setBackgroundColor(-1);
        initTitleBar();
        initContainerView();
        ViewAttachObserver.INSTANCE.observe(this.mAppContext, this, "PkgLoadingView");
    }

    private final void initContainerView() {
        BdpLogger.i("PkgLoadingView", "initContainerView");
        addView(this.mContentContainer, new RelativeLayout.LayoutParams(-1, -1));
        initLoadingView(this.mContentContainer);
        initFailedView(this.mContentContainer);
    }

    private final void initTitleBar() throws Resources.NotFoundException {
        BdpLogger.i("PkgLoadingView", "initTitleBar");
        BdpTitleBar.Companion companion = BdpTitleBar.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(this, 109);
        companion.getClass();
        BdpTitleBar bdpTitleBarLIZIZ = BdpTitleBar.Companion.LIZIZ(false, false, false, true, context, aLambdaS895S0100000_11);
        boolean zIsShowRightView = ((BdpTitleBarService) this.mAppContext.getService(BdpTitleBarService.class)).getState().isShowRightView();
        bdpTitleBarLIZIZ.setCapsuleContainerVisibility(zIsShowRightView);
        bdpTitleBarLIZIZ.setFeedbackIconVisibility(zIsShowRightView);
        this.mTitleBar = bdpTitleBarLIZIZ;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, UIUtils.getTitleBarHeight(this.mContext));
        BdpTitleBar bdpTitleBar = this.mTitleBar;
        if (bdpTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleBar");
            bdpTitleBar = null;
        }
        addView(bdpTitleBar.getRootView(), layoutParams);
    }

    public final void setCallback(Callback callback) {
        this.callback = callback;
    }

    public final void setLightBackgroundPre(Boolean bool) {
        this.isLightBackgroundPre = bool;
    }

    private final int px(Number number) {
        return (int) UIUtils.dip2Px(this.mContext, number.floatValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkgLoadingView(MiniAppContext mAppContext) throws Resources.NotFoundException {
        super(mAppContext.getApplicationContext());
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.mAppContext = mAppContext;
        Application applicationContext = mAppContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "mAppContext.applicationContext");
        this.mContext = applicationContext;
        this.mContentContainer = new RelativeLayout(applicationContext);
        this.mLoadingAnimation = new NewMiniappRefreshHeaderView(applicationContext);
        this.mLoadingText = new TextView(applicationContext);
        this.mIconView = new ImageView(applicationContext);
        this.mErrorText = new TextView(applicationContext);
        initView();
    }

    private final String getErrorString(ErrorCodeEvent errorCodeEvent) {
        StringBuilder sb = new StringBuilder();
        String string = UIUtils.getString(this.mContext, R.string.__res_0x7f115a25);
        String strReplaceMicroAppCallName = ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).replaceMicroAppCallName();
        if (!TextUtils.isEmpty(strReplaceMicroAppCallName)) {
            string = strReplaceMicroAppCallName;
        }
        if (!NetUtil.isNetworkAvailable(this.mContext)) {
            sb.append(UIUtils.getString(this.mContext, R.string.__res_0x7f115a2e));
        } else {
            sb.append(string);
            sb.append(UIUtils.getString(this.mContext, R.string.__res_0x7f115a12));
        }
        if (DebugUtil.debug() || ChannelUtil.isLocalTest()) {
            sb.append("(");
            sb.append(errorCodeEvent.getSubCode());
            sb.append(")\n");
            sb.append(errorCodeEvent.getDetailMsg());
            sb.append("\n");
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "errMsg.toString()");
        return string2;
    }

    private final void initLoadingView(ViewGroup viewGroup) {
        android_widget_TextView_fork_by_sceneContext_setId(this.mLoadingText, View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = px(15);
        layoutParams.addRule(15);
        layoutParams.addRule(14);
        this.mLoadingText.setText(this.mContext.getText(R.string.__res_0x7f115a16));
        this.mLoadingText.setTextSize(14.0f);
        this.mLoadingText.setTextColor(ResUtils.getColor(R.color.__res_0x7f061357));
        viewGroup.addView(this.mLoadingText, layoutParams);
        com_tt_miniapp_view_refresh_NewMiniappRefreshHeaderView_fork_by_sceneContext_setId(this.mLoadingAnimation, View.generateViewId());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(px(18), px(18));
        layoutParams2.addRule(14);
        layoutParams2.addRule(2, this.mLoadingText.getId());
        viewGroup.addView(this.mLoadingAnimation, layoutParams2);
    }

    private final void initFailedView(ViewGroup viewGroup) {
        android_widget_TextView_fork_by_sceneContext_setId(this.mErrorText, View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = px(15);
        layoutParams.addRule(15);
        layoutParams.addRule(14);
        this.mErrorText.setTextSize(14.0f);
        this.mErrorText.setTextColor(ResUtils.getColor(R.color.__res_0x7f061357));
        viewGroup.addView(this.mErrorText, layoutParams);
        android_widget_ImageView_fork_by_sceneContext_setId(this.mIconView, View.generateViewId());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(px(60), px(60));
        layoutParams2.addRule(14);
        layoutParams2.addRule(2, this.mErrorText.getId());
        ImageView imageView = this.mIconView;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-723466);
        imageView.setImageDrawable(gradientDrawable);
        this.mIconView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.mIconView.setVisibility(8);
        viewGroup.addView(this.mIconView, layoutParams2);
    }

    public static boolean com_tt_miniapp_base_ui_viewwindow_PkgLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(PkgLoadingView pkgLoadingView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(pkgLoadingView.com_tt_miniapp_base_ui_viewwindow_PkgLoadingView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, pkgLoadingView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ba.ui.vie24.pkg5", "com_tt_miniapp_base_ui_viewwindow_PkgLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void showLoading(String pageUrl, boolean z) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        BdpLogger.i("PkgLoadingView", "showLoading", pageUrl, Boolean.valueOf(z));
        this.mIconView.setVisibility(8);
        this.mErrorText.setVisibility(8);
        this.mLoadingText.setVisibility(0);
        this.mLoadingAnimation.setVisibility(0);
        BdpTitleBar bdpTitleBar = null;
        if (this.mAppContext.getAppInfo().isLiveInteractTool()) {
            BdpTitleBar bdpTitleBar2 = this.mTitleBar;
            if (bdpTitleBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTitleBar");
            } else {
                bdpTitleBar = bdpTitleBar2;
            }
            setupTitleBarForInteract(bdpTitleBar, pageUrl, z);
        } else {
            BdpTitleBar bdpTitleBar3 = this.mTitleBar;
            if (bdpTitleBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTitleBar");
            } else {
                bdpTitleBar = bdpTitleBar3;
            }
            setupTitleBar(bdpTitleBar, pageUrl, z);
        }
        this.mLoadingAnimation.startAnimation(0);
    }

    private final void setupTitleBar(BdpTitleBar bdpTitleBar, String str, boolean z) throws Resources.NotFoundException {
        int color;
        BdpLogger.i("PkgLoadingView", "bindPage", str, Boolean.valueOf(z));
        setClickable(true);
        AppConfig appConfigCache = ((AbsPkgSource) this.mAppContext.getService(AbsPkgSource.class)).getAppConfigCache();
        AppConfigHelper appConfigHelper = AppConfigHelper.INSTANCE;
        BdpTitleBar.Style navigationStyle = appConfigHelper.getNavigationStyle(str, appConfigCache);
        bdpTitleBar.setStyle(BdpTitleBar.Style.DEFAULT);
        bdpTitleBar.setLightBackground(appConfigHelper.isLightBackground(str, appConfigCache));
        if (navigationStyle == BdpTitleBar.Style.CUSTOM) {
            color = -1;
        } else {
            try {
                color = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(UIUtils.rgbaToFullARGBStr(appConfigHelper.getNavigationBarBackgroundColor(str, appConfigCache), "#000000"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ba.ui.vie24.pkg5", "set3titbar", "java/lang/Exception", ProfileManager.VERSION);
                color = ResUtils.getColor(R.color.__res_0x7f0612fd);
            }
        }
        bdpTitleBar.setTitleBarBackGroundColor(color);
        AppConfigHelper appConfigHelper2 = AppConfigHelper.INSTANCE;
        bdpTitleBar.setTransparentMode(appConfigHelper2.getNavigationTransparentMode(str, appConfigCache));
        bdpTitleBar.setLeftViewState(BdpTitleBar.LeftViewState.BACK);
        Pair<String, Boolean> titleText = appConfigHelper2.getTitleText(str, appConfigCache);
        bdpTitleBar.setTitle(titleText.getFirst(), titleText.getSecond().booleanValue());
    }

    private final void setupTitleBarForInteract(BdpTitleBar bdpTitleBar, String str, boolean z) {
        BdpLogger.i("PkgLoadingView", "bindPage of live interact", str, Boolean.valueOf(z));
        setClickable(true);
        ((AbsPkgSource) this.mAppContext.getService(AbsPkgSource.class)).getAppConfigCache();
        bdpTitleBar.setStyle(BdpTitleBar.Style.DEFAULT);
        bdpTitleBar.setLeftViewState(BdpTitleBar.LeftViewState.NONE);
        bdpTitleBar.setLeftContainerVisibility(false);
        bdpTitleBar.setCapsuleContainerVisibility(false);
        bdpTitleBar.setFeedbackIconVisibility(false);
        ImageView imageView = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(px(32), px(32));
        layoutParams.topMargin = px(12);
        layoutParams.setMarginEnd(px(12));
        layoutParams.addRule(10);
        layoutParams.addRule(21);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        Drawable drawable = imageView.getContext().getDrawable(R.drawable.__res_0x7f0846ed);
        Intrinsics.checkNotNull(drawable);
        imageView.setBackground(drawable.mutate());
        imageView.setColorFilter(ViewCompat.MEASURED_STATE_MASK);
        imageView.setImageDrawable(ResUtils.getDrawable(R.drawable.__res_0x7f0846fd));
        imageView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.tt.miniapp.base.ui.viewwindow.PkgLoadingView$setupTitleBarForInteract$xButton$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_base_ui_viewwindow_PkgLoadingView$setupTitleBarForInteract$xButton$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_base_ui_viewwindow_PkgLoadingView$setupTitleBarForInteract$xButton$1$1__onClick$___twin___(View view) {
                Event.builder("mp_close_btn_click", this.this$0.getMAppContext(), null, null).flush();
                ((LaunchScheduler) this.this$0.getMAppContext().getService(LaunchScheduler.class)).tryFinishApp(2, ExitReason.CAPSULE_BTN, "pkg_loading_view");
            }

            public static void com_tt_miniapp_base_ui_viewwindow_PkgLoadingView$setupTitleBarForInteract$xButton$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PkgLoadingView$setupTitleBarForInteract$xButton$1$1 pkgLoadingView$setupTitleBarForInteract$xButton$1$1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_base_ui_viewwindow_PkgLoadingView$setupTitleBarForInteract$xButton$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(pkgLoadingView$setupTitleBarForInteract$xButton$1$1, view);
                } else {
                    OperateMonitor.onClick(view, pkgLoadingView$setupTitleBarForInteract$xButton$1$1.getClass().getName());
                    com_tt_miniapp_base_ui_viewwindow_PkgLoadingView$setupTitleBarForInteract$xButton$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(pkgLoadingView$setupTitleBarForInteract$xButton$1$1, view);
                }
            }

            public static void com_tt_miniapp_base_ui_viewwindow_PkgLoadingView$setupTitleBarForInteract$xButton$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PkgLoadingView$setupTitleBarForInteract$xButton$1$1 pkgLoadingView$setupTitleBarForInteract$xButton$1$1, View view) {
                String simpleName;
                pkgLoadingView$setupTitleBarForInteract$xButton$1$1.com_tt_miniapp_base_ui_viewwindow_PkgLoadingView$setupTitleBarForInteract$xButton$1$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(pkgLoadingView$setupTitleBarForInteract$xButton$1$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.ba.ui.vie24.PkgLoadingView$setupTitleBarForInteract$xButton$1$1", "com_tt_miniapp_base_ui_viewwindow_PkgLoadingView$setupTitleBarForInteract$xButton$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.mContentContainer.addView(imageView);
    }

    public final void showFailed(String pageUrl, boolean z, ErrorCodeEvent errorCode) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        BdpLogger.i("PkgLoadingView", "showFailed", pageUrl, Boolean.valueOf(z), errorCode.getSubCode());
        this.mIconView.setVisibility(0);
        this.mErrorText.setVisibility(0);
        this.mLoadingText.setVisibility(8);
        this.mLoadingAnimation.setVisibility(8);
        this.mLoadingAnimation.pauseAnimation();
        BdpTitleBar bdpTitleBar = null;
        if (this.mAppContext.getAppInfo().isLiveInteractTool()) {
            BdpTitleBar bdpTitleBar2 = this.mTitleBar;
            if (bdpTitleBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTitleBar");
            } else {
                bdpTitleBar = bdpTitleBar2;
            }
            setupTitleBarForInteract(bdpTitleBar, pageUrl, z);
        } else {
            BdpTitleBar bdpTitleBar3 = this.mTitleBar;
            if (bdpTitleBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTitleBar");
            } else {
                bdpTitleBar = bdpTitleBar3;
            }
            setupTitleBar(bdpTitleBar, pageUrl, z);
        }
        if (!NetUtil.isNetworkAvailable(this.mContext)) {
            this.mIconView.setImageResource(R.drawable.__res_0x7f0846e7);
        } else {
            this.mIconView.setImageResource(R.drawable.__res_0x7f0846e6);
        }
        CharSequence text = this.mContext.getText(R.string.__res_0x7f11597e);
        Intrinsics.checkNotNullExpressionValue(text, "mContext.getText(R.strin…icroapp_m_click_to_retry)");
        String errorString = getErrorString(errorCode);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(errorString);
        sb.append(' ');
        sb.append((Object) text);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        this.mErrorText.setMovementMethod(LinkMovementMethod.getInstance());
        this.mErrorText.setHighlightColor(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: com.tt.miniapp.base.ui.viewwindow.PkgLoadingView.showFailed.1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Callback callback = PkgLoadingView.this.getCallback();
                if (callback != null) {
                    callback.onClickRetry();
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#3c88ff"));
                ds.setUnderlineText(false);
            }
        }, spannableString.length() - text.length(), spannableString.length(), 17);
        this.mErrorText.setText(spannableString);
        this.mErrorText.setGravity(1);
    }
}
