package com.ss.android.ugc.aweme.legoImp.task.allProcessTask;

import X.C0IHH;
import X.C0IHI;
import X.C0IHJ;
import X.C0IHK;
import X.C0IHL;
import X.C0IHO;
import X.C385001Uv;
import X.C468170IHk;
import android.app.Application;
import android.content.Context;
import android.database.CursorWindow;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.godzilla.anr.sp.ConcurrentLinkedQueueProxy;
import com.bytedance.platform.godzilla.anr.sp.LinkedListProxyForFinishers;
import com.bytedance.platform.godzilla.anr.sp.LinkedListProxyForWorks;
import com.bytedance.platform.godzilla.common.Logger;
import com.bytedance.platform.godzilla.crash.boostcrash.impl.InstrumentationWrapper;
import com.bytedance.platform.godzilla.plugin.StartType;
import com.bytedance.platform.godzilla.sysopt.PthreadCreateHook;
import com.bytedance.platform.godzilla.sysopt.UbsanOpt;
import com.bytedance.platform.godzilla.utils.FieldUtils;
import com.bytedance.platform.godzilla.utils.MethodUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.crash.LooperProtectEnhanceThrowable;
import com.ss.android.ugc.aweme.experiment.DepthsDisableInstrumentationProxyExperiment;
import com.ss.android.ugc.aweme.experiment.OpenThreadCreateHookPluginAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.settings.ArrayIndexOOBSettings;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeoutException;
import kotlin.Lazy;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public final class InitGodzilla implements LegoTask {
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
        return 233832311;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0IHa] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        final Application application = ApplicationHolder.getApplication();
        C0IHI c0ihi = new C0IHI(application);
        if (!ToolUtils.LJJIIZ(application) || !((Boolean) DepthsDisableInstrumentationProxyExperiment.LIZ.getValue()).booleanValue()) {
            c0ihi.LIZ(new C0IHK() { // from class: X.0IHG
                @Override // X.C0IHK
                public final String LIZIZ() {
                    return "ProviderInstalledFailedPlugin";
                }

                @Override // X.C0IHK
                public final void LIZLLL() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                    InstrumentationWrapper.startFix();
                    Logger.LIZ();
                }

                @Override // X.C0IHK
                public final void LIZJ(Application application2) {
                    InstrumentationWrapper.registerExceptionCatcher(new C0IHH() { // from class: X.0IHF
                        public static final List<String> LIZ;

                        @Override // X.C0IHH
                        public final void registerCondition() {
                        }

                        static {
                            ArrayList arrayList = new ArrayList();
                            LIZ = arrayList;
                            arrayList.add("FILE_PROVIDER_PATHS");
                            arrayList.add("NullPointerException");
                            arrayList.add("Failed to resolve canonical path");
                            arrayList.add("android.os.DeadSystemException");
                            arrayList.add("Package manager has died");
                        }

                        @Override // X.C0IHH
                        public final boolean LIZ(Object obj, Throwable th) {
                            for (StackTraceElement stackTraceElement : ThreadMethodProxy.currentThread().getStackTrace()) {
                                if (stackTraceElement.getMethodName().contains("installProvider") && th != null) {
                                    String string = th.toString();
                                    Iterator it = ((ArrayList) LIZ).iterator();
                                    while (it.hasNext()) {
                                        String str = (String) it.next();
                                        if (string.contains(str)) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("Hint the crash ");
                                            sb.append(str);
                                            StringBuilderCache.release(sb);
                                            Logger.LIZIZ(Logger.Level.DEBUG);
                                            return true;
                                        }
                                    }
                                }
                            }
                            return false;
                        }
                    });
                    InstrumentationWrapper.registerExceptionCatcher(new C0IHH() { // from class: X.0HE9
                        @Override // X.C0IHH
                        public final void registerCondition() {
                        }

                        @Override // X.C0IHH
                        public final boolean LIZ(Object obj, Throwable th) {
                            StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
                            if (th instanceof ClassNotFoundException) {
                                for (StackTraceElement stackTraceElement : stackTrace) {
                                    if (stackTraceElement.getMethodName().contains("installProvider")) {
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                    });
                }
            });
        }
        if (!C385001Uv.LJ("ab_repo_cold_boot").LIZ("init_godzilla_opt", "com/ss/android/ugc/aweme/experiment/GodzillaOpt", "default", false) || Build.VERSION.SDK_INT == 29) {
            c0ihi.LIZ(new C0IHK() { // from class: X.02VZ
                @Override // X.C0IHK
                public final String LIZIZ() {
                    return "UbsanOptPlugin";
                }

                @Override // X.C0IHK
                public final void LIZJ(Application application2) {
                }

                @Override // X.C0IHK
                public final void LIZLLL() {
                    Logger.LIZ();
                    String hexString = Long.toHexString(79531005658441L);
                    if (hexString != null && !hexString.equals("")) {
                        String strReplace = hexString.replace(" ", "");
                        int length = strReplace.length() / 2;
                        byte[] bArr = new byte[length];
                        for (int i = 0; i < length; i++) {
                            int i2 = i * 2;
                            try {
                                bArr[i] = (byte) (Integer.parseInt(strReplace.substring(i2, i2 + 2), 16) & 255);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.pla.god.sysopt.UbsanOptPlugin", "hexStringToString", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        try {
                            strReplace = new String(bArr, "UTF-8");
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.pla.god.sysopt.UbsanOptPlugin", "hexStringToString", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                        if (Build.MANUFACTURER.toUpperCase().contains(strReplace) && Build.VERSION.SDK_INT == 29) {
                            UbsanOpt.start();
                        }
                    }
                }
            });
        }
        c0ihi.LIZ(new C0IHK() { // from class: X.0IHP
            @Override // X.C0IHK
            public final String LIZIZ() {
                return "SpPlugin";
            }

            @Override // X.C0IHK
            public final void LIZLLL() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                Field declaredField;
                ConcurrentLinkedQueue concurrentLinkedQueue;
                int i = Build.VERSION.SDK_INT;
                if (i < 26) {
                    try {
                        declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.QueuedWork").getDeclaredField("sPendingWorkFinishers");
                        try {
                            declaredField.setAccessible(true);
                            concurrentLinkedQueue = (ConcurrentLinkedQueue) declaredField.get(null);
                            if (concurrentLinkedQueue != null) {
                                try {
                                    declaredField.set(null, new ConcurrentLinkedQueueProxy(concurrentLinkedQueue));
                                } catch (Exception e) {
                                    e = e;
                                    CatcherTrace.reportThrowable(e, "c.b.pla.god.anr1.sp.QueuedWorkProxyBelowAndroid0", "replaceQueueWorkPendingWorkFinishers", "java/lang/Exception", ProfileManager.VERSION);
                                    if (concurrentLinkedQueue != null && declaredField != null) {
                                        try {
                                            declaredField.set(null, concurrentLinkedQueue);
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.b.pla.god.anr1.sp.QueuedWorkProxyBelowAndroid0", "replaceQueueWorkPendingWorkFinishers", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                    Logger.LIZ();
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            concurrentLinkedQueue = null;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        declaredField = null;
                        concurrentLinkedQueue = null;
                    }
                } else if (i < 29) {
                    try {
                        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.QueuedWork");
                        Field field = FieldUtils.getField(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "sFinishers");
                        if (field != null) {
                            field.setAccessible(true);
                            LinkedList linkedList = (LinkedList) field.get(null);
                            if (linkedList != null) {
                                field.set(null, new LinkedListProxyForFinishers(linkedList));
                            }
                            Field field2 = FieldUtils.getField(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "sWork");
                            if (field2 != null) {
                                field2.setAccessible(true);
                                LinkedList linkedList2 = (LinkedList) field2.get(null);
                                if (linkedList2 != null) {
                                    LinkedListProxyForWorks linkedListProxyForWorks = new LinkedListProxyForWorks(linkedList2);
                                    C0IHR.LIZIZ = linkedListProxyForWorks;
                                    field2.set(null, linkedListProxyForWorks);
                                }
                                Method accessibleMethod = MethodUtils.getAccessibleMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getHandler", new Class[0]);
                                if (accessibleMethod != null) {
                                    accessibleMethod.setAccessible(true);
                                    Handler handler = (Handler) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(accessibleMethod, null, new Object[0]);
                                    C0IHR.LIZ = handler;
                                    C0IHR.LIZ(handler);
                                }
                            }
                        }
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.pla.god.anr1.sp.QueuedWorkProxyAboveOrEqualsAndroid0", "replacesFinishersAndsWork", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                Logger.LIZ();
            }

            @Override // X.C0IHK
            public final void LIZJ(Application application2) {
            }
        });
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        c0ihi.LIZ(new C0IHK(application) { // from class: X.02VA
            public final Application LIZ;

            @Override // X.C0IHK
            public final String LIZIZ() {
                return "DeadSystemExceptionPlugin";
            }

            /* JADX WARN: Type inference failed for: r7v0, types: [X.02VD, X.02VH] */
            /* JADX WARN: Type inference failed for: r8v2, types: [X.02VB, X.02VD] */
            @Override // X.C0IHK
            public final void LIZLLL() {
                final ?? r7 = new C02VD() { // from class: X.02VH
                    static {
                        int i = 0;
                        C02VD.LIZJ("getNetworkCapabilities", new C02VI(i) { // from class: X.02VG
                            @Override // X.C02VI
                            public final Object LIZIZ(Object obj, Method method, Object[] objArr) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(method.getName());
                                sb.append(" is called!");
                                StringBuilderCache.release(sb);
                                Logger.LIZ();
                                return null;
                            }
                        });
                        C02VD.LIZJ("getAllNetworks", new C02VI(i) { // from class: X.02VG
                            @Override // X.C02VI
                            public final Object LIZIZ(Object obj, Method method, Object[] objArr) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(method.getName());
                                sb.append(" is called!");
                                StringBuilderCache.release(sb);
                                Logger.LIZ();
                                return null;
                            }
                        });
                        C02VD.LIZJ("getLinkProperties", new C02VI(i) { // from class: X.02VG
                            @Override // X.C02VI
                            public final Object LIZIZ(Object obj, Method method, Object[] objArr) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(method.getName());
                                sb.append(" is called!");
                                StringBuilderCache.release(sb);
                                Logger.LIZ();
                                return null;
                            }
                        });
                        C02VD.LIZJ("getActiveNetworkInfo", new C02VI(i) { // from class: X.02VG
                            @Override // X.C02VI
                            public final Object LIZIZ(Object obj, Method method, Object[] objArr) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(method.getName());
                                sb.append(" is called!");
                                StringBuilderCache.release(sb);
                                Logger.LIZ();
                                return null;
                            }
                        });
                    }
                };
                Field fieldLIZ = null;
                try {
                    ?? r8 = new C02VD(r7) { // from class: X.02VB
                        public final String g = "connectivity";

                        public final void LIZLLL() {
                            Object staticField;
                            String str = this.g;
                            try {
                                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.ServiceManager");
                                Object objLIZ = MethodUtils.LIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getService", str);
                                if (objLIZ != null && (staticField = FieldUtils.readStaticField(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "sCache")) != null && (staticField instanceof Map)) {
                                    this.d = true;
                                    this.b = objLIZ;
                                    ((Map) staticField).put(str, C622002Nz.LIZ(objLIZ, this));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.pla.god.cr.boostcrash.im.deadobject.ServiceManagerHook", "oho", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }

                        {
                            this.a.put("queryLocalInterface", new C02VI(r7) { // from class: X.02VC
                                public final C02VD a;

                                @Override // X.C02VI
                                public final Object LIZIZ(Object obj, Method method, Object[] objArr) {
                                    return null;
                                }

                                {
                                    this.a = r7;
                                }

                                @Override // X.C02VI
                                public final Object LIZ(Object obj, Method method, Object[] objArr, Object obj2) {
                                    C02VD c02vd = this.a;
                                    return C622002Nz.LIZ(c02vd.b, c02vd);
                                }
                            });
                        }
                    };
                    r8.LIZLLL();
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(MethodUtils.getAccessibleMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.net.IConnectivityManager$Stub"), "asInterface", IBinder.class), null, new Object[]{r8.b});
                    r7.d = true;
                    r7.b = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                    Logger.LIZ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.pla.god.cr.deadsystemexception.IConnectivityManagerProxy", "onInstall", "java/lang/Exception", ProfileManager.VERSION);
                    Logger.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (Build.VERSION.SDK_INT == 29) {
                    C02V9 c02v9 = new C02V9();
                    Application application2 = this.LIZ;
                    try {
                        if (C02T4.LIZ()) {
                            try {
                                fieldLIZ = C02OZ.LIZ(View.class);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.pla.god.com.DoubleReflectHelper", "gfie", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        } else {
                            fieldLIZ = FieldUtils.getField(View.class, "mAttachInfo");
                        }
                        c02v9.a = fieldLIZ;
                        if (fieldLIZ != null) {
                            fieldLIZ.setAccessible(true);
                            application2.registerActivityLifecycleCallbacks(c02v9);
                            Logger.LIZ();
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.god.vie27", "oho", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    C02VD c02vd = new C02VD() { // from class: X.02VE
                        static {
                            final int i = 0;
                            C02VD.LIZJ("activityDestroyed", new C02VI(i) { // from class: X.02VF
                                @Override // X.C02VI
                                public final Object LIZIZ(Object obj, Method method, Object[] objArr) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(method.getName());
                                    sb.append(" is called!");
                                    StringBuilderCache.release(sb);
                                    Logger.LIZ();
                                    return null;
                                }
                            });
                            C02VD.LIZJ("activitySlept", new C02VI(i) { // from class: X.02VF
                                @Override // X.C02VI
                                public final Object LIZIZ(Object obj, Method method, Object[] objArr) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(method.getName());
                                    sb.append(" is called!");
                                    StringBuilderCache.release(sb);
                                    Logger.LIZ();
                                    return null;
                                }
                            });
                        }
                    };
                    if (Build.VERSION.SDK_INT < 29) {
                        Logger.LIZ();
                        return;
                    }
                    try {
                        Object staticField = FieldUtils.readStaticField(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityTaskManager"), "IActivityTaskManagerSingleton");
                        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Singleton").isInstance(staticField)) {
                            return;
                        }
                        Object field = FieldUtils.readField(staticField, "mInstance");
                        if ((field == null && (field = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(MethodUtils.getAccessibleMethod(staticField.getClass(), FetchV3Method.METHOD_GET, new Class[0]), staticField, new Object[0])) == null) || Proxy.isProxyClass(field.getClass())) {
                            return;
                        }
                        c02vd.d = true;
                        c02vd.b = field;
                        FieldUtils.writeField(staticField, "mInstance", C622002Nz.LIZ(field, c02vd));
                        Logger.LIZ();
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.pla.god.cr.deadsystemexception.IActivityTaskManagerProxy", "onInstall", "java/lang/Throwable", ProfileManager.VERSION);
                        Logger.LIZ();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                    }
                }
            }

            {
                this.LIZ = application;
            }
        });
        c0ihi.LIZ(new C0IHK() { // from class: X.02VJ
            public static Field LIZ;

            @Override // X.C0IHK
            public final String LIZIZ() {
                return "CursorWindowPlugin";
            }

            @Override // X.C0IHK
            public final void LIZLLL() throws NoSuchFieldException, SecurityException, IllegalArgumentException {
                Field field = FieldUtils.getField(CursorWindow.class, "sCursorWindowSize");
                LIZ = field;
                if (field != null) {
                    field.setAccessible(true);
                    try {
                        if (((Integer) FieldUtils.readStaticField(LIZ)).intValue() != 1048576) {
                            FieldUtils.writeStaticField(LIZ, 1048576);
                        }
                        ((Integer) FieldUtils.readStaticField(LIZ)).intValue();
                        Logger.LIZ();
                    } catch (IllegalAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pla.god.cr.CursorWindowPlugin", "res6curwisi", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    }
                }
            }

            @Override // X.C0IHK
            public final void LIZJ(Application application2) {
            }
        });
        try {
            if (((Boolean) OpenThreadCreateHookPluginAB.LIZ.getValue()).booleanValue() && !C468170IHk.LIZIZ(com.ss.android.common.util.ToolUtils.getCurProcessName(application))) {
                c0ihi.LIZ(new C0IHK() { // from class: X.02Va
                    public final int LIZ;

                    @Override // X.C0IHK
                    public final String LIZIZ() {
                        return "PthreadCreateHookPlugin";
                    }

                    @Override // X.C0IHK
                    public final void LIZJ(Application application2) {
                    }

                    @Override // X.C0IHK
                    public final void LIZLLL() {
                        PthreadCreateHook.start(this.LIZ);
                    }

                    {
                        this.LIZ = 1048576;
                        this.LIZ = 536576;
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.god1", "ingod", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("init_godzilla_opt", "com/ss/android/ugc/aweme/experiment/GodzillaOpt", "default", false)) {
            c0ihi.LIZ(new C0IHO() { // from class: X.0IHa
                public volatile List<C0IHO> LIZ;

                @Override // X.C0IHK
                public final String LIZIZ() {
                    return "UncaughtExceptionPluginProxy";
                }

                @Override // X.C0IHO
                public final boolean LJFF() {
                    return true;
                }

                public final List<C0IHO> LJI() {
                    if (this.LIZ == null) {
                        synchronized (this) {
                            if (this.LIZ == null) {
                                this.LIZ = new ArrayList();
                                this.LIZ.add(new C0IHO() { // from class: X.0IHZ
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "FinalizeTimeoutPlugin";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return true;
                                    }

                                    @Override // X.C0IHO, X.C0IHK
                                    public final void LIZLLL() {
                                        super.LIZLLL();
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        if (thread != null && th != null && thread.getName().equals("FinalizerWatchdogDaemon") && (th instanceof TimeoutException)) {
                                            Logger.LIZ();
                                            return true;
                                        }
                                        return false;
                                    }
                                });
                                this.LIZ.add(new C0IHO() { // from class: X.0IHf
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "OppoMessageNPEPlugin";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return false;
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        if (!(th instanceof NullPointerException)) {
                                            return false;
                                        }
                                        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                                            if ("android.os.Message".equals(stackTraceElement.getClassName()) && "toString".equals(stackTraceElement.getMethodName())) {
                                                Logger.LIZ();
                                                return true;
                                            }
                                        }
                                        return false;
                                    }
                                });
                                this.LIZ.add(new C0IHO() { // from class: X.0IHc
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "ActivityTopPositionAlreadySetPlugin";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return true;
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        if (!(th instanceof IllegalStateException)) {
                                            return false;
                                        }
                                        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                                            if ("android.app.ActivityThread".equals(stackTraceElement.getClassName()) && "handleTopResumedActivityChanged".equals(stackTraceElement.getMethodName())) {
                                                Logger.LIZ();
                                                return true;
                                            }
                                        }
                                        return false;
                                    }
                                });
                                this.LIZ.add(new C0IHO() { // from class: X.0IHe
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "BadToken Looper Catch";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return true;
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        if (!(th instanceof WindowManager.BadTokenException)) {
                                            return false;
                                        }
                                        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                                            if ("android.view.WindowManagerImpl".equals(stackTraceElement.getClassName()) && "addView".equals(stackTraceElement.getMethodName())) {
                                                Logger.LIZ();
                                                return true;
                                            }
                                        }
                                        return false;
                                    }
                                });
                                this.LIZ.add(new C0IHO() { // from class: X.0IHd
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "TrimMemoryNPEPlugin";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return true;
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        if (!(th instanceof NullPointerException)) {
                                            return false;
                                        }
                                        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                                            if ("android.app.ActivityThread".equals(stackTraceElement.getClassName()) && "handleTrimMemory".equals(stackTraceElement.getMethodName())) {
                                                Logger.LIZ();
                                                return true;
                                            }
                                        }
                                        return false;
                                    }
                                });
                                this.LIZ.add(new C0IHO() { // from class: X.0IHb
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "HandleArrayMapOOBPlugin";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return true;
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        String[] strArrLIZIZ;
                                        if (th instanceof ArrayIndexOutOfBoundsException) {
                                            Lazy lazy = ArrayIndexOOBSettings.LIZ;
                                            C087D c087d = (C087D) lazy.getValue();
                                            if (c087d == null || c087d.LIZ()) {
                                                C087D c087d2 = (C087D) lazy.getValue();
                                                if (c087d2 == null || (strArrLIZIZ = c087d2.LIZIZ()) == null) {
                                                    strArrLIZIZ = new String[]{""};
                                                }
                                                boolean z = false;
                                                boolean z2 = false;
                                                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                                                    if ("android.app.ActivityThread".equals(stackTraceElement.getClassName())) {
                                                        for (String str : strArrLIZIZ) {
                                                            if (!TextUtils.isEmpty(str) && str.equals(stackTraceElement.getMethodName())) {
                                                                String.format("Hint ArrayIndexOutOfBoundsException %s", str);
                                                                Logger.LIZ();
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if ("android.app.ActivityThread".equals(stackTraceElement.getClassName()) && "collectComponentCallbacks".equals(stackTraceElement.getMethodName())) {
                                                        z2 = true;
                                                    }
                                                    if (z && z2) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                        return false;
                                    }
                                });
                                this.LIZ.add(new C0IHO() { // from class: X.0IHh
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "LooperProtectEnhancePlugin";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return true;
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        StackTraceElement[] stackTrace;
                                        C468160IHj c468160IHj;
                                        List<C468150IHi> list;
                                        if (th == null || (stackTrace = th.getStackTrace()) == null || (c468160IHj = (C468160IHj) SettingsManager.getInstance().getValueSafely("looper_protect_enhance", C468160IHj.class, null)) == null || (list = c468160IHj.LIZ) == null || list.isEmpty()) {
                                            return false;
                                        }
                                        for (C468150IHi c468150IHi : c468160IHj.LIZ) {
                                            if (!TextUtils.isEmpty(c468150IHi.LIZ) && !TextUtils.isEmpty(c468150IHi.LIZIZ) && !TextUtils.isEmpty(c468150IHi.LIZJ) && !TextUtils.isEmpty(c468150IHi.LIZLLL) && th.getClass().getName().equals(c468150IHi.LIZ) && th.getMessage() != null && th.getMessage().contains(c468150IHi.LIZIZ)) {
                                                for (StackTraceElement stackTraceElement : stackTrace) {
                                                    if (c468150IHi.LIZJ.equals(stackTraceElement.getClassName()) && c468150IHi.LIZLLL.equals(stackTraceElement.getMethodName())) {
                                                        Ensure.ensureNotReachHere(new LooperProtectEnhanceThrowable("LOOPER_PROTECT_ENHANCE_SUCCESS", th), "LOOPER_PROTECT_ENHANCE_SUCCESS");
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                        return false;
                                    }
                                });
                                this.LIZ.add(new C0IHO() { // from class: X.0IHg
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "TrimMemoryHoraeExceptionPlugin";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return true;
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        if (!(th instanceof ArrayIndexOutOfBoundsException)) {
                                            return false;
                                        }
                                        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                                            if ("android.app.ActivityThread".equals(stackTraceElement.getClassName()) && "handleTrimMemory".equals(stackTraceElement.getMethodName())) {
                                                return true;
                                            }
                                        }
                                        return false;
                                    }
                                });
                            }
                        }
                    }
                    return this.LIZ;
                }

                @Override // X.C0IHO, X.C0IHW
                public final boolean LIZ(Thread thread, Throwable th) {
                    for (C0IHO c0iho : LJI()) {
                        if (c0iho.LJFF() && c0iho.LIZ(thread, th)) {
                            return true;
                        }
                    }
                    return false;
                }
            });
        } else {
            Iterator<C0IHO> it = new C0IHO() { // from class: X.0IHa
                public volatile List<C0IHO> LIZ;

                @Override // X.C0IHK
                public final String LIZIZ() {
                    return "UncaughtExceptionPluginProxy";
                }

                @Override // X.C0IHO
                public final boolean LJFF() {
                    return true;
                }

                public final List<C0IHO> LJI() {
                    if (this.LIZ == null) {
                        synchronized (this) {
                            if (this.LIZ == null) {
                                this.LIZ = new ArrayList();
                                this.LIZ.add(new C0IHO() { // from class: X.0IHZ
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "FinalizeTimeoutPlugin";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return true;
                                    }

                                    @Override // X.C0IHO, X.C0IHK
                                    public final void LIZLLL() {
                                        super.LIZLLL();
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        if (thread != null && th != null && thread.getName().equals("FinalizerWatchdogDaemon") && (th instanceof TimeoutException)) {
                                            Logger.LIZ();
                                            return true;
                                        }
                                        return false;
                                    }
                                });
                                this.LIZ.add(new C0IHO() { // from class: X.0IHf
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "OppoMessageNPEPlugin";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return false;
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        if (!(th instanceof NullPointerException)) {
                                            return false;
                                        }
                                        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                                            if ("android.os.Message".equals(stackTraceElement.getClassName()) && "toString".equals(stackTraceElement.getMethodName())) {
                                                Logger.LIZ();
                                                return true;
                                            }
                                        }
                                        return false;
                                    }
                                });
                                this.LIZ.add(new C0IHO() { // from class: X.0IHc
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "ActivityTopPositionAlreadySetPlugin";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return true;
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        if (!(th instanceof IllegalStateException)) {
                                            return false;
                                        }
                                        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                                            if ("android.app.ActivityThread".equals(stackTraceElement.getClassName()) && "handleTopResumedActivityChanged".equals(stackTraceElement.getMethodName())) {
                                                Logger.LIZ();
                                                return true;
                                            }
                                        }
                                        return false;
                                    }
                                });
                                this.LIZ.add(new C0IHO() { // from class: X.0IHe
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "BadToken Looper Catch";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return true;
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        if (!(th instanceof WindowManager.BadTokenException)) {
                                            return false;
                                        }
                                        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                                            if ("android.view.WindowManagerImpl".equals(stackTraceElement.getClassName()) && "addView".equals(stackTraceElement.getMethodName())) {
                                                Logger.LIZ();
                                                return true;
                                            }
                                        }
                                        return false;
                                    }
                                });
                                this.LIZ.add(new C0IHO() { // from class: X.0IHd
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "TrimMemoryNPEPlugin";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return true;
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        if (!(th instanceof NullPointerException)) {
                                            return false;
                                        }
                                        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                                            if ("android.app.ActivityThread".equals(stackTraceElement.getClassName()) && "handleTrimMemory".equals(stackTraceElement.getMethodName())) {
                                                Logger.LIZ();
                                                return true;
                                            }
                                        }
                                        return false;
                                    }
                                });
                                this.LIZ.add(new C0IHO() { // from class: X.0IHb
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "HandleArrayMapOOBPlugin";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return true;
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        String[] strArrLIZIZ;
                                        if (th instanceof ArrayIndexOutOfBoundsException) {
                                            Lazy lazy = ArrayIndexOOBSettings.LIZ;
                                            C087D c087d = (C087D) lazy.getValue();
                                            if (c087d == null || c087d.LIZ()) {
                                                C087D c087d2 = (C087D) lazy.getValue();
                                                if (c087d2 == null || (strArrLIZIZ = c087d2.LIZIZ()) == null) {
                                                    strArrLIZIZ = new String[]{""};
                                                }
                                                boolean z = false;
                                                boolean z2 = false;
                                                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                                                    if ("android.app.ActivityThread".equals(stackTraceElement.getClassName())) {
                                                        for (String str : strArrLIZIZ) {
                                                            if (!TextUtils.isEmpty(str) && str.equals(stackTraceElement.getMethodName())) {
                                                                String.format("Hint ArrayIndexOutOfBoundsException %s", str);
                                                                Logger.LIZ();
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if ("android.app.ActivityThread".equals(stackTraceElement.getClassName()) && "collectComponentCallbacks".equals(stackTraceElement.getMethodName())) {
                                                        z2 = true;
                                                    }
                                                    if (z && z2) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                        return false;
                                    }
                                });
                                this.LIZ.add(new C0IHO() { // from class: X.0IHh
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "LooperProtectEnhancePlugin";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return true;
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        StackTraceElement[] stackTrace;
                                        C468160IHj c468160IHj;
                                        List<C468150IHi> list;
                                        if (th == null || (stackTrace = th.getStackTrace()) == null || (c468160IHj = (C468160IHj) SettingsManager.getInstance().getValueSafely("looper_protect_enhance", C468160IHj.class, null)) == null || (list = c468160IHj.LIZ) == null || list.isEmpty()) {
                                            return false;
                                        }
                                        for (C468150IHi c468150IHi : c468160IHj.LIZ) {
                                            if (!TextUtils.isEmpty(c468150IHi.LIZ) && !TextUtils.isEmpty(c468150IHi.LIZIZ) && !TextUtils.isEmpty(c468150IHi.LIZJ) && !TextUtils.isEmpty(c468150IHi.LIZLLL) && th.getClass().getName().equals(c468150IHi.LIZ) && th.getMessage() != null && th.getMessage().contains(c468150IHi.LIZIZ)) {
                                                for (StackTraceElement stackTraceElement : stackTrace) {
                                                    if (c468150IHi.LIZJ.equals(stackTraceElement.getClassName()) && c468150IHi.LIZLLL.equals(stackTraceElement.getMethodName())) {
                                                        Ensure.ensureNotReachHere(new LooperProtectEnhanceThrowable("LOOPER_PROTECT_ENHANCE_SUCCESS", th), "LOOPER_PROTECT_ENHANCE_SUCCESS");
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                        return false;
                                    }
                                });
                                this.LIZ.add(new C0IHO() { // from class: X.0IHg
                                    @Override // X.C0IHK
                                    public final String LIZIZ() {
                                        return "TrimMemoryHoraeExceptionPlugin";
                                    }

                                    @Override // X.C0IHO
                                    public final boolean LJFF() {
                                        return true;
                                    }

                                    @Override // X.C0IHO, X.C0IHW
                                    public final boolean LIZ(Thread thread, Throwable th) {
                                        if (!(th instanceof ArrayIndexOutOfBoundsException)) {
                                            return false;
                                        }
                                        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                                            if ("android.app.ActivityThread".equals(stackTraceElement.getClassName()) && "handleTrimMemory".equals(stackTraceElement.getMethodName())) {
                                                return true;
                                            }
                                        }
                                        return false;
                                    }
                                });
                            }
                        }
                    }
                    return this.LIZ;
                }

                @Override // X.C0IHO, X.C0IHW
                public final boolean LIZ(Thread thread, Throwable th) {
                    for (C0IHO c0iho : LJI()) {
                        if (c0iho.LJFF() && c0iho.LIZ(thread, th)) {
                            return true;
                        }
                    }
                    return false;
                }
            }.LJI().iterator();
            while (it.hasNext()) {
                c0ihi.LIZ(it.next());
            }
        }
        C0IHL c0ihl = new C0IHL(c0ihi.LIZ, c0ihi.LIZIZ);
        synchronized (C0IHL.class) {
            if (C0IHL.LIZJ == null) {
                C0IHL.LIZJ = c0ihl;
            } else {
                Logger.LIZ();
            }
        }
        C0IHL c0ihl2 = C0IHL.LIZJ;
        c0ihl2.getClass();
        c0ihl2.LIZ(StartType.IMMEDIATE);
        C0IHJ.LIZ = true;
        InstrumentationWrapper.registerExceptionCatcher(new C0IHH() { // from class: X.0IHE
            @Override // X.C0IHH
            public final void registerCondition() {
            }

            @Override // X.C0IHH
            public final boolean LIZ(Object obj, Throwable th) {
                String message;
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                if (obj != null && th != null) {
                    StackTraceElement[] stackTrace = threadCurrentThread.getStackTrace();
                    Intrinsics.checkNotNull(stackTrace);
                    if (stackTrace.length != 0) {
                        Iterator it2 = ArrayIteratorKt.iterator(stackTrace);
                        while (it2.hasNext()) {
                            StackTraceElement stackTraceElement = (StackTraceElement) it2.next();
                            if (stackTraceElement != null && Intrinsics.areEqual("android.app.ActivityThread", stackTraceElement.getClassName()) && (message = th.getMessage()) != null && StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "android.os.DeadSystemException", false, 2, (Object) null) && (Intrinsics.areEqual("handleCreateService", stackTraceElement.getMethodName()) || Intrinsics.areEqual("handleStopService", stackTraceElement.getMethodName()) || Intrinsics.areEqual("handleBindService", stackTraceElement.getMethodName()) || Intrinsics.areEqual("handleUnbindService", stackTraceElement.getMethodName()) || Intrinsics.areEqual("handleServiceArgs", stackTraceElement.getMethodName()))) {
                                ExceptionMonitor.ensureNotReachHere(th, "binderlog");
                                return true;
                            }
                        }
                    }
                }
                return false;
            }
        });
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
    }
}
