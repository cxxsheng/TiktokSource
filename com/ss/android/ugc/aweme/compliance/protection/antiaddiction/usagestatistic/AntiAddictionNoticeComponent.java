package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic;

import X.C1293950jfS;
import X.C1316480kFn;
import X.C1316920kGV;
import X.C1316930kGW;
import X.C1317420kHJ;
import X.C1317500kHR;
import X.C1317600kHb;
import X.C1317940kI9;
import X.C1318880kJf;
import X.C214400lP;
import X.C2319031FjG;
import X.C932603dx;
import X.HandlerC1316150kFG;
import X.InterfaceC1277160jEN;
import X.RunnableC1317280kH5;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.AddictionHighRiskManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ContinuousTimeCalculator;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AntiAddictionNoticeExperimentHolder;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.core.UsageStatistic;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AntiAddictionNoticeComponent implements InterfaceC1277160jEN {
    public static final AntiAddictionNoticeComponent a;
    public static final AntiAddictionNoticeComponent$addAwemeChangeListenerTask$1 b;
    public static final MutableLiveData<RemindEvent> c;
    public static final AtomicReference<RemindEvent> d;
    public static final MutableLiveData<C932603dx> e;
    public static boolean f;
    public static final HandlerC1316150kFG g;
    public static UsageStatistic h;
    public static DisplayReminderManager i;
    public static final C1317600kHb j;
    public static long k;

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
        if (!f) {
            f = true;
            g.LJI();
        }
    }

    public static C1317500kHR LJFF() {
        UsageStatistic usageStatistic = h;
        usageStatistic.getClass();
        Platform.LIZ.getClass();
        return usageStatistic.LIZLLL(Platform.LIZLLL(5, System.currentTimeMillis()));
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        long backgroundValue;
        HandlerC1316150kFG handlerC1316150kFG = g;
        handlerC1316150kFG.getClass();
        UsageStatistic usageStatistic = h;
        if (usageStatistic.LIZLLL != null) {
            if (usageStatistic.LIZJ.isRunning()) {
                usageStatistic.LIZJ.stop();
            }
            usageStatistic.LJI();
        }
        AntiAddictionNoticeExperimentHolder.LIZ.getClass();
        if (AntiAddictionNoticeExperimentHolder.LIZ()) {
            backgroundValue = TimeUnit.SECONDS.toMillis(C214400lP.LIZ);
        } else {
            backgroundValue = ContinuousTimeCalculator.getBackgroundValue();
        }
        handlerC1316150kFG.sendEmptyMessageDelayed(1, backgroundValue);
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        k = System.currentTimeMillis();
        g.LJI();
        MutableLiveData<RemindEvent> mutableLiveData = c;
        RemindEvent value = mutableLiveData.getValue();
        if (value != null && C1317420kHJ.LIZ(value)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("清除失效的提醒事件 ");
            sb.append(value);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            mutableLiveData.postValue(null);
        }
    }

    public final void LIZIZ() {
        synchronized (this) {
            UsageStatistic usageStatistic = h;
            if (usageStatistic.LIZLLL != null) {
                usageStatistic.LJI();
                usageStatistic.LIZLLL = null;
                usageStatistic.LIZJ.reset();
            }
            a.getClass();
            LIZLLL(null);
            String strLIZJ = C1316930kGW.LIZJ();
            h = new UsageStatistic(strLIZJ, new UsageStatisticPersistence(strLIZJ));
            i = new DisplayReminderManager(C1316930kGW.LIZIZ(), strLIZJ, d, e, AFLambdaS386S0000000_28.get$arr$(45));
            if (!AppMonitor.INSTANCE.isAppBackground()) {
                h.LIZJ();
            }
        }
        C1293950jfS.LIZ("login", null, null, false);
    }

    static {
        AntiAddictionNoticeComponent antiAddictionNoticeComponent = new AntiAddictionNoticeComponent();
        a = antiAddictionNoticeComponent;
        IAccountUserService.IAccountUserChangeListener iAccountUserChangeListener = new IAccountUserService.IAccountUserChangeListener() { // from class: X.0kGX
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "AntiAddictionNoticeComponent";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                AntiAddictionNoticeComponent.a.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                AntiAddictionNoticeComponent.a.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                AntiAddictionNoticeComponent.a.LIZIZ();
            }
        };
        AntiAddictionNoticeComponent$addAwemeChangeListenerTask$1 antiAddictionNoticeComponent$addAwemeChangeListenerTask$1 = AntiAddictionNoticeComponent$addAwemeChangeListenerTask$1.a;
        b = antiAddictionNoticeComponent$addAwemeChangeListenerTask$1;
        c = new MutableLiveData<>();
        AtomicReference<RemindEvent> atomicReference = new AtomicReference<>();
        d = atomicReference;
        MutableLiveData<C932603dx> mutableLiveData = new MutableLiveData<>();
        e = mutableLiveData;
        AccountProxyService.userService().addUserChangeListener(iAccountUserChangeListener);
        if (!C2319031FjG.LJ() && !ABManager.getInstance().getBooleanValue(true, "anti_addiction_notice_opt_enable", 31744, false)) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AntiAddictionNoticeComponent_<clinit>");
            AsyncStackHandler.postAtFrontOfQueue(transmitHandler, antiAddictionNoticeComponent$addAwemeChangeListenerTask$1);
            transmitHandler.post(RunnableC1317280kH5.a);
        } else {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent.1
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                public final /* synthetic */ Worker.Result doWork() {
                    return LegoTask.CC.$default$doWork(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Condition getCondition() {
                    return LegoTask.CC.$default$getCondition(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ int getPriority() {
                    return LegoTask.CC.$default$getPriority(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ResourceType getResourceType() {
                    return LegoTask.CC.$default$getResourceType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ScheduleType getScheduleType() {
                    return LegoTask.CC.$default$getScheduleType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ int getState() {
                    return LegoTask.CC.$default$getState(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Worker getWorker() {
                    LegoComponent.CC.$default$getWorker(this);
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ String key() {
                    return getClass().getSimpleName();
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ ProcessType process() {
                    return ProcessType.MAIN;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ boolean serialExecute() {
                    return LegoTask.CC.$default$serialExecute(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context) {
                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler2, "AntiAddictionNoticeComponent$1_run");
                    AsyncStackHandler.postAtFrontOfQueue(transmitHandler2, AntiAddictionNoticeComponent.b);
                    transmitHandler2.post(new Runnable() { // from class: X.0kH6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AntiAddictionNoticeComponent.a.getClass();
                            C1317300kH7.LIZ.getClass();
                            C1317300kH7.LIZIZ.observeForever(new C1314460kCX(AFLambdaS386S0000000_28.get$arr$(44)));
                        }
                    });
                }
            });
            transaction.commit();
        }
        synchronized (antiAddictionNoticeComponent) {
            LIZLLL(null);
            String strLIZJ = C1316930kGW.LIZJ();
            h = new UsageStatistic(strLIZJ, new UsageStatisticPersistence(strLIZJ));
            i = new DisplayReminderManager(C1316930kGW.LIZIZ(), strLIZJ, atomicReference, mutableLiveData, AFLambdaS386S0000000_28.get$arr$(43));
            j = new C1317600kHb(strLIZJ);
        }
        HandlerC1316150kFG handlerC1316150kFG = new HandlerC1316150kFG();
        QmiHandler.setName2(handlerC1316150kFG, "AntiAddictionNoticeComponent_<clinit>_monitor");
        g = handlerC1316150kFG;
    }

    public static void LIZLLL(RemindEvent remindEvent) {
        c.postValue(remindEvent);
    }

    public static long LIZ(RemindEvent remindEvent) {
        Intrinsics.checkNotNullParameter(remindEvent, "remindEvent");
        DisplayReminderManager displayReminderManager = i;
        displayReminderManager.getClass();
        C1316480kFn c1316480kFn = (C1316480kFn) displayReminderManager.LJJII.getValue();
        c1316480kFn.getClass();
        long jLIZ = c1316480kFn.LIZIZ.LIZ(remindEvent);
        if (jLIZ > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("启动避让 时间：");
            sb.append(jLIZ);
            sb.append(" 毫秒");
            C1318880kJf.LIZ(StringBuilderCache.release(sb));
            return jLIZ;
        }
        long jLIZIZ = c1316480kFn.LIZJ.LIZIZ(remindEvent);
        if (jLIZIZ > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("提醒间避让 时间：");
            sb2.append(jLIZIZ);
            sb2.append(" 毫秒");
            C1318880kJf.LIZ(StringBuilderCache.release(sb2));
            return jLIZIZ;
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(int r16) {
        /*
            com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform r0 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform.LIZ
            r0.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            r1 = 5
            kotlin.ranges.LongRange r0 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform.LIZLLL(r1, r2)
            java.lang.String r4 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.RemindIdentifierUtilsKt.LIZIZ(r0)
            X.0kHs r3 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.RemindIdentifierUtilsKt.LIZLLL(r0)
            r7 = r16
            if (r7 == 0) goto L29
            r0 = 16
            if (r7 == r0) goto L52
            r0 = 2
            if (r7 == r0) goto L52
            r0 = 3
            if (r7 == r0) goto L33
            r0 = 4
            if (r7 == r0) goto L52
            if (r7 == r1) goto L52
        L29:
            r1 = 0
        L2a:
            java.util.concurrent.atomic.AtomicReference<com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent> r0 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent.d
            r0.set(r1)
            LIZLLL(r1)
            return
        L33:
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MINUTES
            r0 = 3
            long r11 = r2.toMillis(r0)
            java.lang.String r5 = r3.LIZ
            java.lang.String r6 = r3.LIZIZ
            com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent r1 = new com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent
            r2 = 0
            r15 = 0
            java.lang.String r13 = ""
            r7 = 3
            r8 = 4
            r14 = -1
            java.util.Map r16 = kotlin.collections.MapsKt.emptyMap()
            r9 = r2
            r1.<init>(r2, r4, r5, r6, r7, r8, r9, r11, r13, r14, r15, r16)
            goto L2a
        L52:
            java.lang.String r5 = r3.LIZ
            java.lang.String r6 = r3.LIZIZ
            com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent r1 = new com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent
            r2 = 0
            r15 = 0
            java.lang.String r13 = ""
            r8 = 4
            r14 = -1
            java.util.Map r16 = kotlin.collections.MapsKt.emptyMap()
            r9 = r2
            r11 = r2
            r1.<init>(r2, r4, r5, r6, r7, r8, r9, r11, r13, r14, r15, r16)
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent.LJ(int):void");
    }

    public static void LIZJ(boolean z) {
        DisplayReminderManager displayReminderManager = i;
        ((LinkedHashMap) ((C1316920kGV) displayReminderManager.LJ.getValue()).LIZIZ).clear();
        C1317940kI9 c1317940kI9 = (C1317940kI9) displayReminderManager.LJFF.getValue();
        c1317940kI9.LIZIZ = null;
        c1317940kI9.LIZJ.set(5);
        c1317940kI9.LIZLLL = 0L;
        MutableLiveData<RemindEvent> mutableLiveData = c;
        RemindEvent value = mutableLiveData.getValue();
        if (value != null && (value.LJIIIZ() == 5 || value.LJIIIZ() == 16 || value.LJIIIZ() == 4 || value.LJIIIZ() == 2)) {
            LIZLLL(null);
        }
        if (((AddictionHighRiskManager) i.LJJIIJ.getValue()).LIZJ(z)) {
            EventBusWrapper.post(new Object() { // from class: X.0hm2
            });
            RemindEvent value2 = mutableLiveData.getValue();
            if (value2 != null && value2.LJIIIZ() == 3) {
                LIZLLL(null);
            }
            C1317600kHb c1317600kHb = j;
            RemindEvent remindEventLIZLLL = c1317600kHb.LIZLLL();
            if (remindEventLIZLLL != null && remindEventLIZLLL.LJIIIZ() == 3) {
                c1317600kHb.LJIIL(null);
            }
        }
    }
}
