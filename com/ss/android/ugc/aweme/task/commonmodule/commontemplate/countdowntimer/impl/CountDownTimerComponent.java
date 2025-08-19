package com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl;

import X.C1102160eg7;
import X.C1103580eiP;
import X.C1103700eib;
import X.C1103770eii;
import X.C1103890eiu;
import X.C1103900eiv;
import X.C1103920eix;
import X.C1103940eiz;
import X.C1104030ej8;
import X.C1108180epp;
import X.InterfaceC1102140eg5;
import X.InterfaceC1102150eg6;
import X.InterfaceC1103710eic;
import X.InterfaceC784100Uib;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.task.commonmodule.basicmodule.impl.CountDownTimerV2;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CountDownTimerComponent implements InterfaceC784100Uib {
    public static final /* synthetic */ int LJIIJ = 0;
    public C1104030ej8 LIZ;
    public ITask LIZIZ;
    public long LIZJ;
    public CountDownTimerV2 LIZLLL;
    public long LJ;
    public long LJFF = 500;
    public InterfaceC1103710eic LJI;
    public Function1<? super String, Boolean> LJII;
    public InterfaceC1102150eg6 LJIIIIZZ;
    public InterfaceC1102140eg5 LJIIIZ;

    public final void LIZJ() {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 331);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerComponent r10) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerComponent.LIZIZ(com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerComponent):void");
    }

    @Override // X.InterfaceC784100Uib
    public final void LIZ(ITask.State originState, ITask.State destState) {
        C1103580eiP c1103580eiP;
        int i;
        String strLIZLLL;
        int iLIZIZ;
        C1108180epp c1108180eppLJFF;
        C1103770eii c1103770eiiLIZ;
        String str;
        C1103920eix c1103920eixLJII;
        String strLJI;
        C1103920eix c1103920eixLJII2;
        Intrinsics.checkNotNullParameter(originState, "originState");
        Intrinsics.checkNotNullParameter(destState, "destState");
        C1103580eiP c1103580eiP2 = null;
        switch (C1102160eg7.LIZ[destState.ordinal()]) {
            case 1:
                if (originState == ITask.State.START) {
                    CountDownTimerV2 countDownTimerV2 = this.LIZLLL;
                    if (countDownTimerV2 != null) {
                        countDownTimerV2.LJ();
                    }
                } else if (originState == ITask.State.PAUSE) {
                    CountDownTimerV2 countDownTimerV22 = this.LIZLLL;
                    if (countDownTimerV22 != null) {
                        countDownTimerV22.LJ();
                    }
                    CountDownTimerV2 countDownTimerV23 = this.LIZLLL;
                    if (countDownTimerV23 != null) {
                        countDownTimerV23.LIZJ();
                    }
                }
                InterfaceC1103710eic interfaceC1103710eic = this.LJI;
                if (interfaceC1103710eic != null) {
                    interfaceC1103710eic.LJ();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("timer start, ");
                sb.append(originState);
                ALog.i("CountDownTimerComponent2", StringBuilderCache.release(sb));
                break;
            case 2:
                CountDownTimerV2 countDownTimerV24 = this.LIZLLL;
                if (countDownTimerV24 != null) {
                    countDownTimerV24.LIZIZ();
                }
                InterfaceC1103710eic interfaceC1103710eic2 = this.LJI;
                if (interfaceC1103710eic2 != null) {
                    interfaceC1103710eic2.onPause();
                    break;
                }
                break;
            case 3:
                CountDownTimerV2 countDownTimerV25 = this.LIZLLL;
                if (countDownTimerV25 != null) {
                    countDownTimerV25.LJFF();
                }
                this.LIZLLL = null;
                ALog.i("CountDownTimerComponent2", "task stop, stop timer");
                break;
            case 4:
                CountDownTimerV2 countDownTimerV26 = this.LIZLLL;
                if (countDownTimerV26 != null) {
                    countDownTimerV26.LJFF();
                }
                this.LIZLLL = new CountDownTimerV2(new C1103700eib(this), this.LIZJ, this.LJFF);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("task start, init timer：");
                sb2.append(this.LIZJ);
                ALog.i("CountDownTimerComponent2", StringBuilderCache.release(sb2));
                long j = this.LIZJ;
                InterfaceC1103710eic interfaceC1103710eic3 = this.LJI;
                if (interfaceC1103710eic3 != null) {
                    interfaceC1103710eic3.LJIIL(j, this.LJ);
                    break;
                }
                break;
            case 5:
                ITask iTask = this.LIZIZ;
                if (iTask instanceof C1103580eiP) {
                    c1103580eiP = (C1103580eiP) iTask;
                } else {
                    c1103580eiP = null;
                }
                C1103900eiv bean = C1103890eiu.LIZLLL(c1103580eiP);
                ITask iTask2 = this.LIZIZ;
                if (iTask2 instanceof C1103580eiP) {
                    c1103580eiP2 = (C1103580eiP) iTask2;
                }
                if (c1103580eiP2 == null) {
                    i = -1;
                } else if (c1103580eiP2.LJ <= 0) {
                    i = 0;
                } else {
                    long serverTime = SpecActUtilImpl.LIZIZ().getServerTime() * 1000;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(new Date(serverTime));
                    int maximum = calendar.get(6);
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTime(new Date(c1103580eiP2.LJ));
                    int i2 = calendar2.get(6);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getFinishDayInterval startDay:");
                    sb3.append(i2);
                    sb3.append(",today:");
                    sb3.append(maximum);
                    ALog.i("TaskSystemMonitor", StringBuilderCache.release(sb3));
                    if (maximum < i2) {
                        maximum += calendar.getMaximum(6);
                    }
                    i = maximum - i2;
                }
                Intrinsics.checkNotNullParameter(bean, "bean");
                ALog.i("TaskSystemMonitor", "on taskFinishSuccess:" + bean + ",cost_day:" + i);
                HashMap mapLIZJ = C1103890eiu.LIZJ(bean);
                mapLIZJ.put("use_day", String.valueOf(i));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_task_monitor_finish", mapLIZJ, "com.ss.android.ugc.aweme.task.utils.TaskSystemMonitor", "com.ss.android.ugc.aweme.task.utils.TaskSystemMonitor$Companion", "taskFinishSuccess", "(Lcom/ss/android/ugc/aweme/task/core/model/ReportBean;I)V", "0");
                ITask iTask3 = this.LIZIZ;
                String str2 = "";
                if (iTask3 == null || (c1103920eixLJII2 = iTask3.LJII()) == null || (strLIZLLL = c1103920eixLJII2.LIZLLL()) == null) {
                    strLIZLLL = "";
                }
                ITask iTask4 = this.LIZIZ;
                if (iTask4 != null && (c1103920eixLJII = iTask4.LJII()) != null && (strLJI = c1103920eixLJII.LJI()) != null) {
                    str2 = strLJI;
                }
                String strLIZ = C1103940eiz.LIZ(this.LIZIZ);
                if (Intrinsics.areEqual(C1103940eiz.LIZ(this.LIZIZ), "finished")) {
                    iLIZIZ = 1;
                } else {
                    C1104030ej8 c1104030ej8 = this.LIZ;
                    if (c1104030ej8 != null && (c1108180eppLJFF = c1104030ej8.LJFF()) != null && (c1103770eiiLIZ = c1108180eppLJFF.LIZ()) != null) {
                        iLIZIZ = c1103770eiiLIZ.LIZIZ();
                    } else {
                        iLIZIZ = 0;
                    }
                }
                InterfaceC1103710eic interfaceC1103710eic4 = this.LJI;
                if (interfaceC1103710eic4 != null && interfaceC1103710eic4.isFold()) {
                    str = "fold";
                } else {
                    str = "open";
                }
                C1103940eiz.LIZJ(iLIZIZ, 2, strLIZLLL, str2, strLIZ, str);
                EventBusWrapper.unregister(this);
                break;
            case 6:
            case 7:
                ALog.i("CountDownTimerComponent2", "change to SUBMITTED or ERROR");
                ITask iTask5 = this.LIZIZ;
                if (iTask5 != null) {
                    ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
                    if (iTaskServiceLJJII != null) {
                        iTaskServiceLJJII.LJIJI(iTask5, this);
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("task not null, lifecycle is ");
                    sb4.append(iTask5.LIZ());
                    ALog.i("CountDownTimerComponent2", StringBuilderCache.release(sb4));
                    if (iTask5.LIZ() == ITask.Lifecycle.EXPIRED) {
                        LIZJ();
                        CountDownTimerV2 countDownTimerV27 = this.LIZLLL;
                        if (countDownTimerV27 != null) {
                            countDownTimerV27.LJFF();
                        }
                        this.LIZ = null;
                        InterfaceC1103710eic interfaceC1103710eic5 = this.LJI;
                        if (interfaceC1103710eic5 != null) {
                            interfaceC1103710eic5.LJIIIIZZ(null);
                        }
                        this.LIZLLL = null;
                        this.LIZIZ = null;
                        InterfaceC1103710eic interfaceC1103710eic6 = this.LJI;
                        if (interfaceC1103710eic6 != null) {
                            interfaceC1103710eic6.LJIIJ(null);
                        }
                    }
                }
                EventBusWrapper.unregister(this);
                break;
        }
    }
}
