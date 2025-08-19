package com.ss.android.legoimpl;

import Y.AComparatorS98S0000000_49;
import android.content.Context;
import android.util.Pair;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.experiment.LaunchSoLoadMonitorExperiment;
import com.ss.android.ugc.aweme.experiment.LaunchSoLoadWindowConfig;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class LaunchSoLoadMonitorUploadTask implements LegoTask {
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
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (LaunchSoLoadMonitorExperiment.LIZ(0)) {
            return;
        }
        ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0ijY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                long j;
                if (C852010XNs.LIZJ) {
                    C852010XNs.LIZJ = false;
                }
                final C2272231Dpy c2272231DpyLIZ = C2272231Dpy.LIZ();
                if (C2272231Dpy.LIZLLL) {
                    c2272231DpyLIZ.getClass();
                    C2272231Dpy.LIZLLL = false;
                    c2272231DpyLIZ.LIZIZ.execute(new Runnable() { // from class: X.1Dpu
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C778080UXj c778080UXj;
                            Map.Entry entry;
                            final C2272231Dpy c2272231Dpy = c2272231DpyLIZ;
                            c2272231Dpy.getClass();
                            try {
                                ABManager aBManager = ABManager.getInstance();
                                c778080UXj = C778090UXk.LIZ;
                                C778080UXj c778080UXj2 = (C778080UXj) aBManager.getValueSafely(true, "launch_so_load_config", 31744, C778080UXj.class, c778080UXj);
                                if (c778080UXj2 != null) {
                                    c778080UXj = c778080UXj2;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.lau27", "gcon", "java/lang/Exception", ProfileManager.VERSION);
                                c778080UXj = C778090UXk.LIZ;
                            }
                            HashMap<String, ArrayList<String>> mapLIZ = c778080UXj.LIZ();
                            if (mapLIZ == null) {
                                mapLIZ = new HashMap<>();
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            ArrayList arrayList = new ArrayList(C2272231Dpy.LJIIJ.entrySet());
                            Collections.sort(arrayList, new AComparatorS98S0000000_49(10));
                            ConcurrentLinkedDeque<C2272211Dpw> concurrentLinkedDeque = C2272231Dpy.LJIIIZ;
                            long j2 = ((C2272201Dpv) ((Map.Entry) arrayList.get(0)).getValue()).LIZJ - c2272231Dpy.LIZJ;
                            concurrentLinkedDeque.add(new C2272211Dpw("begin", j2));
                            Iterator it = arrayList.iterator();
                            int i = 1;
                            C2272201Dpv c2272201Dpv = null;
                            while (it.hasNext()) {
                                C2272201Dpv c2272201Dpv2 = (C2272201Dpv) ((Map.Entry) it.next()).getValue();
                                if (c2272201Dpv != null && c2272201Dpv2.LIZJ - c2272201Dpv.LIZLLL > ((Number) LaunchSoLoadWindowConfig.LIZJ.getValue()).longValue()) {
                                    if (i > 5) {
                                        C2272231Dpy.LJIIIZ.peekLast().LIZJ = i;
                                    }
                                    C2272231Dpy.LJIIIZ.add(new C2272211Dpw(c2272201Dpv.LIZ, c2272201Dpv2.LIZJ - c2272201Dpv.LIZLLL));
                                    i = 1;
                                }
                                i++;
                                String str = c2272201Dpv2.LIZ;
                                if (str.endsWith(".so")) {
                                    String[] strArrSplit = str.split("/");
                                    if (mapLIZ.containsKey(strArrSplit[strArrSplit.length - 1])) {
                                        if (mapLIZ.get(strArrSplit[strArrSplit.length - 1]) == null) {
                                            new ArrayList();
                                        }
                                        linkedHashMap.put(c2272201Dpv2.LIZ, c2272201Dpv2);
                                    }
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("lib");
                                    sb.append(str);
                                    sb.append(".so");
                                    if (mapLIZ.containsKey(StringBuilderCache.release(sb))) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("lib");
                                        sb2.append(str);
                                        sb2.append(".so");
                                        if (mapLIZ.get(StringBuilderCache.release(sb2)) == null) {
                                            new ArrayList();
                                        }
                                        linkedHashMap.put(c2272201Dpv2.LIZ, c2272201Dpv2);
                                    }
                                }
                                c2272201Dpv = c2272201Dpv2;
                            }
                            Iterator it2 = linkedHashMap.entrySet().iterator();
                            if (it2.hasNext()) {
                                entry = (Map.Entry) it2.next();
                            } else {
                                entry = null;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            int i2 = 0;
                            while (i2 < linkedHashMap.size()) {
                                arrayList2.add(entry.getValue());
                                i2++;
                                if (it2.hasNext()) {
                                    entry = (Map.Entry) it2.next();
                                }
                            }
                            if (arrayList2.size() > 0) {
                                c2272231Dpy.LIZ.storeString(C2272231Dpy.LJIIL, GsonProtectorUtils.toJson(new Gson(), arrayList2, new TypeToken<ConcurrentLinkedDeque<C2272201Dpv>>() { // from class: com.ss.android.ugc.aweme.app.launch.LaunchSoScheduleManager$7
                                }.getType()));
                            }
                            ConcurrentLinkedDeque<C2272211Dpw> concurrentLinkedDeque2 = C2272231Dpy.LJIIIZ;
                            if (concurrentLinkedDeque2.size() > 0) {
                                c2272231Dpy.LIZ.storeString(C2272231Dpy.LJIILIIL, GsonProtectorUtils.toJson(new Gson(), concurrentLinkedDeque2, new TypeToken<ConcurrentLinkedDeque<C2272211Dpw>>() { // from class: com.ss.android.ugc.aweme.app.launch.LaunchSoScheduleManager$8
                                }.getType()));
                            }
                        }
                    });
                }
                c2272231DpyLIZ.LIZIZ.shutdown();
                if (LaunchSoLoadMonitorExperiment.LIZ(1)) {
                    this.a.getClass();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        Iterator<Pair<String, Pair<Long, Long>>> it = C852010XNs.LIZLLL.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        long j2 = -1;
                        while (it.hasNext()) {
                            Pair<String, Pair<Long, Long>> next = it.next();
                            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type android.util.Pair<kotlin.String, android.util.Pair<kotlin.Long, kotlin.Long>>");
                            Pair<String, Pair<Long, Long>> pair = next;
                            String str = (String) pair.first;
                            long jLongValue = ((Number) ((Pair) pair.second).first).longValue();
                            C1259950imc c1259950imc = C997103oM.LIZ;
                            long j3 = jLongValue - c1259950imc.LJJIFFI;
                            long jLongValue2 = ((Number) ((Pair) pair.second).second).longValue() - c1259950imc.LJJIFFI;
                            if (j3 < j2) {
                                j = j2 - j3;
                            } else {
                                j = 0;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("_start");
                            jSONObject.put(StringBuilderCache.release(sb), j3);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str);
                            sb2.append("_duration");
                            jSONObject.put(StringBuilderCache.release(sb2), jLongValue2 - j3);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(str);
                            sb3.append("_locktime");
                            jSONObject.put(StringBuilderCache.release(sb3), j);
                            Intrinsics.checkNotNull(str);
                            StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "main_", false, 2, (Object) null);
                            j2 = jLongValue2;
                        }
                        ApmAgent.monitorEvent("launch_so_load_monitor", null, jSONObject, null);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.leg2.lau18", "r", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        }, 60L, TimeUnit.SECONDS);
    }
}
