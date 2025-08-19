package com.ss.android.ugc.aweme.task.commontask.videotask.impl;

import X.C1102390egU;
import X.C1102400egV;
import X.C1103550eiM;
import X.C1103580eiP;
import X.C1103720eid;
import X.C1103740eif;
import X.C1103750eig;
import X.C1103770eii;
import X.C1103840eip;
import X.C1103890eiu;
import X.C1103900eiv;
import X.C1103920eix;
import X.C1104030ej8;
import X.C1104600ek3;
import X.C1108170epo;
import X.InterfaceC1102410egW;
import X.InterfaceC1102460egb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerComponent;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.reward.TaskSubmitter;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.vivo.push.BuildConfig;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class VideoTaskHelper {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(503));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(BuildConfig.VERSION_CODE));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(505));

    public final CountDownTimerComponent LIZ() {
        return (CountDownTimerComponent) this.LIZ.getValue();
    }

    public final TaskSubmitter LIZIZ() {
        return (TaskSubmitter) this.LIZIZ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x027b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final X.InterfaceC1102410egW r25) {
        /*
            Method dump skipped, instructions count: 1886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskHelper.LIZJ(X.0egW):void");
    }

    public final void LJFF(InterfaceC1102410egW interfaceC1102410egW, C1104600ek3 c1104600ek3) {
        String strLIZIZ;
        C1103740eif c1103740eifLIZ;
        C1103750eig c1103750eigLIZ;
        C1108170epo c1108170epoLIZJ;
        C1103770eii c1103770eiiLIZIZ;
        if (!c1104600ek3.LIZ.isEmpty()) {
            C1104030ej8 c1104030ej8 = LIZ().LIZ;
            if (c1104030ej8 != null && (c1108170epoLIZJ = c1104030ej8.LIZJ()) != null && (c1103770eiiLIZIZ = c1108170epoLIZJ.LIZIZ()) != null) {
                c1103770eiiLIZIZ.LIZJ(c1104600ek3.LIZ.get(0));
            }
        } else {
            ALog.e("VideoTaskHelper", "the resp schema less than 0, error");
        }
        C1103720eid c1103720eidLJIJI = interfaceC1102410egW.LIZLLL().LJIJI();
        if (c1103720eidLJIJI != null && (c1103740eifLIZ = c1103720eidLJIJI.LIZ()) != null && (c1103750eigLIZ = c1103740eifLIZ.LIZ()) != null) {
            strLIZIZ = c1103750eigLIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS201S1100000_25 aLambdaS201S1100000_25 = new ALambdaS201S1100000_25(strLIZIZ, c1104600ek3, 12);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS201S1100000_25);
        VideoTaskCacheImpl.LIZ.getClass();
        VideoTaskCacheImpl.LJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, java.lang.Boolean] */
    public final void LIZLLL(C1103920eix taskBean, C1103550eiM videoTaskData, Function1<? super ITask, Unit> function1, Function0<Unit> function0, long j) {
        long jLongValue;
        C1103580eiP c1103580eiP;
        Long lLIZJ;
        Intrinsics.checkNotNullParameter(taskBean, "taskBean");
        Intrinsics.checkNotNullParameter(videoTaskData, "videoTaskData");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        ((Boolean) callScope.getCallResult().value).booleanValue();
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(taskBean.LIZLLL());
        sb.append('_');
        sb.append(taskBean.LJI());
        ITask iTaskLJIIZILJ = iTaskServiceLJJII.LJIIZILJ(StringBuilderCache.release(sb));
        String str = "";
        if (iTaskLJIIZILJ != null && (iTaskLJIIZILJ instanceof InterfaceC1102410egW)) {
            if (function1 != null) {
                function1.invoke(iTaskLJIIZILJ);
            }
            String strLIZLLL = taskBean.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            String strLJI = taskBean.LJI();
            if (strLJI == null) {
                strLJI = "";
            }
            String strLJIIIZ = taskBean.LJIIIZ();
            if (strLJIIIZ != null) {
                str = strLJIIIZ;
            }
            C1103890eiu.LJFF(new C1103900eiv(strLIZLLL, strLJI, str, false), "task_repeat");
            InterfaceC1102410egW interfaceC1102410egW = (InterfaceC1102410egW) iTaskLJIIZILJ;
            String strLJIILLIIL = interfaceC1102410egW.LIZLLL().LJIILLIIL();
            Map<String, C1102390egU> map = C1102400egV.LIZ;
            if (strLJIILLIIL == null) {
                strLJIILLIIL = "exclude";
            }
            InterfaceC1102460egb interfaceC1102460egbLIZ = C1102400egV.LIZ(strLJIILLIIL);
            if (interfaceC1102460egbLIZ != null) {
                interfaceC1102460egbLIZ.LIZ(interfaceC1102410egW);
            }
            ALog.i("VideoTaskHelper", "has existed a video task, reuse it");
            return;
        }
        Long lLJ = videoTaskData.LJ();
        if (lLJ != null) {
            jLongValue = lLJ.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue > SpecActUtilImpl.LIZIZ().getServerTime() && (lLIZJ = videoTaskData.LIZJ()) != null && lLIZJ.longValue() > 0) {
            c1103580eiP = new C1103580eiP(taskBean, videoTaskData, 1000 * SpecActUtilImpl.LIZIZ().getServerTime(), 4);
            if (j != -1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("set leftTimeUtilFinishMs:");
                sb2.append(j);
                ALog.i("VideoTaskHelper", StringBuilderCache.release(sb2));
                c1103580eiP.LJII = j;
            }
            if (function1 != null) {
                function1.invoke(c1103580eiP);
            }
            ALog.i("VideoTaskHelper", "create a new task");
            C1103890eiu.LJI(C1103890eiu.LIZLLL(c1103580eiP));
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("the task end time ms ");
            sb3.append(videoTaskData.LJ());
            sb3.append(" < current time ");
            sb3.append(SpecActUtilImpl.LIZIZ().getServerTime());
            ALog.i("VideoTaskHelper", StringBuilderCache.release(sb3));
            if (function0 != null) {
                function0.invoke();
            }
            String strLIZLLL2 = taskBean.LIZLLL();
            if (strLIZLLL2 == null) {
                strLIZLLL2 = "";
            }
            String strLJI2 = taskBean.LJI();
            if (strLJI2 == null) {
                strLJI2 = "";
            }
            String strLJIIIZ2 = taskBean.LJIIIZ();
            if (strLJIIIZ2 != null) {
                str = strLJIIIZ2;
            }
            C1103890eiu.LJFF(new C1103900eiv(strLIZLLL2, strLJI2, str, false), "params_error");
            c1103580eiP = null;
        }
        LIZJ(c1103580eiP);
        EventBusWrapper.post(new C1103840eip(taskBean.LJIIIZ()));
    }
}
