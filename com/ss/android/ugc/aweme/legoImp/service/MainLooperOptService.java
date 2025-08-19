package com.ss.android.ugc.aweme.legoImp.service;

import X.C1268880j11;
import X.C1285850jSO;
import X.C1285860jSP;
import X.C1285900jST;
import X.C346801Gd;
import Y.ARunnableS155S0000000_27;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.MessageQueue;
import android.util.Printer;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.BootFinishOptLowDeviceAB;
import com.ss.android.ugc.aweme.experiment.ColdBootOptV3;
import com.ss.android.ugc.aweme.experiment.HFreqLooperOpt5AB;
import com.ss.android.ugc.aweme.experiment.HFreqPrinterOptAB;
import com.ss.android.ugc.aweme.experiment.MainThreadLooperPrinterExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoService;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.service.BootMessageScheduler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class MainLooperOptService implements LegoService {
    public static Printer C;
    public Handler a;
    public Handler b;
    public Handler c;
    public MessageQueue d;
    public BootMessageScheduler.WatchState e;
    public Choreographer g;
    public boolean h;

    /* renamed from: m, reason: collision with root package name */
    public Class<?> f10974m;
    public Class<?> n;
    public Class<?> o;
    public Class<?> p;
    public Class<?> q;
    public Class<?> r;
    public Method s;

    /* renamed from: t, reason: collision with root package name */
    public Method f10975t;
    public Method u;
    public Method v;
    public Field y;
    public Field z;
    public final Map<BootMessageScheduler.WatchState, Boolean> f = new HashMap();
    public final int i = 100;
    public final int j = 101;
    public boolean k = false;
    public boolean l = false;
    public int w = 0;
    public int x = 0;
    public boolean A = false;
    public final C1268880j11 B = new C1268880j11(this);

    @Override // com.ss.android.ugc.aweme.lego.LegoService, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoService.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoService, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoService.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return Task.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoService, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoService.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoService, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoService.CC.$default$getScheduleType(this);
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

    @Override // com.ss.android.ugc.aweme.lego.LegoService, com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ void run(Context context) {
        LegoService.CC.$default$run(this, context);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    /* loaded from: classes.dex */
    public class MainLooperOptReportTask implements LegoTask {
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
        public final /* synthetic */ int targetProcess() {
            return LegoComponent.CC.$default$targetProcess(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ TriggerType triggerType() {
            return TriggerType.TASK_BOOT_FINISH;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final WorkType type() {
            return WorkType.BOOT_FINISH;
        }

        public MainLooperOptReportTask() {
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) throws JSONException {
            if (((Boolean) BootFinishOptLowDeviceAB.LJII.getValue()).booleanValue()) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status_code", MainLooperOptService.this.w);
                jSONObject.put("error_code", MainLooperOptService.this.x);
                MonitorUtils.monitorEvent("main_looper_opt_service_state", jSONObject, null, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.mai39", "ru", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public class ResetTask implements LegoTask {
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
        public final /* synthetic */ int targetProcess() {
            return LegoComponent.CC.$default$targetProcess(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ TriggerType triggerType() {
            return TriggerType.TASK_BOOT_FINISH;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final WorkType type() {
            return WorkType.BOOT_FINISH;
        }

        public ResetTask() {
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            CrashlyticsWrapper.log("ResetTask");
            MainLooperOptService mainLooperOptService = MainLooperOptService.this;
            mainLooperOptService.h = false;
            mainLooperOptService.a = null;
            mainLooperOptService.b = null;
            mainLooperOptService.c = null;
            mainLooperOptService.d = null;
            mainLooperOptService.g = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoService
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    public final Method LIZJ() {
        if (this.f10975t == null) {
            this.f10975t = Class.class.getDeclaredMethod("getDeclaredField", String.class);
        }
        return this.f10975t;
    }

    public final Method LIZLLL() {
        if (this.u == null) {
            this.u = Field.class.getDeclaredMethod(FetchV3Method.METHOD_GET, Object.class);
        }
        return this.u;
    }

    public final Method LJ() {
        if (this.v == null) {
            this.v = AccessibleObject.class.getDeclaredMethod("setAccessible", Boolean.TYPE);
        }
        return this.v;
    }

    public MainLooperOptService() {
        this.h = true;
        try {
            this.g = Choreographer.getInstance();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.mai2", "<i", "java/lang/Exception", ProfileManager.VERSION);
            this.h = false;
        }
    }

    public final Printer LIZ() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.mai2", "gcupri6", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJIIIIZZ(int i) {
        this.x = i | this.x;
    }

    public final void LJIIJ(int i) {
        this.w = i | this.w;
    }

    public final void LJIIIZ(BootMessageScheduler.WatchState watchState) {
        if (this.h) {
            Lego lego = Lego.INSTANCE;
            if (lego.isColdBoot() && !lego.isBootFinish()) {
                this.e = watchState;
                ((HashMap) this.f).put(watchState, Boolean.FALSE);
            }
        }
    }

    public final Message LJFF(Message message) {
        try {
            Field declaredField = this.y;
            if (declaredField == null) {
                declaredField = this.q.getDeclaredField("next");
                declaredField.setAccessible(true);
                if (C346801Gd.LIZ()) {
                    this.y = declaredField;
                }
            }
            Object obj = declaredField.get(message);
            if (obj != null) {
                return (Message) obj;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.mai2", "gnexme", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            BootMessageScheduler.LIZJ();
            return null;
        }
    }

    public final void LJII(MessageQueue messageQueue) throws NoSuchFieldException, SecurityException {
        if (!BootMessageScheduler.LIZ.booleanValue()) {
            return;
        }
        try {
            Field declaredField = this.r.getDeclaredField("mMessages");
            declaredField.setAccessible(true);
            Message messageLJFF = (Message) declaredField.get(messageQueue);
            while (messageLJFF != null) {
                messageLJFF = LJFF(messageLJFF);
            }
            BootMessageScheduler.LIZJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.mai2", "pri3mes", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoService
    public final void init(Context context) throws NoSuchFieldException, SecurityException {
        Handler handler;
        Handler handler2;
        MessageQueue messageQueue;
        MessageQueue messageQueue2;
        Handler handler3;
        Handler handler4;
        int i;
        if (!((Boolean) MainThreadLooperPrinterExperiment.LIZLLL.getValue()).booleanValue()) {
            return;
        }
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.addTask(new MainLooperOptReportTask());
        transaction.commit();
        if (this.g == null) {
            LJIIIIZZ(1);
            return;
        }
        CrashlyticsWrapper.log("MainLooperOptService");
        Choreographer choreographer = this.g;
        if (choreographer != null) {
            choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0j16
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    C1259950imc c1259950imc = C997103oM.LIZ;
                    c1259950imc.LJI("cold_boot_main_resume_to_measure", false);
                    c1259950imc.LIZLLL("cold_boot_main_measure_duration", false);
                }
            });
            try {
                Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Choreographer").getDeclaredMethod("postCallbackDelayedInternal", Integer.TYPE, Object.class, Object.class, Long.TYPE);
                declaredMethod.setAccessible(true);
                Choreographer choreographer2 = this.g;
                Object[] objArr = new Object[4];
                if (ColdBootOptV3.LIZ(1) && Build.VERSION.SDK_INT >= 29) {
                    i = 4;
                } else {
                    i = 3;
                }
                objArr[0] = Integer.valueOf(i);
                objArr[1] = new ARunnableS155S0000000_27(39);
                objArr[2] = null;
                objArr[3] = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, choreographer2, objArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.se.mai2", "lmea", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        try {
            this.f10974m = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Choreographer");
            this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl");
            this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Handler");
            this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.MessageQueue");
            this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Message");
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.f10974m.getDeclaredMethod("currentActivityThread", new Class[0]), null, new Object[0]);
                Field declaredField = this.f10974m.getDeclaredField("mH");
                declaredField.setAccessible(true);
                handler = (Handler) declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.se.mai2", "hoacthhan", "java/lang/Throwable", ProfileManager.VERSION);
                th2.getMessage();
                BootMessageScheduler.LIZJ();
                handler = null;
            }
            this.a = handler;
            if (handler == null) {
                LJIIIIZZ(4);
                try {
                    if (this.s == null) {
                        this.s = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                    }
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke((Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.s, this.f10974m, new Object[]{"currentActivityThread", null}), null, new Object[0]);
                    Field field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZJ(), this.f10974m, new Object[]{"mH"});
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJ(), field, new Object[]{Boolean.TRUE});
                    handler4 = (Handler) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL(), field, new Object[]{objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2});
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.le.se.mai2", "hoacthhanusedou1ref1", "java/lang/Throwable", ProfileManager.VERSION);
                    th3.getMessage();
                    BootMessageScheduler.LIZJ();
                    handler4 = null;
                }
                this.a = handler4;
                if (handler4 == null) {
                    LJIIIIZZ(8);
                }
            }
            Choreographer choreographer3 = this.g;
            try {
                Field field2 = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZJ(), this.n, new Object[]{"mHandler"});
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJ(), field2, new Object[]{Boolean.TRUE});
                handler2 = (Handler) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL(), field2, new Object[]{choreographer3});
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.le.se.mai2", "hocho3hanusedou1ref1", "java/lang/Throwable", ProfileManager.VERSION);
                th4.getMessage();
                BootMessageScheduler.LIZJ();
                handler2 = null;
            }
            this.b = handler2;
            if (handler2 == null) {
                LJIIIIZZ(32);
                Choreographer choreographer4 = this.g;
                try {
                    Field declaredField2 = this.n.getDeclaredField("mHandler");
                    declaredField2.setAccessible(true);
                    handler3 = (Handler) declaredField2.get(choreographer4);
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.le.se.mai2", "hocho3han", "java/lang/Throwable", ProfileManager.VERSION);
                    th5.getMessage();
                    BootMessageScheduler.LIZJ();
                    handler3 = null;
                }
                this.b = handler3;
                if (handler3 == null) {
                    LJIIIIZZ(16);
                }
            }
            Handler handler5 = this.a;
            try {
                Field field3 = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZJ(), this.p, new Object[]{"mQueue"});
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJ(), field3, new Object[]{Boolean.TRUE});
                messageQueue = (MessageQueue) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL(), field3, new Object[]{handler5});
            } catch (Throwable th6) {
                CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.le.se.mai2", "homaimequusedou1ref1", "java/lang/Throwable", ProfileManager.VERSION);
                th6.getMessage();
                BootMessageScheduler.LIZJ();
                messageQueue = null;
            }
            this.d = messageQueue;
            if (messageQueue == null) {
                LJIIIIZZ(128);
                Handler handler6 = this.a;
                try {
                    Field declaredField3 = this.p.getDeclaredField("mQueue");
                    declaredField3.setAccessible(true);
                    messageQueue2 = (MessageQueue) declaredField3.get(handler6);
                } catch (Throwable th7) {
                    CatcherTrace.reportThrowable(th7, "c.s.a.u.aw.le.se.mai2", "homaimequ", "java/lang/Throwable", ProfileManager.VERSION);
                    th7.getMessage();
                    BootMessageScheduler.LIZJ();
                    messageQueue2 = null;
                }
                this.d = messageQueue2;
                if (messageQueue2 == null) {
                    LJIIIIZZ(64);
                }
            }
            if (this.a != null && this.d != null && this.b != null) {
                for (BootMessageScheduler.WatchState watchState : BootMessageScheduler.WatchState.values()) {
                    ((HashMap) this.f).put(watchState, Boolean.FALSE);
                }
                Map<BootMessageScheduler.WatchState, Boolean> map = this.f;
                BootMessageScheduler.WatchState watchState2 = BootMessageScheduler.WatchState.WATCH_INIT;
                ((HashMap) map).put(watchState2, Boolean.TRUE);
                this.e = watchState2;
                boolean zLIZIZ = HFreqPrinterOptAB.LIZIZ();
                if (!this.A) {
                    if (zLIZIZ) {
                        if (HFreqLooperOpt5AB.LIZ()) {
                            C1285850jSO.LJIIIIZZ();
                        }
                        C1268880j11 c1268880j11 = this.B;
                        C1285900jST c1285900jST = C1285860jSP.LJII;
                        if (c1285900jST != null) {
                            c1285900jST.addMessageObserver(c1268880j11);
                        }
                    } else {
                        Printer printerLIZ = LIZ();
                        C = printerLIZ;
                        if (printerLIZ == this.B) {
                            C = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().setMessageLogging(this.B);
                    }
                    LJIIJ(1);
                    if (!zLIZIZ && LIZ() != this.B) {
                        LJIIIIZZ(4096);
                    }
                } else {
                    LJIIIIZZ(256);
                }
            }
            Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
            taskTransaction.addTask((LegoTask) new ResetTask());
            taskTransaction.commit();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.mai2", "in", "java/lang/Exception", ProfileManager.VERSION);
            LJIIIIZZ(2);
        }
    }

    public final boolean LJI(Handler handler, MessageQueue messageQueue, int i) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = this.z;
            if (declaredField == null) {
                declaredField = this.r.getDeclaredField("mMessages");
                declaredField.setAccessible(true);
                if (C346801Gd.LIZ()) {
                    this.z = declaredField;
                }
            }
            Message messageLJFF = (Message) declaredField.get(messageQueue);
            while (messageLJFF != null) {
                if (messageLJFF.what == i && messageLJFF.getTarget() == handler) {
                    Message messageObtain = Message.obtain(messageLJFF);
                    QmiHandler.removeMessages2(handler, messageLJFF.what);
                    AsyncStackHandler.sendMessageAtFrontOfQueue(handler, messageObtain);
                    return true;
                }
                messageLJFF = LJFF(messageLJFF);
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.mai2", "movmetfro", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            BootMessageScheduler.LIZJ();
            return false;
        }
    }
}
