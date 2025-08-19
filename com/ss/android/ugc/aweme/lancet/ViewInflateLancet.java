package com.ss.android.ugc.aweme.lancet;

import X.C01K0;
import X.C0H2B;
import X.C1256180igX;
import X.C1257550iik;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1267810izI;
import X.C1282220jMX;
import X.C1901600zTX;
import X.C1CR1;
import X.C2265801Dfb;
import X.C471560IUl;
import X.C818160VwR;
import X.C997103oM;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.jato.view.InflateType;
import com.bytedance.common.jato.view.ViewInfo;
import com.bytedance.common.jato.view.ViewInfoManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ab.InflateLeakRevertAB;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.GoneViewODFirstFeedExperiment;
import com.ss.android.ugc.aweme.lancet.ViewInflateLancet;
import com.ss.android.ugc.aweme.lancet.view.ViewPreloadMonitor;
import com.ss.android.ugc.aweme.lancet.view.ViewStubLayoutInflater;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.settings.ViewInflateTeaSettings;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ViewInflateLancet {
    public static final ThreadLocal<LayoutInflater> layoutInflater = new ThreadLocal<>();

    public static /* synthetic */ void lambda$report$1() {
    }

    public static LayoutInflater getCurrentLayoutInflater() {
        return layoutInflater.get();
    }

    public static String getResIdHex(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("0x");
        sb.append(Integer.toHexString(i));
        return StringBuilderCache.release(sb);
    }

    public View getChildAt(int i) {
        View view = (View) Origin.call();
        if (view instanceof C818160VwR) {
            View viewLIZIZ = ((C818160VwR) view).LIZIZ(true);
            GoneViewODFirstFeedExperiment.LIZ(viewLIZIZ.getId(), 2);
            return viewLIZIZ;
        }
        return view;
    }

    public static String getFpsMonitor(int i) {
        ConcurrentHashSet concurrentHashSet = ViewInflateTeaSettings.LIZIZ;
        if (concurrentHashSet.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = concurrentHashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            sb.append("#");
            sb.append(str);
        }
        return sb.toString();
    }

    public static String getResName(int i) {
        String resourceEntryName = null;
        try {
            resourceEntryName = AppContextManager.INSTANCE.getApplicationContext().getResources().getResourceEntryName(i);
            if ("_".equals(resourceEntryName)) {
                resourceEntryName = getResIdHex(i);
                return resourceEntryName;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.vie31", "gres4na", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return resourceEntryName;
    }

    public final <T extends View> T findViewById(int i) {
        T t2;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                t2 = (T) OdViewStubUtil.handleOdViewById((View) Origin.call(), (View) This.get(), i);
            }
            return t2;
        }
        return (T) OdViewStubUtil.handleOdViewById((View) Origin.call(), (View) This.get(), i);
    }

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper() && (This.get() instanceof ViewGroup)) {
            synchronized (C818160VwR.g) {
                Origin.callVoid();
            }
            return;
        }
        Origin.callVoid();
    }

    public void setContentView(int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        InflateType inflateType = InflateType.set;
        onInflateStart(i, inflateType);
        try {
            Origin.callVoid();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            onInfateEnd(null, i, inflateType, jElapsedRealtime2, (Context) This.get());
            report("set", i, jElapsedRealtime2, (Context) This.get());
        } catch (Throwable th) {
            onInfateEnd(null, i, InflateType.set, SystemClock.elapsedRealtime() - jElapsedRealtime, (Context) This.get());
            throw th;
        }
    }

    public static void onInflateStart(int i, InflateType inflateType) {
        String name;
        Activity topActivity = ActivityStack.getTopActivity();
        ViewInfoManager<ViewInfo> viewInfoManager = ViewInfoManager.getInstance();
        String str = C2265801Dfb.LIZ;
        if (topActivity == null) {
            name = "";
        } else {
            name = topActivity.getClass().getName();
        }
        viewInfoManager.markInflateStart(str, name, "", inflateType, i, null);
    }

    public static void postInflate(View view, int i) {
        ViewPreloadMonitor.get().create(i, view);
        C1257550iik.LIZ().getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        if (C1901600zTX.LJII()) {
            C1901600zTX.LJ();
        }
    }

    public static ViewStub createViewStub(Context context, AttributeSet attributeSet) {
        ViewStub viewStub = new ViewStub(context, attributeSet);
        LayoutInflater currentLayoutInflater = getCurrentLayoutInflater();
        if (currentLayoutInflater == null) {
            currentLayoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        }
        ViewStubLayoutInflater viewStubLayoutInflater = new ViewStubLayoutInflater(currentLayoutInflater.cloneInContext(context), context);
        viewStubLayoutInflater.setStub(viewStub);
        viewStub.setLayoutInflater(viewStubLayoutInflater);
        return viewStub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View inflate(int i, ViewGroup viewGroup, boolean z) throws Throwable {
        boolean z2;
        View view;
        long jElapsedRealtime;
        Context context;
        Context context2;
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return (View) Origin.call();
        }
        Object obj = This.get();
        ThreadLocal<LayoutInflater> threadLocal = layoutInflater;
        if (threadLocal.get() == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            threadLocal.set(obj);
        }
        InflateType inflateType = InflateType.sys;
        onInflateStart(i, inflateType);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        Context context3 = null;
        if (!InflateLeakRevertAB.LIZ()) {
            try {
                view = (View) Origin.call();
                if (z2) {
                    threadLocal.set(null);
                }
                jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                if (view != null) {
                    context2 = view.getContext();
                } else {
                    context2 = null;
                }
                onInfateEnd(view, i, inflateType, jElapsedRealtime, context2);
            } catch (Throwable th) {
                if (z2) {
                    layoutInflater.set(null);
                }
                onInfateEnd(null, i, InflateType.sys, SystemClock.elapsedRealtime() - jElapsedRealtime2, null);
                throw th;
            }
        } else {
            try {
                view = (View) Origin.call();
                if (z2) {
                    try {
                        threadLocal.set(null);
                    } catch (Throwable th2) {
                        th = th2;
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        InflateType inflateType2 = InflateType.sys;
                        if (view != null) {
                            context3 = view.getContext();
                        }
                        onInfateEnd(view, i, inflateType2, jElapsedRealtime3, context3);
                        throw th;
                    }
                }
                jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                if (view != null) {
                    context = view.getContext();
                } else {
                    context = null;
                }
                onInfateEnd(view, i, inflateType, jElapsedRealtime, context);
            } catch (Throwable th3) {
                th = th3;
                view = null;
            }
        }
        if (view != null) {
            context3 = view.getContext();
        }
        report("sys", i, jElapsedRealtime, context3);
        postInflate(view, i);
        return view;
    }

    public static /* synthetic */ CallResult lambda$report$2(final String str, final int i, final long j, CallScope callScope) {
        callScope.on(6, new Runnable() { // from class: X.0jXt
            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                int i2 = i;
                long j2 = j;
                C1BBK.LIZ().LJFF();
            }
        });
        return callScope.onDefault(new Runnable() { // from class: X.0jXu
            @Override // java.lang.Runnable
            public final void run() {
                ViewInflateLancet.lambda$report$1();
            }
        });
    }

    public static void report(final String str, final int i, final long j, Context context) {
        report(str, i, j, context, true);
        reportTea(str, i, j, context);
        reportExpMap(str, i, j, context);
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0jXs
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewInflateLancet.lambda$report$2(str, i, j, (CallScope) obj);
            }
        });
    }

    public static void reportExpMap(final String str, final int i, final long j, final Context context) {
        if (C1261570ipE.LIZIZ() && C1261510ip8.LJI) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final String name = ThreadMethodProxy.currentThread().getName();
            C0H2B.LJI().post(new Runnable() { // from class: com.ss.android.ugc.aweme.lancet.ViewInflateLancet.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("action_type", str);
                        jSONObject.put("thread_name", name);
                        jSONObject.put("duration", j);
                        Context context2 = context;
                        if (context2 != null) {
                            jSONObject.put("ctx_name", context2.getClass().getSimpleName());
                        }
                        jSONObject.put("layout_id", i);
                        C1261570ipE.LJFF(C1282220jMX.LJIIIZ, jCurrentTimeMillis, jSONObject, null);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.ViewInflateLancet$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return (View) Origin.call();
        }
        View view2 = (View) Origin.call();
        if (view2 == null && "ViewStub".equals(str)) {
            return createViewStub(context, attributeSet);
        }
        return view2;
    }

    public static void debugLog(String str, String str2, Long l, String str3) {
        if (TextUtils.equals(str, "sys") && Log.getStackTraceString(new Throwable(str)).contains("ViewInflateLancet_getView")) {
            return;
        }
        String name = ThreadMethodProxy.currentThread().getName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\t");
        sb.append(name);
        sb.append("\t");
        sb.append(l);
        sb.append("\t");
        sb.append(str2);
        sb.append("\t");
        sb.append(ThreadMethodProxy.currentThread().toString());
        sb.append("\t");
        sb.append(C2265801Dfb.LIZ);
        sb.append("\t");
        sb.append(str3);
        sb.append("\t");
        sb.append(C1267810izI.LIZ);
        StringBuilderCache.release(sb);
        TextUtils.equals(name, "main");
    }

    public static void reportTea(final String str, int i, final long j, final Context context) {
        Lazy lazy = ViewInflateTeaSettings.LIZJ;
        if (((C471560IUl) lazy.getValue()).LIZ() && Random.Default.nextFloat() < ((C471560IUl) lazy.getValue()).LIZJ()) {
            final String str2 = C2265801Dfb.LIZ;
            final boolean z = !C1256180igX.LIZ;
            final String name = ThreadMethodProxy.currentThread().getName();
            final String fpsMonitor = getFpsMonitor(i);
            C0H2B.LJI().post(new Runnable() { // from class: com.ss.android.ugc.aweme.lancet.ViewInflateLancet.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    int i2;
                    try {
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        eventMapBuilder.appendParam("action_type", str);
                        eventMapBuilder.appendParam("thread_name", name);
                        eventMapBuilder.appendParam(Scene.SCENE_SERVICE, str2);
                        eventMapBuilder.appendParam("duration", j);
                        Context context2 = context;
                        if (context2 != null) {
                            eventMapBuilder.appendParam("ctx_name", context2.getClass().getSimpleName());
                        }
                        String str3 = fpsMonitor;
                        if (str3 != null) {
                            eventMapBuilder.appendParam("fps_monitor", str3);
                        }
                        if (z) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        eventMapBuilder.appendParam("is_in_first_launch", i2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_view_inflate", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.lancet.ViewInflateLancet", "com.ss.android.ugc.aweme.lancet.ViewInflateLancet$1", "run", "()V", "0");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.ViewInflateLancet$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public static void onInfateEnd(View view, int i, InflateType inflateType, long j, Context context) {
        ViewInfoManager.getInstance().markInflateEnd();
    }

    public static View xInflate(C1CR1 c1cr1, int i, Context context, ViewGroup viewGroup, boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        InflateType inflateType = InflateType.x2c;
        onInflateStart(i, inflateType);
        try {
            View view = (View) Origin.call();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            onInfateEnd(view, i, inflateType, jElapsedRealtime2, context);
            report("x2c", i, jElapsedRealtime2, context);
            postInflate(view, i);
            return view;
        } catch (Throwable th) {
            onInfateEnd(null, i, InflateType.x2c, SystemClock.elapsedRealtime() - jElapsedRealtime, context);
            throw th;
        }
    }

    public static void report(final String type, final int i, final long j, final Context context, boolean z) {
        if (CommonEventDelivererLancet.isSampleService("view_inflate") != 1 || !C01K0.LIZ().LIZ()) {
            return;
        }
        final String name = ThreadMethodProxy.currentThread().getName();
        if (C01K0.LIZ().LIZLLL() && !TextUtils.equals(name, "main")) {
            return;
        }
        if (z) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (Random.Default.nextFloat() >= C01K0.LIZ().LJ()) {
                return;
            }
        }
        final String str = C2265801Dfb.LIZ;
        final long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
        final boolean z2 = !C1256180igX.LIZ;
        final String fpsMonitor = getFpsMonitor(i);
        LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: com.ss.android.ugc.aweme.lancet.ViewInflateLancet.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("action_type", type);
                    jSONObject.put("layout_id", ViewInflateLancet.getResIdHex(i));
                    jSONObject.put("thread_name", name);
                    jSONObject.put(Scene.SCENE_SERVICE, str);
                    Context context2 = context;
                    if (context2 != null) {
                        jSONObject.put("ctx_name", context2.getClass().getSimpleName());
                    }
                    String str2 = fpsMonitor;
                    if (str2 != null) {
                        jSONObject.put("fps_monitor", str2);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("duration", j);
                    jSONObject2.put("app_time", jCurrentTimeMillis);
                    ApmAgent.monitorEvent("view_inflate", jSONObject, jSONObject2, null);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ViewInflateLancet$3", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("action_type", type);
                eventMapBuilder.appendParam("thread_name", name);
                eventMapBuilder.appendParam(Scene.SCENE_SERVICE, str);
                eventMapBuilder.appendParam("duration", j);
                Context context3 = context;
                if (context3 != null) {
                    eventMapBuilder.appendParam("ctx_name", context3.getClass().getSimpleName());
                }
                eventMapBuilder.appendParam("is_in_first_launch", z2 ? 1 : 0);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("view_inflate_report", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.lancet.ViewInflateLancet", "com.ss.android.ugc.aweme.lancet.ViewInflateLancet$3", "run", "()V", "0");
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static View inflate(LayoutInflater layoutInflater2, int i, ViewGroup viewGroup, boolean z, String str) {
        boolean z2;
        View viewInflate;
        long jElapsedRealtime;
        Context context;
        Context context2;
        ThreadLocal<LayoutInflater> threadLocal = layoutInflater;
        if (threadLocal.get() == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            threadLocal.set(layoutInflater2);
        }
        InflateType inflateType = InflateType.stub;
        onInflateStart(i, inflateType);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        Context context3 = null;
        if (!InflateLeakRevertAB.LIZ()) {
            try {
                viewInflate = layoutInflater2.inflate(i, viewGroup, z);
                if (z2) {
                    threadLocal.set(null);
                }
                jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                if (viewInflate != null) {
                    context = viewInflate.getContext();
                } else {
                    context = null;
                }
                onInfateEnd(viewInflate, i, inflateType, jElapsedRealtime, context);
            } catch (Throwable th) {
                if (z2) {
                    layoutInflater.set(null);
                }
                throw th;
            }
        } else {
            try {
                viewInflate = layoutInflater2.inflate(i, viewGroup, z);
                jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                if (viewInflate != null) {
                    context2 = viewInflate.getContext();
                } else {
                    context2 = null;
                }
                onInfateEnd(viewInflate, i, inflateType, jElapsedRealtime, context2);
                if (z2) {
                    threadLocal.set(null);
                }
            } finally {
                onInfateEnd(null, i, InflateType.stub, SystemClock.elapsedRealtime() - jElapsedRealtime2, 0 == true ? 1 : 0);
            }
        }
        if (viewInflate != null) {
            context3 = viewInflate.getContext();
        }
        report(str, i, jElapsedRealtime, context3);
        postInflate(viewInflate, i);
        return viewInflate;
    }
}
