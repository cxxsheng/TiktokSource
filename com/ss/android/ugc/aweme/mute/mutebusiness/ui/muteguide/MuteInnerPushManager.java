package com.ss.android.ugc.aweme.mute.mutebusiness.ui.muteguide;

import X.C0HHR;
import X.C0HU0;
import X.C2006507mm;
import X.C21546719Dy;
import X.C2236151CXi;
import X.C2249841Cux;
import X.InterfaceC2249861Cuz;
import X.RunnableC1109580es5;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushConfig;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.mute.mutebusiness.experiment.GuideToSetMuteExperiment;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteVolumeObserverManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.settings.MuteOpenDouyinConfigsSettings;
import com.ss.android.ugc.aweme.mute.mutebusiness.ui.muteguide.MuteInnerPushContent;
import com.ss.android.ugc.aweme.mute.mutebusiness.ui.muteguide.MuteInnerPushManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.ui.muteguide.MuteInnerPushWidget;
import com.ss.android.ugc.aweme.mute.mutebusiness.utils.MuteInnerPushLogger;
import com.ss.android.ugc.aweme.mute.mutebusiness.utils.MuteStoreUtils;
import com.ss.android.ugc.aweme.mute.mutebusiness.utils.TimeUtils;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MuteInnerPushManager implements InterfaceC2249861Cuz, IInnerPushHandler {
    public static final MuteInnerPushManager INSTANCE = new MuteInnerPushManager();
    public static final Lazy innerPushService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(418));
    public static boolean postponePush;

    @Override // X.InterfaceC2249861Cuz
    public void onAppEnterBackground() {
    }

    @Override // X.InterfaceC2249861Cuz
    public void onAppEnterForeground() {
        runDelayedPushTask();
    }

    public final IInnerPushService getInnerPushService() {
        return (IInnerPushService) innerPushService$delegate.getValue();
    }

    public final void runDelayedPushTask() {
        if (postponePush) {
            runPushTask();
            postponePush = false;
        }
    }

    private final boolean isLastShowTimeInvalid() {
        long j;
        long jElapsedRealtime;
        Keva keva = MuteStoreUtils.LIZ;
        if (keva.getBoolean("use_new_time", false)) {
            j = keva.getLong("mute_guide_show_time", 0L);
            jElapsedRealtime = System.currentTimeMillis();
        } else {
            keva.storeBoolean("use_new_time", true);
            j = keva.getLong("mute_guide_show_time", -604800000L);
            Lazy lazy = TimeUtils.LIZ;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        return TimeUtils.LIZIZ(7L, j, jElapsedRealtime);
    }

    private final void runPushTask() {
        int iLIZ;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MuteInnerPushManager_runPushTask");
        RunnableC1109580es5 runnableC1109580es5 = new Runnable() { // from class: X.0es5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jElapsedRealtime;
                MuteInnerPushManager muteInnerPushManager = MuteInnerPushManager.INSTANCE;
                if (muteInnerPushManager.checkModeAvailable()) {
                    InnerPushConfig innerPushConfig = new InnerPushConfig(new MuteInnerPushContent("", "", ""), new MuteInnerPushWidget(), "social_mute", InnerPushPriority.Priority60, 5000, true, KickInnerPushPolicy.None, false, true, false, 180000, 30, 0, AFLambdaS346S0000000_48.get$arr$(359));
                    IInnerPushService innerPushService = muteInnerPushManager.getInnerPushService();
                    if (innerPushService != null) {
                        innerPushService.showLocalInnerPush(innerPushConfig, muteInnerPushManager);
                    }
                    Keva keva = MuteStoreUtils.LIZ;
                    if (keva.getBoolean("use_new_time", false)) {
                        jElapsedRealtime = System.currentTimeMillis();
                    } else {
                        Lazy lazy = TimeUtils.LIZ;
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                    }
                    keva.storeLong("mute_guide_show_time", jElapsedRealtime);
                }
            }
        };
        C2006507mm c2006507mm = (C2006507mm) MuteOpenDouyinConfigsSettings.LIZ.getValue();
        if (c2006507mm != null) {
            iLIZ = c2006507mm.LIZ();
        } else {
            iLIZ = 5;
        }
        transmitHandler.postDelayed(runnableC1109580es5, iLIZ * 1000);
    }

    private final boolean shouldShowInnerPush() {
        if (((Boolean) GuideToSetMuteExperiment.LIZ.getValue()).booleanValue() && !MuteStoreUtils.LIZ() && isLastShowTimeInvalid()) {
            Lazy lazy = TimeUtils.LIZ;
            if (TimeUtils.LIZIZ(28L, MuteStoreUtils.LIZJ(), TimeUtils.LIZ())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean checkModeAvailable() {
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.teenModeService().isTeenModeON() && !C0HHR.LIZIZ(AppContextManager.INSTANCE.getApplicationContext()) && !ComplianceServiceProvider.businessService().isGuestMode()) {
            return true;
        }
        return false;
    }

    public final boolean shouldShowMuteDialogTimeOpt() {
        if (C2236151CXi.LIZ && !MuteStoreUtils.LIZ() && isLastShowTimeInvalid()) {
            Lazy lazy = TimeUtils.LIZ;
            if (TimeUtils.LIZIZ(28L, MuteStoreUtils.LIZJ(), TimeUtils.LIZ())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void showInnerPush() {
        final int iIntValue;
        int iLIZLLL;
        MuteVolumeObserverManager muteVolumeObserverManager = MuteVolumeObserverManager.a;
        Integer numLIZJ = MuteVolumeObserverManager.LIZJ();
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = -1;
        }
        if (C0HU0.LIZ) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MuteInnerPushManager_showInnerPush");
            Runnable runnable = new Runnable() { // from class: X.1Cuv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iIntValue2;
                    MuteInnerPushManager muteInnerPushManager = MuteInnerPushManager.INSTANCE;
                    int i = iIntValue;
                    MuteVolumeObserverManager muteVolumeObserverManager2 = MuteVolumeObserverManager.a;
                    Integer numLIZJ2 = MuteVolumeObserverManager.LIZJ();
                    if (numLIZJ2 != null) {
                        iIntValue2 = numLIZJ2.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    muteInnerPushManager.showInnerPush(i, iIntValue2);
                }
            };
            C2006507mm c2006507mm = (C2006507mm) MuteOpenDouyinConfigsSettings.LIZ.getValue();
            if (c2006507mm != null) {
                iLIZLLL = c2006507mm.LIZLLL();
            } else {
                iLIZLLL = 10;
            }
            transmitHandler.postDelayed(runnable, iLIZLLL * 1000);
        }
    }

    public final void logInnerPush(InnerPushMobParams innerPushMobParams) {
        Intrinsics.checkNotNullParameter(innerPushMobParams, "innerPushMobParams");
        IInnerPushService innerPushService = getInnerPushService();
        if (innerPushService != null) {
            innerPushService.logInnerPush(innerPushMobParams, null);
        }
    }

    public final boolean volumeChangeBeyondLimit(int i, int i2) {
        float fLIZJ;
        if (i > 0 && i2 >= 0) {
            double d = ((i - i2) * 1.0d) / i;
            C2006507mm c2006507mm = (C2006507mm) MuteOpenDouyinConfigsSettings.LIZ.getValue();
            if (c2006507mm != null) {
                fLIZJ = c2006507mm.LIZJ();
            } else {
                fLIZJ = 0.2f;
            }
            if (d >= fLIZJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void showInnerPush(int i, int i2) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        long j = MuteStoreUtils.LIZ.getLong("mute_guide_show_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zLIZ = MuteStoreUtils.LIZ();
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        Long lValueOf2 = Long.valueOf(j);
        Boolean boolValueOf = Boolean.valueOf(zLIZ);
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        Pair[] pairArr = new Pair[5];
        String str = "";
        if (boolValueOf == null || (string = boolValueOf.toString()) == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("has_set_mute", string);
        if (lValueOf2 == null || (string2 = lValueOf2.toString()) == null) {
            string2 = "";
        }
        pairArr[1] = TuplesKt.to("last_time", string2);
        if (lValueOf == null || (string3 = lValueOf.toString()) == null) {
            string3 = "";
        }
        pairArr[2] = TuplesKt.to("current_time", string3);
        if (numValueOf == null || (string4 = numValueOf.toString()) == null) {
            string4 = "";
        }
        pairArr[3] = TuplesKt.to("initial_volume", string4);
        if (numValueOf2 != null && (string5 = numValueOf2.toString()) != null) {
            str = string5;
        }
        pairArr[4] = TuplesKt.to("current_volume", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("event_trigger_mute_inner_push_tech", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.mute.mutebusiness.utils.MuteInnerPushLogger", "com.ss.android.ugc.aweme.mute.mutebusiness.utils.MuteInnerPushLogger", "logTriggerEvent", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "0");
        ALog.i("MuteInnerPushLogger", "user has trigger mute inner push");
        if (C2236151CXi.LIZ || C21546719Dy.LIZ) {
            return;
        }
        if (!volumeChangeBeyondLimit(i, i2)) {
            MuteInnerPushLogger.LIZ(MuteInnerPushLogger.UnsatisfiedReason.VOLUME_CHANGE_REASON);
            return;
        }
        if (shouldShowInnerPush()) {
            TrackerAttributionWrapper.LIZLLL("event_satisfied_mute_inner_push_tech", "com.ss.android.ugc.aweme.mute.mutebusiness.utils.MuteInnerPushLogger", "com.ss.android.ugc.aweme.mute.mutebusiness.utils.MuteInnerPushLogger", "logSatisfiedEvent", "()V", "0");
            ALog.i("MuteInnerPushLogger", "user satisfied mute inner push");
            if (C2249841Cux.b) {
                runPushTask();
                return;
            } else {
                postponePush = true;
                return;
            }
        }
        if (MuteStoreUtils.LIZ()) {
            MuteInnerPushLogger.LIZ(MuteInnerPushLogger.UnsatisfiedReason.MUTE_SET_REASON);
            return;
        }
        Lazy lazy = TimeUtils.LIZ;
        if (!TimeUtils.LIZIZ(28L, MuteStoreUtils.LIZJ(), TimeUtils.LIZ())) {
            MuteInnerPushLogger.LIZ(MuteInnerPushLogger.UnsatisfiedReason.NEW_USER_REASON);
        } else {
            if (isLastShowTimeInvalid()) {
                return;
            }
            MuteInnerPushLogger.LIZ(MuteInnerPushLogger.UnsatisfiedReason.FREQUENCY_REASON);
        }
    }
}
