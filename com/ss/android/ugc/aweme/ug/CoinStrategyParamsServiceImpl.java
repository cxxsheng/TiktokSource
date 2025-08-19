package com.ss.android.ugc.aweme.ug;

import O.O;
import X.C1107600eot;
import X.C1108390eqA;
import X.C513270Jxq;
import X.C533500KpN;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.specact.experiment.SeparateActivitySettingsExperiment;
import com.ss.android.ugc.aweme.ug.ActivitySettingsColdLaunchManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CoinStrategyParamsServiceImpl implements ICoinStrategyParamsService {
    public static volatile CoinStrategyParamsServiceImpl LIZ;

    public static CoinStrategyParamsServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (CoinStrategyParamsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CoinStrategyParamsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ug.ICoinStrategyParamsService
    public final boolean openSeparateActivityExp() {
        if (SeparateActivitySettingsExperiment.LIZ() > 0) {
            return true;
        }
        return false;
    }

    public static ICoinStrategyParamsService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICoinStrategyParamsService.class, false);
        if (serviceFromMap != null) {
            return (ICoinStrategyParamsService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.ug.ICoinStrategyParamsService
    public final String getLaunchMode() {
        trySeparateSettingsRequest("in_launch_combine");
        if (C1108390eqA.LIZ[RouteMonitor.LJJJJLL().getLaunchMode().ordinal()] == 1) {
            return "enter_launch";
        }
        return "not_enter_launch";
    }

    @Override // com.ss.android.ugc.aweme.ug.ICoinStrategyParamsService
    public final boolean ignoreNunkiDelay() {
        int iLIZ = SeparateActivitySettingsExperiment.LIZ();
        if (iLIZ != 4 && iLIZ != 5 && iLIZ != 6 && iLIZ != 8) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ug.ICoinStrategyParamsService
    public final void eventTfeCoinConf(C1107600eot c1107600eot) {
        if (c1107600eot != null && Intrinsics.areEqual(c1107600eot.LJIJ(), "pendant")) {
            CoinGlobalManager.LIZ().eventShowFunnel("get_coin_conf", "tfe");
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ss.android.ugc.aweme.ug.ICoinStrategyParamsService
    public final void trySeparateSettingsRequest(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (SeparateActivitySettingsExperiment.LIZ() > 0) {
            switch (scene.hashCode()) {
                case -1120579676:
                    if (scene.equals("in_after_create_5_second")) {
                        boolean z = ActivitySettingsColdLaunchManager.LIZ;
                        int iLIZ = SeparateActivitySettingsExperiment.LIZ();
                        if ((iLIZ == 3 || iLIZ == 6) && !ActivitySettingsColdLaunchManager.LIZJ) {
                            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("attachActivity5Second hadRequestInColdLaunch:");
                            sb.append(ActivitySettingsColdLaunchManager.LIZJ);
                            campaignLogger.i("ActivitySettingsColdLaunchManager", StringBuilderCache.release(sb));
                            Task.callInBackground(new Callable() { // from class: X.0KpK
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    if (!ActivitySettingsColdLaunchManager.LIZJ) {
                                        ActivitySettingsColdLaunchManager.LIZ("state_separate_activity_start");
                                        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                                            ActivitySettingsColdLaunchManager.LIZIZ();
                                        } else {
                                            ActivitySettingsColdLaunchManager.LIZIZ = true;
                                            ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.ug.ActivitySettingsColdLaunchManager$addNetworkResumeRetry$1
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    if (!ActivitySettingsColdLaunchManager.LIZ) {
                                                        ActivitySettingsColdLaunchManager.LIZ = true;
                                                        try {
                                                            C533500KpN.LIZIZ.observeForever(new C513270Jxq(AFLambdaS365S0000000_12.get$arr$(905)));
                                                        } catch (NullPointerException e) {
                                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug.ActivitySettingsColdLaunchManager$addNetworkResumeRetry$1", "ru", "java/lang/NullPointerException", ProfileManager.VERSION);
                                                            ALog.e("ActivitySettingsColdLaunchManager", O.C("addNetworkResumeRetry error: ", e.getMessage()));
                                                        }
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                            break;
                        }
                    }
                    break;
                case -717362001:
                    if (scene.equals("in_attach_activity")) {
                        boolean z2 = ActivitySettingsColdLaunchManager.LIZ;
                        int iLIZ2 = SeparateActivitySettingsExperiment.LIZ();
                        if ((iLIZ2 == 1 || iLIZ2 == 4) && !ActivitySettingsColdLaunchManager.LIZJ) {
                            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("attachActivity hadRequestInColdLaunch:");
                            sb2.append(ActivitySettingsColdLaunchManager.LIZJ);
                            campaignLogger2.i("ActivitySettingsColdLaunchManager", StringBuilderCache.release(sb2));
                            Task.callInBackground(new Callable() { // from class: X.0KpK
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    if (!ActivitySettingsColdLaunchManager.LIZJ) {
                                        ActivitySettingsColdLaunchManager.LIZ("state_separate_activity_start");
                                        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                                            ActivitySettingsColdLaunchManager.LIZIZ();
                                        } else {
                                            ActivitySettingsColdLaunchManager.LIZIZ = true;
                                            ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.ug.ActivitySettingsColdLaunchManager$addNetworkResumeRetry$1
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    if (!ActivitySettingsColdLaunchManager.LIZ) {
                                                        ActivitySettingsColdLaunchManager.LIZ = true;
                                                        try {
                                                            C533500KpN.LIZIZ.observeForever(new C513270Jxq(AFLambdaS365S0000000_12.get$arr$(905)));
                                                        } catch (NullPointerException e) {
                                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug.ActivitySettingsColdLaunchManager$addNetworkResumeRetry$1", "ru", "java/lang/NullPointerException", ProfileManager.VERSION);
                                                            ALog.e("ActivitySettingsColdLaunchManager", O.C("addNetworkResumeRetry error: ", e.getMessage()));
                                                        }
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                            break;
                        }
                    }
                    break;
                case -69847283:
                    if (scene.equals("in_launch_combine")) {
                        boolean z3 = ActivitySettingsColdLaunchManager.LIZ;
                        int iLIZ3 = SeparateActivitySettingsExperiment.LIZ();
                        if ((iLIZ3 == 7 || iLIZ3 == 8) && !ActivitySettingsColdLaunchManager.LIZJ) {
                            CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("launchCombine hadRequestInColdLaunch:");
                            sb3.append(ActivitySettingsColdLaunchManager.LIZJ);
                            campaignLogger3.i("ActivitySettingsColdLaunchManager", StringBuilderCache.release(sb3));
                            Task.callInBackground(new Callable() { // from class: X.0KpK
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    if (!ActivitySettingsColdLaunchManager.LIZJ) {
                                        ActivitySettingsColdLaunchManager.LIZ("state_separate_activity_start");
                                        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                                            ActivitySettingsColdLaunchManager.LIZIZ();
                                        } else {
                                            ActivitySettingsColdLaunchManager.LIZIZ = true;
                                            ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.ug.ActivitySettingsColdLaunchManager$addNetworkResumeRetry$1
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    if (!ActivitySettingsColdLaunchManager.LIZ) {
                                                        ActivitySettingsColdLaunchManager.LIZ = true;
                                                        try {
                                                            C533500KpN.LIZIZ.observeForever(new C513270Jxq(AFLambdaS365S0000000_12.get$arr$(905)));
                                                        } catch (NullPointerException e) {
                                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug.ActivitySettingsColdLaunchManager$addNetworkResumeRetry$1", "ru", "java/lang/NullPointerException", ProfileManager.VERSION);
                                                            ALog.e("ActivitySettingsColdLaunchManager", O.C("addNetworkResumeRetry error: ", e.getMessage()));
                                                        }
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                            break;
                        }
                    }
                    break;
                case 2122869921:
                    if (scene.equals("in_after_first_frame")) {
                        boolean z4 = ActivitySettingsColdLaunchManager.LIZ;
                        if (SeparateActivitySettingsExperiment.LIZ() > 0 && !ActivitySettingsColdLaunchManager.LIZJ) {
                            CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("afterFirstFrame hadRequestInColdLaunch:");
                            sb4.append(ActivitySettingsColdLaunchManager.LIZJ);
                            campaignLogger4.i("ActivitySettingsColdLaunchManager", StringBuilderCache.release(sb4));
                            Task.callInBackground(new Callable() { // from class: X.0KpK
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    if (!ActivitySettingsColdLaunchManager.LIZJ) {
                                        ActivitySettingsColdLaunchManager.LIZ("state_separate_activity_start");
                                        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                                            ActivitySettingsColdLaunchManager.LIZIZ();
                                        } else {
                                            ActivitySettingsColdLaunchManager.LIZIZ = true;
                                            ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.ug.ActivitySettingsColdLaunchManager$addNetworkResumeRetry$1
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    if (!ActivitySettingsColdLaunchManager.LIZ) {
                                                        ActivitySettingsColdLaunchManager.LIZ = true;
                                                        try {
                                                            C533500KpN.LIZIZ.observeForever(new C513270Jxq(AFLambdaS365S0000000_12.get$arr$(905)));
                                                        } catch (NullPointerException e) {
                                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug.ActivitySettingsColdLaunchManager$addNetworkResumeRetry$1", "ru", "java/lang/NullPointerException", ProfileManager.VERSION);
                                                            ALog.e("ActivitySettingsColdLaunchManager", O.C("addNetworkResumeRetry error: ", e.getMessage()));
                                                        }
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                            break;
                        }
                    }
                    break;
            }
        }
    }
}
