package com.ss.android.ugc.aweme.im.scheduler.fluency;

import X.InterfaceC2334901GLd;
import X.InterfaceC2334911GLe;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.List;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TaskNode implements InterfaceC2334901GLd {
    public final InterfaceC2334901GLd LIZ;
    public final InterfaceC2334911GLe LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;
    public volatile long LJFF;
    public volatile long LJI;

    @Override // X.InterfaceC2334901GLd
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC2334901GLd
    public final String getKey() {
        return this.LIZ.getKey();
    }

    @Override // X.InterfaceC2334901GLd
    public final FluencyTaskType getScheduleType() {
        return this.LIZ.getScheduleType();
    }

    @Override // X.InterfaceC2334901GLd
    public final void LIZIZ() {
        if (this.LJI > 0) {
            return;
        }
        this.LJI = SystemClock.uptimeMillis();
        this.LJ = false;
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.FLUENT_TASK, new ALambdaS882S0100000_51(this, 254), new ALambdaS882S0100000_51(this, 255));
        IMModuleTag iMModuleTag = IMModuleTag.FLUENCY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doTask, key: ");
        sb.append(getKey());
        sb.append(" executeTime: ");
        sb.append(this.LJI);
        sb.append(" commitTime: ");
        sb.append(this.LJFF);
        sb.append(" cost: ");
        sb.append(SystemClock.uptimeMillis() - this.LJI);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.LIZIZ.LIZ(this);
    }

    @Override // X.InterfaceC2334901GLd
    public final void doPause() {
        if (this.LJ) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.FLUENT_TASK, new ALambdaS882S0100000_51(this, 250), new ALambdaS882S0100000_51(this, 251));
        this.LJ = true;
        IMModuleTag iMModuleTag = IMModuleTag.FLUENCY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doPause, key: ");
        sb.append(getKey());
        sb.append(" commitTime: ");
        sb.append(this.LJFF);
        sb.append(" cost: ");
        sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC2334901GLd
    public final void doResume() {
        if (this.LJI > 0) {
            return;
        }
        this.LJI = SystemClock.uptimeMillis();
        this.LJ = false;
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.FLUENT_TASK, new ALambdaS882S0100000_51(this, 252), new ALambdaS882S0100000_51(this, 253));
        IMModuleTag iMModuleTag = IMModuleTag.FLUENCY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doResume, key: ");
        sb.append(getKey());
        sb.append(" executeTime: ");
        sb.append(this.LJI);
        sb.append(" commitTime: ");
        sb.append(this.LJFF);
        sb.append(" cost: ");
        sb.append(SystemClock.uptimeMillis() - this.LJI);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.LIZIZ.LIZ(this);
    }

    public TaskNode(InterfaceC2334901GLd task, InterfaceC2334911GLe taskPool) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(taskPool, "taskPool");
        this.LIZ = task;
        this.LIZIZ = taskPool;
        this.LJFF = SystemClock.uptimeMillis();
    }
}
