package com.ss.android.ugc.aweme.legoImp.task.sweep;

import X.C0HQ3;
import X.C1258960il1;
import X.C1259060ilB;
import X.C1261700ipR;
import X.C1261710ipS;
import X.C1261720ipT;
import X.C1261730ipU;
import X.C1261750ipW;
import X.C1261760ipX;
import X.C1261790ipa;
import X.C1261800ipb;
import X.C1262610iqu;
import X.C1263260irx;
import X.InterfaceC1243380iLt;
import X.InterfaceC1258970il2;
import X.InterfaceC1263590isU;
import X.InterfaceC1264830iuU;
import X.InterfaceC1266760ixb;
import Y.AConsumerS114S0100000_27;
import Y.ARunnableS346S0100000_10;
import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lightleakcananry.LightLeakCanary;
import com.bytedance.lightleakcananry.leakcanary.KeyedWeakReference;
import com.bytedance.lightleakcananry.leakcanary.internal.InternalAppWatcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sweep.fileupload.IFileApi;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.memory.hprof.HprofUploadImpl;
import com.ss.android.ugc.aweme.legoImp.task.sweep.SweepTask;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.rig.RigServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS78S1000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class SweepTask implements LegoTask, C0HQ3 {
    public static final /* synthetic */ int b = 0;
    public boolean a;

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
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0isS] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        C1261700ipR c1261700ipR;
        C1261700ipR c1261700ipR2;
        final C1261700ipR c1261700ipR3;
        Map<Integer, String> map;
        Future<?> futureSubmit;
        C1261790ipa.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        try {
            ABManager aBManager = ABManager.getInstance();
            c1261700ipR = C1261710ipS.LIZ;
            C1261700ipR c1261700ipR4 = (C1261700ipR) aBManager.getValueSafely(true, "sweep_config", 31744, C1261700ipR.class, c1261700ipR);
            if (c1261700ipR4 != null) {
                c1261700ipR = c1261700ipR4;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.sw.swe1", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            c1261700ipR = C1261710ipS.LIZ;
        }
        if (c1261700ipR.LJFF()) {
            C1258960il1 c1258960il1 = C1258960il1.LIZ;
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            Application context2 = (Application) applicationContext;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(this, "receiver");
            if (!C1258960il1.LIZIZ) {
                C1258960il1.LIZIZ = true;
                C1258960il1.LIZLLL = context2;
                C1258960il1.LJ = this;
                Npth.registerPreCrashCallback(c1258960il1, CrashType.ANR);
                Npth.registerANRCallback(c1258960il1);
                ((ArrayList) C1258960il1.LIZJ).add(new InterfaceC1243380iLt() { // from class: X.0iLs
                    @Override // X.InterfaceC1243380iLt
                    public final void LIZ(CrashType crashType, File dumpDir) {
                        Message message;
                        Intrinsics.checkNotNullParameter(crashType, "crashType");
                        Intrinsics.checkNotNullParameter(dumpDir, "dumpDir");
                        try {
                            Field declaredField = Looper.class.getDeclaredField("mQueue");
                            declaredField.setAccessible(true);
                            Object obj = declaredField.get(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            if (obj != null) {
                                Field declaredField2 = MessageQueue.class.getDeclaredField("mMessages");
                                declaredField2.setAccessible(true);
                                Object obj2 = declaredField2.get((MessageQueue) obj);
                                if (obj2 instanceof Message) {
                                    message = (Message) obj2;
                                } else {
                                    message = null;
                                }
                                Field declaredField3 = Message.class.getDeclaredField("next");
                                File file = new File(dumpDir, "looper_message.txt");
                                file.createNewFile();
                                for (int i = 0; message != null && i < 100; i++) {
                                    FilesKt__FileReadWriteKt.appendText$default(file, String.valueOf(message), null, 2, null);
                                    FilesKt__FileReadWriteKt.appendText$default(file, "\n", null, 2, null);
                                    Object obj3 = declaredField3.get(message);
                                    if (!(obj3 instanceof Message)) {
                                        break;
                                    }
                                    message = (Message) obj3;
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type android.os.MessageQueue");
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.sw.t.anr1.LooperMessageCrashDump", "dum", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                });
                try {
                    Application application = C1258960il1.LIZLLL;
                    if (application == null) {
                        futureSubmit = null;
                    } else {
                        futureSubmit = C1258960il1.LJFF.submit(new ARunnableS346S0100000_10(application, 29));
                    }
                    Result.m1866constructorimpl(futureSubmit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sw.t.anr1.swe", "col1dfi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            C1258960il1 c1258960il12 = C1258960il1.LIZ;
            C1263260irx crashDump = new InterfaceC1243380iLt() { // from class: X.0irx
                @Override // X.InterfaceC1243380iLt
                public final void LIZ(CrashType crashType, File dumpDir) throws JSONException, IOException {
                    Intrinsics.checkNotNullParameter(crashType, "crashType");
                    Intrinsics.checkNotNullParameter(dumpDir, "dumpDir");
                    C1263250irw c1263250irw = new C1263250irw();
                    c1263250irw.LJII(System.currentTimeMillis());
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    c1263250irw.LJIIIZ(ToolUtils.isMainProcess(appContextManager.getApplicationContext()));
                    c1263250irw.LJIIJ(ApmContext.getCurrentProcessName());
                    c1263250irw.LJIIJJI(appContextManager.getUpdateVersionCode());
                    String strLIZ = C468000IGt.LIZIZ(ApplicationHolder.getApplication()).LIZ("build_timestamp", "0");
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
                    c1263250irw.LJI(Long.parseLong(strLIZ));
                    c1263250irw.LJFF(ApmContext.getQueryParamsMap());
                    Map<String, String> mapLIZ = c1263250irw.LIZ();
                    if (mapLIZ != null) {
                        String appVersion = com.bytedance.apm6.foundation.context.ApmContext.getAppVersion();
                        Intrinsics.checkNotNullExpressionValue(appVersion, "getAppVersion(...)");
                        mapLIZ.put(Constants.EXTRA_KEY_APP_VERSION, appVersion);
                    }
                    Map<String, String> mapLIZ2 = c1263250irw.LIZ();
                    if (mapLIZ2 != null) {
                        String strLIZ2 = C467910IGk.LIZ();
                        Intrinsics.checkNotNullExpressionValue(strLIZ2, "getReleaseBuild(...)");
                        mapLIZ2.put("release_build", strLIZ2);
                    }
                    File file = new File(dumpDir, "app_info.json");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    IFileApi.LIZ.getClass();
                    String json = GsonProtectorUtils.toJson(IFileApi.Companion.LIZLLL, c1263250irw);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    FilesKt__FileReadWriteKt.appendText$default(file, json, null, 2, null);
                }
            };
            Intrinsics.checkNotNullParameter(crashDump, "crashDump");
            ((ArrayList) C1258960il1.LIZJ).add(crashDump);
        }
        try {
            ABManager aBManager2 = ABManager.getInstance();
            c1261700ipR2 = C1261730ipU.LIZ;
            C1261700ipR c1261700ipR5 = (C1261700ipR) aBManager2.getValueSafely(true, "sweep_light_leak_config", 31744, C1261700ipR.class, c1261700ipR2);
            if (c1261700ipR5 != null) {
                c1261700ipR2 = c1261700ipR5;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.sw.swe3", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            c1261700ipR2 = C1261730ipU.LIZ;
        }
        final Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
        if (c1261700ipR2.LJFF()) {
            C1262610iqu c1262610iqu = C1262610iqu.LIZIZ;
            C1261800ipb c1261800ipb = c1262610iqu.LIZ;
            if (c1261800ipb != null && (map = c1261800ipb.LJI) != null && !map.containsKey(1004)) {
                C1261750ipW c1261750ipW = new C1261750ipW();
                c1261750ipW.LIZIZ();
                String json = GsonProtectorUtils.toJson(C1261760ipX.LIZ, c1261750ipW);
                Intrinsics.checkNotNullExpressionValue(json, "GsonUtil.getGson().toJson(this)");
                map.put(1004, json);
            }
            c1262610iqu.LJ();
        }
        if (c1261700ipR2.LIZIZ() && Npth.isInit()) {
            Npth.addTag("enable_light_leak", "true");
            Npth.registerPreCrashCallback(new InterfaceC1266760ixb() { // from class: X.0ilD
                @Override // X.InterfaceC1266760ixb
                public final void LIZ(long j, CrashType crashType) {
                    C1262610iqu c1262610iqu2 = C1262610iqu.LIZIZ;
                    Context context3 = applicationContext2;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("sub_type", "anr");
                    InterfaceC1262660iqz interfaceC1262660iqzLIZ = c1262610iqu2.LIZ(1004);
                    if (interfaceC1262660iqzLIZ != null) {
                        interfaceC1262660iqzLIZ.LIZJ(context3, linkedHashMap, true);
                    }
                }
            }, CrashType.ANR);
        }
        boolean z = LightLeakCanary.LIZ;
        ?? r2 = new InterfaceC1263590isU() { // from class: X.0isS
            @Override // X.InterfaceC1263590isU
            public final void LIZ(KeyedWeakReference keyedWeakReference) throws JSONException {
                Integer numValueOf;
                String name;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", 1);
                    jSONObject.put("watch", keyedWeakReference.getWatchUTCMillis());
                    jSONObject.put("retained", keyedWeakReference.getRetainedUTCMillis());
                    Object obj = keyedWeakReference.get();
                    Map<String, String> extraInfo = null;
                    if (obj != null) {
                        numValueOf = Integer.valueOf(obj.hashCode());
                    } else {
                        numValueOf = null;
                    }
                    jSONObject.put("hash", numValueOf);
                    Object obj2 = keyedWeakReference.get();
                    if (obj2 != null) {
                        name = obj2.getClass().getName();
                    } else {
                        name = null;
                    }
                    jSONObject.put("name", name);
                    if (keyedWeakReference.get() instanceof InterfaceC1263580isT) {
                        Object obj3 = keyedWeakReference.get();
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.bytedance.jarvis.experiencemap.ExpMapExtraInfoGetter");
                        extraInfo = ((InterfaceC1263580isT) obj3).getExtraInfo();
                    }
                    C1261570ipE.LJFF(C1282220jMX.LJJJJL, keyedWeakReference.getRetainedUTCMillis(), jSONObject, extraInfo);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.le.ta.sw.SweepTask$initLightLeakCanary$3", "onObjectRetained", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        if (LightLeakCanary.LIZ) {
            synchronized (new Object() { // from class: X.0ipZ
            }) {
                InternalAppWatcher.LIZLLL.LIZ(r2);
            }
        }
        ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).initLightLeak();
        try {
            ABManager aBManager3 = ABManager.getInstance();
            c1261700ipR3 = C1261720ipT.LIZ;
            C1261700ipR c1261700ipR6 = (C1261700ipR) aBManager3.getValueSafely(true, "sweep_anr_hprof_config", 31744, C1261700ipR.class, c1261700ipR3);
            if (c1261700ipR6 != null) {
                c1261700ipR3 = c1261700ipR6;
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.le.ta.sw.swe4", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            c1261700ipR3 = C1261720ipT.LIZ;
        }
        final Context applicationContext3 = AppContextManager.INSTANCE.getApplicationContext();
        if (c1261700ipR3.LJFF() && c1261700ipR3.LIZIZ() && Npth.isInit()) {
            C1261790ipa.LIZIZ();
            Npth.addTag("enable_hprof", "true");
            if (c1261700ipR3.LIZLLL()) {
                Npth.registerPreANRCallback(new InterfaceC1264830iuU() { // from class: X.0ipP
                    @Override // X.InterfaceC1264830iuU
                    public final void LIZ() {
                        Npth.addTag("anr_dump_hprof_start", "true");
                        SweepTask.LIZJ(this, c1261700ipR3.LJ(), System.currentTimeMillis(), true);
                    }
                });
            } else {
                Npth.registerANRCallback(new InterfaceC1258970il2() { // from class: X.0ipY
                });
            }
            if (c1261700ipR3.LIZ()) {
                Npth.registerPreANRCallback(new InterfaceC1264830iuU() { // from class: X.0ipO
                    @Override // X.InterfaceC1264830iuU
                    public final void LIZ() {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Context context3 = applicationContext3;
                        c1261700ipR3.LJ();
                        Map<String, String> mapLIZ = C1259060ilB.LIZ("anr");
                        mapLIZ.put("anr_time_stamp", String.valueOf(jCurrentTimeMillis));
                        InterfaceC1262660iqz interfaceC1262660iqzLIZ = C1262610iqu.LIZIZ.LIZ(1003);
                        if (interfaceC1262660iqzLIZ != null) {
                            interfaceC1262660iqzLIZ.LIZJ(context3, mapLIZ, true);
                        }
                    }
                });
            }
            if (c1261700ipR3.LIZJ()) {
                AnrManager.getInstance().registerListener(new AnrListener() { // from class: X.0ipQ
                    @Override // com.bytedance.sysoptimizer.anr.AnrListener
                    public final void onAnrChange(boolean z2, int i, AnrManager.AnrReason anrReason) {
                        if (z2 && i >= 4 && anrReason.getJavaMemUsage() >= c1261700ipR3.LJI() * 100) {
                            SweepTask.LIZJ(this, c1261700ipR3.LJI(), System.currentTimeMillis(), false);
                        }
                    }
                });
            }
        }
        LegoExecutor legoExecutor = LegoExecutor.INSTANCE;
        legoExecutor.getLegoHandler().postDelayed(new Runnable() { // from class: X.0iqj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final Context context3 = AppContextManager.INSTANCE.getApplicationContext();
                C1258960il1 c1258960il13 = C1258960il1.LIZ;
                Intrinsics.checkNotNullParameter(context3, "context");
                C1258960il1.LJFF.submit(new Runnable() { // from class: X.02fp
                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context4 = context3;
                        Intrinsics.checkNotNullParameter(context4, "$context");
                        try {
                            Result.m1866constructorimpl(Boolean.valueOf(FilesKt__UtilsKt.deleteRecursively(C689302fo.LIZIZ(context4))));
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.sw.t.anr1.swe", "cle1fil12", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                });
                HprofUploadImpl.Companion companion = HprofUploadImpl.LIZ;
                HprofUploadImpl.LIZIZ.execute(new Runnable() { // from class: X.0irC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AtomicInteger atomicInteger = HprofUploadImpl.LIZJ;
                        if (atomicInteger.get() == 0) {
                            atomicInteger.incrementAndGet();
                            String str = C1262970irU.LIZ;
                            Context context4 = context3;
                            Intrinsics.checkNotNullParameter(context4, "context");
                            try {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context4).getAbsolutePath());
                                sb.append('/');
                                sb.append("liko");
                                File file = new File(StringBuilderCache.release(sb));
                                if (file.exists()) {
                                    FileUtils.LJIIZILJ(file);
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.mem.hpr.mem37", "cleroosto1", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            }
                            HprofUploadImpl.LIZJ.decrementAndGet();
                        }
                    }
                });
                C1262590iqs c1262590iqs = C1262590iqs.LIZJ;
                synchronized (c1262590iqs) {
                    c1262590iqs.LIZ.execute(new Runnable() { // from class: X.0iqx
                        @Override // java.lang.Runnable
                        public final void run() {
                            Context context4 = context3;
                            Intrinsics.checkNotNullParameter(context4, "$context");
                            Iterator it = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) C1262930irQ.LIZ).values()).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1262660iqz) it.next()).LIZIZ(context4);
                            }
                        }
                    });
                }
            }
        }, 600000L);
        legoExecutor.getLegoHandler().postDelayed(new Runnable() { // from class: X.0ipV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1262610iqu.LIZIZ.LIZLLL();
            }
        }, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
    }

    @Override // X.C0HQ3
    public final void LIZ(CrashType crashType, String dataFilePath) {
        Intrinsics.checkNotNullParameter(crashType, "crashType");
        Intrinsics.checkNotNullParameter(dataFilePath, "dataFilePath");
        RigServiceImpl.LIZLLL().LIZIZ(new File(dataFilePath), "{}", 1002).observeOn(Schedulers.io()).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS78S1000000_27(dataFilePath, 5), 63), new AConsumerS114S0100000_27((Function1) AFLambdaS383S0000000_25.get$arr$(425), 63));
    }

    public static final void LIZJ(SweepTask sweepTask, double d, long j, boolean z) {
        try {
            if (sweepTask.a) {
                return;
            }
            Runtime runtime = Runtime.getRuntime();
            if (runtime != null) {
                int iFreeMemory = (int) (((runtime.totalMemory() - runtime.freeMemory()) * 100) / runtime.maxMemory());
                if (iFreeMemory >= d * 100) {
                    sweepTask.a = true;
                    Map<String, String> mapLIZ = C1259060ilB.LIZ("anr");
                    mapLIZ.put("anr_time_stamp", String.valueOf(j));
                    mapLIZ.put("heap_usage", String.valueOf(iFreeMemory));
                    Application application = ApplicationHolder.getApplication();
                    Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                    C1259060ilB.LIZIZ(application, 3, z, mapLIZ);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sw.swe6", "initAnrHprofDumper$dumpHprof", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
