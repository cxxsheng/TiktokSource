package com.ss.android.ugc.aweme.legoImp.task;

import X.C02T7;
import X.C02TB;
import X.C385001Uv;
import X.C653502a2;
import X.C666902cC;
import X.C667302cG;
import X.C667402cH;
import X.C667502cI;
import X.C667802cL;
import X.HandlerC653402a1;
import X.InterfaceC653602a3;
import X.RunnableC653902a6;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.horae.common.Logger;
import com.bytedance.platform.horae.java_impl.async.AsyncMessageHandleUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemepaas_adapt.DouyinLauncherFlavorService;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public class HoraeInitTask implements LegoTask {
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
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return DouyinLauncherFlavorService.LJJ().LJII();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        if (!C385001Uv.LJ("ab_repo_cold_boot").LIZ("horae_init_sub_process", "com/ss/android/ugc/aweme/legoImp/task/HoraeInitTask$HoraeInitSubProcess", "ExpGroup2", true)) {
            return 1;
        }
        return 233832311;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Collection hashSet;
        if (!C667502cI.LIZ) {
            return;
        }
        if (!ProcessUtils.isMainProcess(context) && !C385001Uv.LJ("ab_repo_cold_boot").LIZ("horae_init_sub_process", "com/ss/android/ugc/aweme/legoImp/task/HoraeInitTask$HoraeInitSubProcess", "ExpGroup2", true)) {
            return;
        }
        HashSet hashSet2 = new HashSet();
        hashSet2.add("com.bytedance.feedbackerlib.service.FloatWindowService");
        hashSet2.add("com.huawei.MessageService");
        hashSet2.add("com.ss.android.ugc.aweme.live.livehostimpl.BgBroadcastService");
        if (AppContextManager.INSTANCE.isHotsoon()) {
            try {
                Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.thanos.ThanosApplication").getDeclaredMethod("isRestartEffectInfoFileOrActivatedInfoFileExist", new Class[0]);
                declaredMethod.setAccessible(true);
                if (((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0])).booleanValue()) {
                    Method declaredMethod2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.thanos.v2.util.ThanosCommonApi").getDeclaredMethod("getAllServiceNamesWhichNeedBeIgnoredInHorae", new Class[0]);
                    declaredMethod2.setAccessible(true);
                    hashSet = (Set) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, null, new Object[0]);
                    if (hashSet != null) {
                    }
                } else {
                    hashSet = new HashSet();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.hor2", "gthaigli", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                hashSet = new HashSet();
            }
            hashSet2.addAll(hashSet);
        }
        try {
            C667302cG c667302cG = (C667302cG) C385001Uv.LJ("ab_repo_cold_boot").LJII("horae_ignore_config", "com/ss/android/ugc/aweme/legoImp/task/HoraeInitTask$HoraeIgnoreConfig", C667302cG.class, null, "ExpGroup2");
            if (c667302cG != null && !CollectionUtils.isEmpty(c667302cG.LIZ)) {
                hashSet2.addAll(new HashSet(c667302cG.LIZ));
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.hor2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
        new Object() { // from class: X.02cF
            public Set<String> LIZ;
        };
        boolean z = C667402cH.LIZ;
        InterfaceC653602a3 interfaceC653602a3 = new InterfaceC653602a3() { // from class: X.02cM
        };
        C666902cC c666902cC = new C666902cC(false, interfaceC653602a3, "double_turbo_quicken_engine", hashSet2, z);
        Application application = (Application) context;
        if (C667802cL.LIZIZ == null) {
            synchronized (C667802cL.class) {
                if (C667802cL.LIZIZ == null) {
                    C667802cL.LIZIZ = new C667802cL(application);
                }
            }
        }
        C667802cL c667802cL = C667802cL.LIZIZ;
        String str = c666902cC.LIZ;
        if (!c667802cL.LIZ) {
            if (!TextUtils.isEmpty(str)) {
                c667802cL.LIZ = true;
                AsyncMessageHandleUtils.setNoOptList(hashSet2);
                final RunnableC653902a6 runnableC653902a6LIZ = RunnableC653902a6.LIZ();
                if (!runnableC653902a6LIZ.b) {
                    runnableC653902a6LIZ.d = interfaceC653602a3;
                    runnableC653902a6LIZ.b = true;
                    runnableC653902a6LIZ.e = z;
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(str);
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    C653502a2 c653502a2 = C653502a2.c;
                    c653502a2.getClass();
                    try {
                        Handler handler = (Handler) C02TB.LIZJ();
                        Field fieldLIZ = C02T7.LIZ(Handler.class, "mCallback");
                        c653502a2.b = (Handler.Callback) fieldLIZ.get(handler);
                        fieldLIZ.set(handler, c653502a2);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.pla.horae.java_impl.asy.AsyncServiceTrackMonitor", "st", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    runnableC653902a6LIZ.c = pthreadHandlerThreadV2.getLooper();
                    TransmitHandler transmitHandler = new TransmitHandler(runnableC653902a6LIZ.c) { // from class: X.02a1
                        public final Map<String, List<Message>> r = new HashMap();

                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                LJII(message);
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        public static void LJI(C654302aA c654302aA) {
                            try {
                                C653502a2 c653502a22 = C653502a2.c;
                                ((ArrayList) c653502a22.a).add(c654302aA);
                                if (((ArrayList) c653502a22.a).size() > 100) {
                                    ((ArrayList) c653502a22.a).subList(0, 50).clear();
                                }
                            } catch (Throwable th4) {
                                CatcherTrace.reportThrowable(th4, "c.b.pla.horae.java_impl.asy.AsyncScheduleCenter", "addServiceFollowBean", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }

                        public final void LJII(Message message) {
                            super.handleMessage(message);
                            Object obj = message.obj;
                            if (obj instanceof Message) {
                                final Message message2 = (Message) obj;
                                if (AsyncMessageHandleUtils.isServiceOrReceiverMessage(message2)) {
                                    C654302aA c654302aALIZ = C654302aA.LIZ(message2);
                                    if (TextUtils.isEmpty(c654302aALIZ.LIZ)) {
                                        List arrayList = (List) ((HashMap) this.r).get(c654302aALIZ.LIZLLL);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(message2);
                                        ((HashMap) this.r).put(c654302aALIZ.LIZLLL, arrayList);
                                        Logger.LIZ();
                                        return;
                                    }
                                    System.currentTimeMillis();
                                    InterfaceC653602a3 interfaceC653602a32 = RunnableC653902a6.LIZ().d;
                                    AsyncMessageHandleUtils.handleMessage(message2);
                                    LJI(c654302aALIZ);
                                    if (interfaceC653602a32 != null) {
                                        System.currentTimeMillis();
                                    }
                                    List<Message> list = (List) ((HashMap) this.r).get(c654302aALIZ.LIZLLL);
                                    if (list != null && message2.what == 114) {
                                        for (Message message3 : list) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("Hint reverse message's father = ");
                                            sb.append(c654302aALIZ);
                                            sb.append("so fix it!");
                                            StringBuilderCache.release(sb);
                                            Logger.LIZ();
                                            c654302aALIZ = C654302aA.LIZ(message3);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("After father message now service follow bean is ");
                                            sb2.append(c654302aALIZ);
                                            StringBuilderCache.release(sb2);
                                            Logger.LIZ();
                                            System.currentTimeMillis();
                                            AsyncMessageHandleUtils.handleMessage(message3);
                                            if (interfaceC653602a32 != null) {
                                                System.currentTimeMillis();
                                            }
                                            LJI(c654302aALIZ);
                                        }
                                        list.clear();
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("Handle message ");
                                    sb3.append(message2);
                                    StringBuilderCache.release(sb3);
                                    Logger.LIZ();
                                    return;
                                }
                                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                QmiHandler.setName2(transmitHandler2, "AsyncScheduleCenter_com_bytedance_platform_horae_java_impl_async_AsyncScheduleCenter_fork_by_async_handleMessage");
                                AsyncStackHandler.postAtFrontOfQueue(transmitHandler2, new Runnable() { // from class: X.02a0
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        AsyncMessageHandleUtils.handleMessage(message2);
                                    }
                                });
                            }
                        }
                    };
                    QmiHandler.setName2(transmitHandler, "AsyncServiceScheduleManager_start_mScheduleCenter");
                    runnableC653902a6LIZ.a = (HandlerC653402a1) transmitHandler;
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    runnableC653902a6LIZ.a.post(new Runnable() { // from class: X.02aE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws InterruptedException {
                            try {
                                Logger.LIZ();
                                countDownLatch.await();
                                Logger.LIZ();
                            } catch (InterruptedException e) {
                                CatcherTrace.reportThrowable(e, "c.b.pla.horae.java_impl.asy.AsyncServiceScheduleManager$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    });
                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler2, "AsyncServiceScheduleManager_start");
                    AsyncStackHandler.postAtFrontOfQueue(transmitHandler2, new Runnable() { // from class: X.02aF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            countDownLatch.countDown();
                            Logger.LIZ();
                        }
                    });
                    runnableC653902a6LIZ.a.postDelayed(runnableC653902a6LIZ, 2000L);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("Parameter threadName can not be null!");
        }
    }
}
