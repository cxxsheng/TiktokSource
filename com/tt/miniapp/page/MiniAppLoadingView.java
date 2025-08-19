package com.tt.miniapp.page;

import X.C0IZT;
import X.C0XNL;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.language.LanguageChangeListener;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.util.ViewAttachObserver;
import com.tt.miniapp.view.LaunchLoadingView;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppLoadingView extends LaunchLoadingView implements LanguageChangeListener {
    public static final Companion Companion = new Companion();
    public final MiniAppContext mAppContext;

    public static final class Companion {
    }

    public boolean com_tt_miniapp_page_MiniAppLoadingView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.view.LaunchLoadingView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_page_MiniAppLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final MiniAppContext getMAppContext() {
        return this.mAppContext;
    }

    @Override // com.bytedance.bdp.appbase.base.language.LanguageChangeListener
    public void onLanguageChange() {
        updateViews(this.mAppContext.getAppInfo());
    }

    public final void performClose() {
        Event.Builder builder = Event.builder("mp_close_btn_click", this.mAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.page.MiniAppLoadingView.performClose.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                kv("is_kill_app", 1);
            }
        });
        builder.flush();
        BdpLogger.e("MiniAppLoadingView", "mCloseBtn");
        if (UIUtils.isViewVisible(this) && this.mAppContext.getAppInfo() != null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("MiniAppLoadingView", "onBackPressed cancel");
            }
            LoadStateManager loadStateManager = (LoadStateManager) this.mAppContext.getService(LoadStateManager.class);
            MiniAppContext miniAppContext = this.mAppContext;
            C0IZT NO_ERROR_CANCEL_OR_CLOSE = C0IZT.d;
            Intrinsics.checkNotNullExpressionValue(NO_ERROR_CANCEL_OR_CLOSE, "NO_ERROR_CANCEL_OR_CLOSE");
            InnerEventHelper.mpLoadResult(miniAppContext, new ErrorCodeEvent(NO_ERROR_CANCEL_OR_CLOSE, "exit_close", null, null), loadStateManager.getDuration(), "cancel", loadStateManager.getOpenDuration(), loadStateManager.getTotalDuration(), false, false);
        }
        ((MiniAppStatusService) this.mAppContext.getService(MiniAppStatusService.class)).setStopReason("click_close_btn");
        ((ExitReasonService) this.mAppContext.getService(ExitReasonService.class)).setExitReason(ExitReason.CAPSULE_BTN, "app_loading_view");
        AppContextManager.finishAppContext(this.mAppContext, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppLoadingView(MiniAppContext mAppContext) {
        super(mAppContext);
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.mAppContext = mAppContext;
        LocaleManager.getInst().registerLangChangeListener(this);
        BdpTitleBar bdpTitleBar = this.titleBar;
        bdpTitleBar.setConfig(BdpTitleBar.TitleBarConfig.copy$default(bdpTitleBar.getConfig(), null, null, new ALambdaS895S0100000_11(this, 136), null, null, null, null, null, null, null, 1019, null));
        ViewAttachObserver.INSTANCE.observe(mAppContext, this, "MiniAppLoadingView");
    }

    @Override // com.tt.miniapp.view.LaunchLoadingView
    public void customUpdateViews(IAppInfo appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        super.customUpdateViews(appInfo);
        if (appInfo.isLiveInteractTool()) {
            this.titleBar.setCapsuleContainerVisibility(false);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dw__res_0x7f0a1d7a);
            imageView.setColorFilter(ViewCompat.MEASURED_STATE_MASK);
            imageView.setImageDrawable(ResUtils.getDrawable(R.drawable.__res_0x7f0846fd));
            imageView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.tt.miniapp.page.MiniAppLoadingView$customUpdateViews$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_page_MiniAppLoadingView$customUpdateViews$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_page_MiniAppLoadingView$customUpdateViews$1$1__onClick$___twin___(View view) {
                    this.this$0.performClose();
                }

                public static void com_tt_miniapp_page_MiniAppLoadingView$customUpdateViews$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(MiniAppLoadingView$customUpdateViews$1$1 miniAppLoadingView$customUpdateViews$1$1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_page_MiniAppLoadingView$customUpdateViews$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(miniAppLoadingView$customUpdateViews$1$1, view);
                    } else {
                        OperateMonitor.onClick(view, miniAppLoadingView$customUpdateViews$1$1.getClass().getName());
                        com_tt_miniapp_page_MiniAppLoadingView$customUpdateViews$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(miniAppLoadingView$customUpdateViews$1$1, view);
                    }
                }

                public static void com_tt_miniapp_page_MiniAppLoadingView$customUpdateViews$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(MiniAppLoadingView$customUpdateViews$1$1 miniAppLoadingView$customUpdateViews$1$1, View view) {
                    String simpleName;
                    miniAppLoadingView$customUpdateViews$1$1.com_tt_miniapp_page_MiniAppLoadingView$customUpdateViews$1$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(miniAppLoadingView$customUpdateViews$1$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.pag.MiniAppLoadingView$customUpdateViews$1$1", "com_tt_miniapp_page_MiniAppLoadingView$customUpdateViews$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public static boolean com_tt_miniapp_page_MiniAppLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MiniAppLoadingView miniAppLoadingView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(miniAppLoadingView.com_tt_miniapp_page_MiniAppLoadingView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, miniAppLoadingView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.MiniAppLoadingView", "com_tt_miniapp_page_MiniAppLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
