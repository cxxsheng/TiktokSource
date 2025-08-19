package com.ss.android.ugc.aweme.services;

import X.C03BF;
import X.C1256180igX;
import X.C1276800jDn;
import X.C2265801Dfb;
import X.C997103oM;
import X.InterfaceC2305591F6k;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.INitaConfigService;
import com.bytedance.nita.api.INitaMonitor;
import com.bytedance.nita.api.INitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.c2feed.api.NitaMonitorExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.service.experiment.ABColdLaunchOptForDuoShanExp;
import com.ss.android.ugc.aweme.im.service.experiment.ColdLaunchOptForDuoShanConfig;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class NitaConfigServiceImpl implements INitaConfigService {
    public static volatile NitaConfigServiceImpl singletonServiceImplInstanceOfSPI;
    public final Context context;
    public final boolean debug;
    public final Lazy forceAutoClear$delegate;
    public boolean hasInit;
    public final Handler inflateHandler;
    public final Lazy isOpt$delegate;
    public final INitaMonitor nitaMonitor;
    public final Executor workers;

    public static NitaConfigServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (NitaConfigServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new NitaConfigServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.bytedance.nita.INitaConfigService
    public Context getContext() {
        return this.context;
    }

    @Override // com.bytedance.nita.INitaConfigService
    public Handler getInflateHandler() {
        return this.inflateHandler;
    }

    @Override // com.bytedance.nita.INitaConfigService
    public INitaMonitor getNitaMonitor() {
        return this.nitaMonitor;
    }

    @Override // com.bytedance.nita.INitaConfigService
    public Executor getWorkers() {
        return this.workers;
    }

    @Override // com.bytedance.nita.INitaConfigService
    public Boolean getDebug() {
        return Boolean.valueOf(this.debug);
    }

    @Override // com.bytedance.nita.INitaConfigService
    public InterfaceC2305591F6k getViewTagInterceptor() {
        return new InterfaceC2305591F6k() { // from class: com.ss.android.ugc.aweme.services.NitaConfigServiceImpl$viewTagInterceptor$1
            @Override // X.InterfaceC2305591F6k
            public boolean enable() {
                return NitaViewTagInterceptorAB.INSTANCE.isEnable();
            }

            @Override // X.InterfaceC2305591F6k
            public boolean intercept(String viewTag, Context context) {
                boolean z;
                Intrinsics.checkNotNullParameter(viewTag, "viewTag");
                ConcurrentHashSet<String> concurrentHashSet = C1276800jDn.LIZ;
                ConcurrentHashSet<String> concurrentHashSet2 = C1276800jDn.LIZIZ;
                if (!concurrentHashSet2.isEmpty()) {
                    z = !concurrentHashSet2.contains(viewTag);
                } else {
                    z = true;
                }
                ConcurrentHashSet<String> concurrentHashSet3 = C1276800jDn.LIZ;
                if (true ^ concurrentHashSet3.isEmpty()) {
                    return concurrentHashSet3.contains(viewTag);
                }
                return z;
            }
        };
    }

    @Override // com.bytedance.nita.INitaConfigService
    public boolean disablePreCreate() {
        if (C1256180igX.LIZ) {
            return false;
        }
        return NitaMemoryOptAB.INSTANCE.getForceDisableCache();
    }

    @Override // com.bytedance.nita.INitaConfigService
    public boolean getForceAutoClear() {
        return ((Boolean) this.forceAutoClear$delegate.getValue()).booleanValue();
    }

    @Override // com.bytedance.nita.INitaConfigService
    public int isOpt() {
        return ((Number) this.isOpt$delegate.getValue()).intValue();
    }

    private final void initFastInflater() {
        if (!this.hasInit && (NitaOptAB.isEnable() & 32) != 0) {
            Lego.INSTANCE.commit(new FastInflaterTask());
            this.hasInit = true;
        }
    }

    @Override // com.bytedance.nita.INitaConfigService
    public Map<String, Object> getConfigMap() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("key_relay_timeout", Integer.valueOf(NitaRelayTimeoutAB.INSTANCE.getValue())));
    }

    public NitaConfigServiceImpl() {
        initFastInflater();
        this.context = ApplicationHolder.getApplication();
        this.debug = false;
        this.nitaMonitor = new INitaMonitor() { // from class: com.ss.android.ugc.aweme.services.NitaConfigServiceImpl$nitaMonitor$1
            @Override // com.bytedance.nita.api.INitaMonitor
            public void logInflateTime(long j, INitaView nitaView, int i, Context context) {
                Intrinsics.checkNotNullParameter(nitaView, "nitaView");
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.nita.api.INitaMonitor
            public void inflateError(INitaView nitaView, int i, Exception exception, Context context) {
                Intrinsics.checkNotNullParameter(nitaView, "nitaView");
                Intrinsics.checkNotNullParameter(exception, "exception");
                Intrinsics.checkNotNullParameter(context, "context");
                this.this$0.reportCreateEx(nitaView, i, exception, context);
            }

            @Override // com.bytedance.nita.api.INitaMonitor
            public void logCacheChange(String viewTag, int i, String action, int i2) {
                Intrinsics.checkNotNullParameter(viewTag, "viewTag");
                Intrinsics.checkNotNullParameter(action, "action");
                if (Intrinsics.areEqual(action, "clear") && i2 > 0) {
                    this.this$0.reportDrop(viewTag, i, i2);
                }
            }

            @Override // com.bytedance.nita.api.INitaMonitor
            public void logPreCreateTimeCost(long j, INitaView nitaView, int i, Context context) {
                Intrinsics.checkNotNullParameter(nitaView, "nitaView");
                Intrinsics.checkNotNullParameter(context, "context");
                this.this$0.reportPreCreate(nitaView, i, j, context);
            }

            @Override // com.bytedance.nita.api.INitaMonitor
            public void logInflateTime(long j, INitaView nitaView, int i, Context context, String inflateType) {
                Intrinsics.checkNotNullParameter(nitaView, "nitaView");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(inflateType, "inflateType");
                this.this$0.reportCreate(nitaView, i, j, context, inflateType);
            }

            @Override // com.bytedance.nita.api.INitaMonitor
            public void logAcquireViewTime(long j, INitaView nitaView, int i, boolean z, boolean z2, Context context) {
                Intrinsics.checkNotNullParameter(nitaView, "nitaView");
                Intrinsics.checkNotNullParameter(context, "context");
                ColdLaunchOptForDuoShanConfig coldLaunchOptForDuoShanConfig = ABColdLaunchOptForDuoShanExp.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(nitaView.viewTag());
                sb.append(' ');
                sb.append(j);
                sb.append("(ms) [cached: ");
                sb.append(z2);
                sb.append(']');
                String t2 = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(t2, "t");
                this.this$0.reportUse(nitaView, i, j, z, z2, context);
                NitaMonitorExt.LIZ.getClass();
                Set services = ServiceManager.get().getServices(NitaMonitorExt.class, true);
                if (services != null) {
                    Iterator it = services.iterator();
                    while (it.hasNext()) {
                        ((NitaMonitorExt) it.next()).LIZ(j, nitaView, z, z2, context);
                    }
                }
            }
        };
        LegoExecutor legoExecutor = LegoExecutor.INSTANCE;
        this.inflateHandler = legoExecutor.getUIResource();
        this.isOpt$delegate = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.services.NitaConfigServiceImpl.isOpt.2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(NitaOptAB.isEnable());
            }
        });
        this.workers = legoExecutor.workExecutor(false);
        this.forceAutoClear$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(564));
    }

    public static INitaConfigService createINitaConfigServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INitaConfigService.class, z);
        if (serviceFromMap != null) {
            return (INitaConfigService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    public final String getResIdHex(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("0x");
        sb.append(Integer.toHexString(i));
        return StringBuilderCache.release(sb);
    }

    public final String getResName(int i) {
        String resourceEntryName = null;
        try {
            resourceEntryName = AppContextManager.INSTANCE.getApplicationContext().getResources().getResourceEntryName(i);
            if ("_".equals(resourceEntryName)) {
                resourceEntryName = getResIdHex(i);
                return resourceEntryName;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.nit5", "gres4na", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return resourceEntryName;
    }

    public final void reportDrop(final String str, final int i, int i2) {
        if (C03BF.LIZ().LIZ() && C03BF.LIZIZ(str)) {
            final String str2 = C2265801Dfb.LIZ;
            final long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
            LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: com.ss.android.ugc.aweme.services.NitaConfigServiceImpl.reportDrop.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("view_tag", str);
                        jSONObject.put("layout_id", this.getResIdHex(i));
                        jSONObject.put(Scene.SCENE_SERVICE, str2);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("app_time", jCurrentTimeMillis);
                        ApmAgent.monitorEvent("nita_view_drop", jSONObject, jSONObject2, null);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.NitaConfigServiceImpl$reportDrop$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void reportPreCreate(final INitaView iNitaView, final int i, final long j, final Context context) {
        if (C03BF.LIZ().LIZ() && C03BF.LIZIZ(iNitaView.viewTag())) {
            final String str = C2265801Dfb.LIZ;
            final long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
            LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: com.ss.android.ugc.aweme.services.NitaConfigServiceImpl.reportPreCreate.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("create_name", iNitaView.viewFactory().name());
                        jSONObject.put("view_tag", iNitaView.viewTag());
                        jSONObject.put("ctx_name", context.getClass().getSimpleName());
                        jSONObject.put(Scene.SCENE_SERVICE, str);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("duration", j);
                        jSONObject2.put("app_time", jCurrentTimeMillis);
                        jSONObject2.put("count", i);
                        ApmAgent.monitorEvent("nita_view_pre_create", jSONObject, jSONObject2, null);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.NitaConfigServiceImpl$reportPreCreate$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
    public final void reportCreateEx(final INitaView iNitaView, final int i, final Exception exc, Context context) {
        if (!C03BF.LIZ().LIZ()) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (context instanceof Activity) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getClass().getSimpleName());
            sb.append('_');
            Activity activity = (Activity) context;
            sb.append(activity.getResources().getClass().getSimpleName());
            sb.append('_');
            sb.append(activity.isFinishing());
            objectRef.element = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(context.getClass().getSimpleName());
            sb2.append('_');
            sb2.append(context.getResources().getClass().getSimpleName());
            objectRef.element = StringBuilderCache.release(sb2);
        }
        final String str = C2265801Dfb.LIZ;
        final long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
        LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: com.ss.android.ugc.aweme.services.NitaConfigServiceImpl.reportCreateEx.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("create_name", iNitaView.viewFactory().name());
                    jSONObject.put("view_tag", iNitaView.viewTag());
                    jSONObject.put("layout_id", this.getResIdHex(i));
                    jSONObject.put("thread_name", ThreadMethodProxy.currentThread().getName());
                    jSONObject.put(Scene.SCENE_SERVICE, str);
                    jSONObject.put("ex_name", exc.getClass().getSimpleName());
                    jSONObject.put("ctx_msg", objectRef.element);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("app_time", jCurrentTimeMillis);
                    ApmAgent.monitorEvent("nita_create_ex", jSONObject, jSONObject2, null);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.NitaConfigServiceImpl$reportCreateEx$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    public final void reportCreate(final INitaView iNitaView, final int i, final long j, final Context context, final String str) {
        if (C03BF.LIZ().LIZ() && C03BF.LIZIZ(iNitaView.viewTag())) {
            final String name = ThreadMethodProxy.currentThread().getName();
            final String str2 = C2265801Dfb.LIZ;
            final long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
            LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: com.ss.android.ugc.aweme.services.NitaConfigServiceImpl.reportCreate.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("create_name", iNitaView.viewFactory().name());
                        jSONObject.put("view_tag", iNitaView.viewTag());
                        jSONObject.put("layout_id", this.getResIdHex(i));
                        jSONObject.put("thread_name", name);
                        jSONObject.put("ctx_name", context.getClass().getSimpleName());
                        jSONObject.put(Scene.SCENE_SERVICE, str2);
                        jSONObject.put("inflate_type", str);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("duration", j);
                        jSONObject2.put("app_time", jCurrentTimeMillis);
                        ApmAgent.monitorEvent("nita_view_create", jSONObject, jSONObject2, null);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.NitaConfigServiceImpl$reportCreate$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        }
    }

    public final void reportUse(final INitaView iNitaView, final int i, final long j, final boolean z, final boolean z2, final Context context) {
        if (C03BF.LIZ().LIZ() && C03BF.LIZIZ(iNitaView.viewTag())) {
            final String str = C2265801Dfb.LIZ;
            final long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
            final String name = ThreadMethodProxy.currentThread().getName();
            LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: com.ss.android.ugc.aweme.services.NitaConfigServiceImpl.reportUse.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("create_name", iNitaView.viewFactory().name());
                        jSONObject.put("view_tag", iNitaView.viewTag());
                        jSONObject.put("layout_id", this.getResIdHex(i));
                        jSONObject.put("locked", z);
                        jSONObject.put("cache", z2);
                        jSONObject.put("ctx_name", context.getClass().getSimpleName());
                        jSONObject.put(Scene.SCENE_SERVICE, str);
                        jSONObject.put("thread_name", name);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("duration", j);
                        jSONObject2.put("app_time", jCurrentTimeMillis);
                        ApmAgent.monitorEvent("nita_view_use", jSONObject, jSONObject2, null);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.NitaConfigServiceImpl$reportUse$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        }
    }
}
