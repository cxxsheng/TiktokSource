package com.ss.android.ugc.pendant.atom.impl.task;

import X.C1101940efl;
import X.C1102220egD;
import X.C1102260egH;
import X.C1103100ehd;
import X.C1103110ehe;
import X.C1103120ehf;
import X.C1103550eiM;
import X.C1103920eix;
import X.C1104520ejv;
import X.C319980CZl;
import X.InterfaceC1102240egF;
import Y.AObjectS316S0100000_25;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskParser;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.pendant.atom.baseapi.ICountDownTaskBaseService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS153S1200000_25;
import kotlin.jvm.internal.ALambdaS248S0300000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CountDownTaskBaseServiceImpl implements ICountDownTaskBaseService {
    public static volatile CountDownTaskBaseServiceImpl LIZJ;
    public final HashMap<String, PendantTaskTrigger> LIZ = new HashMap<>();
    public final HashMap<String, InterfaceC1102240egF> LIZIZ = new HashMap<>();

    public static CountDownTaskBaseServiceImpl LJ() {
        if (LIZJ == null) {
            synchronized (CountDownTaskBaseServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new CountDownTaskBaseServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    public static ICountDownTaskBaseService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICountDownTaskBaseService.class, false);
        if (serviceFromMap != null) {
            return (ICountDownTaskBaseService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.pendant.atom.baseapi.ICountDownTaskBaseService
    public final void LIZ(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        PendantTaskTrigger pendantTaskTrigger = this.LIZ.get(task.getTaskKey());
        if (pendantTaskTrigger != null) {
            pendantTaskTrigger.changeCanCount(true);
        }
    }

    @Override // com.ss.android.ugc.pendant.atom.baseapi.ICountDownTaskBaseService
    public final void LIZIZ(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        PendantTaskTrigger pendantTaskTrigger = this.LIZ.get(task.getTaskKey());
        if (pendantTaskTrigger != null) {
            pendantTaskTrigger.changeCanCount(false);
        }
    }

    @Override // com.ss.android.ugc.pendant.atom.baseapi.ICountDownTaskBaseService
    public final void LIZJ(C1103100ehd bean, C1102260egH taskListener, AObjectS316S0100000_25 createCallback) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        Intrinsics.checkNotNullParameter(createCallback, "createCallback");
        String strLJIILIIL = bean.LJIILIIL();
        if (strLJIILIIL == null) {
            strLJIILIIL = String.valueOf(System.currentTimeMillis());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pendant_task_");
        sb.append(strLJIILIIL);
        String strRelease = StringBuilderCache.release(sb);
        this.LIZIZ.put(strRelease, taskListener);
        ITaskParser taskParser = TaskServiceImpl.LJJII().getTaskParser();
        if (taskParser != null) {
            String strLIZ = bean.LIZ();
            String strLJIILJJIL = bean.LJIILJJIL();
            long jLIZJ = bean.LIZJ();
            long jLJII = bean.LJII();
            long jLIZIZ = bean.LIZIZ();
            List<String> listLJIIL = bean.LJIIL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startNextTask: 看视频规避规则: ");
            sb2.append(CollectionsKt___CollectionsKt.joinToString$default(listLJIIL, Constants.ACCEPT_TIME_SEPARATOR_SP, "【", "】", 0, null, null, 56, null));
            C1102220egD.LIZJ("CountDownTaskBaseService", StringBuilderCache.release(sb2));
            C1103120ehf c1103120ehf = new C1103120ehf(listLJIIL, null, new C1104520ejv(true, true, null, true, null));
            String str = strLJIILIIL;
            String str2 = strLJIILIIL;
            taskParser.LIZ(new C1103920eix(null, strLJIILJJIL, null, null, str2, str, strLIZ, new C1103550eiM(2524579200L, Long.valueOf(jLIZJ), Long.valueOf(jLJII), null, Long.valueOf(jLIZIZ), "exclude", null, new C1103110ehe(bean.LJI(), null, null, new C1101940efl(false, true, !bean.LJIIJ()), Long.valueOf(bean.LJIIJJI())), c1103120ehf, null, null, 0, "", CollectionsKt__CollectionsKt.arrayListOf("default_true"), CollectionsKt__CollectionsKt.arrayListOf("pendant_task"), CollectionsKt__CollectionsKt.arrayListOf("pendant_task"), 0, null, Integer.valueOf(bean.LIZLLL() ? 1 : 0), "", Integer.valueOf(bean.LJ() ? 1 : 0), new C319980CZl(Integer.valueOf(bean.LJIIIZ()), Integer.valueOf(bean.LJIIIIZZ()), bean.LJFF()), null), null, "watch_video"), new ALambdaS153S1200000_25(this, (CountDownTaskBaseServiceImpl) strRelease, (String) createCallback, (Function1<? super ITask, Unit>) 12), new ALambdaS248S0300000_25((Function1) createCallback, (Function1<? super ITask, Unit>) taskListener, (InterfaceC1102240egF) this, (CountDownTaskBaseServiceImpl) 21));
        }
    }
}
