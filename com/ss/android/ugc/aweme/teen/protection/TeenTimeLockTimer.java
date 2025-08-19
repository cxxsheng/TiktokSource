package com.ss.android.ugc.aweme.teen.protection;

import X.C1256010igG;
import X.C1314790kD4;
import X.InterfaceC1277160jEN;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchOptExp;
import com.ss.android.ugc.aweme.teen.protection.TeenTimeLockTimer;
import com.ss.android.ugc.aweme.teen.protection.TeenTimeManager;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class TeenTimeLockTimer implements InterfaceC1277160jEN, CountDownTimer.CountDownTimerListener {
    public static CountDownTimer b;
    public static C1314790kD4 c;
    public static final TeenTimeLockTimer a = new TeenTimeLockTimer();
    public static boolean d = true;
    public static boolean e = true;
    public static final HashSet<InterfaceC1277160jEN> f = new HashSet<>();

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    static {
        ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(ComplianceServiceProvider.teenModeService(), new TeenModeStatusListener() { // from class: X.0kD2
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z) {
                if (z) {
                    if (TeenModeServiceProxy.INSTANCE.isTerminalTeen()) {
                        return;
                    }
                    ALog.i("TeenTimeLock", "on receive teen mode status open, start count down timer");
                    TeenTimeLockTimer.a.LIZJ(1);
                    TeenTimeLockTimer.LIZLLL();
                    return;
                }
                ALog.i("TeenTimeLock", "on receive teen mode status close, cancel count down timer");
                TeenTimeLockTimer.a.LIZ();
                ALog.i("TeenTimeLock", "cancelResetTimer");
                C1314790kD4 c1314790kD4 = TeenTimeLockTimer.c;
                if (c1314790kD4 != null) {
                    CountDownTimer countDownTimer = c1314790kD4.a;
                    if (countDownTimer != null) {
                        countDownTimer.cancel();
                    }
                    c1314790kD4.a = null;
                }
                TeenTimeLockTimer.c = null;
                C1256010igG.LIZIZ(2);
                TeenTimeManager.LJIJ(TeenTimeManager.LJI(), true);
                ALog.i("TeenTimeLock", "clear curfew state");
                Keva.getRepo("teen_only_time_lock_repo").storeLong("last_release_curfew", 0L);
            }
        }, false, 2, null);
    }

    public static void LIZLLL() {
        ALog.i("TeenTimeLock", "startResetTimer");
        ALog.i("TeenTimeLock", "cancelResetTimer");
        C1314790kD4 c1314790kD4 = c;
        if (c1314790kD4 != null) {
            CountDownTimer countDownTimer = c1314790kD4.a;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            c1314790kD4.a = null;
        }
        c = null;
        if (TeenModeServiceProxy.INSTANCE.isTerminalTeen()) {
            return;
        }
        C1314790kD4 c1314790kD42 = new C1314790kD4();
        c1314790kD42.LIZ();
        c = c1314790kD42;
    }

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel count down timer, time left: ");
        sb.append(TeenTimeManager.LJFF());
        ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
        CountDownTimer countDownTimerLIZIZ = LIZIZ(false);
        if (countDownTimerLIZIZ == null) {
            return;
        }
        countDownTimerLIZIZ.cancel();
        b = null;
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        if (e) {
            LIZLLL();
        }
        e = false;
        ALog.i("TeenTimeLock", "onAppEnterForeground, start count down timer");
        LIZJ(3);
        TeenColdLaunchOptExp.INSTANCE.LIZ(AFLambdaS326S0000000_28.get$arr$(613));
        Iterator<InterfaceC1277160jEN> it = f.iterator();
        while (it.hasNext()) {
            it.next().onAppEnterForeground();
        }
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onFinish() {
        CountDownTimer countDownTimer = b;
        if (countDownTimer != null) {
            countDownTimer.setCountDownTimerListener(null);
        }
        b = null;
        long jLJFF = TeenTimeManager.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count down timer onFinish, left time: ");
        sb.append(jLJFF);
        ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
        if (jLJFF > 2000) {
            ALog.i("TeenTimeLock", "left time error, need restart timer");
            LIZJ(null);
        } else {
            TeenTimeManager.LIZ(jLJFF);
        }
    }

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
        e = false;
        ALog.i("TeenTimeLock", "onMainActivityResumed, start count down timer");
        LIZJ(3);
        if (d) {
            d = false;
            TeenColdLaunchOptExp.INSTANCE.LIZ(AFLambdaS326S0000000_28.get$arr$(614));
        }
        Iterator<InterfaceC1277160jEN> it = f.iterator();
        while (it.hasNext()) {
            it.next().onMainActivityResumed();
        }
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        e = true;
        ALog.i("TeenTimeLock", "onAppEnterBackGround, pause count down timer");
        CountDownTimer countDownTimerLIZIZ = LIZIZ(false);
        if (countDownTimerLIZIZ == null) {
            ALog.i("TeenTimeLock", "get count down timer null");
        } else if (countDownTimerLIZIZ.isRunning()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pause count down timer, time left: ");
            sb.append(TeenTimeManager.LJFF());
            ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
            countDownTimerLIZIZ.pause();
        }
        C1256010igG.LIZIZ(4);
        TeenTimeManager.LJIJ(TeenTimeManager.LJI(), true);
        Iterator<InterfaceC1277160jEN> it = f.iterator();
        while (it.hasNext()) {
            it.next().onAppEnterBackGround();
        }
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        TeenTimeManager.LIZ(2000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.util.CountDownTimer LIZIZ(boolean r18) {
        /*
            r17 = this;
            com.ss.android.ugc.aweme.util.CountDownTimer r0 = com.ss.android.ugc.aweme.teen.protection.TeenTimeLockTimer.b
            r1 = 1
            r5 = 0
            if (r0 == 0) goto L16
            boolean r0 = r0.isFinished()
            if (r0 == r1) goto L16
            com.ss.android.ugc.aweme.util.CountDownTimer r0 = com.ss.android.ugc.aweme.teen.protection.TeenTimeLockTimer.b
            if (r0 == 0) goto L92
            boolean r0 = r0.isCancelled()
            if (r0 != r1) goto L92
        L16:
            com.ss.android.ugc.aweme.util.CountDownTimer r1 = com.ss.android.ugc.aweme.teen.protection.TeenTimeLockTimer.b
            r0 = 0
            if (r1 == 0) goto L1e
            r1.setCountDownTimerListener(r0)
        L1e:
            com.ss.android.ugc.aweme.teen.protection.TeenTimeLockTimer.b = r0
            if (r18 == 0) goto L92
            long r12 = com.ss.android.ugc.aweme.teen.protection.TeenTimeManager.LJFF()
            r14 = 2000(0x7d0, double:9.88E-321)
            int r0 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            r10 = r17
            if (r0 > 0) goto L99
            java.lang.String r0 = "teen_only_time_lock_repo"
            com.bytedance.keva.Keva r3 = com.bytedance.keva.Keva.getRepo(r0)
            java.lang.String r2 = "last_sync_time"
            r0 = 0
            long r8 = r3.getLong(r2, r0)
            long r3 = com.ss.android.ugc.aweme.teen.protection.TeenTimeManager.LIZJ()
            long r6 = r3 - r8
            r1 = 86400000(0x5265c00, double:4.2687272E-316)
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 >= 0) goto L70
            java.util.TimeZone r0 = com.ss.android.ugc.aweme.teen.protection.TeenTimeManager.LJIIJJI()
            java.util.Calendar r2 = java.util.Calendar.getInstance(r0)
            r2.setTimeInMillis(r3)
            r1 = 11
            r0 = 6
            r2.set(r1, r0)
            r0 = 12
            r2.set(r0, r5)
            r0 = 13
            r2.set(r0, r5)
            long r1 = r2.getTimeInMillis()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L95
            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r0 >= 0) goto L95
        L70:
            java.lang.String r1 = "TeenTimeLock"
            java.lang.String r0 = "is new day, reset use time"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            r1 = 0
            r3 = 0
            r0 = 9
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r6 = 6
            r4 = r3
            com.ss.android.ugc.aweme.teen.protection.TeenTimeManager.LJIILL(r1, r3, r4, r5, r6)
            com.ss.android.ugc.aweme.util.CountDownTimer r5 = new com.ss.android.ugc.aweme.util.CountDownTimer
            long r6 = com.ss.android.ugc.aweme.teen.protection.TeenTimeManager.LJIIIZ()
            r8 = 2000(0x7d0, double:9.88E-321)
            r5.<init>(r6, r8, r10)
            com.ss.android.ugc.aweme.teen.protection.TeenTimeLockTimer.b = r5
        L92:
            com.ss.android.ugc.aweme.util.CountDownTimer r0 = com.ss.android.ugc.aweme.teen.protection.TeenTimeLockTimer.b
            return r0
        L95:
            com.ss.android.ugc.aweme.teen.protection.TeenTimeManager.LIZ(r12)
            goto L92
        L99:
            com.ss.android.ugc.aweme.util.CountDownTimer r11 = new com.ss.android.ugc.aweme.util.CountDownTimer
            r16 = r10
            r11.<init>(r12, r14, r16)
            com.ss.android.ugc.aweme.teen.protection.TeenTimeLockTimer.b = r11
            goto L92
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.protection.TeenTimeLockTimer.LIZIZ(boolean):com.ss.android.ugc.aweme.util.CountDownTimer");
    }

    public final void LIZJ(Integer num) {
        if (e) {
            ALog.i("TeenTimeLock", "app is in background, cannot start count down timer");
            return;
        }
        if (TeenModeServiceProxy.INSTANCE.isTerminalTeen()) {
            return;
        }
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            ALog.i("TeenTimeLock", "teen mode is close, cannot start count down timer");
            return;
        }
        CountDownTimer countDownTimerLIZIZ = LIZIZ(true);
        if (countDownTimerLIZIZ == null) {
            ALog.i("TeenTimeLock", "get count down timer null");
            return;
        }
        if (countDownTimerLIZIZ.isRunning() && !countDownTimerLIZIZ.isPaused()) {
            ALog.i("TeenTimeLock", "count down timer is running, do nothing");
            return;
        }
        if (countDownTimerLIZIZ.isPaused()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("count down timer is paused, resume timer, time left: ");
            sb.append(TeenTimeManager.LJFF());
            sb.append(", trigger time: 2000");
            ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
            countDownTimerLIZIZ.resume();
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start count down timer, time left: ");
            sb2.append(TeenTimeManager.LJFF());
            sb2.append(", trigger time: 2000");
            ALog.i("TeenTimeLock", StringBuilderCache.release(sb2));
            countDownTimerLIZIZ.start();
        }
        if (num != null) {
            C1256010igG.LIZIZ(num.intValue());
        }
    }
}
