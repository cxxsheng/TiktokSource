package com.ss.android.ugc.aweme.legoImp.service;

import X.C0HM7;
import X.C0HM8;
import X.C1268890j12;
import X.C1285850jSO;
import X.C1285860jSP;
import X.C1285900jST;
import Y.ARunnableS155S0000000_27;
import Y.ARunnableS363S0100000_27;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.util.Printer;
import android.view.Choreographer;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.BootFinishOptLowDeviceAB;
import com.ss.android.ugc.aweme.experiment.ColdBootOptV3;
import com.ss.android.ugc.aweme.experiment.HFreqLooperOpt5AB;
import com.ss.android.ugc.aweme.experiment.HFreqPrinterOptAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoService;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.helper.ReflectHelper;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class BootMessageService implements LegoService {

    /* renamed from: t, reason: collision with root package name */
    public static boolean f10972t;
    public static boolean u;
    public static int v;
    public static Printer w;
    public boolean a;
    public boolean b;
    public Class<?> c;
    public Class<?> d;
    public MessageQueue e;
    public Handler f;
    public Choreographer g;
    public Handler h;
    public Handler i;
    public Field j;
    public Field k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f10973m;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final C1268890j12 s = new C1268890j12(this);
    public final boolean[] n = new boolean[6];

    public static void LIZ(Object obj, Method method, Object[] objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (HeliosOptimize.shouldSkip(110000, method)) {
            method.invoke(obj, objArr);
            return;
        }
        Object[] objArr2 = {obj, objArr};
        if (HeliosOptimize.shouldSkip(110000, method, objArr2)) {
            method.invoke(obj, objArr);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(true, "(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;");
        extraInfo.setHashTokenValue(-1963370636);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(110000, "java/lang/reflect/Method", "invoke", method, objArr2, "java.lang.Object", extraInfo);
        if (!resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(110000, "java/lang/reflect/Method", "invoke", method, objArr2, method.invoke(obj, objArr), extraInfo, true);
        } else {
            heliosApiHook.postInvoke(110000, "java/lang/reflect/Method", "invoke", method, objArr2, resultPreInvoke.getReturnValue(), extraInfo, false);
            resultPreInvoke.getReturnValue();
        }
    }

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
    public final class BootFinishTask implements LegoTask {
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

        public BootFinishTask() {
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) throws JSONException {
            if (!((Boolean) BootFinishOptLowDeviceAB.LJII.getValue()).booleanValue()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status_code", BootMessageService.this.l);
                    jSONObject.put("error_code", BootMessageService.this.f10973m);
                    MonitorUtils.monitorEvent("main_looper_opt_service_state", jSONObject, null, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.boo12", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (BootMessageService.this.q) {
                CrashlyticsWrapper.log("BootFinishTask");
                BootMessageService.this.LJIIJJI();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoService
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    public static final class VRIHandler extends Handler {
        public final Handler LIZ;
        public ViewParent LIZIZ;
        public long LIZJ;
        public boolean LIZLLL;
        public final boolean LJ;

        private void handleMessageImpl(Message message) {
        }

        @Override // android.os.Handler
        public final String toString() {
            if (BootMessageService.v == 0) {
                return super.toString();
            }
            return "VRI";
        }

        public final void LIZJ() {
            if (this.LIZLLL) {
                boolean z = false;
                this.LIZLLL = false;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unHookVRI[");
                sb.append(this.LJ);
                sb.append("]: ");
                if (this.LIZIZ != null) {
                    z = true;
                }
                sb.append(z);
                StringBuilderCache.release(sb);
                ViewParent viewParent = this.LIZIZ;
                if (viewParent != null) {
                    C0HM8.LIZ(viewParent, this.LIZJ, this.LIZ);
                    this.LIZIZ = null;
                }
            }
        }

        @Override // android.os.Handler
        public final String getMessageName(Message message) {
            return this.LIZ.getMessageName(message);
        }

        public VRIHandler(Handler handler) {
            super(handler.getLooper());
            this.LIZ = handler;
            this.LJ = BootMessageScheduler.LJI;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (this.LIZLLL) {
                if (message.what == 3) {
                    LIZJ();
                } else if (this.LJ) {
                    LIZ(message, false);
                }
            }
            this.LIZ.handleMessage(message);
        }

        public final void LIZ(Message message, boolean z) {
            String str;
            if (hasMessages(6)) {
                removeMessages(6);
                Message messageObtainMessage = this.LIZ.obtainMessage(6);
                StringBuilder sb = StringBuilderCache.get();
                if (z) {
                    str = "S:";
                } else {
                    str = "H:";
                }
                sb.append(str);
                sb.append(message.what);
                StringBuilderCache.release(sb);
                this.LIZ.sendMessageAtFrontOfQueue(messageObtainMessage);
                LIZJ();
            }
        }

        public final void LIZIZ(ViewParent viewParent, Field field) {
            long jLongValue;
            C0HM8.LIZ.getClass();
            Object objLIZIZ = C0HM7.LIZIZ(C0HM7.LIZ(C0HM8.LIZIZ, "objectFieldOffset", Field.class), C0HM8.LIZJ, field);
            if (objLIZIZ == null) {
                jLongValue = 0;
            } else {
                jLongValue = ((Long) objLIZIZ).longValue();
            }
            this.LIZJ = jLongValue;
            C0HM8.LIZ(viewParent, jLongValue, this);
            this.LIZIZ = viewParent;
            this.LIZLLL = true;
        }

        @Override // android.os.Handler
        public final boolean sendMessageAtTime(Message message, long j) {
            if (this.LJ) {
                if (this.LIZLLL) {
                    if (message.what == 6) {
                        boolean zSendMessageAtFrontOfQueue = this.LIZ.sendMessageAtFrontOfQueue(message);
                        LIZJ();
                        return zSendMessageAtFrontOfQueue;
                    }
                    LIZ(message, true);
                    return this.LIZ.sendMessageAtTime(message, j);
                }
                return this.LIZ.sendMessageAtTime(message, j);
            }
            if (this.LIZLLL) {
                if (message.what == 6) {
                    boolean zSendMessageAtFrontOfQueue2 = this.LIZ.sendMessageAtFrontOfQueue(message);
                    LIZJ();
                    return zSendMessageAtFrontOfQueue2;
                }
                return this.LIZ.sendMessageAtTime(message, j);
            }
            return this.LIZ.sendMessageAtTime(message, j);
        }
    }

    public BootMessageService() {
        this.p = true;
        if (!f10972t) {
            try {
                this.g = Choreographer.getInstance();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.boo1", "<i", "java/lang/Exception", ProfileManager.VERSION);
                this.p = false;
            }
        }
    }

    public final void LIZLLL() {
        boolean z;
        if (this.g == null) {
            this.g = Choreographer.getInstance();
        }
        if (this.h == null) {
            this.h = LJIIIIZZ(this.g);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ensureFrameHandler: ");
            if (this.h != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            StringBuilderCache.release(sb);
            BootMessageScheduler.LIZJ();
            if (this.h == null) {
                LJIIL(16);
            }
        }
    }

    public final Field LJ() throws NoSuchFieldException, SecurityException {
        if (this.k == null) {
            try {
                Field declaredField = MessageQueue.class.getDeclaredField("mMessages");
                declaredField.setAccessible(true);
                this.k = declaredField;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.boo1", "ensmqmefil5", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
                BootMessageScheduler.LIZJ();
            }
            BootMessageScheduler.LIZJ();
        }
        return this.k;
    }

    public final Field LJFF() throws NoSuchFieldException, SecurityException {
        if (this.j == null) {
            try {
                Field declaredField = Message.class.getDeclaredField("next");
                declaredField.setAccessible(true);
                this.j = declaredField;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.boo1", "ensnexfil5", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
                BootMessageScheduler.LIZJ();
            }
            BootMessageScheduler.LIZJ();
        }
        return this.j;
    }

    public final Printer LJI() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.boo1", "gcupri6", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJIIJJI() {
        this.p = false;
        this.f = null;
        this.h = null;
        Handler handler = this.i;
        if (handler != null) {
            if (u && (handler instanceof VRIHandler)) {
                int i = v;
                if (i == 0 || i == 1) {
                    ((VRIHandler) handler).LIZJ();
                    this.i = null;
                } else if (i == 2) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "BootMessageService_resetVri");
                    transmitHandler.postDelayed(new ARunnableS363S0100000_27(this, 51), 60000L);
                }
            } else {
                this.i = null;
            }
        }
        this.e = null;
        this.g = null;
    }

    public final void LJIIL(int i) {
        this.f10973m = i | this.f10973m;
    }

    public final void LJIILIIL(int i) {
        this.l = i | this.l;
    }

    public final Message LJII(Message message) throws IllegalAccessException, IllegalArgumentException {
        try {
            Object obj = LJFF().get(message);
            if (obj != null) {
                return (Message) obj;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.boo1", "gnexme", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            BootMessageScheduler.LIZJ();
            return null;
        }
    }

    public final Handler LJIIIIZZ(Choreographer choreographer) {
        try {
            Field declaredField = Choreographer.class.getDeclaredField("mHandler");
            declaredField.setAccessible(true);
            return (Handler) declaredField.get(choreographer);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.se.boo1", "hocho3han", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
            BootMessageScheduler.LIZJ();
            return null;
        }
    }

    public final void LJIIJ(MessageQueue messageQueue) {
        if (!BootMessageScheduler.LIZ.booleanValue()) {
            return;
        }
        try {
            Message messageLJII = (Message) LJ().get(messageQueue);
            while (messageLJII != null) {
                messageLJII = LJII(messageLJII);
            }
            BootMessageScheduler.LIZJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.boo1", "pri3mes", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZJ(Message message) {
        try {
            Object instanceField = ReflectHelper.getInstanceField(message.obj.getClass(), "mLifecycleStateRequest", message.obj);
            if (instanceField != null) {
                if (instanceField.getClass().getName().contains("PauseActivityItem")) {
                    this.a = true;
                } else if (this.a && instanceField.getClass().getName().contains("ResumeActivityItem")) {
                    this.b = true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.boo1", "dee2msch", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoService
    public final void init(Context context) throws NoSuchFieldException, SecurityException {
        Handler handler;
        int i;
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoTask) new BootFinishTask());
        transaction.commit();
        if (!f10972t && this.g == null) {
            LJIIL(1);
            return;
        }
        CrashlyticsWrapper.log("BootMessageService");
        Choreographer choreographer = this.g;
        if (choreographer != null) {
            choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0j15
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
                objArr[1] = new ARunnableS155S0000000_27(38);
                objArr[2] = null;
                objArr[3] = 0;
                LIZ(choreographer2, declaredMethod, objArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.se.boo1", "lmea", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        try {
            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl");
            try {
                Object objInvoke = this.c.getDeclaredMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                Field declaredField = this.c.getDeclaredField("mH");
                declaredField.setAccessible(true);
                handler = (Handler) declaredField.get(objInvoke);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.se.boo1", "hoacthhan", "java/lang/Throwable", ProfileManager.VERSION);
                th2.getMessage();
                BootMessageScheduler.LIZJ();
                handler = null;
            }
            this.f = handler;
            if (handler == null) {
                LJIIL(4);
            }
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            MessageQueue queue = looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper.getQueue();
            this.e = queue;
            if (queue == null) {
                LJIIL(64);
            }
            if (!f10972t) {
                Handler handlerLJIIIIZZ = LJIIIIZZ(this.g);
                this.h = handlerLJIIIIZZ;
                if (handlerLJIIIIZZ == null) {
                    LJIIL(16);
                }
            }
            if (ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) != ThreadMethodProxy.currentThread()) {
                LJ();
                LJFF();
            }
            if (this.f != null && this.e != null && (f10972t || this.h != null)) {
                BootMessageScheduler.LIZJ();
                boolean[] zArr = this.n;
                zArr[0] = true;
                zArr[1] = false;
                zArr[2] = false;
                zArr[3] = false;
                zArr[4] = false;
                zArr[5] = false;
                this.o = 0;
                boolean zLIZIZ = HFreqPrinterOptAB.LIZIZ();
                if (!this.r) {
                    if (zLIZIZ) {
                        if (HFreqLooperOpt5AB.LIZ()) {
                            C1285850jSO.LJIIIIZZ();
                        }
                        C1268890j12 c1268890j12 = this.s;
                        C1285900jST c1285900jST = C1285860jSP.LJII;
                        if (c1285900jST != null) {
                            c1285900jST.addMessageObserver(c1268890j12);
                        }
                    } else {
                        Printer printerLJI = LJI();
                        w = printerLJI;
                        if (printerLJI == this.s) {
                            w = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().setMessageLogging(this.s);
                    }
                    LJIILIIL(1);
                    if (!zLIZIZ && LJI() != this.s) {
                        LJIIL(4096);
                    }
                } else {
                    LJIIL(256);
                }
            }
            this.q = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.boo1", "inenv", "java/lang/Exception", ProfileManager.VERSION);
            LJIIL(2);
        }
    }

    public final boolean LJIIIZ(boolean z, Handler handler, MessageQueue messageQueue, int i) {
        if (z && handler == null) {
            LIZLLL();
            handler = this.h;
        }
        try {
            Message messageLJII = (Message) LJ().get(messageQueue);
            boolean z2 = true;
            while (messageLJII != null) {
                if (z2 && z && messageLJII.getTarget() == null) {
                    BootMessageScheduler.LIZJ();
                    return true;
                }
                if (messageLJII.what != i || messageLJII.getTarget() != handler) {
                    messageLJII = LJII(messageLJII);
                    z2 = false;
                } else {
                    if (z2) {
                        BootMessageScheduler.LIZJ();
                        return true;
                    }
                    Message messageObtain = Message.obtain(messageLJII);
                    messageObtain.setAsynchronous(messageLJII.isAsynchronous());
                    QmiHandler.removeMessages2(handler, messageLJII.what, messageLJII.obj);
                    AsyncStackHandler.sendMessageAtFrontOfQueue(handler, messageObtain);
                    if (i == 159) {
                        LIZJ(messageObtain);
                    }
                    return true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.se.boo1", "movmetfro", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            BootMessageScheduler.LIZJ();
        }
        return false;
    }
}
