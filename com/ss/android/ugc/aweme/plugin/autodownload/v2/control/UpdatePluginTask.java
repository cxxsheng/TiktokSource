package com.ss.android.ugc.aweme.plugin.autodownload.v2.control;

import X.AbstractC2318991FjC;
import X.AbstractC2319571Fk8;
import X.C01CE;
import X.C2319001FjD;
import X.C2319531Fk4;
import X.C2319601FkB;
import X.C2319611FkC;
import X.C2319621FkD;
import X.C2319631FkE;
import X.C2319651FkG;
import X.C2319721FkN;
import X.C2319901Fkf;
import X.C2320111Fl0;
import X.C457880Hqh;
import X.InterfaceC2318981FjB;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.plugin.common.trace.PluginTraceService;
import com.ss.android.ugc.aweme.plugin.trace.PluginStateRegistry;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class UpdatePluginTask implements LegoTask {
    public final InterfaceC2318981FjB<AbstractC2319571Fk8> a;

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

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final ResourceType getResourceType() {
        return ResourceType.MIXED;
    }

    public UpdatePluginTask() {
        PluginTraceService.TraceRecorder traceRecorder = (PluginTraceService.TraceRecorder) AbstractC2318991FjC.LIZIZ(new C2319001FjD("preupdate_task"));
        traceRecorder.LIZIZ(new C2319621FkD(), false);
        this.a = traceRecorder;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        int iLIZ = C01CE.LIZ() / 10000;
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                if (iLIZ != 3) {
                    if (iLIZ != 4) {
                        return WorkType.APP_BACKGROUND;
                    }
                } else {
                    return WorkType.IDLE;
                }
            } else {
                return WorkType.BOOT_FINISH;
            }
        }
        return WorkType.BACKGROUND;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.Set] */
    public final void LIZ() throws JSONException {
        ?? arrayList;
        C2319721FkN.LJIIL(3);
        int intValue = ABManager.getInstance().getIntValue(true, "plugin_auto_update_global_type", 31744, 2);
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue != 2) {
                    C2319721FkN.LJIIL(4);
                    this.a.LIZIZ(new C2319601FkB("plugin_auto_update_global_type DISABLE"), false);
                    return;
                } else {
                    C2319531Fk4.LIZ().getClass();
                    arrayList = ((ConcurrentHashMap) C2319531Fk4.LIZLLL).keySet();
                }
            } else {
                C2319531Fk4.LIZ().getClass();
                Set setKeySet = ((ConcurrentHashMap) C2319531Fk4.LIZLLL).keySet();
                arrayList = new ArrayList();
                for (Object obj : setKeySet) {
                    if (!C457880Hqh.LJII((String) obj).LJIILLIIL()) {
                        arrayList.add(obj);
                    }
                }
            }
        } else {
            C2319531Fk4.LIZ().getClass();
            Set setKeySet2 = ((ConcurrentHashMap) C2319531Fk4.LIZLLL).keySet();
            arrayList = new ArrayList();
            for (Object obj2 : setKeySet2) {
                if (C457880Hqh.LJII((String) obj2).LJIILLIIL()) {
                    arrayList.add(obj2);
                }
            }
        }
        for (String str : arrayList) {
            if (C457880Hqh.LIZ(str)) {
                Intrinsics.checkNotNull(str);
                if (C2319651FkG.LJII(str)) {
                    C2319531Fk4.LIZ().getClass();
                    C2319531Fk4.LJ(16, str);
                    C2319721FkN.LJIIJ(str, "UpdatePluginTaskTrack");
                    PluginStateRegistry pluginStateRegistry = PluginStateRegistry.LIZ;
                    PluginStateRegistry.LIZLLL(this.a, str, PluginStateRegistry.Phase.INSTALL, false);
                    try {
                        if (C2319901Fkf.LIZLLL) {
                            C2319901Fkf.LIZ.getClass();
                            C2320111Fl0.LJ().LIZIZ(0, str);
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.aut16.v2.con7.upd32", "chandu", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
        this.a.LIZIZ(new C2319611FkC(), false);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws JSONException {
        this.a.LIZIZ(new C2319631FkE(), false);
        C2319721FkN.LJI("UpdatePluginTask run", true);
        C2319721FkN.LJIIL(0);
        if (C01CE.LIZ() / 10000 == 6) {
            C2319721FkN.LJIIL(1);
            C2319721FkN.LJI("UpdatePluginTask disable", true);
            this.a.LIZIZ(new C2319601FkB("TAG_NOT_AUTO"), false);
            return;
        }
        int iLIZ = C01CE.LIZ() % 10000;
        if (iLIZ > 0) {
            C2319721FkN.LJIIL(2);
            ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.1Fk9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C2319721FkN.LJI("FetchPluginsConfigTask trigger fetch", true);
                    this.a.LIZ();
                }
            }, iLIZ, TimeUnit.SECONDS);
        } else {
            C2319721FkN.LJI("FetchPluginsConfigTask trigger fetch", true);
            LIZ();
        }
    }
}
