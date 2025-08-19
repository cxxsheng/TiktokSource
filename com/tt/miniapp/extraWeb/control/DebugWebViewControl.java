package com.tt.miniapp.extraWeb.control;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.extraWeb.ComponentWebViewRender;
import com.tt.miniapp.extraweb.control.LongPressHandler;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.jsworker.WorkerBridge;
import com.tt.miniapp.keyboarddetect.KeyBoardHeightService;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.webbridge.WebBridge;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS56S2200000_11;
import kotlin.jvm.internal.ALambdaS85S2100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DebugWebViewControl extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public final Context mContext;
    public ComponentWebViewRender mDebugWebViewRender;
    public final AbsentValue<JsWorker> mJsWorker;
    public ImageView mVConsoleBtn;
    public int mVConsoleWebViewId;
    public TextView mXPluginDebugView;
    public Flow waitFlow;

    public static final class Companion {
    }

    public final WebView getWebView() {
        ComponentWebViewRender componentWebViewRender = this.mDebugWebViewRender;
        if (componentWebViewRender != null) {
            return componentWebViewRender.getWebView();
        }
        return null;
    }

    public final boolean isDebugWebViewShowing() {
        WebView webView = getWebView();
        if (webView == null || webView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public final boolean isVConsoleSwitchOn() {
        return ((SwitchManager) getAppContext().getService(SwitchManager.class)).isVConsoleSwitchOn();
    }

    public final void switchDebugWebViewShowState() {
        WebView webView = getWebView();
        if (webView == null) {
            return;
        }
        if (webView.getVisibility() == 0) {
            webView.setVisibility(8);
            return;
        }
        webView.setVisibility(0);
        ImageView imageView = this.mVConsoleBtn;
        if (imageView == null) {
            return;
        }
        imageView.bringToFront();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        Flow flow = this.waitFlow;
        if (flow != null) {
            flow.cancel();
        }
        if (this.mJsWorker.getValue() != null && this.mDebugWebViewRender != null) {
            AbsentValue<JsWorker>.Value<JsWorker> value = this.mJsWorker.getValue();
            Intrinsics.checkNotNull(value);
            WorkerBridge workerBridge = value.getV().getWorkerBridge();
            ComponentWebViewRender componentWebViewRender = this.mDebugWebViewRender;
            Intrinsics.checkNotNull(componentWebViewRender);
            workerBridge.removeVConsoleWeb(componentWebViewRender);
        }
    }

    public final void initVConsoleView(ViewGroup rootLayout) {
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        initDebugWebView(rootLayout);
        initVConsoleBtn(rootLayout);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugWebViewControl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = getAppContext().getApplicationContext();
        this.mJsWorker = new AbsentValue<>();
    }

    public final boolean changeVConsoleBtnVisibility(boolean z) {
        int i = 0;
        if (!isDebugWebViewShowing()) {
            return false;
        }
        ImageView imageView = this.mVConsoleBtn;
        Intrinsics.checkNotNull(imageView);
        if (z) {
            i = 8;
        }
        imageView.setVisibility(i);
        return true;
    }

    public final void handleKeyBoardHeightChanged(final ViewGroup rootLayout) {
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        final IKeyboardObserver iKeyboardObserver = new IKeyboardObserver() { // from class: com.tt.miniapp.extraWeb.control.DebugWebViewControl$handleKeyBoardHeightChanged$keyboardObserver$1
            public int originRootLayoutHeight;

            @Override // com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver
            public void onKeyboardHeightChanged(int i, int i2) {
                int i3;
                boolean zIsKeyboardActive = UIUtils.isKeyboardActive(i);
                ImageView imageView = this.this$0.mVConsoleBtn;
                Intrinsics.checkNotNull(imageView);
                if (zIsKeyboardActive) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                imageView.setVisibility(i3);
                int height = rootLayout.getHeight();
                if (height > 0) {
                    ViewGroup.LayoutParams layoutParams = rootLayout.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    if (zIsKeyboardActive) {
                        this.originRootLayoutHeight = height;
                        layoutParams2.height = height - i;
                    } else {
                        int i4 = this.originRootLayoutHeight;
                        if (i4 > 0) {
                            layoutParams2.height = i4;
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootLayout, layoutParams2);
                }
            }
        };
        ImageView imageView = this.mVConsoleBtn;
        Intrinsics.checkNotNull(imageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.tt.miniapp.extraWeb.control.DebugWebViewControl.handleKeyBoardHeightChanged.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_extraWeb_control_DebugWebViewControl$handleKeyBoardHeightChanged$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_extraWeb_control_DebugWebViewControl$handleKeyBoardHeightChanged$1__onClick$___twin___(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                DebugWebViewControl.this.switchDebugWebViewShowState();
                BdpAppContext appContext = DebugWebViewControl.this.getAppContext();
                Intrinsics.checkNotNull(appContext);
                KeyBoardHeightService keyBoardHeightService = (KeyBoardHeightService) appContext.getService(KeyBoardHeightService.class);
                if (DebugWebViewControl.this.isDebugWebViewShowing()) {
                    keyBoardHeightService.addObserver(iKeyboardObserver);
                } else {
                    keyBoardHeightService.removeObserver(iKeyboardObserver);
                }
            }

            public static void com_tt_miniapp_extraWeb_control_DebugWebViewControl$handleKeyBoardHeightChanged$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_extraWeb_control_DebugWebViewControl$handleKeyBoardHeightChanged$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_extraWeb_control_DebugWebViewControl$handleKeyBoardHeightChanged$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_extraWeb_control_DebugWebViewControl$handleKeyBoardHeightChanged$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_extraWeb_control_DebugWebViewControl$handleKeyBoardHeightChanged$1__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.ext11.con7.DebugWebViewControl$handleKeyBoardHeightChanged$1", "com_tt_miniapp_extraWeb_control_DebugWebViewControl$handleKeyBoardHeightChanged$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void setWorker(JsWorker worker) {
        Intrinsics.checkNotNullParameter(worker, "worker");
        BdpLogger.d("DebugWebViewControl", "regulus debugwebviewcontrol setWorker");
        this.mJsWorker.setValueIfAbsent(worker);
    }

    private final void initVConsoleBtn(final ViewGroup viewGroup) {
        ImageView imageView = new ImageView(this.mContext);
        this.mVConsoleBtn = imageView;
        Intrinsics.checkNotNull(imageView);
        imageView.setImageResource(R.drawable.__res_0x7f084718);
        ImageView imageView2 = this.mVConsoleBtn;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ImageView imageView3 = this.mVConsoleBtn;
        Intrinsics.checkNotNull(imageView3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new View.OnClickListener() { // from class: com.tt.miniapp.extraWeb.control.DebugWebViewControl.initVConsoleBtn.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_extraWeb_control_DebugWebViewControl$initVConsoleBtn$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_extraWeb_control_DebugWebViewControl$initVConsoleBtn$1__onClick$___twin___(View view) {
                DebugWebViewControl.this.switchDebugWebViewShowState();
            }

            public static void com_tt_miniapp_extraWeb_control_DebugWebViewControl$initVConsoleBtn$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2435411 viewOnClickListenerC2435411, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_extraWeb_control_DebugWebViewControl$initVConsoleBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435411, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2435411.getClass().getName());
                    com_tt_miniapp_extraWeb_control_DebugWebViewControl$initVConsoleBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435411, view);
                }
            }

            public static void com_tt_miniapp_extraWeb_control_DebugWebViewControl$initVConsoleBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2435411 viewOnClickListenerC2435411, View view) {
                String simpleName;
                viewOnClickListenerC2435411.com_tt_miniapp_extraWeb_control_DebugWebViewControl$initVConsoleBtn$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2435411.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.ext11.con7.DebugWebViewControl$initVConsoleBtn$1", "com_tt_miniapp_extraWeb_control_DebugWebViewControl$initVConsoleBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388693;
        Resources resources = this.mContext.getResources();
        layoutParams.rightMargin = resources.getDimensionPixelSize(R.dimen.__res_0x7f0707c9);
        layoutParams.bottomMargin = resources.getDimensionPixelSize(R.dimen.__res_0x7f0707c8);
        viewGroup.addView(this.mVConsoleBtn, layoutParams);
        new LongPressHandler(this.mVConsoleBtn).setOnPressListener(new LongPressHandler.OnPressListener() { // from class: com.tt.miniapp.extraWeb.control.DebugWebViewControl.initVConsoleBtn.2
            public float preRawX;
            public float preRawY;

            @Override // com.tt.miniapp.extraweb.control.LongPressHandler.OnPressListener
            public boolean onDown(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.preRawX = event.getRawX();
                this.preRawY = event.getRawY();
                return true;
            }

            @Override // com.tt.miniapp.extraweb.control.LongPressHandler.OnPressListener
            public boolean onSingleTapUp(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                ImageView imageView4 = DebugWebViewControl.this.mVConsoleBtn;
                Intrinsics.checkNotNull(imageView4);
                imageView4.performClick();
                return true;
            }

            @Override // com.tt.miniapp.extraweb.control.LongPressHandler.OnPressListener
            public boolean onMove(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                ImageView imageView4 = DebugWebViewControl.this.mVConsoleBtn;
                Intrinsics.checkNotNull(imageView4);
                if (imageView4.getParent() != null) {
                    ImageView imageView5 = DebugWebViewControl.this.mVConsoleBtn;
                    Intrinsics.checkNotNull(imageView5);
                    imageView5.getParent().requestDisallowInterceptTouchEvent(true);
                }
                float rawX = event.getRawX();
                float rawY = event.getRawY();
                int i = (int) (rawX - this.preRawX);
                int i2 = (int) (rawY - this.preRawY);
                this.preRawX = rawX;
                this.preRawY = rawY;
                ImageView imageView6 = DebugWebViewControl.this.mVConsoleBtn;
                Intrinsics.checkNotNull(imageView6);
                float x = imageView6.getX();
                ImageView imageView7 = DebugWebViewControl.this.mVConsoleBtn;
                Intrinsics.checkNotNull(imageView7);
                float y = imageView7.getY();
                ImageView imageView8 = DebugWebViewControl.this.mVConsoleBtn;
                Intrinsics.checkNotNull(imageView8);
                int width = imageView8.getWidth();
                ImageView imageView9 = DebugWebViewControl.this.mVConsoleBtn;
                Intrinsics.checkNotNull(imageView9);
                int height = imageView9.getHeight();
                float f = i;
                if (width + x + f <= viewGroup.getWidth() && x + f >= 0.0f) {
                    ImageView imageView10 = DebugWebViewControl.this.mVConsoleBtn;
                    Intrinsics.checkNotNull(imageView10);
                    float translationX = imageView10.getTranslationX() + f;
                    ImageView imageView11 = DebugWebViewControl.this.mVConsoleBtn;
                    Intrinsics.checkNotNull(imageView11);
                    imageView11.setTranslationX(translationX);
                }
                float f2 = i2;
                if (height + y + f2 <= viewGroup.getHeight() && y + f2 >= 0.0f) {
                    ImageView imageView12 = DebugWebViewControl.this.mVConsoleBtn;
                    Intrinsics.checkNotNull(imageView12);
                    float translationY = imageView12.getTranslationY() + f2;
                    ImageView imageView13 = DebugWebViewControl.this.mVConsoleBtn;
                    Intrinsics.checkNotNull(imageView13);
                    imageView13.setTranslationY(translationY);
                }
                return true;
            }
        });
    }

    public final void initDebugXPluginFloatView(final ViewGroup rootLayout) {
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        TextView textView = new TextView(this.mContext);
        this.mXPluginDebugView = textView;
        Intrinsics.checkNotNull(textView);
        textView.setText("本地插件模式");
        TextView textView2 = this.mXPluginDebugView;
        Intrinsics.checkNotNull(textView2);
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = this.mXPluginDebugView;
        Intrinsics.checkNotNull(textView3);
        textView3.setGravity(17);
        TextView textView4 = this.mXPluginDebugView;
        Intrinsics.checkNotNull(textView4);
        textView4.setBackgroundColor(872414976);
        int iDip2px = DensityUtil.dip2px(this.mContext, 10.0f);
        TextView textView5 = this.mXPluginDebugView;
        Intrinsics.checkNotNull(textView5);
        textView5.setPadding(iDip2px, iDip2px, iDip2px, iDip2px);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388691;
        layoutParams.setMarginStart(DensityUtil.dip2px(this.mContext, 10.0f));
        layoutParams.bottomMargin = DensityUtil.dip2px(this.mContext, 150.0f);
        rootLayout.addView(this.mXPluginDebugView, layoutParams);
        new LongPressHandler(this.mXPluginDebugView).setOnPressListener(new LongPressHandler.OnPressListener() { // from class: com.tt.miniapp.extraWeb.control.DebugWebViewControl.initDebugXPluginFloatView.1
            public float preRawX;
            public float preRawY;

            @Override // com.tt.miniapp.extraweb.control.LongPressHandler.OnPressListener
            public boolean onSingleTapUp(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return false;
            }

            @Override // com.tt.miniapp.extraweb.control.LongPressHandler.OnPressListener
            public boolean onDown(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.preRawX = event.getRawX();
                this.preRawY = event.getRawY();
                return true;
            }

            @Override // com.tt.miniapp.extraweb.control.LongPressHandler.OnPressListener
            public boolean onMove(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                TextView textView6 = DebugWebViewControl.this.mXPluginDebugView;
                Intrinsics.checkNotNull(textView6);
                if (textView6.getParent() != null) {
                    TextView textView7 = DebugWebViewControl.this.mXPluginDebugView;
                    Intrinsics.checkNotNull(textView7);
                    textView7.getParent().requestDisallowInterceptTouchEvent(true);
                }
                float rawX = event.getRawX();
                float rawY = event.getRawY();
                int i = (int) (rawX - this.preRawX);
                int i2 = (int) (rawY - this.preRawY);
                this.preRawX = rawX;
                this.preRawY = rawY;
                TextView textView8 = DebugWebViewControl.this.mXPluginDebugView;
                Intrinsics.checkNotNull(textView8);
                float x = textView8.getX();
                TextView textView9 = DebugWebViewControl.this.mXPluginDebugView;
                Intrinsics.checkNotNull(textView9);
                float y = textView9.getY();
                TextView textView10 = DebugWebViewControl.this.mXPluginDebugView;
                Intrinsics.checkNotNull(textView10);
                int width = textView10.getWidth();
                TextView textView11 = DebugWebViewControl.this.mXPluginDebugView;
                Intrinsics.checkNotNull(textView11);
                int height = textView11.getHeight();
                float f = i;
                if (width + x + f <= rootLayout.getWidth() && x + f >= 0.0f) {
                    TextView textView12 = DebugWebViewControl.this.mXPluginDebugView;
                    Intrinsics.checkNotNull(textView12);
                    float translationX = textView12.getTranslationX() + f;
                    TextView textView13 = DebugWebViewControl.this.mXPluginDebugView;
                    Intrinsics.checkNotNull(textView13);
                    textView13.setTranslationX(translationX);
                }
                float f2 = i2;
                if (height + y + f2 <= rootLayout.getHeight() && y + f2 >= 0.0f) {
                    TextView textView14 = DebugWebViewControl.this.mXPluginDebugView;
                    Intrinsics.checkNotNull(textView14);
                    float translationY = textView14.getTranslationY() + f2;
                    TextView textView15 = DebugWebViewControl.this.mXPluginDebugView;
                    Intrinsics.checkNotNull(textView15);
                    textView15.setTranslationY(translationY);
                }
                return true;
            }
        });
    }

    private final void initDebugWebView(ViewGroup viewGroup) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("DebugWebViewControl", "initDebugWebView");
        }
        WebView.setWebContentsDebuggingEnabled(isVConsoleSwitchOn());
        final BaseWebView baseWebView = new BaseWebView(this.mContext);
        baseWebView.bindAppContext(getAppContext());
        this.mVConsoleWebViewId = baseWebView.webviewId;
        this.mDebugWebViewRender = new ComponentWebViewRender(getAppContext(), baseWebView);
        WebBridge webBridge = new WebBridge(baseWebView) { // from class: com.tt.miniapp.extraWeb.control.DebugWebViewControl$initDebugWebView$webBridge$1
            @Override // com.tt.miniapp.webbridge.WebBridge, com.tt.miniapp.webbridge.IWebBridge
            @JavascriptInterface
            public void publish(String str, String str2, String str3) {
                super.publish(str, str2, str3);
                if (this.mJsWorker.getValue() == null) {
                    ((JsRuntimeService) this.getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().map(new ALambdaS948S0100000_11(this, 522)).start();
                }
                BdpLogger.i("DebugWebViewControl", "RegulusVConsole in publish 3, need to wait");
                this.waitFlow = Chain.Companion.create().waitIfAbsent(this.mJsWorker).join(new ALambdaS85S2100000_11(this, str, str2, 15)).certain(new ALambdaS56S2200000_11(this, this, str, str2, 0)).start();
            }
        };
        BdpAppContext appContext = getAppContext();
        ComponentWebViewRender componentWebViewRender = this.mDebugWebViewRender;
        Intrinsics.checkNotNull(componentWebViewRender);
        webBridge.bindAppContext(appContext, componentWebViewRender);
        baseWebView.addJavascriptInterface(webBridge, "ttJSCore");
        baseWebView.getSettings().setJavaScriptEnabled(true);
        baseWebView.getSettings().setAllowFileAccess(true);
        baseWebView.setVisibility(8);
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).notifyWebViewReady(baseWebView.webviewId);
        BaseBundleModel baseBundle = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).getBaseBundle();
        if (baseBundle != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(baseWebView, Uri.fromFile(baseBundle.getBaseBundleModel().getFile("vconsole.html")).toString());
        } else {
            BdpLogger.d("DebugWebViewControl", "initDebugWebView you must init baseBundle first.");
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = (int) (viewGroup.getHeight() * 0.15d);
        viewGroup.addView(baseWebView, layoutParams);
        ((WebViewManager) getAppContext().getService(WebViewManager.class)).addRender(this.mDebugWebViewRender);
    }
}
