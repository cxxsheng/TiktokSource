package com.ss.android.ugc.aweme.im.sdk.notification.vibrate;

import X.C20456814uR;
import X.C20456914uS;
import X.C20464314ve;
import X.C2246801Cq3;
import X.C559490LqC;
import X.InterfaceC20464414vf;
import Y.ACallableS428S0100000_41;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushOrVibrateExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImVibrateConditionExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class VibrateManager {
    public static long LIZJ;
    public static final int LIZ = ((Number) ImMsgVibrateSetting.LIZLLL.getValue()).intValue();
    public static final int LIZIZ = ((Number) ImMsgVibrateSetting.LJ.getValue()).intValue();
    public static final C20464314ve LIZLLL = new InterfaceC20464414vf() { // from class: X.14ve
        @Override // X.InterfaceC20464414vf
        public final boolean LIZ(C20456914uS params) {
            Intrinsics.checkNotNullParameter(params, "params");
            return !NotificationManager.LIZ().LJJJJL();
        }
    };
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(419));

    public static void LIZJ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!list.isEmpty()) {
            Message message = (Message) list.get(0);
            if (LIZ(Boolean.valueOf(C20456814uR.LIZIZ(message))) && ImVibrateConditionExperiment.LIZ() != 4) {
                C2246801Cq3.LJJ(message, new ALambdaS925S0100000_41(message, 62), null, Boolean.TRUE, null, 16);
            } else {
                IMLog iMLog = IMLog.LIZ;
            }
        }
    }

    public static boolean LIZ(Boolean bool) {
        if (((Number) ImPushOrVibrateExperiment.LIZ.getValue()).intValue() != 1 || ((Intrinsics.areEqual(bool, Boolean.TRUE) && ImVibrateConditionExperiment.LIZ() > 1) || AppMonitor.INSTANCE.isAppBackground() || ComplianceServiceProvider.teenModeService().isTeenModeON() || ComplianceServiceProvider.businessService().isGuestMode() || AudioUtils.getRingerMode(AppContextManager.INSTANCE.getApplicationContext()) == 0 || IMInternalService.createIIMInternalServicebyMonsterPlugin(false).isImReduction())) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(Message message) {
        Boolean boolValueOf;
        if (message != null) {
            boolValueOf = Boolean.valueOf(C20456814uR.LIZIZ(message));
        } else {
            boolValueOf = null;
        }
        if (LIZ(boolValueOf) && ImVibrateConditionExperiment.LIZ() != 1 && ImVibrateConditionExperiment.LIZ() != 2) {
            try {
                if (AppMonitor.INSTANCE.getCurrentActivity() != null) {
                    LIZIZ(new C20456914uS(5, message));
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.vib.vib1", "viboncwpus", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("vibrateOnceWithPush ");
                sb.append(e);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return;
            }
        }
        IMLog iMLog = IMLog.LIZ;
    }

    public static void LIZIZ(C20456914uS params) {
        Intrinsics.checkNotNullParameter(params, "params");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZJ < LIZIZ) {
            return;
        }
        Iterator it = ((List) LJ.getValue()).iterator();
        while (it.hasNext()) {
            if (((InterfaceC20464414vf) it.next()).LIZ(params)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("intercept vibrate true, scene: ");
                sb.append(params.LIZ);
                sb.append(", setting: ");
                LIZLLL.getClass();
                sb.append(NotificationManager.LIZ().LJJJJL());
                sb.append(' ');
                IMLog.LIZ(StringBuilderCache.release(sb));
                return;
            }
        }
        LIZJ = jCurrentTimeMillis;
        AhaUtil.Companion.getClass();
        C559490LqC c559490LqCVibrate = Hardware.LIZ.vibrate();
        long j = LIZ;
        c559490LqCVibrate.getClass();
        C559490LqC.LIZIZ(j);
        ImTask.callInBackground("VibrateManager_doVibrate", new ACallableS428S0100000_41(params, 8));
    }
}
