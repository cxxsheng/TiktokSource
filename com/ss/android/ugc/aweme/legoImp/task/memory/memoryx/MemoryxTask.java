package com.ss.android.ugc.aweme.legoImp.task.memory.memoryx;

import X.C1257900ijJ;
import X.C1257910ijK;
import X.C2319031FjG;
import X.InterfaceC1257940ijN;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyMemorySBAB;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes21.dex */
public class MemoryxTask implements LegoTask {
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
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        try {
            if (!C2319031FjG.LIZLLL()) {
                int intValue = ABManager.getInstance().getIntValue(true, "memoryx_stringbuilder", 31744, 0);
                if (intValue != 1) {
                    if (intValue != 2) {
                        if (intValue == 3) {
                            StringBuilderCache.initPool(new InterfaceC1257940ijN() { // from class: X.0ijO
                                public final C1257960ijP[] LIZ = new C1257960ijP[64];
                                public final AtomicLong LIZIZ = new AtomicLong(0);
                                public final AtomicLong LIZJ = new AtomicLong(64);

                                {
                                    int i = 0;
                                    do {
                                        C1257960ijP c1257960ijP = new C1257960ijP();
                                        c1257960ijP.LIZ = new StringBuilder(512);
                                        c1257960ijP.LIZIZ = -1L;
                                        this.LIZ[i] = c1257960ijP;
                                        i++;
                                    } while (i < 64);
                                }

                                @Override // X.InterfaceC1257940ijN
                                public final StringBuilder get() {
                                    long andIncrement = this.LIZIZ.getAndIncrement();
                                    C1257960ijP c1257960ijP = this.LIZ[(int) (63 & andIncrement)];
                                    c1257960ijP.LIZIZ = andIncrement;
                                    StringBuilder sb = c1257960ijP.LIZ;
                                    c1257960ijP.LIZ = null;
                                    if (sb != null && andIncrement == c1257960ijP.LIZIZ) {
                                        return sb;
                                    }
                                    return new StringBuilder(512);
                                }

                                @Override // X.InterfaceC1257940ijN
                                public final String LIZ(StringBuilder sb) {
                                    long andIncrement = this.LIZJ.getAndIncrement();
                                    String string = sb.toString();
                                    if (string.length() > 4096) {
                                        return string;
                                    }
                                    sb.setLength(0);
                                    this.LIZ[(int) (andIncrement & 63)].LIZ = sb;
                                    return string;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    StringBuilderCache.initPool(new InterfaceC1257940ijN() { // from class: X.0ijL
                        public final AtomicReference<StringBuilder>[] LIZ = new AtomicReference[32];
                        public final AtomicInteger LIZIZ = new AtomicInteger(-1);

                        {
                            int i = 0;
                            do {
                                this.LIZ[i] = new AtomicReference<>(null);
                                i++;
                            } while (i < 32);
                        }

                        @Override // X.InterfaceC1257940ijN
                        public final StringBuilder get() {
                            int andDecrement = this.LIZIZ.getAndDecrement();
                            if (andDecrement >= 32) {
                                andDecrement = 31;
                            }
                            if (andDecrement >= 0) {
                                StringBuilder andSet = this.LIZ[andDecrement].getAndSet(null);
                                if (andSet != null) {
                                    return andSet;
                                }
                            } else {
                                this.LIZIZ.set(-1);
                            }
                            return new StringBuilder();
                        }

                        @Override // X.InterfaceC1257940ijN
                        public final String LIZ(StringBuilder sb) {
                            String string = sb.toString();
                            if (sb.length() > 4096) {
                                return string;
                            }
                            sb.setLength(0);
                            int iIncrementAndGet = this.LIZIZ.incrementAndGet();
                            if (iIncrementAndGet >= 32) {
                                this.LIZIZ.set(31);
                            } else if (iIncrementAndGet >= 0) {
                                this.LIZ[iIncrementAndGet].set(sb);
                                return string;
                            }
                            return string;
                        }
                    });
                    return;
                }
            }
            if (((Number) StrategyMemorySBAB.LIZ.getValue()).intValue() > 0) {
                C1257900ijJ c1257900ijJ = new C1257900ijJ();
                StringBuilderCache.initPool(c1257900ijJ);
                C1257910ijK.LIZ = c1257900ijJ;
                return;
            }
            StringBuilderCache.initPool(new InterfaceC1257940ijN() { // from class: X.0ijI
                public final StringBuilder[] LIZ = new StringBuilder[32];
                public final Object LIZIZ = new Object();
                public int LIZJ = -1;

                @Override // X.InterfaceC1257940ijN
                public final StringBuilder get() {
                    StringBuilder sb;
                    synchronized (this.LIZIZ) {
                        int i = this.LIZJ;
                        sb = null;
                        if (i >= 0 && i < 32) {
                            StringBuilder[] sbArr = this.LIZ;
                            StringBuilder sb2 = sbArr[i];
                            sbArr[i] = null;
                            this.LIZJ = i - 1;
                            sb = sb2;
                        }
                    }
                    if (sb == null) {
                        return new StringBuilder();
                    }
                    return sb;
                }

                @Override // X.InterfaceC1257940ijN
                public final String LIZ(StringBuilder sb) {
                    String string = sb.toString();
                    if (sb.length() > 4096) {
                        return string;
                    }
                    sb.setLength(0);
                    synchronized (this.LIZIZ) {
                        int i = this.LIZJ + 1;
                        if (i < 32 && i >= 0) {
                            this.LIZJ = i;
                            this.LIZ[i] = sb;
                            return string;
                        }
                        return string;
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.mem.mem32.mem33", "ru", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
