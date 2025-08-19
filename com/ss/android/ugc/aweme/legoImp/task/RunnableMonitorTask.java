package com.ss.android.ugc.aweme.legoImp.task;

import X.C1257690iiy;
import X.C776010UPk;
import X.C776020UPl;
import X.InterfaceC1257740ij3;
import Y.AComparatorS808S0100000_27;
import android.content.Context;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.upload.EventUploadQueue;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.libcore.runnable.ScalpelRunnableCollector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.RunnableMonitorTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS440S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONException;

/* loaded from: classes21.dex */
public final class RunnableMonitorTask implements LegoTask {
    public final PriorityBlockingQueue<C1257690iiy> a = new PriorityBlockingQueue<>(11, new AComparatorS808S0100000_27((Function2) AFLambdaS440S0000000_27.get$arr$(6), 1));
    public boolean b = true;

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

    public final synchronized void LIZ() {
        int size = 10;
        if (this.a.size() < 10) {
            size = this.a.size();
        }
        for (int i = 0; i < size; i++) {
            C1257690iiy c1257690iiyPoll = this.a.poll();
            if (c1257690iiyPoll != null) {
                LIZJ(c1257690iiyPoll);
            }
        }
        this.a.clear();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        final C776010UPk c776010UPk;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            c776010UPk = C776020UPl.LIZ;
            C776010UPk c776010UPk2 = (C776010UPk) settingsManager.getValueSafely("runnable_cost_monitor", C776010UPk.class, c776010UPk);
            if (c776010UPk2 != null) {
                c776010UPk = c776010UPk2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set1.run8", "grun2mocon", "java/lang/Exception", ProfileManager.VERSION);
            c776010UPk = C776020UPl.LIZ;
        }
        if (!c776010UPk.LIZIZ()) {
            return;
        }
        final int iNextInt = Random.Default.nextInt(0, 3);
        ScalpelRunnableCollector.LIZLLL.incrementAndGet();
        ((CopyOnWriteArrayList) ScalpelRunnableCollector.LIZ.getValue()).add(new InterfaceC1257740ij3() { // from class: X.0iix
            @Override // X.InterfaceC1257740ij3
            public final void LIZ(C1273340j8D info, long j, long j2) {
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                Intrinsics.checkNotNullParameter(info, "info");
                if (this.LIZ.b && j >= c776010UPk.LIZLLL() && j2 >= c776010UPk.LIZ()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j3 = C997103oM.LIZ.LJIIIIZZ;
                    long j4 = 0;
                    if (j3 > 0) {
                        j4 = (jCurrentTimeMillis - j) - j3;
                    }
                    if (j4 < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (j4 < 30000) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j4 < 120000) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (j4 < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.LIZ.a.add(new C1257690iiy(info, z, z2, z3, z4, j, j2));
                    int i = iNextInt;
                    if (i != 0) {
                        if (i != 1) {
                            if (j4 >= 60000) {
                                this.LIZ.b = false;
                                Handler legoHandler = LegoExecutor.INSTANCE.getLegoHandler();
                                final RunnableMonitorTask runnableMonitorTask = this.LIZ;
                                legoHandler.post(new Runnable() { // from class: X.0ij1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        runnableMonitorTask.LIZ();
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        if (j4 < 30000) {
                            return;
                        }
                        this.LIZ.b = false;
                        Handler legoHandler2 = LegoExecutor.INSTANCE.getLegoHandler();
                        final RunnableMonitorTask runnableMonitorTask2 = this.LIZ;
                        legoHandler2.post(new Runnable() { // from class: X.0ij0
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                runnableMonitorTask2.LIZ();
                            }
                        });
                        return;
                    }
                    if (j4 < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        return;
                    }
                    this.LIZ.b = false;
                    Handler legoHandler3 = LegoExecutor.INSTANCE.getLegoHandler();
                    final RunnableMonitorTask runnableMonitorTask3 = this.LIZ;
                    legoHandler3.post(new Runnable() { // from class: X.0iiz
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            runnableMonitorTask3.LIZ();
                        }
                    });
                }
            }
        });
    }

    public static void LIZJ(C1257690iiy c1257690iiy) throws JSONException {
        String str;
        String str2;
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("\tat ");
        sb2.append(c1257690iiy.LIZ.LIZ);
        sb2.append(".run");
        sb.append(StringBuilderCache.release(sb2));
        sb.append("(");
        sb.append("");
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(GeckoXAdapter.INVALID_BUCKET_ID);
        sb.append(")\n");
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
        EventBody eventBodyWrapBlock = EventBody.wrapBlock(strRelease);
        eventBodyWrapBlock.put("log_type", "runnable_monitor");
        eventBodyWrapBlock.put("block_duration", Long.valueOf(c1257690iiy.LJFF));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("forceUpload-");
        sb3.append(c1257690iiy.LIZ.LIZ);
        sb3.append(" costWallTime: ");
        sb3.append(c1257690iiy.LJFF);
        sb3.append(", costCpuTime: ");
        sb3.append(c1257690iiy.LJI);
        eventBodyWrapBlock.put("message", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("forceUpload-");
        sb4.append(c1257690iiy.LIZ.LIZ);
        sb4.append(" costWallTime: ");
        sb4.append(c1257690iiy.LJFF);
        sb4.append(", costCpuTime: ");
        sb4.append(c1257690iiy.LJI);
        sb4.append(' ');
        eventBodyWrapBlock.put("crash_md5", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(c1257690iiy.LJI);
        sb5.append('\n');
        eventBodyWrapBlock.addCustom("cpu_time", StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(c1257690iiy.LIZ.LIZIZ);
        sb6.append('\n');
        eventBodyWrapBlock.addCustom("thread", StringBuilderCache.release(sb6));
        String str4 = "true";
        eventBodyWrapBlock.addFilter("runnable_monitor", "true");
        if (c1257690iiy.LIZIZ) {
            str = "true";
        } else {
            str = "false";
        }
        eventBodyWrapBlock.addFilter("runnable_less_boot10", str);
        if (c1257690iiy.LIZJ) {
            str2 = "true";
        } else {
            str2 = "false";
        }
        eventBodyWrapBlock.addFilter("runnable_less_boot30", str2);
        if (c1257690iiy.LIZLLL) {
            str3 = "true";
        } else {
            str3 = "false";
        }
        eventBodyWrapBlock.addFilter("runnable_less_boot_120", str3);
        if (!c1257690iiy.LJ) {
            str4 = "false";
        }
        eventBodyWrapBlock.addFilter("runnable_less_boot_300", str4);
        EventUploadQueue.enqueue(eventBodyWrapBlock);
    }
}
