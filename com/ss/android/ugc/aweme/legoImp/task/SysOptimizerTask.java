package com.ss.android.ugc.aweme.legoImp.task;

import X.C1161930gEW;
import X.C1233230i5W;
import X.C1277940jFd;
import X.C1277990jFi;
import X.C1278090jFs;
import X.C1278100jFt;
import X.C1278150jFy;
import X.C1278270jGA;
import X.C342601En;
import X.C676102dg;
import X.C833650WgK;
import X.InterfaceC1278070jFq;
import X.InterfaceC1278080jFr;
import Y.ARunnableS152S0000000_20;
import Y.ARunnableS155S0000000_27;
import Y.ARunnableS346S0100000_10;
import Y.ARunnableS363S0100000_27;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.MessageQueue;
import android.os.Process;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.Npth;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.upload.EventUploadQueue;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IActivityLifeManager;
import com.bytedance.services.apm.api.IActivityLifeObserver;
import com.bytedance.sysoptimizer.ArtOptimizer;
import com.bytedance.sysoptimizer.DecStrongOpt;
import com.bytedance.sysoptimizer.DvmDeadLockOptimizer;
import com.bytedance.sysoptimizer.DvmOptimizer;
import com.bytedance.sysoptimizer.EglCreateSurfaceFixer;
import com.bytedance.sysoptimizer.HeapGCOptimizer;
import com.bytedance.sysoptimizer.HuaweiWebViewIncludeJavaStack;
import com.bytedance.sysoptimizer.JNIEnvExceptionOpt;
import com.bytedance.sysoptimizer.JitCompileMethodCrash;
import com.bytedance.sysoptimizer.ONativeCryptoCRLOptimizer;
import com.bytedance.sysoptimizer.OppoAndroidSOptimizer;
import com.bytedance.sysoptimizer.StackLeakChecker;
import com.bytedance.sysoptimizer.StackLeakItem;
import com.bytedance.sysoptimizer.SysOptimizer;
import com.bytedance.sysoptimizer.TextureViewOptimizer;
import com.bytedance.sysoptimizer.TypeFaceOptimizer;
import com.bytedance.sysoptimizer.UmengSignalHandlerOpt;
import com.bytedance.sysoptimizer.WmOverFlowOptimizer;
import com.bytedance.sysoptimizer.ZipInflateOpt;
import com.bytedance.sysoptimizer.fd.ExpandFd;
import com.bytedance.sysoptimizer.javahook.AHook;
import com.bytedance.sysoptimizer.perflock.DoubleReflectUtils;
import com.bytedance.sysoptimizer.suspension.ThreadSuspensionTimedOutOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.crash.ahook.proxy.ProxyActivity;
import com.ss.android.ugc.aweme.crash.ahook.proxy.ProxyDecorView;
import com.ss.android.ugc.aweme.crash.ahook.proxy.ProxyDisplayManager;
import com.ss.android.ugc.aweme.crash.ahook.proxy.ProxyMessageQueue;
import com.ss.android.ugc.aweme.crash.ahook.proxy.ProxyPhoneWindow;
import com.ss.android.ugc.aweme.crash.ahook.proxy.ProxyProcess;
import com.ss.android.ugc.aweme.crash.ahook.proxy.ProxySystem;
import com.ss.android.ugc.aweme.crash.ahook.proxy.ProxyView;
import com.ss.android.ugc.aweme.crash.ahook.proxy.ProxyViewGroup;
import com.ss.android.ugc.aweme.crash.ahook.proxy.ProxyViewRootImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.SysOptimizerTask;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.NimbleWorker;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes21.dex */
public class SysOptimizerTask implements LegoTask {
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
        return WorkType.BACKGROUND;
    }

    public static class FieldInfo {
        public String clazz;
        public String name;
        public Object value;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FieldInfo{clazz='");
            sb.append(this.clazz);
            sb.append('\'');
            sb.append(", name='");
            sb.append(this.name);
            sb.append('\'');
            sb.append(", value=");
            sb.append(this.value);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static void LJIIIIZZ() {
        try {
            Class cls = Integer.TYPE;
            AHook.addHook(DoubleReflectUtils.getMethodInner(Activity.class, "setTheme", cls), DoubleReflectUtils.getMethodInner(ProxyActivity.class, "setTheme", cls), false, new Method[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trhoac", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookActivity", th);
        }
    }

    public static void LJIIL() {
        try {
            AHook.addHook(DoubleReflectUtils.getMethodInner(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.policy.PhoneWindow"), "installDecor", new Class[0]), DoubleReflectUtils.getMethodInner(ProxyPhoneWindow.class, "installDecor", new Class[0]), true, new Method[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trhophowi", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookPhoneWindow() called", th);
        }
    }

    public static void LJIILIIL() {
        try {
            Class cls = Integer.TYPE;
            AHook.addHook(DoubleReflectUtils.getMethodInner(Process.class, "killProcess", cls), DoubleReflectUtils.getMethodInner(ProxyProcess.class, "killProcess", cls), false, new Method[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trhoprkilpr", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookProcessKillProcess() called", th);
        }
    }

    public static void LJIILJJIL() {
        try {
            Class cls = Integer.TYPE;
            AHook.addHook(DoubleReflectUtils.getMethodInner(System.class, "exit", cls), DoubleReflectUtils.getMethodInner(ProxySystem.class, "exit", cls), false, new Method[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trhosysexi", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookSystemExit() called", th);
        }
    }

    public static void LJIILL() {
        try {
            AHook.addHook(DoubleReflectUtils.getMethodInner(View.class, "getMatrix", new Class[0]), DoubleReflectUtils.getMethodInner(ProxyView.class, "getMatrix", new Class[0]), false, new Method[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trhovgmat6", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookViewGetMatrix", th);
        }
    }

    public static void LJIIIZ() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.policy.DecorView");
            Class cls = Integer.TYPE;
            AHook.addHookConstructor(DoubleReflectUtils.getConstructor(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, Context.class, cls, GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.policy.PhoneWindow"), WindowManager.LayoutParams.class), DoubleReflectUtils.getConstructor(ProxyDecorView.class, Context.class, cls, Object.class, WindowManager.LayoutParams.class));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trhodec2v", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookDecorView", th);
        }
    }

    public static void LJIIJ() {
        try {
            AHook.addHook(DoubleReflectUtils.getMethodInner(DisplayManager.class, "registerDisplayListener", DisplayManager.DisplayListener.class, Handler.class), DoubleReflectUtils.getMethodInner(ProxyDisplayManager.class, "registerDisplayListener", DisplayManager.DisplayListener.class, Handler.class), true, new Method[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trhodis1man", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookDisplayManager() called", th);
        }
    }

    public static void LJIIZILJ() {
        try {
            AHook.addHookConstructor(DoubleReflectUtils.getConstructor(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl"), Context.class, Display.class), DoubleReflectUtils.getConstructor(ProxyViewRootImpl.class, Context.class, Display.class));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trhovrooimpv1", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookViewRootImplV1", th);
        }
    }

    public static void LJIJ() {
        try {
            AHook.addHookConstructor(DoubleReflectUtils.getConstructor(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl"), Context.class, Display.class, GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.IWindowSession"), GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.WindowLayout")), DoubleReflectUtils.getConstructor(ProxyViewRootImpl.class, Context.class, Display.class, Object.class, Object.class));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trhovrooimpv2", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookViewRootImplV2", th);
        }
    }

    public static void LJIJI() {
        try {
            AHook.addHookConstructor(DoubleReflectUtils.getConstructor(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl"), Context.class, Display.class, GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.IWindowSession")), DoubleReflectUtils.getConstructor(ProxyViewRootImpl.class, Context.class, Display.class, Object.class));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trhovrooimpv3", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookViewRootImplV3", th);
        }
    }

    public static void LJIJJ() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl");
            Class cls = Boolean.TYPE;
            AHook.addHookConstructor(DoubleReflectUtils.getConstructor(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, Context.class, Display.class, GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.IWindowSession"), cls), DoubleReflectUtils.getConstructor(ProxyViewRootImpl.class, Context.class, Display.class, Object.class, cls));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trhovrooimpv4", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookViewRootImplV4", th);
        }
    }

    public static void LJIIJJI() {
        try {
            Class cls = Integer.TYPE;
            AHook.addHook(DoubleReflectUtils.getMethodInner(MessageQueue.class, "removeSyncBarrier", cls), DoubleReflectUtils.getMethodInner(ProxyMessageQueue.class, "removeSyncBarrier", cls), true, new Method[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trhomequ", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookMessageQueue() called", th);
        }
        try {
            AHook.addHook(DoubleReflectUtils.getMethodInner(MessageQueue.class, "postSyncBarrier", new Class[0]), DoubleReflectUtils.getMethodInner(ProxyMessageQueue.class, "postSyncBarrier", new Class[0]), true, new Method[0]);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.sys", "trhomequ", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookMessageQueue() called", th2);
        }
        try {
            Class cls2 = Long.TYPE;
            AHook.addHook(DoubleReflectUtils.getMethodInner(MessageQueue.class, "postSyncBarrier", cls2), DoubleReflectUtils.getMethodInner(ProxyMessageQueue.class, "postSyncBarrier", cls2), true, new Method[0]);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.le.ta.sys", "trhomequ", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookMessageQueue() called", th3);
        }
    }

    public static void LJIILLIIL() {
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            AHook.addHook(DoubleReflectUtils.getMethodInner(ViewGroup.class, "removeAllViews", new Class[0]), DoubleReflectUtils.getMethodInner(ProxyViewGroup.class, "removeAllViews", new Class[0]), false, new Method[0]);
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trhovgr", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookViewGroup() called", th);
            AHook.addHook(DoubleReflectUtils.getMethodInner(ViewGroup.class, "removeAllViewsInLayout", new Class[0]), DoubleReflectUtils.getMethodInner(ProxyViewGroup.class, "removeAllViewsInLayout", new Class[0]), false, new Method[0]);
            AHook.addHook(DoubleReflectUtils.getMethodInner(ViewGroup.class, "removeView", View.class), DoubleReflectUtils.getMethodInner(ProxyViewGroup.class, "removeView", View.class), false, new Method[0]);
            Class cls = Integer.TYPE;
            AHook.addHook(DoubleReflectUtils.getMethodInner(ViewGroup.class, "removeViewAt", cls), DoubleReflectUtils.getMethodInner(ProxyViewGroup.class, "removeViewAt", cls), false, new Method[0]);
            AHook.addHook(DoubleReflectUtils.getMethodInner(ViewGroup.class, "removeViewInLayout", View.class), DoubleReflectUtils.getMethodInner(ProxyViewGroup.class, "removeViewInLayout", View.class), false, new Method[0]);
            Class cls2 = Integer.TYPE;
            AHook.addHook(DoubleReflectUtils.getMethodInner(ViewGroup.class, "removeViews", cls2, cls2), DoubleReflectUtils.getMethodInner(ProxyViewGroup.class, "removeViews", cls2, cls2), false, new Method[0]);
            Class cls3 = Integer.TYPE;
            AHook.addHook(DoubleReflectUtils.getMethodInner(ViewGroup.class, "removeViewsInLayout", cls3, cls3), DoubleReflectUtils.getMethodInner(ProxyViewGroup.class, "removeViewsInLayout", cls3, cls3), false, new Method[0]);
        }
        try {
            AHook.addHook(DoubleReflectUtils.getMethodInner(ViewGroup.class, "removeAllViewsInLayout", new Class[0]), DoubleReflectUtils.getMethodInner(ProxyViewGroup.class, "removeAllViewsInLayout", new Class[0]), false, new Method[0]);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.le.ta.sys", "trhovgr", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookViewGroup() called", th3);
        }
        try {
            AHook.addHook(DoubleReflectUtils.getMethodInner(ViewGroup.class, "removeView", View.class), DoubleReflectUtils.getMethodInner(ProxyViewGroup.class, "removeView", View.class), false, new Method[0]);
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.le.ta.sys", "trhovgr", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookViewGroup() called", th4);
        }
        try {
            Class cls4 = Integer.TYPE;
            AHook.addHook(DoubleReflectUtils.getMethodInner(ViewGroup.class, "removeViewAt", cls4), DoubleReflectUtils.getMethodInner(ProxyViewGroup.class, "removeViewAt", cls4), false, new Method[0]);
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.le.ta.sys", "trhovgr", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookViewGroup() called", th5);
        }
        try {
            AHook.addHook(DoubleReflectUtils.getMethodInner(ViewGroup.class, "removeViewInLayout", View.class), DoubleReflectUtils.getMethodInner(ProxyViewGroup.class, "removeViewInLayout", View.class), false, new Method[0]);
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.le.ta.sys", "trhovgr", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookViewGroup() called", th6);
        }
        try {
            Class cls22 = Integer.TYPE;
            AHook.addHook(DoubleReflectUtils.getMethodInner(ViewGroup.class, "removeViews", cls22, cls22), DoubleReflectUtils.getMethodInner(ProxyViewGroup.class, "removeViews", cls22, cls22), false, new Method[0]);
        } catch (Throwable th7) {
            CatcherTrace.reportThrowable(th7, "c.s.a.u.aw.le.ta.sys", "trhovgr", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookViewGroup() called", th7);
        }
        try {
            Class cls32 = Integer.TYPE;
            AHook.addHook(DoubleReflectUtils.getMethodInner(ViewGroup.class, "removeViewsInLayout", cls32, cls32), DoubleReflectUtils.getMethodInner(ProxyViewGroup.class, "removeViewsInLayout", cls32, cls32), false, new Method[0]);
        } catch (Throwable th8) {
            CatcherTrace.reportThrowable(th8, "c.s.a.u.aw.le.ta.sys", "trhovgr", "java/lang/Throwable", ProfileManager.VERSION);
            AHook.getCallback().e("SysOptimizerTask", "tryHookViewGroup() called", th8);
        }
    }

    public static void LIZ(C1277940jFd c1277940jFd) {
        List<FieldInfo> list = c1277940jFd.LJFF;
        if (list == null) {
            return;
        }
        for (FieldInfo fieldInfo : list) {
            try {
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(fieldInfo.clazz).getDeclaredField(fieldInfo.name);
                declaredField.setAccessible(true);
                declaredField.set(null, fieldInfo.value);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "fieseoptin", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("SysOptimizerTask", "fieldSetOptInit", th);
            }
        }
    }

    public static void LJII(Context context) {
        if (ABManager.getInstance().getIntValue(true, "douyin_heap_optimize_global_switch_ab", 31744, 0) != 1 && (context.getApplicationInfo().flags & 2) == 0) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (!StringUtils.equal(appContextManager.getChannel(), "local_test")) {
                C1161930gEW.LIZ("SysOptimizerTask", "tryAdjustHeapGCParams", AppContextManager.getChannelStatic(), String.valueOf(appContextManager.getUpdateVersionCode()), "switch2", "");
                C1278100jFt c1278100jFt = (C1278100jFt) ABManager.getInstance().getValueSafely(true, "douyin_heap_gc_adjust_settings", 31744, C1278100jFt.class, null);
                if (c1278100jFt != null && c1278100jFt.LIZ) {
                    HeapGCOptimizer.optimize(context, c1278100jFt.LIZIZ, c1278100jFt.LIZJ, c1278100jFt.LIZLLL);
                    return;
                }
                return;
            }
        }
        C1161930gEW.LIZ("SysOptimizerTask", "tryAdjustHeapGCParams", AppContextManager.getChannelStatic(), String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()), "switch1", "");
        HeapGCOptimizer.heapOptimizeSwitchOff(true);
    }

    public static void LJ(Context context) {
        C1277990jFi c1277990jFi;
        ALog.d("SysOptimizerTask", "expandFdLimitOpt() apply");
        int intValue = ABManager.getInstance().getIntValue(true, "expand_fd_limit_opt", 31744, 0);
        if (intValue == 0) {
            ALog.d("SysOptimizerTask", "expandFdLimitOpt() not enable.");
        } else if (intValue == 1) {
            ALog.d("SysOptimizerTask", "expandFdLimitOpt() enable.");
            ExpandFd.apply(context);
        } else {
            ALog.w("SysOptimizerTask", "unknown fix flag:" + intValue);
        }
        if (C342601En.LIZ(1, true)) {
            CrashlyticsWrapper.log("DvmLinearAllocOptTask");
            DvmOptimizer.optDvmLinearAllocBuffer(context, 67108864);
        }
        if (C342601En.LIZ(2, true) && (c1277990jFi = C676102dg.LIZ) != null && c1277990jFi.LIZLLL) {
            ArtOptimizer.disableDumpOatFileForANR(context);
        }
        LIZJ(context, true);
        LJIJJLI(context, true);
        if (C342601En.LIZ(32, true) && SettingsManager.getInstance().getBooleanValue("fix_jit_comile_method_crash", true)) {
            JitCompileMethodCrash.optimize(context);
        }
        if (C342601En.LIZ(64, true) && SettingsManager.getInstance().getIntValue("enable_wm_overflow", 0) > 0) {
            WmOverFlowOptimizer.fix(context);
        }
        LJI(context, true);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) {
        Throwable th;
        int i;
        C1277990jFi c1277990jFi;
        LJFF(new ARunnableS363S0100000_27(context, 56), "tryFieldSetOpt");
        LJFF(new Runnable() { // from class: X.02dE
            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                if (ABManager.getInstance().getBooleanValue(true, "douyin_heap_gc_optprocess_settings", 31744, true)) {
                    if (ToolUtils.isMainProcess(context2)) {
                        SysOptimizerTask.LJII(context2);
                        return;
                    }
                    return;
                }
                SysOptimizerTask.LJII(context2);
            }
        }, "tryAdjustHeapGCParams");
        if (C342601En.LIZ(1, false)) {
            CrashlyticsWrapper.log("DvmLinearAllocOptTask");
            DvmOptimizer.optDvmLinearAllocBuffer(context, 67108864);
        }
        LJFF(new ARunnableS363S0100000_27(context, 72), "optSuspendTimeout");
        if (C342601En.LIZ(2, false) && (c1277990jFi = C676102dg.LIZ) != null && c1277990jFi.LIZLLL) {
            ArtOptimizer.disableDumpOatFileForANR(context);
        }
        if (ToolUtils.isMainProcess(context)) {
            LJFF(new Runnable() { // from class: X.02g6
                /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
                /* JADX WARN: Removed duplicated region for block: B:31:0x006c A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r8 = this;
                        android.content.Context r5 = r1
                        r7 = 0
                        com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> L1f
                        java.lang.String r1 = "mtk_power_vr_optimizer"
                        java.lang.Class<X.02g7> r0 = X.C691202g7.class
                        java.lang.Object r6 = r2.getValue(r1, r0)     // Catch: java.lang.Throwable -> L1f
                        X.02g7 r6 = (X.C691202g7) r6     // Catch: java.lang.Throwable -> L1f
                        if (r6 == 0) goto L31
                        java.lang.String[] r0 = r6.LIZJ     // Catch: java.lang.Throwable -> L22
                        if (r0 == 0) goto L32
                        int r1 = r0.length     // Catch: java.lang.Throwable -> L22
                        r0 = 0
                    L1a:
                        if (r0 >= r1) goto L32
                        int r0 = r0 + 1
                        goto L1a
                    L1f:
                        r4 = move-exception
                        r6 = 0
                        goto L23
                    L22:
                        r4 = move-exception
                    L23:
                        java.lang.String r3 = "c.s.a.u.aw.le.ta.sys"
                        java.lang.String r2 = "opt3mtpvr"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        if (r6 != 0) goto L32
                    L31:
                        return
                    L32:
                        boolean r0 = r6.LIZ
                        if (r0 == 0) goto L31
                        java.lang.String[] r2 = r6.LIZJ
                        if (r2 == 0) goto L78
                        int r0 = r2.length
                        if (r0 <= 0) goto L78
                        java.lang.String r1 = "all_devices"
                        r0 = r2[r7]
                        boolean r0 = r1.equals(r0)
                        if (r0 != 0) goto L78
                        java.lang.String[] r4 = r6.LIZJ
                        java.lang.String r3 = android.os.Build.BRAND
                        java.lang.String r2 = android.os.Build.MODEL
                        if (r2 == 0) goto L6a
                        if (r3 == 0) goto L6d
                        boolean r0 = r2.contains(r3)
                        if (r0 != 0) goto L6d
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        r1.append(r3)
                        r0 = 32
                        r1.append(r0)
                        r1.append(r2)
                        java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    L6a:
                        if (r3 != 0) goto L6e
                        return
                    L6d:
                        r3 = r2
                    L6e:
                        java.util.List r0 = java.util.Arrays.asList(r4)
                        boolean r0 = r0.contains(r3)
                        if (r0 == 0) goto L31
                    L78:
                        boolean r0 = r6.LIZIZ
                        com.bytedance.sysoptimizer.MTK_PVR_Optimizer.setAlwaysCatchSIGSEGV(r0)
                        com.bytedance.sysoptimizer.MTK_PVR_Optimizer.enable(r5)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC691102g6.run():void");
                }
            }, "optimizeMtkPVR");
            LJFF(new Runnable() { // from class: X.02fc
                @Override // java.lang.Runnable
                public final void run() {
                    Context context2 = context;
                    int intValue = ABManager.getInstance().getIntValue(true, "fix_egl_create_surface_crash_times_ab", 31744, 2);
                    if (intValue > 0) {
                        EglCreateSurfaceFixer.fixHuawei(context2, intValue);
                    }
                }
            }, "tryFixEglCreateSurfaceCrash");
            LJFF(new Runnable() { // from class: X.02fb
                /* JADX WARN: Removed duplicated region for block: B:40:0x0069  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r9 = this;
                        android.content.Context r8 = r1
                        com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
                        r7 = 1
                        java.lang.String r2 = "more_egl_create_surface_crash_times_xab"
                        r1 = 31744(0x7c00, float:4.4483E-41)
                        r0 = 0
                        int r6 = r3.getIntValue(r7, r2, r1, r0)
                        if (r6 <= 0) goto L1c
                        r0 = 9999(0x270f, float:1.4012E-41)
                        r5 = 10000(0x2710, float:1.4013E-41)
                        if (r6 != r0) goto L1d
                        com.bytedance.sysoptimizer.EglCreateSurfaceFixer.fix(r8, r5)
                    L1c:
                        return
                    L1d:
                        int r1 = android.os.Build.VERSION.SDK_INT
                        r0 = 28
                        if (r1 != r0) goto L3c
                        java.lang.String r1 = android.os.Build.MANUFACTURER
                        java.lang.String r0 = "HUAWEI"
                        boolean r0 = r1.equalsIgnoreCase(r0)
                        if (r0 != 0) goto L35
                        java.lang.String r0 = "HONOR"
                        boolean r0 = r1.equalsIgnoreCase(r0)
                        if (r0 == 0) goto L1c
                    L35:
                        r4 = 1
                    L36:
                        r3 = 0
                    L37:
                        if (r4 != 0) goto L51
                        if (r3 != 0) goto L51
                        return
                    L3c:
                        r4 = 0
                        r0 = 24
                        if (r1 == r0) goto L45
                        r0 = 25
                        if (r1 != r0) goto L36
                    L45:
                        java.lang.String r1 = android.os.Build.MANUFACTURER
                        java.lang.String r0 = "VIVO"
                        boolean r0 = r1.equalsIgnoreCase(r0)
                        if (r0 == 0) goto L36
                        r3 = 1
                        goto L37
                    L51:
                        r2 = 3
                        if (r6 == r7) goto L69
                        if (r6 == r2) goto L69
                        r1 = 0
                    L57:
                        r0 = 2
                        if (r6 == r0) goto L5d
                        if (r6 == r2) goto L5d
                        r7 = 0
                    L5d:
                        if (r4 == 0) goto L61
                        if (r1 != 0) goto L65
                    L61:
                        if (r3 == 0) goto L1c
                        if (r7 == 0) goto L1c
                    L65:
                        com.bytedance.sysoptimizer.EglCreateSurfaceFixer.fix(r8, r5)
                        return
                    L69:
                        r1 = 1
                        goto L57
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC688002fb.run():void");
                }
            }, "tryFixMoreEglCreateSurfaceCrash");
            LJFF(new Runnable() { // from class: X.02dK
                @Override // java.lang.Runnable
                public final void run() {
                    Context context2 = context;
                    boolean z = true;
                    boolean z2 = false;
                    int intValue = ABManager.getInstance().getIntValue(true, "fix_oppo_android_s_sigbus_crash_xab", 31744, 0);
                    if (intValue != 1) {
                        if (intValue == 2) {
                            z2 = true;
                            z = false;
                        } else if (intValue == 3) {
                            z2 = true;
                        } else {
                            z = false;
                        }
                    }
                    OppoAndroidSOptimizer.fix(context2, z, z2);
                }
            }, "tryFixOppoAndroidSCrash");
            LJFF(new ARunnableS363S0100000_27(context, 53), "tryFixAndroidNRenderNodeLeak");
            LIZJ(context, false);
            LJFF(new Runnable() { // from class: X.01Eo
                @Override // java.lang.Runnable
                public final void run() {
                    Context context2 = context;
                    if ((C342601En.LIZ & 8) <= 0 && ABManager.getInstance().getIntValue(true, "dec_strong_opt", 31744, 0) == 1) {
                        DecStrongOpt.start(context2);
                    }
                }
            }, "fixDecStrongCrash");
            LJFF(new ARunnableS346S0100000_10(context, 7), "fixMaliMemOptimizerCrash");
            LJFF(new ARunnableS346S0100000_10(context, 8), "fixBitmapFinalizeOptCrash");
            LJFF(new ARunnableS155S0000000_27(context, 41), "fixSetEnv");
            LJFF(new ARunnableS155S0000000_27(42), "tryOpenTransactionTooLargeMonitor");
            LJFF(new ARunnableS155S0000000_27(43), "tryJavaFrameMonitor");
            LJFF(new ARunnableS155S0000000_27(context, 45), "fixBinderTransactionTooLarge");
            LJFF(new ARunnableS363S0100000_27(context, 71), "fixSuspendByPeerCrash");
            C1278090jFs c1278090jFs = (C1278090jFs) ABManager.getInstance().getValueSafely(true, "report_app_exit_info_ab", 31744, C1278090jFs.class, InterfaceC1278080jFr.LIZ);
            if (c1278090jFs != null && c1278090jFs.LIZ) {
                int i2 = c1278090jFs.LIZIZ;
                int[] iArr = c1278090jFs.LIZJ;
                if (!C833650WgK.LIZ) {
                    C833650WgK.LIZ = true;
                    if (Build.VERSION.SDK_INT >= 30) {
                        C833650WgK.LIZIZ = i2;
                        IActivityLifeManager iActivityLifeManager = (IActivityLifeManager) ServiceManager.getService(IActivityLifeManager.class);
                        if (iActivityLifeManager != null) {
                            final SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "CrashInfoReportTemp", 0);
                            iActivityLifeManager.register(new IActivityLifeObserver() { // from class: X.0Wwp
                                @Override // com.bytedance.services.apm.api.IActivityLifeObserver
                                public final void onActivityCreated(Activity activity, Bundle bundle) {
                                }

                                @Override // com.bytedance.services.apm.api.IActivityLifeObserver
                                public final void onActivityPause(Activity activity) {
                                }

                                @Override // com.bytedance.services.apm.api.IActivityLifeObserver
                                public final void onActivityResume(Activity activity) {
                                }

                                @Override // com.bytedance.services.apm.api.IActivityLifeObserver
                                public final void onActivityStarted(Activity activity) {
                                }

                                @Override // com.bytedance.services.apm.api.IActivityLifeObserver
                                public final void onChange(Activity activity, Fragment fragment) {
                                }

                                @Override // com.bytedance.services.apm.api.IActivityLifeObserver
                                public final void onBackground(Activity activity) {
                                    C833650WgK.LIZ(activity, sharedPreferences, "onBackground");
                                }

                                @Override // com.bytedance.services.apm.api.IActivityLifeObserver
                                public final void onFront(Activity activity) {
                                    C833650WgK.LIZ(activity, sharedPreferences, "onFront");
                                }
                            });
                            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                            int i3 = sharedPreferences.getInt("last_pid_of_main_proc", 0);
                            sharedPreferences.edit().putInt("last_pid_of_main_proc", Process.myPid()).commit();
                            List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), i3, 10);
                            if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                                for (int size = historicalProcessExitReasons.size() - 1; size >= 0; size--) {
                                    int reason = historicalProcessExitReasons.get(size).getReason();
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= iArr.length) {
                                            break;
                                        }
                                        if (reason == iArr[i4]) {
                                            historicalProcessExitReasons.remove(size);
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                                if (!historicalProcessExitReasons.isEmpty()) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i5 = 0; i5 < historicalProcessExitReasons.size(); i5++) {
                                        ApplicationExitInfo applicationExitInfo = historicalProcessExitReasons.get(i5);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(applicationExitInfo.toString());
                                        sb2.append(" timestamp=");
                                        sb2.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(Long.valueOf(applicationExitInfo.getTimestamp())));
                                        String strRelease = StringBuilderCache.release(sb2);
                                        System.out.println(strRelease);
                                        sb.append("\n#");
                                        sb.append(i5);
                                        sb.append(" : ");
                                        sb.append(strRelease);
                                    }
                                    sb.append("\n\n");
                                    String string = sharedPreferences.getString("last_front_background_of_main_proc", null);
                                    if (string != null) {
                                        String[] strArrSplit = string.split("\n");
                                        if (strArrSplit.length > 0) {
                                            th = new Throwable();
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.add(new StackTraceElement("X.CrashInfoReportTemp", "init", "CrashInfoReportTemp.java", 46));
                                            int i6 = C833650WgK.LIZIZ;
                                            if (i6 == 1) {
                                                for (String str : strArrSplit) {
                                                    if (!TextUtils.isEmpty(str)) {
                                                        int i7 = 0;
                                                        while (true) {
                                                            if (i7 < historicalProcessExitReasons.size()) {
                                                                ApplicationExitInfo applicationExitInfo2 = historicalProcessExitReasons.get(i7);
                                                                StringBuilder sb3 = StringBuilderCache.get();
                                                                sb3.append("PID");
                                                                sb3.append(applicationExitInfo2.getPid());
                                                                if (str.contains(StringBuilderCache.release(sb3))) {
                                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                                    sb4.append("X");
                                                                    sb4.append(str);
                                                                    arrayList.add(new StackTraceElement(StringBuilderCache.release(sb4), "b", "c.java", 1));
                                                                    break;
                                                                }
                                                                i7++;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (i6 == 2) {
                                                String str2 = null;
                                                for (String str3 : strArrSplit) {
                                                    if (!TextUtils.isEmpty(str3)) {
                                                        int i8 = 0;
                                                        while (true) {
                                                            if (i8 < historicalProcessExitReasons.size()) {
                                                                ApplicationExitInfo applicationExitInfo3 = historicalProcessExitReasons.get(i8);
                                                                StringBuilder sb5 = StringBuilderCache.get();
                                                                sb5.append("PID");
                                                                sb5.append(applicationExitInfo3.getPid());
                                                                if (str3.contains(StringBuilderCache.release(sb5))) {
                                                                    StringBuilder sb6 = StringBuilderCache.get();
                                                                    sb6.append("X");
                                                                    sb6.append(str3);
                                                                    arrayList.add(new StackTraceElement(StringBuilderCache.release(sb6), "b", "c.java", 1));
                                                                    str2 = str3;
                                                                    break;
                                                                }
                                                                i8++;
                                                            }
                                                        }
                                                    }
                                                }
                                                if (!TextUtils.isEmpty(str2)) {
                                                    if (str2.contains("TAGonFront")) {
                                                        arrayList.add(0, new StackTraceElement("X.CrashInfoReportTemp", "KillAppOnFront", "CrashInfoReportTemp.java", 46));
                                                        i = 0;
                                                    }
                                                    th.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[i]));
                                                }
                                            } else {
                                                for (String str4 : strArrSplit) {
                                                    StringBuilder sb7 = StringBuilderCache.get();
                                                    sb7.append("X");
                                                    sb7.append(str4);
                                                    arrayList.add(new StackTraceElement(StringBuilderCache.release(sb7), "b", "c.java", 1));
                                                }
                                            }
                                            i = 0;
                                            th.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[i]));
                                        } else {
                                            th = new Throwable(string);
                                        }
                                        Ensure.ensureNotReachHereWithLogType("LOG_TYPE_SYSTEM_EXIT", th, sb.toString());
                                        sb.append(string);
                                        final String string2 = sb.toString();
                                        HashMap map = new HashMap();
                                        map.put("KillApp", ProfileManager.VERSION);
                                        Npth.addTags(map);
                                        PrintStream printStream = System.out;
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append("KillApp");
                                        sb8.append(Constants.COLON_SEPARATOR);
                                        sb8.append(string2);
                                        printStream.println(StringBuilderCache.release(sb8));
                                        AttachUserData attachUserData = new AttachUserData() { // from class: X.0jFu
                                            public final /* synthetic */ String LIZ = "KillApp";

                                            @Override // com.bytedance.crash.AttachUserData
                                            public final Map getUserData(CrashType crashType) {
                                                String str5 = this.LIZ;
                                                String str6 = string2;
                                                HashMap map2 = new HashMap();
                                                map2.put(str5, str6);
                                                return map2;
                                            }
                                        };
                                        Npth.addAttachLongUserData(attachUserData, CrashType.LAUNCH);
                                        Npth.addAttachLongUserData(attachUserData, CrashType.JAVA);
                                        Npth.addAttachLongUserData(attachUserData, CrashType.NATIVE);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        LJFF(new Runnable() { // from class: X.02gv
            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                try {
                    C696302gw c696302gw = (C696302gw) ABManager.getInstance().getValueSafely(true, "include_java_stack_opt_v2", 31744, C696302gw.class, null);
                    ALog.i("SysOptimizerTask", "includeJavaStack " + c696302gw);
                    if (c696302gw != null && c696302gw.LIZ) {
                        String curProcessName = ToolUtils.getCurProcessName(context2);
                        List<String> list = c696302gw.LIZIZ;
                        if (list != null && list.contains(curProcessName)) {
                            LegoExecutor.INSTANCE.getLegoHandler().postDelayed(new Runnable() { // from class: X.02gx
                                @Override // java.lang.Runnable
                                public final void run() {
                                    HuaweiWebViewIncludeJavaStack.start(ApplicationHolder.getApplication());
                                }
                            }, c696302gw.LIZJ);
                        }
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.sys", "inc3jasta4", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("SysOptimizerTask", th2);
                }
            }
        }, "includeJavaStack");
        LJFF(new Runnable() { // from class: X.02dB
            @Override // java.lang.Runnable
            public final void run() {
                final Context context2 = context;
                try {
                    C673202dD c673202dD = (C673202dD) ABManager.getInstance().getValueSafely(true, "jni_env_exception_opt_v2", 31744, C673202dD.class, null);
                    ALog.i("SysOptimizerTask", "jniEnvExceptionOpt" + c673202dD);
                    if (c673202dD != null && c673202dD.LIZ) {
                        String curProcessName = ToolUtils.getCurProcessName(context2);
                        List<String> list = c673202dD.LIZIZ;
                        if (list != null && list.contains(curProcessName)) {
                            LegoExecutor.INSTANCE.getLegoHandler().postDelayed(new Runnable() { // from class: X.02Uy
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JNIEnvExceptionOpt.start(context2, new JNIEnvExceptionOpt.IThrowableConsumer() { // from class: X.02Ux
                                        @Override // com.bytedance.sysoptimizer.JNIEnvExceptionOpt.IThrowableConsumer
                                        public final boolean consume(Thread thread, Throwable th2) {
                                            if (th2 != null) {
                                                String name = th2.getClass().getName();
                                                String message = th2.getMessage();
                                                if ("java.lang.IllegalArgumentException".equals(name) && "NetworkCallback was not registered".equals(message)) {
                                                    PrintStream printStream2 = System.out;
                                                    StringBuilder sb9 = StringBuilderCache.get();
                                                    sb9.append("JNIEnvExceptionOpt consumed ");
                                                    sb9.append(th2);
                                                    printStream2.println(StringBuilderCache.release(sb9));
                                                    return true;
                                                }
                                                return false;
                                            }
                                            return false;
                                        }
                                    });
                                }
                            }, c673202dD.LIZJ);
                        }
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.sys", "jnenvexcopt", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("SysOptimizerTask", th2);
                }
            }
        }, "jniEnvExceptionOpt");
        LJFF(new ARunnableS363S0100000_27(context, 73), "tryJavaExtinguisher");
        LJFF(new Runnable() { // from class: X.02d9
            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                try {
                    int intValue = ABManager.getInstance().getIntValue(true, "fix_o_native_cryptoCRL_crash", 31744, 0);
                    ALog.i("SysOptimizerTask", "tryONativeCryptoCRLOptimizer fixType=" + intValue);
                    if (intValue == 1) {
                        ONativeCryptoCRLOptimizer.fix(context2);
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.sys", "tronatcrycrlopt9", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("SysOptimizerTask", "tryONativeCryptoCRLOptimizer", th2);
                }
            }
        }, "tryONativeCryptoCRLOptimizer");
        LJFF(new ARunnableS363S0100000_27(context, 61), "tryAHook");
        LJFF(new ARunnableS363S0100000_27(context, 63), "tryProxyInstance");
        LJFF(new ARunnableS363S0100000_27(context, 65), "tryFixNterp");
        LJFF(new ARunnableS363S0100000_27(context, 67), "tryDecorViewRemove");
        LJFF(new ARunnableS363S0100000_27(context, 68), "tryFixScudoMemoryLeak");
        LJFF(new ARunnableS152S0000000_20(context, 0), "tryParseColorOpt");
        LJFF(new Runnable() { // from class: X.02dF
            @Override // java.lang.Runnable
            public final void run() {
                int i9;
                Context context2 = context;
                if (C01EF.LIZ) {
                    String str5 = Build.BRAND;
                    if ((str5.equalsIgnoreCase("VIVO") || str5.equalsIgnoreCase("XIAOMI") || str5.equalsIgnoreCase("REDMI")) && (i9 = Build.VERSION.SDK_INT) >= 29 && i9 <= 30) {
                        ALog.i("SysOptimizerTask", "ZipInflateFastCrashOpt enabled!");
                        ZipInflateOpt.start(context2);
                    }
                }
            }
        }, "zipInflateOpt");
        LJIJJLI(context, false);
        LJFF(new ARunnableS363S0100000_27(context, 69), "fixAcodecGetPortFormat");
        LJFF(new Runnable() { // from class: X.02fm
            @Override // java.lang.Runnable
            public final void run() {
                DvmDeadLockOptimizer.optimize(context);
            }
        }, "dvmDeadLockOptimize");
        if (C342601En.LIZ(32, false) && SettingsManager.getInstance().getBooleanValue("fix_jit_comile_method_crash", true)) {
            JitCompileMethodCrash.optimize(context);
        }
        if (C342601En.LIZ(64, false) && SettingsManager.getInstance().getIntValue("enable_wm_overflow", 0) > 0) {
            WmOverFlowOptimizer.fix(context);
        }
        LJFF(new Runnable() { // from class: X.02dC
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "font_leak_fix", 31744, true);
                    ALog.i("SysOptimizerTask", "FontFix :" + booleanValue);
                    if (booleanValue) {
                        TypeFaceOptimizer.start();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.sys", "lambda$runTask$27", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.i("SysOptimizerTask", "FontFix :" + e);
                }
            }
        }, "fixFontLeak");
        SysOptimizer.hookOptimizerEnable();
        LJI(context, false);
        C1278150jFy c1278150jFy = (C1278150jFy) ABManager.getInstance().getValueSafely(true, "thread_suspension_timed_out_opt", 31744, C1278150jFy.class, InterfaceC1278070jFq.LIZ);
        if (c1278150jFy != null && c1278150jFy.LIZ) {
            ThreadSuspensionTimedOutOptimizer.applyFakeThreadGetStackTrace(context, c1278150jFy.LIZIZ);
        }
        int size2 = SysOptimizer.getLoadLibraryError().size();
        if (size2 > 0) {
            int i9 = 0;
            do {
                LIZLLL("load_so_exception", "load_sysoptimizer_failed", "load_sysoptimizer_failed", "load_sysoptimizer_failed", "DvmLinearAllocOptTask Thread", SysOptimizer.getLoadLibraryError().get(i9));
                i9++;
            } while (i9 < size2);
        }
    }

    public static void LJFF(Runnable runnable, String str) {
        NimbleWorker.execute(new C1233230i5W(str, runnable));
    }

    public static void LJIJJLI(Context context, boolean z) {
        if (C342601En.LIZ(16, z) && ABManager.getInstance().getBooleanValue(true, "umeng_signal_handler_fix", 31744, false)) {
            UmengSignalHandlerOpt.start(context);
        }
    }

    public static void LIZJ(Context context, boolean z) {
        if (!C342601En.LIZ(4, z)) {
            return;
        }
        int intValue = ABManager.getInstance().getIntValue(true, "textureview_getbitmap_opt", 31744, 0);
        if (intValue == 1) {
            TextureViewOptimizer.optimize(context, true);
        } else {
            if (intValue != 2) {
                return;
            }
            TextureViewOptimizer.optimize(context, false);
        }
    }

    public static void LJI(Context context, boolean z) {
        C1277990jFi c1277990jFi;
        String[] strArrSplit;
        if (C342601En.LIZ(128, z) && (c1277990jFi = C676102dg.LIZ) != null && c1277990jFi.LIZIZ) {
            StackLeakChecker.registerStackLeakListener(new StackLeakChecker.StackLeakListener() { // from class: X.0Gyj
                @Override // com.bytedance.sysoptimizer.StackLeakChecker.StackLeakListener
                public final void onLeakReport(ArrayList<StackLeakItem> arrayList) {
                    Iterator<StackLeakItem> it = arrayList.iterator();
                    while (it.hasNext()) {
                        StackLeakItem next = it.next();
                        Throwable th = new Throwable(next.getLeakItem());
                        th.setStackTrace(new StackTraceElement[]{new StackTraceElement("StackLeakSoName", next.getSoName(), next.getSoName(), next.getLeakCount())});
                        SysOptimizerTask.LIZLLL("stack_leak_info", "stackleak", "stackleak", "stackleak", "StackLeakChecker Thread", th);
                    }
                }
            });
            StackLeakChecker.setInterval(c1277990jFi.LJ, c1277990jFi.LJFF * 6 * 10000000);
            String str = c1277990jFi.LJI;
            if (str != null && str.length() > 1) {
                strArrSplit = c1277990jFi.LJI.split(Constants.COLON_SEPARATOR);
            } else {
                strArrSplit = null;
            }
            StackLeakChecker.enableChecker(context, strArrSplit);
        }
    }

    public static void LIZLLL(String str, String str2, String str3, String str4, String str5, Throwable th) {
        EventBody eventBodyWrapEnsure = EventBody.wrapEnsure(th.getStackTrace()[th.getStackTrace().length - 1], C1278270jGA.LIZIZ(th.getStackTrace()), str2, str5, false, str3, str3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(th.toString());
        eventBodyWrapEnsure.addCustomLong(str, arrayList);
        eventBodyWrapEnsure.addFilter(str4, "true");
        EventUploadQueue.enqueue(eventBodyWrapEnsure);
    }
}
