package com.ss.android.ugc.aweme.feed.screenshot_panel.launch;

import X.C0LNW;
import X.C112J;
import X.C112K;
import X.C1213990haU;
import X.C1690690tzM;
import X.C2002107m4;
import X.C2399211IpI;
import X.C781560UeV;
import X.C895310Yxa;
import X.InterfaceC1659530tB6;
import X.InterfaceC829820Wa9;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPanelRepository;
import com.ss.android.ugc.aweme.feed.screenshot_panel.launch.ScreenshotPanelLauncher;
import com.ss.android.ugc.aweme.feed.screenshot_panel.launch.ScreenshotPanelLauncher$tryRefreshData$1;
import com.ss.android.ugc.aweme.feed.screenshot_panel.register.ScreenshotPanelPopViewTrigger;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.EcomScreenshotPanelEditor;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotBitmapEditor;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.screenshot.PoiScreenshotType;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.spi.PrivacyPermissionServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ScreenshotPanelLauncher {
    public static ScreenshotPanelLauncher$tryRefreshData$1 LIZ;
    public static String LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(401));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(400));

    public static void LIZIZ(String absolutePath, FragmentActivity activity, Fragment fragment, Aweme aweme, String enterFrom, InterfaceC1659530tB6 interfaceC1659530tB6) {
        Boolean boolValueOf;
        String aid;
        String aid2;
        int reviewStatus;
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!ComplianceServiceProvider.businessService().isGuestMode()) {
            if (aweme == null) {
                FeedCommonLogger.LIZ.w("SSPanelStrategy", "block by null aweme");
                return;
            }
            AwemeStatus status = aweme.getStatus();
            if (status != null) {
                if (status.isSelfSee()) {
                    FeedCommonLogger.LIZ.w("SSPanelStrategy", "block by aweme isSelfSee");
                    return;
                }
                AwemeStatus.ReviewResult reviewResult = status.getReviewResult();
                if (reviewResult != null && (reviewStatus = reviewResult.getReviewStatus()) != 0) {
                    FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("block by aweme status: ");
                    sb.append(reviewStatus);
                    feedCommonLogger.w("SSPanelStrategy", StringBuilderCache.release(sb));
                    return;
                }
            }
            if (aweme.isLive()) {
                FeedCommonLogger.LIZ.w("SSPanelStrategy", "block by live");
                return;
            }
            if (PrivacyPermissionServiceImpl.LJJLIIIJJIZ().LIZ(aweme)) {
                return;
            }
            InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
            if (homeSideBarAbility != null) {
                boolValueOf = Boolean.valueOf(homeSideBarAbility.LJIILIIL());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return;
            }
            if (C1213990haU.LIZIZ) {
                FeedCommonLogger.LIZ.w("SSPanelStrategy", "block by panelShowing");
                return;
            }
            if (!ScreenshotPanelRepository.Setting.LIZIZ("strategy")) {
                FeedCommonLogger.LIZ.w("SSPanelStrategy", "block by !ScreenShotPanelConfiguration.isEnable()");
                return;
            }
            DialogShowingManager.Companion companion = DialogShowingManager.Companion;
            if (companion.getInstance(activity).isLongPressLayerShowing(true)) {
                if (!CommentServiceImpl.LLLL().LLJZ(activity)) {
                    FeedCommonLogger.LIZ.w("SSPanelStrategy", "block by isLongPressLayerShowing");
                    return;
                }
            } else {
                if (companion.getInstance(activity).isSharePanelShowing(true)) {
                    FeedCommonLogger.LIZ.w("SSPanelStrategy", "block by isSharePanelShowing");
                    return;
                }
                C2399211IpI c2399211IpI = C2399211IpI.LIZIZ;
                if (!c2399211IpI.LJJJJZI() && !c2399211IpI.LJJIJL() && !c2399211IpI.LJJJJL()) {
                    if (CommerceService.createICommerceServicebyMonsterPlugin(false).isPDPExpanded()) {
                        FeedCommonLogger.LIZ.w("SSPanelStrategy", "block by ICommerceService.isPDPExpanded");
                        return;
                    }
                    if (PoiServiceImpl.LLJJJJLIIL().LJII(PoiScreenshotType.FEED)) {
                        FeedCommonLogger.LIZ.w("SSPanelStrategy", "block by IPoiService.isBlockByPoiScreenshot");
                        return;
                    }
                    Aweme awemeAl1 = C2002107m4.al1(activity);
                    if (awemeAl1 != null && !Intrinsics.areEqual(awemeAl1.getAid(), aweme.getAid())) {
                        FeedCommonLogger feedCommonLogger2 = FeedCommonLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("block by AwemeChangeCallBack.getCurAweme: ");
                        sb2.append(awemeAl1.getAid());
                        sb2.append(" != aweme: ");
                        sb2.append(aweme.getAid());
                        feedCommonLogger2.w("SSPanelStrategy", StringBuilderCache.release(sb2));
                        return;
                    }
                    EcommerceService.LIZ.getClass();
                    EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                    if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.onScreenShotInterceptor(absolutePath, activity, fragment)) {
                        return;
                    }
                } else {
                    FeedCommonLogger.LIZ.w("SSPanelStrategy", "block by AntiAddictionService.isShowingAntiAddictionRemind");
                    return;
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(System.currentTimeMillis());
            sb3.append('_');
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb3.append(aid);
            final String ssKey = StringBuilderCache.release(sb3);
            long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
            Intrinsics.checkNotNullParameter(ssKey, "ssKey");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            if (!Intrinsics.areEqual(C781560UeV.LIZ.getFirst(), ssKey)) {
                C781560UeV.LIZ = TuplesKt.to(ssKey, new LinkedHashMap());
            }
            Map<String, Object> second = C781560UeV.LIZ.getSecond();
            second.put("source", "SSPanelLauncher");
            second.put("ss_path", absolutePath);
            second.put("outer_fragment", new WeakReference(fragment));
            second.put("aweme", aweme);
            second.put("enter_from", enterFrom);
            second.put("bottom_height", 0);
            second.put("play_position", Long.valueOf(currentPosition));
            FeedCommonLogger feedCommonLogger3 = FeedCommonLogger.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("launchScreenshotPanel, key: ");
            sb4.append(ssKey);
            sb4.append(", path[");
            sb4.append(absolutePath);
            sb4.append("], enterFrom[");
            sb4.append(enterFrom);
            sb4.append("], aid: [");
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            sb4.append(aid2);
            sb4.append(']');
            feedCommonLogger3.d("SSPanelLauncher", StringBuilderCache.release(sb4));
            C112J c112jLIZ = C112K.LIZ(C112J.LIZJ, activity, activity);
            LifecycleOwner lifecycleOwner = c112jLIZ.LIZIZ;
            ScreenshotPanelPopViewTrigger screenshotPanelPopViewTrigger = ScreenshotPanelPopViewTrigger.LIZ;
            screenshotPanelPopViewTrigger.getClass();
            PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{C0LNW.LIZ(screenshotPanelPopViewTrigger)}, new Function0<Object>() { // from class: com.ss.android.ugc.aweme.feed.screenshot_panel.launch.ScreenshotPanelLauncher$launchScreenshotPanel$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ssKey;
                }
            });
            PopViewManager.LJIIIIZZ(c112jLIZ.LIZIZ, new String[]{"feed_context"}, new ALambdaS864S0100000_33(interfaceC1659530tB6, 436));
            PopViewManager.LJIIJJI(c112jLIZ, screenshotPanelPopViewTrigger);
            EcomScreenshotPanelEditor.LIZJ(interfaceC1659530tB6);
            ScreenshotBitmapEditor.INSTANCE.getCroppedBitmap(activity, ssKey, absolutePath, null);
        }
    }

    public static void LIZ(String source, final String absolutePath, int i, final FragmentActivity activity, final Fragment fragment, final Aweme aweme, final String enterFrom, final InterfaceC1659530tB6 interfaceC1659530tB6) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if ((i & 1) != 0) {
            ((Handler) LIZLLL.getValue()).post(new Runnable() { // from class: X.0tUu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ScreenshotPanelLauncher$tryRefreshData$1 screenshotPanelLauncher$tryRefreshData$1 = ScreenshotPanelLauncher.LIZ;
                    String str = absolutePath;
                    FragmentActivity fragmentActivity = activity;
                    Fragment fragment2 = fragment;
                    Aweme aweme2 = aweme;
                    String str2 = enterFrom;
                    long j = jCurrentTimeMillis;
                    InterfaceC1659530tB6 interfaceC1659530tB62 = interfaceC1659530tB6;
                    if (ScreenshotPanelLauncher.LIZ != null) {
                        ScreenshotPanelLauncher.LIZ = null;
                    }
                    ScreenshotPanelLauncher.LIZ = new ScreenshotPanelLauncher$tryRefreshData$1(j, fragment2, fragmentActivity, aweme2, interfaceC1659530tB62, str, str2);
                    Handler handler = (Handler) ScreenshotPanelLauncher.LIZLLL.getValue();
                    RunnableC1671800tUt runnableC1671800tUt = new Runnable() { // from class: X.0tUt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                ScreenshotPanelLauncher$tryRefreshData$1 screenshotPanelLauncher$tryRefreshData$12 = ScreenshotPanelLauncher.LIZ;
                                ScreenshotPanelLauncher.LIZ = null;
                                if (screenshotPanelLauncher$tryRefreshData$12 != null) {
                                    screenshotPanelLauncher$tryRefreshData$12.run();
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.scr7.lau.ScreenshotPanelLauncher$tryRefreshData$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                Ensure.ensureNotReachHere(e, "ScreenshotLauncher_refresh");
                            }
                        }
                    };
                    ScreenshotBitmapEditor.INSTANCE.getClass();
                    handler.postDelayed(runnableC1671800tUt, ScreenshotBitmapEditor.LJ);
                }
            });
        } else {
            LIZIZ(absolutePath, activity, fragment, aweme, enterFrom, interfaceC1659530tB6);
        }
    }
}
