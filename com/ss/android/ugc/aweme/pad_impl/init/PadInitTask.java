package com.ss.android.ugc.aweme.pad_impl.init;

import X.C0IIG;
import X.C1259950imc;
import X.C786790Umw;
import X.C789890Urw;
import X.C997103oM;
import X.HandlerC1221860hnB;
import X.InterfaceC21561519Jq;
import Y.AConsumerS135S0100000_48;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.common.PadAdaptScene;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.logging.FLog;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadWindowCallbackMultiAppsExperiment;
import com.ss.android.ugc.aweme.pad_impl.init.PadInitTask;
import com.ss.android.ugc.aweme.pad_impl.screen_cast.PadBusinessScreenCastServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public final class PadInitTask implements LegoTask {
    public WeakReference<Activity> a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(508));
    public final HashMap<Integer, View.OnLayoutChangeListener> c = new HashMap<>();
    public final HandlerC1221860hnB d;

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
        return WorkType.MAIN;
    }

    public PadInitTask() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0hnB
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                Intrinsics.checkNotNullParameter(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "looper");
            }

            public static void LJI(Message msg) {
                Window window;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 1) {
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    if (validTopActivity != null && (window = validTopActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                        Rect rect = new Rect(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getLeft(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getTop(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRight(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getBottom());
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        DuxWindowAdaptManager.LJIJJLI(validTopActivity, rect, rect);
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleMessage: unknown msg:");
                sb.append(msg.what);
                CrashlyticsWrapper.log(6, "WindowConfigHandler", StringBuilderCache.release(sb));
            }
        };
        QmiHandler.setName2(transmitHandler, "PadInitTask_<init>_mHandler");
        this.d = (HandlerC1221860hnB) transmitHandler;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Application application;
        if (!C0IIG.LIZ()) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        PadCommonServiceImpl.LIZJ().LJIJJ((InterfaceC21561519Jq) this.b.getValue());
        boolean z = true;
        DuxConfig.LIZ = true;
        Task.callInBackground(new Callable() { // from class: X.1CNX
            @Override // java.util.concurrent.Callable
            public final Object call() {
                boolean z2 = DuxConfig.LIZ;
                PadAdaptScene padAdaptScene = PadAdaptScene.PUSH;
                C2254331D5g c2254331D5g = C2254331D5g.LIZIZ;
                PadAdaptScene padAdaptScene2 = PadAdaptScene.BOTTOM_NOTICE;
                Boolean bool = Boolean.TRUE;
                Map<PadAdaptScene, Boolean> map = MapsKt__MapsKt.mapOf(new Pair(padAdaptScene, Boolean.valueOf(c2254331D5g.LIZIZ())), new Pair(padAdaptScene2, bool), new Pair(PadAdaptScene.DIALOG, bool), new Pair(PadAdaptScene.PANEL, bool), new Pair(PadAdaptScene.INFO_PANEL, Boolean.valueOf(c2254331D5g.LIZ())), new Pair(PadAdaptScene.PICKER_PANEL, bool), new Pair(PadAdaptScene.ACTION_PANEL, bool), new Pair(PadAdaptScene.FILTER_PANEL, bool), new Pair(PadAdaptScene.BASIC_PANEL, bool), new Pair(PadAdaptScene.SELECTION_PANEL, bool));
                Intrinsics.checkNotNullParameter(map, "map");
                DuxConfig.LJFF = map;
                c2254331D5g.LIZJ();
                return Unit.INSTANCE;
            }
        });
        if (((Number) PadWindowCallbackMultiAppsExperiment.LIZ.getValue()).intValue() == 1 && C0IIG.LIZ()) {
            AppMonitor.INSTANCE.getActivityCreatedOb().subscribe(new AConsumerS135S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(111), 64));
        }
        if (!PadBusinessScreenCastServiceImpl.LIZJ().LIZ()) {
            PadBusinessScreenCastServiceImpl.LIZJ().LIZIZ();
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0ted
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate breakPointUpdate) {
                String str;
                String name;
                Resources resources;
                Configuration configuration;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                DuxWindowAdaptManager.INSTANCE.getClass();
                int iLJIIJJI = DuxWindowAdaptManager.LJIIJJI();
                Integer num = C1677850tee.LIZ;
                if (num == null || iLJIIJJI != num.intValue()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Integer num2 = C1677850tee.LIZ;
                    String str2 = "floating";
                    String str3 = "unknown";
                    if (num2 == null) {
                        str = "first";
                    } else if (num2.intValue() == 1) {
                        str = "full_screen";
                    } else if (num2.intValue() == 2) {
                        str = "split_screen";
                    } else if (num2.intValue() == 3) {
                        str = "floating";
                    } else {
                        str = "unknown";
                    }
                    eventMapBuilderNewBuilder.appendParam("last_show_type", str);
                    if (iLJIIJJI == 1) {
                        str2 = "full_screen";
                    } else if (iLJIIJJI == 2) {
                        str2 = "split_screen";
                    } else if (iLJIIJJI != 3) {
                        str2 = "unknown";
                    }
                    eventMapBuilderNewBuilder.appendParam("current_show_type", str2);
                    eventMapBuilderNewBuilder.appendParam("width", Float.valueOf(availableWindowSizeLJI.getWidth()));
                    eventMapBuilderNewBuilder.appendParam("height", Float.valueOf(availableWindowSizeLJI.getHeight()));
                    eventMapBuilderNewBuilder.appendParam("stay_time", Float.valueOf((jCurrentTimeMillis - C1677850tee.LIZIZ) / 1000.0f));
                    if (validTopActivity != null && (resources = validTopActivity.getResources()) != null && (configuration = resources.getConfiguration()) != null && (numValueOf = Integer.valueOf(configuration.orientation)) != null) {
                        if (numValueOf.intValue() == 1) {
                            str3 = "portrait";
                        } else if (numValueOf.intValue() == 2) {
                            str3 = "landscape";
                        }
                    }
                    eventMapBuilderNewBuilder.appendParam("window_size_type", str3);
                    if (validTopActivity == null) {
                        name = "null";
                    } else {
                        name = validTopActivity.getClass().getName();
                    }
                    eventMapBuilderNewBuilder.appendParam("page_name", name);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_screen_mode_change", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.init.PadMobHelper", "com.ss.android.ugc.aweme.pad_impl.init.PadMobHelper", "mobChangePadFullScreenMode", "()V", "0");
                    C1677850tee.LIZ = Integer.valueOf(iLJIIJJI);
                    C1677850tee.LIZIZ = jCurrentTimeMillis;
                }
            }
        };
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LIZJ(onBreakPointChangeListener);
        Context applicationContext = null;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        }
        if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.19gj
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    PadInitTask padInitTask = this.a;
                    padInitTask.getClass();
                    if (!C2254331D5g.LIZIZ.LJ().contains(activity.getClass().getName())) {
                        int iHashCode = activity.hashCode();
                        if (padInitTask.c.containsKey(Integer.valueOf(iHashCode))) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).removeOnLayoutChangeListener(padInitTask.c.get(Integer.valueOf(iHashCode)));
                            padInitTask.c.remove(Integer.valueOf(iHashCode));
                        }
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(final Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    final PadInitTask padInitTask = this.a;
                    padInitTask.getClass();
                    if (!C2254331D5g.LIZIZ.LJ().contains(activity.getClass().getName())) {
                        try {
                            if (!padInitTask.c.containsKey(Integer.valueOf(activity.hashCode()))) {
                                final Ref.IntRef intRef = new Ref.IntRef();
                                final Ref.IntRef intRef2 = new Ref.IntRef();
                                View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0hnI
                                    @Override // android.view.View.OnLayoutChangeListener
                                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                        int i9;
                                        int i10 = i3 - i;
                                        if (i10 > 0 && (i9 = i4 - i2) > 0) {
                                            Ref.IntRef intRef3 = intRef;
                                            if (intRef3.element == i10 && intRef2.element == i9) {
                                                return;
                                            }
                                            intRef3.element = i10;
                                            intRef2.element = i9;
                                            QmiHandler.removeMessages2(padInitTask.d, 1);
                                            DuxWindowAdaptManager duxWindowAdaptManager2 = DuxWindowAdaptManager.INSTANCE;
                                            Activity activity2 = activity;
                                            Rect rect = new Rect(i, i2, i3, i4);
                                            Rect rect2 = new Rect(i5, i6, i7, i8);
                                            duxWindowAdaptManager2.getClass();
                                            DuxWindowAdaptManager.LJIJJLI(activity2, rect, rect2);
                                        }
                                    }
                                };
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).addOnLayoutChangeListener(onLayoutChangeListener);
                                padInitTask.c.put(Integer.valueOf(activity.hashCode()), onLayoutChangeListener);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ini.pad40", "oacres33", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.e("PadInitTask", "cannot add layout change listener");
                        }
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:60:0x0179  */
                /* JADX WARN: Removed duplicated region for block: B:65:0x01a3  */
                @Override // android.app.Application.ActivityLifecycleCallbacks
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onActivityCreated(android.app.Activity r9, android.os.Bundle r10) {
                    /*
                        Method dump skipped, instructions count: 448
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C21645819gj.onActivityCreated(android.app.Activity, android.os.Bundle):void");
                }
            });
            application.registerComponentCallbacks(new ComponentCallbacks() { // from class: X.0hnJ
                @Override // android.content.ComponentCallbacks
                public final void onLowMemory() {
                }

                @Override // android.content.ComponentCallbacks
                public final void onConfigurationChanged(Configuration newConfig) {
                    Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                    sendEmptyMessageDelayed(1, 200L);
                }
            });
        }
        IPadCommonServiceDelegate.INSTANCE.LJIILL();
        C789890Urw c789890Urw = C789890Urw.LIZIZ;
        c789890Urw.init(context);
        c789890Urw.LIZ(C786790Umw.LIZJ);
        if (IPadUIService.LIZ.getInstance().LJIIIIZZ().LIZIZ()) {
            FLog.setMinimumLoggingLevel(7);
        }
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LIZIZ("pad_init_task_cost", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
        DisplayMetrics displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        if (displayMetrics == null || displayMetrics.widthPixels <= displayMetrics.heightPixels) {
            z = false;
        }
        c1259950imc.LIZIZ("is_landscape", Boolean.valueOf(z));
    }
}
