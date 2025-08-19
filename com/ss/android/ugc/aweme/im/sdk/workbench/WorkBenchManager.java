package com.ss.android.ugc.aweme.im.sdk.workbench;

import X.AbstractC1861480yQp;
import X.C0FQE;
import X.C0KHF;
import X.C1754050vdY;
import X.C1859830yOA;
import X.C1861990yRe;
import X.C1865790yXm;
import X.HandlerC1860050yOW;
import X.InterfaceC1860130yOe;
import android.os.Message;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImWorkBenchIntervalSetting;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.WorkBenchSessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class WorkBenchManager {
    public long LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public WorkBenchModel LJ;
    public final long LIZ = ((Number) ImWorkBenchIntervalSetting.LIZ.getValue()).longValue();
    public final CopyOnWriteArraySet<InterfaceC1860130yOe> LJFF = new CopyOnWriteArraySet<>();
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 761));

    public final HandlerC1860050yOW LIZIZ() {
        return (HandlerC1860050yOW) this.LJI.getValue();
    }

    public static boolean LJFF() {
        User userLIZIZ;
        List<Long> roleIds;
        if (!DefaultFlavorService.LIZIZ().LJJ() || (userLIZIZ = C0FQE.LIZIZ()) == null || (roleIds = userLIZIZ.getRoleIds()) == null || !roleIds.contains(9L)) {
            return false;
        }
        return true;
    }

    public final void LJ() {
        if (!LJFF()) {
            return;
        }
        if (!this.LIZJ) {
            IMLog.i("startPollData canRequest = false");
            return;
        }
        if (QmiHandler.hasMessages2(LIZIZ(), 1001)) {
            IMLog.i("startPollData has request");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
        Message messageObtain = Message.obtain(LIZIZ(), 1001);
        QmiHandler.removeMessages2(LIZIZ(), 1001);
        if (jCurrentTimeMillis >= this.LIZ) {
            LIZIZ().sendMessage(messageObtain);
        } else {
            LIZIZ().sendMessageDelayed(messageObtain, this.LIZ - jCurrentTimeMillis);
        }
    }

    public final void LIZ(InterfaceC1860130yOe observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addWorkBenchObserver:");
        sb.append(observer);
        IMLog.i(StringBuilderCache.release(sb));
        this.LJFF.add(observer);
    }

    public final void LIZLLL(InterfaceC1860130yOe observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeWorkBenchObserver:");
        sb.append(observer);
        IMLog.i(StringBuilderCache.release(sb));
        this.LJFF.remove(observer);
    }

    public final void LIZJ(WorkBenchModel workBenchModel) {
        long jLongValue;
        WorkBenchMessage cardsInfo;
        Long timeStamp;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("workbench handle data, logid = ");
        BaseResponse.ServerTimeExtra serverTimeExtra = workBenchModel.extra;
        String str = null;
        if (serverTimeExtra != null) {
            str = serverTimeExtra.logid;
        }
        sb.append(str);
        sb.append(", model=");
        sb.append(workBenchModel.getCardsInfo());
        IMLog.i(StringBuilderCache.release(sb));
        WorkBenchCellModel workBenchCellModelLIZ = C0KHF.LIZ(workBenchModel.getCardsInfo());
        if (workBenchCellModelLIZ != null && (cardsInfo = workBenchCellModelLIZ.getCardsInfo()) != null && (timeStamp = cardsInfo.getTimeStamp()) != null) {
            jLongValue = timeStamp.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jLongValue * 1000;
        if (j > C1754050vdY.LJ().LIZ.getLong("key_workbench_delete_time", -1L)) {
            C1859830yOA.LJIIIIZZ().getClass();
            AbstractC1861480yQp abstractC1861480yQpLJII = C1859830yOA.LJII("work_bench_cell_session_id");
            if (abstractC1861480yQpLJII != null && abstractC1861480yQpLJII.h >= j) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getWorkBenchData old = ");
                sb2.append(abstractC1861480yQpLJII.h);
                sb2.append(" timestamp = ");
                sb2.append(j);
                IMLog.i(StringBuilderCache.release(sb2));
                return;
            }
            this.LJ = workBenchModel;
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("WorkBenchSessionInteract_updateWorkBenchToSessionList", true);
            WorkBenchSessionInteract workBenchSessionInteract = new WorkBenchSessionInteract(workBenchModel, j);
            C1859830yOA.LJIIIIZZ().getClass();
            C1859830yOA.LJIIL(workBenchSessionInteract, traceLog);
            Pair<Long, Long> pairLJIJJLI = workBenchSessionInteract.LJIJJLI();
            if (pairLJIJJLI == null) {
                return;
            }
            int iLongValue = (int) pairLJIJJLI.getFirst().longValue();
            C1865790yXm.LJIL(iLongValue);
            C1861990yRe.LJFF().LJIIJJI(iLongValue);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("timeStamp = ");
        sb3.append(j);
        sb3.append(" workBenchDeleteTime = ");
        sb3.append(C1754050vdY.LJ().LIZ.getLong("key_workbench_delete_time", -1L));
        IMLog.i(StringBuilderCache.release(sb3));
    }
}
