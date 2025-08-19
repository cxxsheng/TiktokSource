package com.ss.android.ugc.route_monitor.impl;

import X.AbstractC1252760ib1;
import X.AbstractC1254350ida;
import X.C1249830iWI;
import X.C1250890iY0;
import X.C1250900iY1;
import X.C1251120iYN;
import X.C1251150iYQ;
import X.C1251250iYa;
import X.C1252660iar;
import X.C1252790ib4;
import X.C1252820ib7;
import X.C1253650icS;
import X.C1253670icU;
import X.C1253690icW;
import X.C1253710icY;
import X.C1253750icc;
import X.C1253830ick;
import X.C1253840icl;
import X.C1254020id3;
import X.C1254270idS;
import X.C1254340idZ;
import X.C1254430idi;
import X.C1254450idk;
import X.C1255330ifA;
import X.C305600Brf;
import X.InterfaceC1251260iYb;
import X.InterfaceC1253160ibf;
import X.InterfaceC1254300idV;
import X.InterfaceC1254310idW;
import X.InterfaceC1254360idb;
import X.InterfaceC1254390ide;
import X.InterfaceC1254420idh;
import X.RunnableC1252810ib6;
import android.R;
import android.app.Activity;
import android.app.ActivityThread;
import android.app.Application;
import android.app.Fragment;
import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.PersistableBundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.HostAbilityImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.ComponentType;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.android.ugc.route_monitor.impl.launch_info.MessageFilter;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class RouteInstrumentation extends Instrumentation implements Application.ActivityLifecycleCallbacks {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public boolean hasCreatedApplication;
    public Instrumentation mOrigin;
    public final C1252790ib4 routeInMonitor;
    public final C1251250iYa<InterfaceC1254390ide> instrumentationListenerCallBackHelper = new C1251250iYa<>();
    public final C1251250iYa<InterfaceC1254300idV> activityBeforeOnCreateCallBackHelper = new C1251250iYa<>();
    public final C1255330ifA startActivityInterceptorList$delegate = new C1255330ifA(AFLambdaS325S0000000_27.get$arr$(1436));
    public final C1251250iYa<InterfaceC1254420idh> activityBeCreatingListenerCallBackHelper = new C1251250iYa<>();
    public final C1251250iYa<InterfaceC1254310idW> activityLifeCycleListenerCallBackHelper = new C1251250iYa<>();

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RouteInstrumentation.class), "startActivityInterceptorList", "getStartActivityInterceptorList()Ljava/util/List;");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final List<InterfaceC1254360idb> getStartActivityInterceptorList() {
        return (List) this.startActivityInterceptorList$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    public final void addActivityBeforeOnCreateListener$route_monitor_release(InterfaceC1254300idV interfaceC1254300idV) {
        this.activityBeforeOnCreateCallBackHelper.LIZ(interfaceC1254300idV);
    }

    public final void addActivityChangeListener$route_monitor_release(InterfaceC1254420idh interfaceC1254420idh) {
        this.activityBeCreatingListenerCallBackHelper.LIZ(interfaceC1254420idh);
    }

    public final void addActivityLifeCycleListener$route_monitor_release(InterfaceC1254310idW interfaceC1254310idW) {
        this.activityLifeCycleListenerCallBackHelper.LIZ(interfaceC1254310idW);
    }

    public final void addInstrumentationListener$route_monitor_release(InterfaceC1254390ide interfaceC1254390ide) {
        this.instrumentationListenerCallBackHelper.LIZ(interfaceC1254390ide);
    }

    public final void removeActivityBeforeOnCreateListener$route_monitor_release(InterfaceC1254300idV interfaceC1254300idV) {
        this.activityBeforeOnCreateCallBackHelper.LIZJ(interfaceC1254300idV);
    }

    public final void removeActivityChangeListener$route_monitor_release(InterfaceC1254420idh interfaceC1254420idh) {
        this.activityBeCreatingListenerCallBackHelper.LIZJ(interfaceC1254420idh);
    }

    public final void removeActivityLifeCycleListener$route_monitor_release(InterfaceC1254310idW interfaceC1254310idW) {
        this.activityLifeCycleListenerCallBackHelper.LIZJ(interfaceC1254310idW);
    }

    public final void removeInstrumentationListener$route_monitor_release(InterfaceC1254390ide interfaceC1254390ide) {
        this.instrumentationListenerCallBackHelper.LIZJ(interfaceC1254390ide);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestart(Activity activity) {
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnRestart(activity);
        } else {
            super.callActivityOnRestart(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStart(Activity activity) {
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnStart(activity);
        } else {
            super.callActivityOnStart(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callApplicationOnCreate(Application application) {
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callApplicationOnCreate(application);
        } else {
            super.callApplicationOnCreate(application);
        }
    }

    public final void addStartActivityInterceptor$route_monitor_release(InterfaceC1254360idb interfaceC1254360idb) {
        synchronized (getStartActivityInterceptorList()) {
            if (getStartActivityInterceptorList().contains(interfaceC1254360idb)) {
                return;
            }
            getStartActivityInterceptorList().add(interfaceC1254360idb);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Runnable runnable;
        if (C1250900iY1.LIZ().LJIILL().LJIIJJI && (runnable = C1253670icU.LJI) != null) {
            QmiHandler.removeCallbacks2(C305600Brf.LIZ, runnable);
            C1253670icU.LJI = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) throws JSONException {
        C1252820ib7 c1252820ib7LIZJ;
        C1252790ib4 c1252790ib4 = this.routeInMonitor;
        if (c1252790ib4 != null && (c1252820ib7LIZJ = C1252660iar.LIZJ(c1252790ib4.LIZJ(activity))) != null && c1252820ib7LIZJ.LJIIIZ(activity)) {
            c1252820ib7LIZJ.LJIJJLI();
        }
    }

    public final void removeNeedJudgeUndertakePageEndListener$route_monitor_release(String str) {
        C1252790ib4 c1252790ib4 = this.routeInMonitor;
        if (c1252790ib4 != null) {
            synchronized (c1252790ib4.LIZJ) {
                c1252790ib4.LIZJ.remove(str);
            }
        }
    }

    public final void removeStartActivityInterceptor$route_monitor_release(InterfaceC1254360idb interfaceC1254360idb) {
        synchronized (getStartActivityInterceptorList()) {
            getStartActivityInterceptorList().remove(interfaceC1254360idb);
        }
    }

    public RouteInstrumentation(C1252790ib4 c1252790ib4) {
        this.routeInMonitor = c1252790ib4;
    }

    private final void dispatchActivityBeStarting(final String str) {
        try {
            this.activityBeCreatingListenerCallBackHelper.LIZIZ(new InterfaceC1251260iYb<InterfaceC1254420idh>() { // from class: X.0idT
                @Override // X.InterfaceC1251260iYb
                public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                    ((InterfaceC1254420idh) interfaceC454280Hkt).LIZ(str);
                }
            });
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.RouteInstrumentation", "dispatchActivityBeStarting", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void reportHookFailed(Throwable th) throws JSONException {
        StackTraceElement[] stackTrace = th.getStackTrace();
        JSONObject jSONObject = new JSONObject();
        Intrinsics.checkExpressionValueIsNotNull(stackTrace, "stackTrace");
        jSONObject.put("stack_trace", ArraysKt___ArraysKt.joinToString$default(stackTrace, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        RouteMonitorManager.LJIIJJI.LJ().LJJIII("route_instrumentation_hook_failed", jSONObject);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnDestroy(final Activity activity) {
        final C1252790ib4 c1252790ib4 = this.routeInMonitor;
        if (c1252790ib4 != null) {
            c1252790ib4.LIZIZ(new Runnable() { // from class: X.0iYm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Logger logger = Logger.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleActivityOnDestroy() called with: activity = ");
                    sb.append(activity);
                    logger.i("RouteInMonitor", StringBuilderCache.release(sb));
                    Activity activity2 = activity;
                    if (activity2 == null) {
                        return;
                    }
                    RouteMonitorManager routeMonitorManager = RouteMonitorManager.LJIIJJI;
                    if (routeMonitorManager.LJIILIIL(activity2)) {
                        String strLIZJ = c1252790ib4.LIZJ(activity);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("DeeplinkActivityOnDestroy, activity = ");
                        sb2.append(activity);
                        sb2.append(", routeSession=");
                        sb2.append(strLIZJ);
                        logger.i("RouteInMonitor", StringBuilderCache.release(sb2));
                        C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(strLIZJ);
                        if (c1252820ib7LIZJ != null && routeMonitorManager.LJ().LJIJJ(c1252820ib7LIZJ.LJJI, c1252820ib7LIZJ.LJJIFFI, activity)) {
                            c1252820ib7LIZJ.LJIIJ();
                        }
                    }
                }
            });
        }
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnDestroy(activity);
        } else {
            super.callActivityOnDestroy(activity);
        }
        final C1252790ib4 c1252790ib42 = this.routeInMonitor;
        if (c1252790ib42 != null) {
            c1252790ib42.LIZIZ(new Runnable() { // from class: X.0iYg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Intent intent;
                    C1252790ib4 c1252790ib43 = c1252790ib42;
                    Activity activity2 = activity;
                    if (activity2 == null) {
                        c1252790ib43.getClass();
                        return;
                    }
                    c1252790ib43.LJ.remove(Integer.valueOf(activity2.hashCode()));
                    TransmitHandler transmitHandler = C305600Brf.LIZ;
                    if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) || (intent = activity2.getIntent()) == null) {
                        return;
                    }
                    intent.removeExtra("___route_in_monitor_session___");
                }
            });
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPause(final Activity activity) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        this.activityLifeCycleListenerCallBackHelper.LIZIZ(new InterfaceC1251260iYb<InterfaceC1254310idW>() { // from class: X.0icy
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                booleanRef.element = ((InterfaceC1254310idW) interfaceC454280Hkt).callActivityOnPause(activity);
            }
        });
        if (booleanRef.element) {
            Logger.LIZJ.i("RouteMonitor", "[callActivityOnPause]intercept callActivityOnResume");
            return;
        }
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnPause(activity);
        } else {
            super.callActivityOnPause(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStop(final Activity activity) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        this.activityLifeCycleListenerCallBackHelper.LIZIZ(new InterfaceC1251260iYb<InterfaceC1254310idW>() { // from class: X.0id0
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                booleanRef.element = ((InterfaceC1254310idW) interfaceC454280Hkt).callActivityOnStop(activity);
            }
        });
        if (booleanRef.element) {
            Logger.LIZJ.i("RouteMonitor", "[callActivityOnStop]intercept callActivityOnResume");
            return;
        }
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnStop(activity);
        } else {
            super.callActivityOnStop(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        RouteMonitorManager.LJIIJJI.LJ().getClass();
        if (!(!(r0 instanceof HostAbilityImpl))) {
            C1253670icU.LIZIZ(activity);
            C1252790ib4 c1252790ib4 = this.routeInMonitor;
            if (c1252790ib4 != null) {
                c1252790ib4.LIZIZ(new RunnableC1252810ib6(c1252790ib4, activity, true));
            }
            C1252790ib4 c1252790ib42 = this.routeInMonitor;
            if (c1252790ib42 != null) {
                c1252790ib42.LIZIZ(new RunnableC1252810ib6(c1252790ib42, activity, false));
            }
        }
    }

    private final void handleApplicationOnCreate(final Application application) {
        if (this.hasCreatedApplication) {
            return;
        }
        this.hasCreatedApplication = true;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleApplicationOnCreate() called with: app = ");
        sb.append(application);
        logger.i("RouteMonitor", StringBuilderCache.release(sb));
        application.registerActivityLifecycleCallbacks(this);
        final C1252790ib4 c1252790ib4 = this.routeInMonitor;
        if (c1252790ib4 != null) {
            if (C1251150iYQ.LJ != null) {
                final C1251120iYN c1251120iYN = C1251150iYQ.LJ;
                if (c1251120iYN == null) {
                    Intrinsics.throwNpe();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleAppOnCreate() called with: app = ");
                sb2.append(application);
                sb2.append(", launchInfo = ");
                sb2.append(c1251120iYN);
                logger.i("RouteInMonitor", StringBuilderCache.release(sb2));
                c1252790ib4.LIZIZ(new Runnable() { // from class: X.0iY8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c1252790ib4.LJFF(application, c1251120iYN);
                    }
                });
                return;
            }
            final C1249830iWI c1249830iWILIZ = MessageFilter.LIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("handleAppOnCreate() called with: app = ");
            sb3.append(application);
            sb3.append(", componentMessageInfo = ");
            sb3.append(c1249830iWILIZ);
            logger.i("RouteInMonitor", StringBuilderCache.release(sb3));
            c1252790ib4.LIZIZ(new Runnable() { // from class: X.0iY5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1251120iYN c1251120iYN2;
                    String str;
                    String str2;
                    C1249830iWI c1249830iWI = c1249830iWILIZ;
                    if (c1249830iWI == null) {
                        C1251090iYK c1251090iYK = C1251120iYN.LJIIL;
                        ComponentType componentType = ComponentType.UNKNOWN;
                        c1251090iYK.getClass();
                        c1251120iYN2 = new C1251120iYN(true, 3);
                        c1251120iYN2.LJIIIIZZ = componentType;
                    } else {
                        Message message = c1249830iWI.LIZ;
                        ComponentType componentType2 = c1249830iWI.LIZIZ;
                        if (componentType2 == ComponentType.ACTIVITY) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                Object objLIZLLL = C1250890iY0.LIZLLL(message);
                                if (objLIZLLL != null) {
                                    Intent intent = (Intent) C1250890iY0.LIZJ(objLIZLLL, "mIntent");
                                    String str3 = (String) C1250890iY0.LIZJ(objLIZLLL, "mReferrer");
                                    ActivityInfo activityInfo = (ActivityInfo) C1250890iY0.LIZJ(objLIZLLL, "mInfo");
                                    C1251090iYK c1251090iYK2 = C1251120iYN.LJIIL;
                                    if (activityInfo != null) {
                                        str2 = activityInfo.name;
                                    } else {
                                        str2 = null;
                                    }
                                    c1251090iYK2.getClass();
                                    c1251120iYN2 = C1251090iYK.LIZ(null, intent, str2, str3);
                                } else {
                                    C1251090iYK c1251090iYK3 = C1251120iYN.LJIIL;
                                    ComponentType componentType3 = ComponentType.UNKNOWN;
                                    c1251090iYK3.getClass();
                                    c1251120iYN2 = new C1251120iYN(true, 3);
                                    c1251120iYN2.LJIIIIZZ = componentType3;
                                }
                            } else {
                                Object activityClientRecord = message.obj;
                                Intrinsics.checkExpressionValueIsNotNull(activityClientRecord, "activityClientRecord");
                                Intent intent2 = (Intent) C1250890iY0.LIZJ(activityClientRecord, "intent");
                                String str4 = (String) C1250890iY0.LIZJ(activityClientRecord, "referrer");
                                ActivityInfo activityInfo2 = (ActivityInfo) C1250890iY0.LIZJ(activityClientRecord, "activityInfo");
                                C1251090iYK c1251090iYK4 = C1251120iYN.LJIIL;
                                if (activityInfo2 != null) {
                                    str = activityInfo2.name;
                                } else {
                                    str = null;
                                }
                                c1251090iYK4.getClass();
                                c1251120iYN2 = C1251090iYK.LIZ(null, intent2, str, str4);
                            }
                            c1251120iYN2.LIZJ = true;
                        } else if (componentType2 == ComponentType.SERVICE) {
                            AbstractC1251030iYE.LIZ.getClass();
                            c1251120iYN2 = C1251020iYD.LIZ(message, true);
                        } else {
                            ComponentType componentType4 = ComponentType.RECEIVER;
                            if (componentType2 == componentType4) {
                                Object obj = message.obj;
                                Intrinsics.checkExpressionValueIsNotNull(obj, "receiverMessage.obj");
                                Intent intent3 = (Intent) C1250890iY0.LIZJ(obj, "intent");
                                if (intent3 != null) {
                                    C1251120iYN.LJIIL.getClass();
                                    c1251120iYN2 = C1251090iYK.LIZIZ(intent3, true);
                                } else {
                                    C1251120iYN.LJIIL.getClass();
                                    c1251120iYN2 = new C1251120iYN(true, 3);
                                    c1251120iYN2.LJIIIIZZ = componentType4;
                                }
                            } else {
                                C1251090iYK c1251090iYK5 = C1251120iYN.LJIIL;
                                ComponentType componentType5 = ComponentType.UNKNOWN;
                                c1251090iYK5.getClass();
                                c1251120iYN2 = new C1251120iYN(true, 3);
                                c1251120iYN2.LJIIIIZZ = componentType5;
                            }
                        }
                    }
                    c1252790ib4.LJFF(application, c1251120iYN2);
                }
            });
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnResume(final Activity activity) {
        C1252790ib4 c1252790ib4;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        this.activityLifeCycleListenerCallBackHelper.LIZIZ(new InterfaceC1251260iYb<InterfaceC1254310idW>() { // from class: X.0icz
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                booleanRef.element = ((InterfaceC1254310idW) interfaceC454280Hkt).callActivityOnResume(activity);
            }
        });
        if (booleanRef.element) {
            Logger.LIZJ.i("RouteMonitor", "[callActivityOnResume]intercept callActivityOnResume");
            return;
        }
        AbstractC1252760ib1 abstractC1252760ib1LJ = RouteMonitorManager.LJIIJJI.LJ();
        abstractC1252760ib1LJ.getClass();
        boolean z = !(abstractC1252760ib1LJ instanceof HostAbilityImpl);
        if (z) {
            C1253670icU.LIZIZ(activity);
            C1252790ib4 c1252790ib42 = this.routeInMonitor;
            if (c1252790ib42 != null) {
                c1252790ib42.LIZIZ(new RunnableC1252810ib6(c1252790ib42, activity, true));
            }
        }
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnResume(activity);
        } else {
            super.callActivityOnResume(activity);
        }
        if (z && (c1252790ib4 = this.routeInMonitor) != null) {
            c1252790ib4.LIZIZ(new RunnableC1252810ib6(c1252790ib4, activity, false));
        }
    }

    public final boolean hook$route_monitor_release(Application application) throws JSONException {
        Logger.LIZJ.i("RouteMonitor", "hook() called start");
        try {
            if (C1254450idk.LIZ == null) {
                C1254450idk.LIZ = ActivityThread.currentActivityThread();
            }
            ActivityThread activityThread = C1254450idk.LIZ;
            if (activityThread != null) {
                Instrumentation instrumentation = (Instrumentation) C1250890iY0.LIZJ(activityThread, "mInstrumentation");
                if (!(instrumentation instanceof RouteInstrumentation)) {
                    this.mOrigin = instrumentation;
                    try {
                        Field fieldLIZIZ = C1250890iY0.LIZIZ(ActivityThread.class, "mInstrumentation");
                        if (fieldLIZIZ != null) {
                            fieldLIZIZ.setAccessible(true);
                            fieldLIZIZ.set(activityThread, this);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.ut.RouteMonitorUtilsKt", "setInstanceFieldRecursion", "java/lang/Throwable", ProfileManager.VERSION);
                        Logger.LIZJ.LIZ(th);
                    }
                }
            }
            Logger.LIZJ.i("RouteMonitor", "hook() called normal finished");
            handleApplicationOnCreate(application);
            return true;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.route_monitor.im.RouteInstrumentation", "hook$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
            reportHookFailed(th2);
            return false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) throws JSONException {
        C1252820ib7 c1252820ib7LIZJ;
        ActivityInfo activityInfo;
        int i;
        Object objCreateFailure;
        C1252790ib4 c1252790ib4 = this.routeInMonitor;
        if (c1252790ib4 != null && (c1252820ib7LIZJ = C1252660iar.LIZJ(c1252790ib4.LIZJ(activity))) != null && c1252820ib7LIZJ.LJIIIZ(activity) && C1250900iY1.LIZ().LJJ(c1252820ib7LIZJ) && (activityInfo = (ActivityInfo) CollectionsKt___CollectionsKt.firstOrNull((List) C1253650icS.LIZ)) != null && (i = activityInfo.theme) != 0) {
            try {
                Resources.Theme themeNewTheme = activity.getResources().newTheme();
                themeNewTheme.applyStyle(i, true);
                objCreateFailure = themeNewTheme.obtainStyledAttributes(new int[]{R.attr.windowIsTranslucent, R.attr.windowBackground});
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.ut.RouteMonitorUtilsKt", "isactra13", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            TypedArray typedArray = (TypedArray) objCreateFailure;
            if (typedArray != null) {
                try {
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.route_monitor.ut.RouteMonitorUtilsKt", "isactra13", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (!typedArray.getBoolean(0, false)) {
                        if (typedArray.getResourceId(1, 0) == 17170445) {
                        }
                    }
                    typedArray.recycle();
                    c1252820ib7LIZJ.LJIJJLI();
                } finally {
                    typedArray.recycle();
                }
            }
        }
        int iHashCode = activity.hashCode();
        for (C1253710icY c1253710icY : C1253670icU.LIZIZ) {
            if (iHashCode == c1253710icY.LIZ) {
                c1253710icY.LIZLLL = System.currentTimeMillis();
                return;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle bundle) {
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnPostCreate(activity, bundle);
        } else {
            super.callActivityOnPostCreate(activity, bundle);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle) {
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnRestoreInstanceState(activity, bundle);
        } else {
            super.callActivityOnRestoreInstanceState(activity, bundle);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle) {
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnSaveInstanceState(activity, bundle);
        } else {
            super.callActivityOnSaveInstanceState(activity, bundle);
        }
    }

    @Override // android.app.Instrumentation
    public boolean onException(Object obj, Throwable th) {
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            return instrumentation.onException(obj, th);
        }
        return super.onException(obj, th);
    }

    public final void addNeedJudgeUndertakePageEndListener$route_monitor_release(String str, InterfaceC1253160ibf interfaceC1253160ibf) {
        C1252790ib4 c1252790ib4 = this.routeInMonitor;
        if (c1252790ib4 != null) {
            synchronized (c1252790ib4.LIZJ) {
                c1252790ib4.LIZJ.put(str, interfaceC1253160ibf);
            }
        }
    }

    private final boolean tryInterceptStartActivities(Context context, Intent[] intentArr) {
        if (context == null || intentArr == null || getStartActivityInterceptorList().isEmpty()) {
            return false;
        }
        synchronized (getStartActivityInterceptorList()) {
            Iterator<InterfaceC1254360idb> it = getStartActivityInterceptorList().iterator();
            while (it.hasNext()) {
                it.next().LIZIZ();
            }
        }
        return false;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(final Activity activity, Bundle bundle) {
        String name;
        if (activity != null) {
            name = activity.getClass().getName();
        } else {
            name = "";
        }
        C1253650icS.LIZIZ(name);
        C1252790ib4 c1252790ib4 = this.routeInMonitor;
        if (c1252790ib4 != null) {
            c1252790ib4.LIZLLL(activity, true);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        this.activityBeforeOnCreateCallBackHelper.LIZIZ(new InterfaceC1251260iYb<InterfaceC1254300idV>() { // from class: X.0icx
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                boolean z;
                Ref.BooleanRef booleanRef2 = booleanRef;
                ((InterfaceC1254300idV) interfaceC454280Hkt).LJIIIIZZ(activity);
                if (booleanRef.element) {
                    z = true;
                } else {
                    z = false;
                }
                booleanRef2.element = z;
            }
        });
        if (!booleanRef.element) {
            Instrumentation instrumentation = this.mOrigin;
            if (instrumentation != null) {
                instrumentation.callActivityOnCreate(activity, bundle);
            } else {
                super.callActivityOnCreate(activity, bundle);
            }
        }
        C1252790ib4 c1252790ib42 = this.routeInMonitor;
        if (c1252790ib42 != null) {
            c1252790ib42.LIZLLL(activity, false);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnNewIntent(final Activity activity, final Intent intent) {
        String name;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callActivityOnNewIntent() called with: activity = ");
        sb.append(activity);
        sb.append(", intent = ");
        sb.append(intent);
        logger.i("RouteMonitor", StringBuilderCache.release(sb));
        if (activity != null) {
            name = activity.getClass().getName();
        } else {
            name = "";
        }
        C1253650icS.LIZIZ(name);
        final C1252790ib4 c1252790ib4 = this.routeInMonitor;
        if (c1252790ib4 != null) {
            final boolean z = true;
            final String strLJ = C1250890iY0.LJ(intent);
            c1252790ib4.LIZIZ(new Runnable() { // from class: X.0iYk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLIZJ = c1252790ib4.LIZJ(activity);
                    if (z) {
                        Activity activity2 = activity;
                        if (activity2 != null && intent != null && activity2.getIntent() != null) {
                            if (strLIZJ.length() == 0 || C1252660iar.LIZJ(strLIZJ) == null) {
                                c1252790ib4.LJII(activity, strLJ);
                            }
                            c1252790ib4.LJIIIIZZ(activity, strLIZJ, true, z);
                            return;
                        }
                        return;
                    }
                    Activity activity3 = activity;
                    if (activity3 == null) {
                        return;
                    }
                    c1252790ib4.LJIIIIZZ(activity3, strLIZJ, true, false);
                }
            });
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        if (activity != null && intent != null) {
            this.activityBeforeOnCreateCallBackHelper.LIZIZ(new InterfaceC1251260iYb<InterfaceC1254300idV>() { // from class: X.0ics
                @Override // X.InterfaceC1251260iYb
                public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                    boolean z2;
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (!((InterfaceC1254300idV) interfaceC454280Hkt).LIZJ(activity, intent) && !booleanRef.element) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    booleanRef2.element = z2;
                }
            });
        }
        if (!booleanRef.element) {
            Instrumentation instrumentation = this.mOrigin;
            if (instrumentation != null) {
                instrumentation.callActivityOnNewIntent(activity, intent);
            } else {
                super.callActivityOnNewIntent(activity, intent);
            }
        }
        final C1252790ib4 c1252790ib42 = this.routeInMonitor;
        if (c1252790ib42 != null) {
            final String strLJ2 = C1250890iY0.LJ(intent);
            final boolean z2 = false;
            c1252790ib42.LIZIZ(new Runnable() { // from class: X.0iYk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLIZJ = c1252790ib42.LIZJ(activity);
                    if (z2) {
                        Activity activity2 = activity;
                        if (activity2 != null && intent != null && activity2.getIntent() != null) {
                            if (strLIZJ.length() == 0 || C1252660iar.LIZJ(strLIZJ) == null) {
                                c1252790ib42.LJII(activity, strLJ2);
                            }
                            c1252790ib42.LJIIIIZZ(activity, strLIZJ, true, z2);
                            return;
                        }
                        return;
                    }
                    Activity activity3 = activity;
                    if (activity3 == null) {
                        return;
                    }
                    c1252790ib42.LJIIIIZZ(activity3, strLIZJ, true, false);
                }
            });
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnRestoreInstanceState(activity, bundle, persistableBundle);
        } else {
            super.callActivityOnRestoreInstanceState(activity, bundle, persistableBundle);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            instrumentation.callActivityOnSaveInstanceState(activity, bundle, persistableBundle);
        } else {
            super.callActivityOnSaveInstanceState(activity, bundle, persistableBundle);
        }
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Activity activityNewActivity;
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null && (activityNewActivity = instrumentation.newActivity(classLoader, str, intent)) != null) {
            return activityNewActivity;
        }
        Activity activityNewActivity2 = super.newActivity(classLoader, str, intent);
        Intrinsics.checkExpressionValueIsNotNull(activityNewActivity2, "super.newActivity(cl, className, intent)");
        return activityNewActivity2;
    }

    @Override // android.app.Instrumentation
    public Application newApplication(ClassLoader classLoader, String str, Context context) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Application applicationNewApplication;
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null && (applicationNewApplication = instrumentation.newApplication(classLoader, str, context)) != null) {
            return applicationNewApplication;
        }
        Application applicationNewApplication2 = super.newApplication(classLoader, str, context);
        Intrinsics.checkExpressionValueIsNotNull(applicationNewApplication2, "super.newApplication(cl, className, context)");
        return applicationNewApplication2;
    }

    private final boolean tryInterceptStartActivity(Context context, Intent intent, ResolveInfo resolveInfo) {
        if (context == null || intent == null || getStartActivityInterceptorList().isEmpty()) {
            return false;
        }
        synchronized (getStartActivityInterceptorList()) {
            Iterator<InterfaceC1254360idb> it = getStartActivityInterceptorList().iterator();
            while (it.hasNext()) {
                if (it.next().LIZ(context, intent, resolveInfo)) {
                    return true;
                }
            }
            return false;
        }
    }

    private final void handleExecStartActivities(Context context, Intent[] intentArr, C1254270idS c1254270idS) {
        ControlRule controlRuleLJIIIIZZ;
        boolean z;
        C1254340idZ c1254340idZ;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleExecStartActivities() called with: who = ");
        sb.append(context);
        sb.append(", intent = ");
        sb.append(intentArr);
        sb.append(", originStartActivityAction = ");
        sb.append(c1254270idS);
        logger.i("RouteMonitor", StringBuilderCache.release(sb));
        if (context == null || intentArr == null || tryInterceptStartActivities(context, intentArr)) {
            return;
        }
        int length = intentArr.length;
        int i = 0;
        while (true) {
            controlRuleLJIIIIZZ = null;
            if (i < length) {
                Intent intent = intentArr[i];
                ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0);
                if (resolveInfoResolveActivity != null && C1253690icW.LIZLLL(resolveInfoResolveActivity.activityInfo)) {
                    c1254340idZ = new C1254340idZ(intent, resolveInfoResolveActivity);
                    z = true;
                    break;
                }
                i++;
            } else {
                z = false;
                c1254340idZ = null;
                break;
            }
        }
        C1253840icl c1253840icl = new C1253840icl(this, context, c1254340idZ, c1254270idS);
        if (z) {
            C1254020id3 c1254020id3 = C1254020id3.LJIIJJI;
            if (C1254020id3.LIZ() && !C1253750icc.LIZ().LJ(intentArr)) {
                Logger logger2 = Logger.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("try call RouteOutControlManager.handleStartThirdActivities() called with: who = ");
                sb2.append(context);
                sb2.append(", intents = ");
                sb2.append(intentArr);
                sb2.append(", originInvoker = ");
                sb2.append(c1254270idS);
                logger2.i("RouteMonitor", StringBuilderCache.release(sb2));
                if (c1254340idZ == null) {
                    Intrinsics.throwNpe();
                }
                C1254020id3.LIZIZ(c1254340idZ.LIZ, "");
                boolean z2 = C1250900iY1.LIZ().LJIILL().LJII;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("handleStartThirdActivities() called with: who = ");
                sb3.append(context);
                sb3.append(", intents = ");
                sb3.append(intentArr);
                sb3.append(", startThirdActivityByOutside = ");
                sb3.append(z2);
                logger2.i("RouteOutControlManagerTag", StringBuilderCache.release(sb3));
                if (!z2) {
                    c1254020id3.LJIILJJIL(context, intentArr, c1253840icl, null);
                    return;
                }
                Intent intent2 = (Intent) ArraysKt___ArraysKt.getOrNull(intentArr, 0);
                if (intent2 != null) {
                    int andIncrement = C1253840icl.LJFF.getAndIncrement();
                    C1253840icl.LJ.put(Integer.valueOf(andIncrement), c1253840icl);
                    intent2.putExtra("PENDING_START_ACTIVITIES_ACTION_KEY", andIncrement);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("putPendingStartActivitiesAction() called with: intent = ");
                    sb4.append(intentArr);
                    sb4.append(", pendingStartActivityActionNumber = ");
                    sb4.append(andIncrement);
                    logger2.i("PendingStartActivityAction", StringBuilderCache.release(sb4));
                }
                c1254270idS.getClass();
                c1254270idS.LIZ(context, intentArr);
                return;
            }
            C1254020id3 c1254020id32 = C1254020id3.LJIIJJI;
            if (c1254340idZ == null) {
                Intrinsics.throwNpe();
            }
            controlRuleLJIIIIZZ = c1254020id32.LJIIIIZZ(c1254340idZ.LIZ, c1254340idZ.LIZIZ);
        }
        c1253840icl.LIZ(context, intentArr, c1254340idZ, z, controlRuleLJIIIIZZ);
        c1254270idS.getClass();
        c1254270idS.LIZ(context, intentArr);
    }

    private final Instrumentation.ActivityResult handleExecStartActivity(Context context, Intent intent, AbstractC1254350ida abstractC1254350ida) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleExecStartActivity() called with: who = ");
        sb.append(context);
        sb.append(", intent = ");
        sb.append(intent);
        sb.append(", originStartActivityAction = ");
        sb.append(abstractC1254350ida);
        logger.i("RouteMonitor", StringBuilderCache.release(sb));
        ControlRule controlRuleLJIIIIZZ = null;
        if (context == null || intent == null) {
            return null;
        }
        boolean z = false;
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0);
        if (tryInterceptStartActivity(context, intent, resolveInfoResolveActivity)) {
            return null;
        }
        C1253830ick c1253830ick = new C1253830ick(this, context, resolveInfoResolveActivity, abstractC1254350ida);
        if (resolveInfoResolveActivity != null && C1253690icW.LIZLLL(resolveInfoResolveActivity.activityInfo)) {
            z = true;
            C1254020id3 c1254020id3 = C1254020id3.LJIIJJI;
            if (C1254020id3.LIZ() && !C1253750icc.LIZ().LJFF(intent)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("try call RouteOutControlManager.handleStartThirdActivity() called with: who = ");
                sb2.append(context);
                sb2.append(", intent = ");
                sb2.append(intent);
                sb2.append(", originStartActivityAction = ");
                sb2.append(abstractC1254350ida);
                logger.i("RouteMonitor", StringBuilderCache.release(sb2));
                C1254020id3.LIZIZ(intent, "");
                boolean z2 = C1250900iY1.LIZ().LJIILL().LJI;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("handleStartThirdActivity() called with: who = ");
                sb3.append(context);
                sb3.append(", intent = ");
                sb3.append(intent);
                sb3.append(", resolveInfo = ");
                sb3.append(resolveInfoResolveActivity);
                sb3.append(", startThirdActivityByOutside = ");
                sb3.append(z2);
                logger.i("RouteOutControlManagerTag", StringBuilderCache.release(sb3));
                if (!z2) {
                    c1254020id3.LJIILL(context, intent, resolveInfoResolveActivity, c1253830ick, null);
                    return null;
                }
                int andIncrement = C1253830ick.LJFF.getAndIncrement();
                C1253830ick.LJ.put(Integer.valueOf(andIncrement), c1253830ick);
                intent.putExtra("PENDING_START_ACTIVITY_ACTION_KEY", andIncrement);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("putPendingStartActivityAction() called with: intent = ");
                sb4.append(intent);
                sb4.append(", pendingStartActivityActionNumber = ");
                sb4.append(andIncrement);
                logger.i("PendingStartActivityAction", StringBuilderCache.release(sb4));
                c1253830ick.LIZIZ(context, intent);
                return null;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("try call pendingStartActivityAction.runStartActivityAction() called with: who = ");
        sb5.append(context);
        sb5.append(", intent = ");
        sb5.append(intent);
        sb5.append(", originStartActivityAction = ");
        sb5.append(abstractC1254350ida);
        sb5.append(", isOpenThirdApp = ");
        sb5.append(z);
        logger.i("RouteMonitor", StringBuilderCache.release(sb5));
        if (z) {
            controlRuleLJIIIIZZ = C1254020id3.LJIIJJI.LJIIIIZZ(intent, resolveInfoResolveActivity);
        }
        c1253830ick.LIZ(context, intent, resolveInfoResolveActivity, z, controlRuleLJIIIIZZ);
        return c1253830ick.LIZIZ(context, intent);
    }

    public final void handleExecStartTrustActivity$route_monitor_release(final Context context, final Intent intent, ResolveInfo resolveInfo, boolean z, ControlRule controlRule) {
        String strLJ;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleExecStartActivity() called with: who = ");
        sb.append(context);
        sb.append(", intent = ");
        sb.append(intent);
        sb.append(", resolveInfo = ");
        sb.append(resolveInfo);
        sb.append(", isOpenThirdApp = ");
        sb.append(z);
        logger.i("RouteMonitor", StringBuilderCache.release(sb));
        if (resolveInfo != null) {
            String str = resolveInfo.activityInfo.name;
            Intrinsics.checkExpressionValueIsNotNull(str, "resolveInfo.activityInfo.name");
            dispatchActivityBeStarting(str);
            if (z) {
                C1253670icU.LJIIIZ(context, intent, resolveInfo, controlRule, "startActivity", null);
            } else {
                C1253650icS.LIZ(resolveInfo);
            }
        } else if (intent != null) {
            C1253670icU.LJIILIIL(intent, ComponentType.ACTIVITY, controlRule, "startActivity", null);
        }
        C1252790ib4 c1252790ib4 = this.routeInMonitor;
        if (c1252790ib4 == null || (strLJ = c1252790ib4.LJ(context, intent, resolveInfo)) == null) {
            strLJ = "";
        }
        final C1254430idi c1254430idi = new C1254430idi(strLJ);
        if (strLJ.length() > 0) {
            this.instrumentationListenerCallBackHelper.LIZIZ(new InterfaceC1251260iYb<InterfaceC1254390ide>() { // from class: X.0idR
                @Override // X.InterfaceC1251260iYb
                public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                    ((InterfaceC1254390ide) interfaceC454280Hkt).LJIILLIIL(context, intent, c1254430idi.LIZ);
                }
            });
        }
    }

    public final void handleExecStartTrustActivities$route_monitor_release(Context context, Intent[] intentArr, C1254340idZ c1254340idZ, boolean z, ControlRule controlRule) {
        Context contextLIZLLL;
        Intent intent;
        ResolveInfo resolveInfoResolveActivity;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleExecStartTrustActivities() called with: who = ");
        sb.append(context);
        sb.append(", intents = ");
        sb.append(intentArr);
        sb.append(", isOpenThirdApp = ");
        sb.append(z);
        logger.i("RouteMonitor", StringBuilderCache.release(sb));
        if (context != null) {
            contextLIZLLL = context;
        } else {
            contextLIZLLL = RouteMonitorManager.LJIIJJI.LIZLLL();
        }
        ArrayList arrayList = new ArrayList();
        if (intentArr != null) {
            for (Intent intent2 : intentArr) {
                PackageManager packageManager = contextLIZLLL.getPackageManager();
                if (packageManager != null && (resolveInfoResolveActivity = packageManager.resolveActivity(intent2, 0)) != null) {
                    arrayList.add(resolveInfoResolveActivity);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = ((ResolveInfo) it.next()).activityInfo.name;
                Intrinsics.checkExpressionValueIsNotNull(str, "it.activityInfo.name");
                dispatchActivityBeStarting(str);
            }
            if (z && c1254340idZ != null) {
                C1253670icU.LJIIIZ(context, c1254340idZ.LIZ, c1254340idZ.LIZIZ, controlRule, "startActivities", intentArr);
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C1253650icS.LIZ((ResolveInfo) it2.next());
            }
            return;
        }
        if (intentArr != null && intentArr.length != 0) {
            if (c1254340idZ == null || (intent = c1254340idZ.LIZ) == null) {
                intent = (Intent) ArraysKt___ArraysKt.first(intentArr);
            }
            C1253670icU.LJIILIIL(intent, ComponentType.ACTIVITY, controlRule, "startActivities", intentArr);
        }
    }

    public void execStartActivities(Context context, IBinder iBinder, IBinder iBinder2, Activity activity, Intent[] intentArr, Bundle bundle) {
        handleExecStartActivities(context, intentArr, new C1254270idS(this.mOrigin, iBinder, iBinder2, activity, bundle));
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, final IBinder iBinder, final IBinder iBinder2, final Fragment fragment, Intent intent, final int i) {
        final Instrumentation instrumentation = this.mOrigin;
        return handleExecStartActivity(context, intent, new AbstractC1254350ida(instrumentation, iBinder, iBinder2, fragment, i) { // from class: X.0icr
            public final WeakReference<Fragment> LIZ;
            public final Instrumentation LIZIZ;
            public final IBinder LIZJ;
            public final IBinder LIZLLL;
            public final int LJ;

            @Override // X.AbstractC1254350ida
            public final Instrumentation.ActivityResult LIZ(Context context2, Intent intent2) {
                Fragment fragment2 = this.LIZ.get();
                Instrumentation instrumentation2 = this.LIZIZ;
                if (instrumentation2 != null) {
                    return instrumentation2.execStartActivity(context2, this.LIZJ, this.LIZLLL, fragment2, intent2, this.LJ);
                }
                return null;
            }

            {
                this.LIZIZ = instrumentation;
                this.LIZJ = iBinder;
                this.LIZLLL = iBinder2;
                this.LJ = i;
                this.LIZ = new WeakReference<>(fragment);
            }
        });
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, final IBinder iBinder, final IBinder iBinder2, final Activity activity, Intent intent, final int i) {
        final Instrumentation instrumentation = this.mOrigin;
        return handleExecStartActivity(context, intent, new AbstractC1254350ida(instrumentation, iBinder, iBinder2, activity, i) { // from class: X.0icq
            public final WeakReference<Activity> LIZ;
            public final Instrumentation LIZIZ;
            public final IBinder LIZJ;
            public final IBinder LIZLLL;
            public final int LJ;

            @Override // X.AbstractC1254350ida
            public final Instrumentation.ActivityResult LIZ(Context context2, Intent intent2) {
                Activity activity2 = this.LIZ.get();
                Instrumentation instrumentation2 = this.LIZIZ;
                if (instrumentation2 != null) {
                    return instrumentation2.execStartActivity(context2, this.LIZJ, this.LIZLLL, activity2, intent2, this.LJ);
                }
                return null;
            }

            {
                this.LIZIZ = instrumentation;
                this.LIZJ = iBinder;
                this.LIZLLL = iBinder2;
                this.LJ = i;
                this.LIZ = new WeakReference<>(activity);
            }
        });
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, final IBinder iBinder, final IBinder iBinder2, final Fragment fragment, Intent intent, final int i, final Bundle bundle) {
        final Instrumentation instrumentation = this.mOrigin;
        return handleExecStartActivity(context, intent, new AbstractC1254350ida(instrumentation, iBinder, iBinder2, fragment, i, bundle) { // from class: X.0icp
            public final WeakReference<Fragment> LIZ;
            public final Instrumentation LIZIZ;
            public final IBinder LIZJ;
            public final IBinder LIZLLL;
            public final int LJ;
            public final Bundle LJFF;

            @Override // X.AbstractC1254350ida
            public final Instrumentation.ActivityResult LIZ(Context context2, Intent intent2) {
                Fragment fragment2 = this.LIZ.get();
                Instrumentation instrumentation2 = this.LIZIZ;
                if (instrumentation2 != null) {
                    return instrumentation2.execStartActivity(context2, this.LIZJ, this.LIZLLL, fragment2, intent2, this.LJ, this.LJFF);
                }
                return null;
            }

            {
                this.LIZIZ = instrumentation;
                this.LIZJ = iBinder;
                this.LIZLLL = iBinder2;
                this.LJ = i;
                this.LJFF = bundle;
                this.LIZ = new WeakReference<>(fragment);
            }
        });
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, final IBinder iBinder, final IBinder iBinder2, final Activity activity, Intent intent, final int i, final Bundle bundle) {
        final Instrumentation instrumentation = this.mOrigin;
        return handleExecStartActivity(context, intent, new AbstractC1254350ida(instrumentation, iBinder, iBinder2, activity, i, bundle) { // from class: X.0ico
            public final WeakReference<Activity> LIZ;
            public final Instrumentation LIZIZ;
            public final IBinder LIZJ;
            public final IBinder LIZLLL;
            public final int LJ;
            public final Bundle LJFF;

            @Override // X.AbstractC1254350ida
            public final Instrumentation.ActivityResult LIZ(Context context2, Intent intent2) {
                Activity activity2 = this.LIZ.get();
                Instrumentation instrumentation2 = this.LIZIZ;
                if (instrumentation2 != null) {
                    return instrumentation2.execStartActivity(context2, this.LIZJ, this.LIZLLL, activity2, intent2, this.LJ, this.LJFF);
                }
                return null;
            }

            {
                this.LIZIZ = instrumentation;
                this.LIZJ = iBinder;
                this.LIZLLL = iBinder2;
                this.LJ = i;
                this.LJFF = bundle;
                this.LIZ = new WeakReference<>(activity);
            }
        });
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, final IBinder iBinder, final IBinder iBinder2, final String str, Intent intent, final int i, final Bundle bundle) {
        final Instrumentation instrumentation = this.mOrigin;
        return handleExecStartActivity(context, intent, new AbstractC1254350ida(instrumentation, iBinder, iBinder2, str, i, bundle) { // from class: X.0id1
            public final Instrumentation LIZ;
            public final IBinder LIZIZ;
            public final IBinder LIZJ;
            public final String LIZLLL;
            public final int LJ;
            public final Bundle LJFF;

            @Override // X.AbstractC1254350ida
            public final Instrumentation.ActivityResult LIZ(Context context2, Intent intent2) {
                Instrumentation instrumentation2 = this.LIZ;
                if (instrumentation2 != null) {
                    return instrumentation2.execStartActivity(context2, this.LIZIZ, this.LIZJ, this.LIZLLL, intent2, this.LJ, this.LJFF);
                }
                return null;
            }

            {
                this.LIZ = instrumentation;
                this.LIZIZ = iBinder;
                this.LIZJ = iBinder2;
                this.LIZLLL = str;
                this.LJ = i;
                this.LJFF = bundle;
            }
        });
    }
}
