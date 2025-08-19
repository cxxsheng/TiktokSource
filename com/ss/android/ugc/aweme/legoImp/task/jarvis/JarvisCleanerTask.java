package com.ss.android.ugc.aweme.legoImp.task.jarvis;

import X.C0H2A;
import X.C0I85;
import X.C0UPW;
import X.C1260320inD;
import X.C1260390inK;
import X.C1260490inU;
import X.C1261240ioh;
import X.C1262430iqc;
import X.C1262440iqd;
import X.InterfaceC1262480iqh;
import Y.ARunnableS147S0000000_10;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.jarvis.experiment.ExpMapAB$ExpMapCpuReportAB;
import com.ss.android.ugc.aweme.jarvis.experiment.ExpMapAB$ExpMapThreadReportAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.random.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class JarvisCleanerTask implements LegoTask {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0iz1] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        File[] fileArrListFiles;
        long j;
        try {
            File file = new File(C0I85.LIZIZ(context));
            long jCurrentTimeMillis = System.currentTimeMillis() - 604800000;
            if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    String name = file2.getName();
                    try {
                        int iLastIndexOf = name.lastIndexOf(".");
                        if (iLastIndexOf > 0) {
                            name = name.substring(0, iLastIndexOf);
                        }
                        j = Long.parseLong(name);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.ja.jar2", "gfiti", "java/lang/Throwable", ProfileManager.VERSION);
                        j = 0;
                    }
                    if (j < jCurrentTimeMillis) {
                        C0I85.LIZ(file2);
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.ja.jar2", "cleanExpiredFiles", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            String strValueOf = String.valueOf(Process.myPid());
            File file3 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C1260390inK.LIZ()), "jarvis-deliver");
            file3.mkdirs();
            File[] fileArrListFiles2 = file3.listFiles();
            if (fileArrListFiles2 != null) {
                for (File file4 : fileArrListFiles2) {
                    if (!file4.getName().equals(strValueOf)) {
                        C1260320inD.LIZJ(file4);
                    }
                }
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.le.ta.ja.jar2", "cleanExpiredFiles", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            Lazy lazy = ExpMapAB$ExpMapCpuReportAB.LIZIZ;
            if (((C0UPW) lazy.getValue()).LIZ() && (((Boolean) ExpMapAB$ExpMapCpuReportAB.LIZJ.getValue()).booleanValue() || (((C0UPW) lazy.getValue()).LIZ() && Random.Default.nextFloat() < ((C0UPW) lazy.getValue()).LIZJ()))) {
                C0H2A.LJFF().LJI().post(new ARunnableS147S0000000_10(13));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.ja.jar2", "reportCpuInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            if (ExpMapAB$ExpMapThreadReportAB.LIZ().LIZ()) {
                if (((Boolean) ExpMapAB$ExpMapThreadReportAB.LIZJ.getValue()).booleanValue() || (ExpMapAB$ExpMapThreadReportAB.LIZ().LIZ() && Random.Default.nextFloat() < ExpMapAB$ExpMapThreadReportAB.LIZ().LIZLLL())) {
                    long jMax = Math.max(ExpMapAB$ExpMapThreadReportAB.LIZ().LIZIZ() * 1000, 10000);
                    List listLIZIZ = ExpMapAB$ExpMapThreadReportAB.LIZIZ();
                    float fLJ = ExpMapAB$ExpMapThreadReportAB.LIZ().LJ();
                    C1262430iqc c1262430iqcLIZ = C1262430iqc.LIZ();
                    synchronized (c1262430iqcLIZ) {
                        if (!c1262430iqcLIZ.LIZ.compareAndSet(false, true)) {
                            C1261240ioh.LIZIZ("TaskManager already initialized", new Object[0]);
                        } else {
                            c1262430iqcLIZ.LIZIZ = new C1262440iqd();
                        }
                    }
                    c1262430iqcLIZ.LIZIZ(new InterfaceC1262480iqh(listLIZIZ, fLJ) { // from class: X.0iz1
                        public final List<String> LIZ;
                        public final float LIZIZ;

                        public static void LJFF(C1262450iqe c1262450iqe) {
                            Map<String, Object> map = c1262450iqe.LIZJ;
                            if (map != null) {
                                ((ConcurrentHashMap) map).put("LAST_DUMP_TIME", Long.valueOf(System.currentTimeMillis()));
                            }
                        }

                        public static JSONObject LIZLLL(Map map) throws JSONException {
                            JSONObject jSONObject = new JSONObject();
                            for (Map.Entry entry : map.entrySet()) {
                                if (entry != null) {
                                    try {
                                        if (entry.getKey() != null) {
                                            jSONObject.put((String) entry.getKey(), entry.getValue());
                                        }
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.ja.expmap.ThreadMetricsTask", "matj", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            }
                            return jSONObject;
                        }

                        public final void LIZIZ(JSONObject jSONObject) throws JSONException, IOException {
                            File[] fileArrListFiles3;
                            int iLIZ;
                            File file5 = new File("/proc/self/task");
                            if (file5.exists() && file5.isDirectory() && (fileArrListFiles3 = file5.listFiles()) != null && fileArrListFiles3.length != 0) {
                                int iCeil = (int) Math.ceil(fileArrListFiles3.length * this.LIZIZ);
                                java.util.Random random = new java.util.Random();
                                for (int i = 0; i < iCeil; i++) {
                                    File file6 = fileArrListFiles3[random.nextInt(fileArrListFiles3.length)];
                                    if (file6 != null && (iLIZ = C0H8N.LIZ(file6.getName(), 0)) != C0H7P.LIZ) {
                                        String strLIZ = C0H8G.LIZ(new File(file6, "comm"));
                                        if (iLIZ > 0 && strLIZ != null) {
                                            if (!TextUtils.isEmpty(strLIZ)) {
                                                strLIZ = strLIZ.replaceAll("\\d+", "*");
                                            }
                                            LJ(null, strLIZ, iLIZ, jSONObject);
                                        }
                                    }
                                }
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
                        @Override // X.InterfaceC1262480iqh
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZ(X.C1262450iqe r15) {
                            /*
                                r14 = this;
                                X.0imc r0 = X.C997103oM.LIZ
                                long r8 = r0.LJIIIIZZ
                                r7 = r15
                                long r0 = r7.LIZIZ
                                java.util.Map<java.lang.String, java.lang.Object> r3 = r7.LIZJ
                                r5 = 0
                                if (r3 == 0) goto L41
                                java.lang.String r2 = "LAST_DUMP_TIME"
                                java.util.concurrent.ConcurrentHashMap r3 = (java.util.concurrent.ConcurrentHashMap) r3
                                java.lang.Object r3 = r3.get(r2)
                                boolean r2 = r3 instanceof java.lang.Long
                                if (r2 == 0) goto L41
                                java.lang.Long r3 = (java.lang.Long) r3
                                long r3 = r3.longValue()
                            L1f:
                                long r10 = java.lang.System.currentTimeMillis()
                                int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                                if (r2 <= 0) goto L39
                                long r12 = r10 - r3
                            L29:
                                X.0UcK r0 = com.ss.android.ugc.aweme.jarvis.experiment.ExpMapAB$ExpMapThreadReportAB.LIZ()
                                int r0 = r0.LIZJ()
                                int r0 = r0 * 1000
                                long r0 = (long) r0
                                int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
                                if (r2 >= 0) goto L44
                                return
                            L39:
                                int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                                if (r2 > 0) goto L3e
                                r0 = r8
                            L3e:
                                long r12 = r10 - r0
                                goto L29
                            L41:
                                r3 = 0
                                goto L1f
                            L44:
                                org.json.JSONObject r3 = LIZJ(r7, r8, r10, r12)     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                java.lang.String r1 = "main"
                                int r0 = X.C0H7P.LIZ     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                LJ(r7, r1, r0, r3)     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                java.util.List<java.lang.String> r0 = r14.LIZ     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                if (r0 == 0) goto L89
                                int r0 = r0.size()     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                if (r0 <= 0) goto L89
                                java.util.List<java.lang.String> r0 = r14.LIZ     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                            L5f:
                                boolean r0 = r4.hasNext()     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                if (r0 == 0) goto La6
                                java.lang.Object r2 = r4.next()     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                X.0H8L r0 = X.C0H8M.LIZ     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                java.util.List r0 = r0.LIZ(r2)     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                            L75:
                                boolean r0 = r1.hasNext()     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                if (r0 == 0) goto L5f
                                java.lang.Object r0 = r1.next()     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                int r0 = r0.intValue()     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                LJ(r7, r2, r0, r3)     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                goto L75
                            L89:
                                float r1 = r14.LIZIZ     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                r0 = 0
                                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                                if (r0 <= 0) goto La6
                                r0 = 1065353216(0x3f800000, float:1.0)
                                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                                if (r0 >= 0) goto La6
                                r14.LIZIZ(r3)     // Catch: java.lang.Exception -> L9a java.lang.Throwable -> Laa
                                goto La6
                            L9a:
                                r4 = move-exception
                                java.lang.String r3 = "c.s.a.u.aw.le.ta.ja.expmap.ThreadMetricsTask"
                                java.lang.String r2 = "exe"
                                java.lang.String r1 = "java/lang/Exception"
                                java.lang.String r0 = "1"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Laa
                            La6:
                                LJFF(r7)
                                return
                            Laa:
                                r0 = move-exception
                                LJFF(r7)
                                throw r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1267640iz1.LIZ(X.0iqe):void");
                        }

                        {
                            this.LIZ = listLIZIZ;
                            this.LIZIZ = fLJ;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public static org.json.JSONObject LIZJ(X.C1262450iqe r11, long r12, long r14, long r16) throws org.json.JSONException {
                            /*
                                Method dump skipped, instructions count: 422
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1267640iz1.LIZJ(X.0iqe, long, long, long):org.json.JSONObject");
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x00a7  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public static void LJ(X.C1262450iqe r17, java.lang.String r18, int r19, org.json.JSONObject r20) throws org.json.JSONException {
                            /*
                                Method dump skipped, instructions count: 514
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1267640iz1.LJ(X.0iqe, java.lang.String, int, org.json.JSONObject):void");
                        }
                    }, new C1260490inU(jMax, TimeUnit.MILLISECONDS));
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.ja.jar2", "reportThreadInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
