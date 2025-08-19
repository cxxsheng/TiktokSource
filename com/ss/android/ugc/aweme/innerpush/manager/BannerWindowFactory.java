package com.ss.android.ugc.aweme.innerpush.manager;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.DescLayerMaskServiceImpl;
import com.ss.android.ugc.aweme.feed.services.IDescLayerMaskService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.banner.WindowListener;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.banner.window.ActivityBannerWindow;
import com.ss.android.ugc.aweme.innerpush.banner.window.ActivityBannerWindowV2;
import com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow;
import com.ss.android.ugc.aweme.innerpush.banner.window.CallingBannerWindow;
import com.ss.android.ugc.aweme.innerpush.banner.window.DialogBannerWindow;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor;
import com.ss.android.ugc.aweme.innerpush.tools.BannerViewVisibleDetector;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import com.ss.android.ugc.aweme.innerpush.tools.PageUtil;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class BannerWindowFactory {
    public static final Companion Companion = new Companion();
    public static final String TAG = "InnerImPushManager";

    public static final class Companion {
        public final String getTAG() {
            return BannerWindowFactory.TAG;
        }

        public final Activity getCurrentActivity() {
            return PageUtil.INSTANCE.getCurrentActivity();
        }

        public final BannerWindow showCallingPushBannerWindow(BannerWindowConfig config, BannerInfo bannerInfo) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(bannerInfo, "bannerInfo");
            BannerWindow callingBannerWindow = BannerGlobalConfig.INSTANCE.getCallingBannerWindow();
            callingBannerWindow.setBannerConfig(config);
            callingBannerWindow.show(bannerInfo);
            return callingBannerWindow;
        }

        public final void showNewBannerAsync(final InnerPushRequest innerPushRequest, final WindowListener windowListener, final Function1<? super BannerWindow, Unit> callback) {
            Intrinsics.checkNotNullParameter(innerPushRequest, "innerPushRequest");
            Intrinsics.checkNotNullParameter(windowListener, "windowListener");
            Intrinsics.checkNotNullParameter(callback, "callback");
            InnerPushLog2.i(InnerPushModuleTag.MILESTONE, "[startShow] showNewBanner start async", InnerPushLog2.INSTANCE.getPushSimpleInfo(null, innerPushRequest));
            if (getCurrentActivity() != null) {
                InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.WINDOW;
                InnerPushLog2.i(innerPushModuleTag, "showNewBanner activity true", null);
                final BannerWindowConfig innerPushWindowConfig = innerPushRequest.getInnerPushWindowConfig();
                InnerPushLog2.i(innerPushModuleTag, "showNewBanner innerPushWindowConfig true", null);
                BannerGlobalConfig.INSTANCE.getBannerWindowV2(innerPushRequest.isForceUseDialogWindow(), innerPushWindowConfig.getBannerView()).continueWith(new Continuation() { // from class: com.ss.android.ugc.aweme.innerpush.manager.BannerWindowFactory$Companion$showNewBannerAsync$1$1$1
                    @Override // bolts.Continuation
                    public /* bridge */ /* synthetic */ Object then(Task task) {
                        m928then((Task<BannerWindow>) task);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: then, reason: collision with other method in class */
                    public final void m928then(Task<BannerWindow> task) {
                        BannerWindow result = task.getResult();
                        InnerPushRequest innerPushRequest2 = innerPushRequest;
                        BannerWindowConfig bannerWindowConfig = innerPushWindowConfig;
                        WindowListener windowListener2 = windowListener;
                        Function1<BannerWindow, Unit> function1 = callback;
                        BannerWindow bannerWindow = result;
                        InnerPushModuleTag innerPushModuleTag2 = InnerPushModuleTag.WINDOW;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("showNewBanner getBannerWindow: ");
                        sb.append(bannerWindow.getClass().getCanonicalName());
                        InnerPushLog2.i(innerPushModuleTag2, StringBuilderCache.release(sb), null);
                        bannerWindow.setPushRequest(innerPushRequest2);
                        bannerWindow.setBannerConfig(bannerWindowConfig);
                        bannerWindow.setPushTemplateInfo(InnerPushLog.getPushSimpleInfo(null, innerPushRequest2));
                        bannerWindow.setWindowListener(windowListener2);
                        Intrinsics.checkNotNull(bannerWindow);
                        function1.invoke(bannerWindow);
                        BannerInfo bannerContent = bannerWindowConfig.getBannerContent();
                        if (bannerContent != null) {
                            InnerPushLog2.i(innerPushModuleTag2, "showNewBanner bannerContent true", null);
                            InnerPushPerformanceMonitor.INSTANCE.reportPushShowStep1(innerPushRequest2);
                            bannerWindow.show(bannerContent);
                        }
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        }

        public final BannerWindow showNewBanner(InnerPushRequest innerPushRequest, WindowListener windowListener, Function1<? super BannerWindow, Unit> callback) {
            Intrinsics.checkNotNullParameter(innerPushRequest, "innerPushRequest");
            Intrinsics.checkNotNullParameter(windowListener, "windowListener");
            Intrinsics.checkNotNullParameter(callback, "callback");
            InnerPushLog2.i(InnerPushModuleTag.MILESTONE, "[startShow] showNewBanner start", InnerPushLog2.INSTANCE.getPushSimpleInfo(null, innerPushRequest));
            if (getCurrentActivity() == null) {
                return null;
            }
            InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.WINDOW;
            InnerPushLog2.i(innerPushModuleTag, "showNewBanner activity true", null);
            BannerWindowConfig innerPushWindowConfig = innerPushRequest.getInnerPushWindowConfig();
            InnerPushLog2.i(innerPushModuleTag, "showNewBanner innerPushWindowConfig true", null);
            BannerWindow bannerWindow = BannerGlobalConfig.INSTANCE.getBannerWindow(innerPushRequest.isForceUseDialogWindow(), innerPushWindowConfig.getBannerView());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showNewBanner getBannerWindow: ");
            sb.append(bannerWindow.getClass().getCanonicalName());
            InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
            bannerWindow.setPushRequest(innerPushRequest);
            bannerWindow.setBannerConfig(innerPushWindowConfig);
            bannerWindow.setPushTemplateInfo(InnerPushLog.getPushSimpleInfo(null, innerPushRequest));
            bannerWindow.setWindowListener(windowListener);
            callback.invoke(bannerWindow);
            BannerInfo bannerContent = innerPushWindowConfig.getBannerContent();
            if (bannerContent != null) {
                InnerPushLog2.i(innerPushModuleTag, "showNewBanner bannerContent true", null);
                InnerPushPerformanceMonitor.INSTANCE.reportPushShowStep1(innerPushRequest);
                bannerWindow.show(bannerContent);
            }
            return bannerWindow;
        }
    }

    public static final class BannerGlobalConfig {
        public static final BannerGlobalConfig INSTANCE = new BannerGlobalConfig();

        public final BannerWindow getCallingBannerWindow() {
            return new CallingBannerWindow();
        }

        public final Task<BannerWindow> getHighLayerBannerWindow(final boolean z, BaseBannerView bannerView) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            Window window;
            Intrinsics.checkNotNullParameter(bannerView, "bannerView");
            BannerViewVisibleDetector bannerViewVisibleDetector = BannerViewVisibleDetector.INSTANCE;
            Activity currentActivity = PageUtil.INSTANCE.getCurrentActivity();
            View view = null;
            if (currentActivity != null && (window = currentActivity.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) {
                view = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            }
            Task taskContinueWith = bannerViewVisibleDetector.detectCoveredBeforeAdd(view, bannerView).continueWith(new Continuation() { // from class: com.ss.android.ugc.aweme.innerpush.manager.BannerWindowFactory$BannerGlobalConfig$getHighLayerBannerWindow$1
                @Override // bolts.Continuation
                public /* bridge */ /* synthetic */ Object then(Task task) {
                    return then((Task<Boolean>) task);
                }

                @Override // bolts.Continuation
                public final BannerWindow then(Task<Boolean> task) {
                    Boolean result = task.getResult();
                    if (z) {
                        return new DialogBannerWindow();
                    }
                    if (result.booleanValue()) {
                        return new ActivityBannerWindowV2();
                    }
                    return new ActivityBannerWindow();
                }
            });
            Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
            return taskContinueWith;
        }

        public final BannerWindow getBannerWindow(boolean z, BaseBannerView bannerView) {
            IDescLayerMaskService iDescLayerMaskServiceLIZLLL;
            Activity currentActivity;
            Intrinsics.checkNotNullParameter(bannerView, "bannerView");
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDescLayerMaskService.class, false);
            if (serviceFromMap != null) {
                iDescLayerMaskServiceLIZLLL = (IDescLayerMaskService) serviceFromMap;
            } else {
                iDescLayerMaskServiceLIZLLL = DescLayerMaskServiceImpl.LIZLLL();
            }
            if (iDescLayerMaskServiceLIZLLL.LIZJ() && (currentActivity = BannerWindowFactory.Companion.getCurrentActivity()) != null && (currentActivity instanceof FragmentActivity) && iDescLayerMaskServiceLIZLLL.LIZIZ((FragmentActivity) currentActivity)) {
                InnerPushLog2.i(InnerPushModuleTag.WINDOW, "layer mask is open, use dialog", null);
                return new DialogBannerWindow();
            }
            if (z) {
                InnerPushLog2.i(InnerPushModuleTag.WINDOW, "hit dialog banner window", null);
                return new DialogBannerWindow();
            }
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.isInShop()) {
                InnerPushLog2.i(InnerPushModuleTag.WINDOW, "hit dialog banner window: in shop", null);
                return new DialogBannerWindow();
            }
            InnerPushLog2.i(InnerPushModuleTag.WINDOW, "hit activity banner window", null);
            return new ActivityBannerWindow();
        }

        public final Task<BannerWindow> getBannerWindowV2(boolean z, BaseBannerView bannerView) {
            IDescLayerMaskService iDescLayerMaskServiceLIZLLL;
            Activity currentActivity;
            Intrinsics.checkNotNullParameter(bannerView, "bannerView");
            boolean z2 = false;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDescLayerMaskService.class, false);
            if (serviceFromMap != null) {
                iDescLayerMaskServiceLIZLLL = (IDescLayerMaskService) serviceFromMap;
            } else {
                iDescLayerMaskServiceLIZLLL = DescLayerMaskServiceImpl.LIZLLL();
            }
            if (iDescLayerMaskServiceLIZLLL.LIZJ() && (currentActivity = BannerWindowFactory.Companion.getCurrentActivity()) != null && (currentActivity instanceof FragmentActivity) && iDescLayerMaskServiceLIZLLL.LIZIZ((FragmentActivity) currentActivity)) {
                InnerPushLog2.i(InnerPushModuleTag.WINDOW, "layer mask is open, use dialog", null);
                return INSTANCE.getHighLayerBannerWindow(true, bannerView);
            }
            if (z) {
                InnerPushLog2.i(InnerPushModuleTag.WINDOW, "hit dialog banner window", null);
            } else {
                ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.isInShop()) {
                    InnerPushLog2.i(InnerPushModuleTag.WINDOW, "hit dialog banner window: in shop", null);
                } else {
                    InnerPushLog2.i(InnerPushModuleTag.WINDOW, "hit activity banner window", null);
                    return getHighLayerBannerWindow(z2, bannerView);
                }
            }
            z2 = true;
            return getHighLayerBannerWindow(z2, bannerView);
        }
    }
}
