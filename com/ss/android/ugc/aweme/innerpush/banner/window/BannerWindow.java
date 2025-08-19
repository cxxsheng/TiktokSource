package com.ss.android.ugc.aweme.innerpush.banner.window;

import O.O;
import X.C112J;
import X.C112K;
import X.C1738320vEB;
import android.app.Activity;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIssueFixSettings;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerRootWrapper;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow;
import com.ss.android.ugc.aweme.innerpush.api.banner.WindowListener;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushDismissReason;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.banner.view.BannerRootWrapperImpl;
import com.ss.android.ugc.aweme.innerpush.manager.InnerPushHandleCenter;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.InnerPushBackOffInterceptor;
import com.ss.android.ugc.aweme.innerpush.manager.trigger.InnerPushTriggerManager;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor;
import com.ss.android.ugc.aweme.innerpush.tools.ExceptionMonitor;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import com.ss.android.ugc.aweme.innerpush.tools.PageUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public abstract class BannerWindow implements IBannerWindow, ByteXGenericLifecycleObserver {
    public BannerWindowConfig bannerWindowConfig;
    public boolean hasDestroy;
    public volatile boolean isExecutingDismiss;
    public volatile boolean isShowing;
    public volatile boolean isWaitingForPopViewManager;
    public Long leftShowTime;
    public Lifecycle lifecycleOwner;
    public CountDownTimer mCountTimer;
    public WindowListener popViewListener;
    public InnerPushRequest pushRequest;
    public WindowListener windowListener;
    public final String tag = "BannerWindow";
    public String pushTemplateInfo = "";
    public String requestId = "";

    /* loaded from: classes13.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BannerViewStyle.values().length];
            try {
                iArr[BannerViewStyle.PUSH.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.wi.BannerWindow$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BannerViewStyle.CALLING_PUSH.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.inn.ban.wi.BannerWindow$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BannerViewStyle.ADDICTION_PUSH.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.inn.ban.wi.BannerWindow$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BannerViewStyle.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.inn.ban.wi.BannerWindow$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static CountDownTimer android_os_CountDownTimer_fork_by_transmit_start(CountDownTimer countDownTimer) {
        if (countDownTimer != null) {
            CallbackContextCarrier.captureAndSet(countDownTimer);
        }
        return countDownTimer.start();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public abstract void addBannerView(Activity activity, View view);

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public boolean isLivePush() {
        return false;
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public abstract void removeBannerView(ViewGroup viewGroup);

    public final InnerPushRequest getPushRequest() {
        return this.pushRequest;
    }

    public final String getPushTemplateInfo() {
        return this.pushTemplateInfo;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getTag() {
        return this.tag;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public boolean isShowing() {
        return this.isShowing;
    }

    private final ViewGroup getRootBannerView() {
        return getBannerWindowConfig().getBannerView().getRootBannerView();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public void cancelTimer() {
        CountDownTimer countDownTimer = this.mCountTimer;
        if (countDownTimer != null) {
            Intrinsics.checkNotNull(countDownTimer);
            countDownTimer.cancel();
        }
    }

    public final FrameLayout.LayoutParams getBannerLayoutParams() {
        return getBannerWindowConfig().getBannerView().getBannerLayoutParams();
    }

    public final BannerWindowConfig getBannerWindowConfig() {
        BannerWindowConfig bannerWindowConfig = this.bannerWindowConfig;
        if (bannerWindowConfig != null) {
            return bannerWindowConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerWindowConfig");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public long getLeftShowTime() {
        Long l = this.leftShowTime;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        removeContentView();
        this.hasDestroy = true;
        InnerPushPerformanceMonitor.INSTANCE.reportPushUserAction("page_destroy", null);
    }

    public void initTimer() {
        this.hasDestroy = false;
        cancelTimer();
        long showDuration = getBannerWindowConfig().getShowDuration();
        if (showDuration > 0) {
            this.mCountTimer = new CountDownTimer(showDuration) { // from class: com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow.initTimer.1
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        com_ss_android_ugc_aweme_innerpush_banner_window_BannerWindow$initTimer$1_fork_by_transmit_onFinish();
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public void com_ss_android_ugc_aweme_innerpush_banner_window_BannerWindow$initTimer$1_fork_by_transmit_onFinish() {
                    InnerPushBackOffInterceptor.INSTANCE.updateBannerStatus(this.getBannerWindowConfig().getBannerView().getInnerPushRequestId(), "overtime");
                    IBannerWindow.DefaultImpls.dismiss$default(this, InnerPushDismissReason.TIMEOUT, false, null, 6, null);
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                    this.leftShowTime = Long.valueOf(j);
                }
            };
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public void restartTimer() {
        CountDownTimer countDownTimer = this.mCountTimer;
        if (countDownTimer != null) {
            Intrinsics.checkNotNull(countDownTimer);
            countDownTimer.cancel();
            CountDownTimer countDownTimer2 = this.mCountTimer;
            Intrinsics.checkNotNull(countDownTimer2);
            android_os_CountDownTimer_fork_by_transmit_start(countDownTimer2);
        }
    }

    private final ViewGroup getRealRootView() {
        try {
            return getBannerWindowConfig().getBannerView().getRealRootView();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.wi.ban1", "grea1roov", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.INSTANCE.report("getRealRootView", "", e, "getRealRootView error");
            return null;
        }
    }

    public final void addContentView() {
        BaseBannerView bannerView = getBannerWindowConfig().getBannerView();
        ViewGroup rootBannerView = getRootBannerView();
        if (rootBannerView == null) {
            setRootBannerView(bannerView);
            addBannerView(tryAssembleRootViewWithWrapper(bannerView));
        } else {
            rootBannerView.addView(bannerView);
            addBannerView(tryAssembleRootViewWithWrapper(rootBannerView));
        }
    }

    public final void removeContentView() {
        try {
            Lifecycle lifecycle = this.lifecycleOwner;
            if (lifecycle != null) {
                lifecycle.removeObserver(this);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.wi.ban1", "remcon2v", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.INSTANCE.report("removeObserver", getBannerWindowConfig().getBannerType(), e, String.valueOf(getBannerWindowConfig().getBannerContent()));
        }
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        removeBannerView(getRealRootView());
    }

    private final void initBannerView() {
        BannerWindowConfig bannerWindowConfig = getBannerWindowConfig();
        bannerWindowConfig.getBannerView().injectBannerWindow(this);
        bannerWindowConfig.getBannerView().injectConfig(bannerWindowConfig);
        bannerWindowConfig.getBannerView().setEnableSwipeRemove(false);
        int bannerViewStyleLayoutRes = bannerWindowConfig.getBannerView().getBannerViewStyleLayoutRes();
        if (bannerViewStyleLayoutRes <= 0) {
            int i = WhenMappings.$EnumSwitchMapping$0[bannerWindowConfig.getBannerView().getBannerViewStyle().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            bannerViewStyleLayoutRes = bannerWindowConfig.getBannerView().getBannerViewStyleLayoutRes();
                            if (bannerViewStyleLayoutRes > 0) {
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        bannerViewStyleLayoutRes = R.layout.__res_0x7f0d1d46;
                    }
                } else {
                    bannerViewStyleLayoutRes = R.layout.__res_0x7f0d1d47;
                }
            } else {
                bannerViewStyleLayoutRes = R.layout.__res_0x7f0d1d51;
            }
            bannerWindowConfig.getBannerView().inflateRootView(bannerViewStyleLayoutRes);
        } else {
            bannerWindowConfig.getBannerView().inflateRootView(bannerViewStyleLayoutRes);
        }
        BaseBannerView bannerView = bannerWindowConfig.getBannerView();
        BannerRootWrapperImpl bannerRootWrapperImpl = new BannerRootWrapperImpl();
        bannerRootWrapperImpl.setCanSlideDown(bannerWindowConfig.getCanSlidePullDown());
        bannerRootWrapperImpl.setSlidePullListener(new ALambdaS877S0100000_46(bannerWindowConfig, 832));
        bannerView.setRootBannerViewWrapper(bannerRootWrapperImpl);
        bannerRootWrapperImpl.injectBannerWindow(this);
    }

    public final void setPushRequest(InnerPushRequest innerPushRequest) {
        this.pushRequest = innerPushRequest;
    }

    public final void setBannerWindowConfig(BannerWindowConfig bannerWindowConfig) {
        Intrinsics.checkNotNullParameter(bannerWindowConfig, "<set-?>");
        this.bannerWindowConfig = bannerWindowConfig;
    }

    public final void setPopViewListener(WindowListener windowListener) {
        Intrinsics.checkNotNullParameter(windowListener, "windowListener");
        this.popViewListener = windowListener;
    }

    public final void setPushTemplateInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pushTemplateInfo = str;
    }

    public final void setWindowListener(WindowListener windowListener) {
        Intrinsics.checkNotNullParameter(windowListener, "windowListener");
        this.windowListener = windowListener;
    }

    private final void setRootBannerView(ViewGroup viewGroup) {
        getBannerWindowConfig().getBannerView().setRootBannerView(viewGroup);
    }

    public final void setBannerConfig(BannerWindowConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        setBannerWindowConfig(config);
        initBannerView();
        initTimer();
    }

    public final void showNew(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BannerInfo bannerContent = getBannerWindowConfig().getBannerContent();
        if (bannerContent != null) {
            this.requestId = id;
            showNew(bannerContent);
        }
    }

    private final ViewGroup tryAssembleRootViewWithWrapper(ViewGroup viewGroup) {
        try {
            BaseBannerRootWrapper rootBannerViewWrapper = getBannerWindowConfig().getBannerView().getRootBannerViewWrapper();
            if (rootBannerViewWrapper != null) {
                rootBannerViewWrapper.addView(viewGroup);
                return rootBannerViewWrapper;
            }
            return viewGroup;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.wi.ban1", "trass2roovwwra1", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.INSTANCE.report("tryAssembleRootViewWithWrapper", "", e, "tryAssembleRootViewWithWrapper error");
            return viewGroup;
        }
    }

    @Subscribe
    public final void onFullChatEvent(C1738320vEB c1738320vEB) {
        if (c1738320vEB != null && Intrinsics.areEqual(c1738320vEB.LIZ, "event_open")) {
            InnerPushLog2.i(InnerPushModuleTag.MILESTONE, "半屏转全屏 removeContentView", null);
            removeContentView();
            this.hasDestroy = true;
            InnerPushPerformanceMonitor.INSTANCE.reportPushUserAction("page_destroy", null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addBannerView(View view) {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(view, "view");
        Activity currentActivity = PageUtil.INSTANCE.getCurrentActivity();
        if (currentActivity != 0) {
            if ((currentActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) currentActivity) != null) {
                lifecycle = lifecycleOwner.getLifecycle();
            } else {
                lifecycle = null;
            }
            this.lifecycleOwner = lifecycle;
            if (lifecycle != null) {
                try {
                    lifecycle.addObserver(this);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.wi.ban1", "abanv", "java/lang/Exception", ProfileManager.VERSION);
                    ExceptionMonitor.INSTANCE.report("addObserver", getBannerWindowConfig().getBannerType(), e, String.valueOf(getBannerWindowConfig().getBannerContent()));
                }
            }
            if (!EventBusWrapper.isRegistered(this)) {
                EventBusWrapper.register(this);
            }
            addBannerView(currentActivity, view);
            InnerPushLog2.i(InnerPushModuleTag.MILESTONE, O.C("[show] ", this.pushTemplateInfo, " show by addBannerView"), null);
        }
    }

    private final void showNew(BannerInfo bannerInfo) {
        Long lValueOf;
        TraceLog traceLog;
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.MILESTONE;
        InnerPushRequest innerPushRequest = this.pushRequest;
        if (innerPushRequest != null && (traceLog = innerPushRequest.getTraceLog()) != null) {
            lValueOf = Long.valueOf(traceLog.LIZ);
        } else {
            lValueOf = null;
        }
        InnerPushLog2.i(innerPushModuleTag, "real show new", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
        restartTimer();
        boolean z = true;
        this.isShowing = true;
        if (!InnerPushHandleCenter.INSTANCE.isHighPriorityPush(this.pushRequest)) {
            InnerPushTriggerManager.INSTANCE.setIsWaitingForPopViewManager(false);
        }
        this.isExecutingDismiss = false;
        BaseBannerView bannerView = getBannerWindowConfig().getBannerView();
        try {
            bannerView.showBannerContent(bannerInfo);
            if (bannerView.getChildCount() <= 0 || !Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(bannerView, 0).getTag(), "inner_push_create_from_nita")) {
                z = false;
            }
            InnerPushPerformanceMonitor.INSTANCE.reportPushShowStep2(this.pushRequest, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.wi.ban1", "sne", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor exceptionMonitor = ExceptionMonitor.INSTANCE;
            String bannerType = getBannerWindowConfig().getBannerType();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getBannerWindowConfig());
            sb.append(".bannerContent");
            exceptionMonitor.report("showBannerContent", bannerType, e, StringBuilderCache.release(sb));
        }
        bannerView.showAnimation(new ALambdaS877S0100000_46(this, 833), new ALambdaS571S0200000_46(bannerView, this, 72));
        bannerView.onWindowShow();
        addContentView();
        InnerPushPerformanceMonitor.INSTANCE.reportPushShowEnd(this.pushRequest);
        WindowListener windowListener = this.windowListener;
        if (windowListener != null) {
            windowListener.onWindowShow();
        }
        WindowListener windowListener2 = this.popViewListener;
        if (windowListener2 != null) {
            windowListener2.onWindowShow();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public void show(BannerInfo content) {
        ComponentActivity componentActivity;
        C112J c112jLIZ;
        TraceLog traceLog;
        TraceLog traceLog2;
        Intrinsics.checkNotNullParameter(content, "content");
        getBannerWindowConfig().setBannerContent(content);
        getBannerWindowConfig().getBannerView().refreshLayout();
        Long lValueOf = null;
        if (this.isShowing) {
            restartTimer();
            BaseBannerView bannerView = getBannerWindowConfig().getBannerView();
            try {
                bannerView.showBannerContent(content);
                boolean z = false;
                if (bannerView.getChildCount() > 0 && Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(bannerView, 0).getTag(), "inner_push_create_from_nita")) {
                    z = true;
                }
                InnerPushPerformanceMonitor innerPushPerformanceMonitor = InnerPushPerformanceMonitor.INSTANCE;
                innerPushPerformanceMonitor.reportPushShowStep2(this.pushRequest, z);
                innerPushPerformanceMonitor.reportPushShowEnd(this.pushRequest);
                InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.MILESTONE;
                InnerPushRequest innerPushRequest = this.pushRequest;
                if (innerPushRequest != null && (traceLog2 = innerPushRequest.getTraceLog()) != null) {
                    lValueOf = Long.valueOf(traceLog2.LIZ);
                }
                InnerPushLog2.i(innerPushModuleTag, "[show] show by replace", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.wi.ban1", "s", "java/lang/Exception", ProfileManager.VERSION);
                ExceptionMonitor.INSTANCE.report("showBannerContent", getBannerWindowConfig().getBannerType(), e, String.valueOf(content));
            }
            WindowListener windowListener = this.windowListener;
            if (windowListener != null) {
                windowListener.onWindowShow();
                return;
            }
            return;
        }
        Activity currentActivity = PageUtil.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) currentActivity) != null && (c112jLIZ = C112K.LIZ(C112J.LIZJ, componentActivity, componentActivity)) != null) {
            InnerPushModuleTag innerPushModuleTag2 = InnerPushModuleTag.MILESTONE;
            InnerPushRequest innerPushRequest2 = this.pushRequest;
            if (innerPushRequest2 != null && (traceLog = innerPushRequest2.getTraceLog()) != null) {
                lValueOf = Long.valueOf(traceLog.LIZ);
            }
            InnerPushLog2.i(innerPushModuleTag2, "trigger show by popview manager", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf)));
            InnerPushTriggerManager.INSTANCE.triggerShow(InnerPushHandleCenter.INSTANCE.isHighPriorityPush(this.pushRequest), c112jLIZ);
            return;
        }
        showNew(content);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public void dismiss(final InnerPushDismissReason reason, boolean z, final Function0<Unit> function0) {
        Long lValueOf;
        final boolean z2;
        TraceLog traceLog;
        Intrinsics.checkNotNullParameter(reason, "reason");
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.MILESTONE;
        Pair[] pairArr = new Pair[3];
        InnerPushRequest innerPushRequest = this.pushRequest;
        if (innerPushRequest != null && (traceLog = innerPushRequest.getTraceLog()) != null) {
            lValueOf = Long.valueOf(traceLog.LIZ);
        } else {
            lValueOf = null;
        }
        final boolean z3 = false;
        pairArr[0] = TuplesKt.to("opID", lValueOf);
        pairArr[1] = TuplesKt.to("animate", String.valueOf(z));
        pairArr[2] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason.name());
        InnerPushLog2.i(innerPushModuleTag, "横幅dismiss", MapsKt__MapsKt.mapOf(pairArr));
        if (this.isShowing && !this.isExecutingDismiss) {
            if (reason == InnerPushDismissReason.USER_DISMISS) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (reason == InnerPushDismissReason.TIMEOUT) {
                z3 = true;
            }
            Function0<Unit> function02 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow$dismiss$callback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Long lValueOf2;
                    TraceLog traceLog2;
                    InnerPushModuleTag innerPushModuleTag2 = InnerPushModuleTag.MILESTONE;
                    InnerPushRequest innerPushRequest2 = this.this$0.pushRequest;
                    if (innerPushRequest2 != null && (traceLog2 = innerPushRequest2.getTraceLog()) != null) {
                        lValueOf2 = Long.valueOf(traceLog2.LIZ);
                    } else {
                        lValueOf2 = null;
                    }
                    InnerPushLog2.i(innerPushModuleTag2, "横幅dismiss callback, removeContentView", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf2)));
                    this.this$0.removeContentView();
                    Function0<Unit> function03 = function0;
                    if (function03 != null) {
                        function03.invoke();
                    }
                    this.this$0.getBannerWindowConfig().getBannerView().onWindowDismiss(z2);
                    this.this$0.getBannerWindowConfig().getBannerView().onWindowDismissWithReason(reason);
                    if (reason != InnerPushDismissReason.CONSUMED) {
                        this.this$0.getBannerWindowConfig().getBannerView().onWindowDismissNoConsume();
                        if (z3 && !this.this$0.hasDestroy) {
                            InnerPushPerformanceMonitor.INSTANCE.reportPushUserAction("overtime", null);
                        }
                    }
                    this.this$0.isShowing = false;
                    if (!InnerPushHandleCenter.INSTANCE.isHighPriorityPush(this.this$0.pushRequest)) {
                        InnerPushTriggerManager.INSTANCE.setIsWaitingForPopViewManager(false);
                    }
                    this.this$0.isExecutingDismiss = false;
                    if (InnerPushIssueFixSettings.popViewDismissCallbackFix()) {
                        WindowListener windowListener = this.this$0.popViewListener;
                        if (windowListener != null) {
                            windowListener.onWindowDismiss();
                        }
                        this.this$0.popViewListener = null;
                    }
                    return Unit.INSTANCE;
                }
            };
            this.isExecutingDismiss = true;
            if (z2) {
                InnerPushBackOffInterceptor.INSTANCE.updateBannerStatus(getBannerWindowConfig().getBannerView().getInnerPushRequestId(), "slide");
            }
            InnerPushBackOffInterceptor.INSTANCE.checkAndReportExitStatus();
            getBannerWindowConfig().getBannerView().hideAnimation(z, function02);
            WindowListener windowListener = this.windowListener;
            if (windowListener != null) {
                windowListener.onWindowDismiss();
            }
            if (!InnerPushIssueFixSettings.popViewDismissCallbackFix()) {
                WindowListener windowListener2 = this.popViewListener;
                if (windowListener2 != null) {
                    windowListener2.onWindowDismiss();
                }
                this.popViewListener = null;
            }
            cancelTimer();
        }
    }
}
