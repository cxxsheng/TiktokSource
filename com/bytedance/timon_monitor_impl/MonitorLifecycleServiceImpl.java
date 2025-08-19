package com.bytedance.timon_monitor_impl;

import X.C1243360iLr;
import X.C1243510iM6;
import X.C1243720iMR;
import X.C1244540iNl;
import X.C1244850iOG;
import X.C1244880iOJ;
import X.C1245110iOg;
import X.C1245670iPa;
import X.C1245740iPh;
import X.C1245800iPn;
import X.C1246140iQL;
import X.C1246170iQO;
import X.C1246820iRR;
import X.C1246890iRY;
import X.C1246970iRg;
import X.C1248410iU0;
import X.C833420Wfx;
import X.C833450Wg0;
import X.InterfaceC1237510iCQ;
import X.InterfaceC1245790iPm;
import X.InterfaceC1246480iQt;
import X.InterfaceC1246620iR7;
import X.InterfaceC1247880iT9;
import X.InterfaceC1248080iTT;
import X.InterfaceC1248130iTY;
import X.InterfaceC1248140iTZ;
import X.InterfaceC1248590iUI;
import X.InterfaceC447901hy;
import android.app.Application;
import android.util.Pair;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.api.consumer.BPEAInfo;
import com.bytedance.helios.api.consumer.ControlExtra;
import com.bytedance.helios.api.consumer.PrivacyEvent;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.helios.sdk.detector.ActionParam;
import com.bytedance.helios.sdk.detector.ApiConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.timon.foundation.interfaces.ILogger;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timon.ruler.adapter.RulerBusinessServiceImpl;
import com.bytedance.timon.ruler.adapter.impl.IRulerBusinessService;
import com.bytedance.timon_monitor_impl.MonitorLifecycleServiceImpl;
import com.bytedance.timon_monitor_impl.call.stastics.ApiStatisticsEventHandler;
import com.bytedance.timon_monitor_impl.pipeline.ApmReportSystem;
import com.bytedance.timon_monitor_impl.pipeline.AsyncReportPipeline;
import com.bytedance.timon_monitor_impl.pipeline.DelayActionSystem;
import com.bytedance.timon_monitor_impl.pipeline.ValidateSystem;
import com.bytedance.timon_monitor_impl.settings.HeliosSettings;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.apicache.ShieldCache;
import com.bytedance.timonbase.permission.PermissionChecker;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import com.bytedance.timonbase.report.FeatInitialReporter;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.eclipse.mat.hprof.IHprofParserHandler;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class MonitorLifecycleServiceImpl implements ITMLifecycleService {
    public static final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{240016, 101312, 101313, 101401, 101604});
    public static volatile MonitorLifecycleServiceImpl LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(153));

    public static MonitorLifecycleServiceImpl LIZIZ() {
        if (LIZJ == null) {
            synchronized (MonitorLifecycleServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new MonitorLifecycleServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "monitor";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.BACKGROUND;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.MIDDLE;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        if (TMEnv.LIZLLL) {
            if (TMEnv.LJIILLIIL && C1243360iLr.LIZ("init.monitor.enable", true)) {
                return true;
            }
            return false;
        }
        if (TMEnv.LJIILLIIL && C833450Wg0.LIZ(this)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() throws Exception {
        ((HeliosSettings) HeliosSettings.LIZIZ.getValue()).LIZ();
        C1245740iPh.LIZ().LJIILJJIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0iM5, X.0iTT] */
    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(final int i, final String str, final Function0<String> function0, final Application application, final C1243510iM6 c1243510iM6) throws IllegalAccessException, IllegalArgumentException {
        final IRulerBusinessService iRulerBusinessServiceLIZ = RulerBusinessServiceImpl.LIZ();
        C1245740iPh.LIZ().setRuleEngine(new InterfaceC1246620iR7() { // from class: X.0iMU
            @Override // X.InterfaceC1246620iR7
            public final void LIZJ(Func func) {
                iRulerBusinessServiceLIZ.LIZJ(func);
            }

            @Override // X.InterfaceC1246620iR7
            public final C722102l6 LIZLLL(Map<String, ?> map) {
                return iRulerBusinessServiceLIZ.LIZLLL(map);
            }

            @Override // X.InterfaceC1246620iR7
            public final void LJ(C025X<?> c025x) {
                iRulerBusinessServiceLIZ.LJ(c025x);
            }

            @Override // X.InterfaceC1246620iR7
            public final String LJFF(boolean z) {
                C1243510iM6 c1243510iM62 = c1243510iM6;
                if (c1243510iM62 != null && c1243510iM62.LIZLLL) {
                    if (z) {
                        return "api_control_fuse";
                    }
                    return "api_control_guard";
                }
                if (z) {
                    return "guard_fuse";
                }
                return "guard";
            }
        });
        C1245740iPh.LIZ().setLogger(new InterfaceC1237510iCQ() { // from class: X.0iMS
            @Override // X.InterfaceC1237510iCQ
            public final void LIZ() {
                C1243490iM4.LIZLLL().LIZ();
            }

            @Override // X.InterfaceC1237510iCQ
            public final boolean LIZIZ() {
                return C1243490iM4.LIZLLL().LIZIZ();
            }

            @Override // X.InterfaceC1237510iCQ
            public final void d(String str2, String str3, Throwable th) {
                C1243490iM4.LIZLLL().d(str2, str3);
            }

            @Override // X.InterfaceC1237510iCQ
            public final void e(String str2, String str3, Throwable th) {
                C1243490iM4.LIZLLL().e(str2, str3, th);
            }

            @Override // X.InterfaceC1237510iCQ
            public final void i(String str2, String str3, Throwable th) {
                C1243490iM4.LIZLLL().i(str2, str3);
            }

            @Override // X.InterfaceC1237510iCQ
            public final void v(String str2, String str3, Throwable th) {
                C1243490iM4.LIZLLL().v(str2, str3);
            }

            @Override // X.InterfaceC1237510iCQ
            public final void w(String str2, String str3, Throwable th) {
                C1243490iM4.LIZLLL().w(str2, str3, th);
            }

            @Override // X.InterfaceC1237510iCQ
            public final void LIZJ(long j, long j2, C1247760iSx c1247760iSx) {
                C1243490iM4.LIZLLL().LIZJ(j, j2, new C1248120iTX(c1247760iSx));
            }
        });
        C1245740iPh.LIZ().setEventMonitor(new InterfaceC1248130iTY() { // from class: X.0iPd
            @Override // X.InterfaceC1248130iTY
            public final void LIZ(String str2, RenamedArrayMap renamedArrayMap, RenamedArrayMap renamedArrayMap2, RenamedArrayMap renamedArrayMap3) throws JSONException {
                JSONObject jSONObjectLIZ;
                JSONObject jSONObjectLIZ2;
                TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
                JSONObject jSONObjectLIZ3 = null;
                if (renamedArrayMap != null) {
                    jSONObjectLIZ = C0HP1.LIZ(renamedArrayMap);
                } else {
                    jSONObjectLIZ = null;
                }
                if (renamedArrayMap2 != null) {
                    jSONObjectLIZ2 = C0HP1.LIZ(renamedArrayMap2);
                } else {
                    jSONObjectLIZ2 = null;
                }
                if (renamedArrayMap3 != null) {
                    jSONObjectLIZ3 = C0HP1.LIZ(renamedArrayMap3);
                }
                tMDataCollector.reportMonitorEvent(str2, jSONObjectLIZ, jSONObjectLIZ2, jSONObjectLIZ3, 0, false);
            }
        });
        final ?? r3 = new InterfaceC1248080iTT() { // from class: X.0iM5
            @Override // X.InterfaceC1248080iTT
            public final void LIZ() {
                C1243490iM4.LIZIZ().LIZ();
            }

            @Override // X.InterfaceC1248080iTT
            public final void LIZIZ(String str2, String str3, String str4, Map map, Map map2) {
                TMDataCollector.INSTANCE.reportException("SensitiveApiException", str2, str3, "helios_log_type", "EnsureNotReachHere", str4, true, (Map<String, String>) map, (Map<String, String>) map2, true);
            }
        };
        C1245740iPh.LIZ().setExceptionMonitor(r3);
        C1245740iPh.LIZ().setAppLog(new InterfaceC1248590iUI() { // from class: X.0iPf
            @Override // X.InterfaceC1248590iUI
            public final void LIZ(JSONObject jSONObject) {
                TMDataCollector.INSTANCE.reportAppLog("binder_sharing_data", jSONObject, false, null);
            }
        });
        C1245740iPh.LIZ().setStore(new InterfaceC1248140iTZ() { // from class: X.0Wew
            @Override // X.InterfaceC1248140iTZ
            public final InterfaceC1247890iTA LIZ(String str2) {
                final InterfaceC832770Weu interfaceC832770WeuLIZ = C1243490iM4.LIZJ().LIZ(1, TMEnv.LJ, str2);
                return new InterfaceC1247890iTA() { // from class: X.0Wev
                    @Override // X.InterfaceC1247890iTA
                    public final void clear() {
                        interfaceC832770WeuLIZ.clear();
                    }

                    @Override // X.InterfaceC1247890iTA
                    public final Map<String, ?> getAll() {
                        return interfaceC832770WeuLIZ.getAll();
                    }

                    @Override // X.InterfaceC1247890iTA
                    public final int LIZ() {
                        return interfaceC832770WeuLIZ.getInt("helios_pid", -1);
                    }

                    @Override // X.InterfaceC1247890iTA
                    public final void LIZIZ(int i2) {
                        interfaceC832770WeuLIZ.putInt("helios_pid", i2);
                    }

                    @Override // X.InterfaceC1247890iTA
                    public final void remove(String str3) {
                        interfaceC832770WeuLIZ.remove(str3);
                    }

                    @Override // X.InterfaceC1247890iTA
                    public final long getLong(String str3) {
                        return interfaceC832770WeuLIZ.getLong(str3, 0L);
                    }

                    @Override // X.InterfaceC1247890iTA
                    public final String getString(String str3, String str4) {
                        return interfaceC832770WeuLIZ.getString(str3, str4);
                    }

                    @Override // X.InterfaceC1247890iTA
                    public final void putLong(String str3, long j) {
                        interfaceC832770WeuLIZ.putLong(str3, j);
                    }

                    @Override // X.InterfaceC1247890iTA
                    public final void putString(String str3, String str4) {
                        interfaceC832770WeuLIZ.putString(str3, str4);
                    }
                };
            }
        });
        C1245740iPh.LIZ().LJIILIIL(new InterfaceC447901hy(application) { // from class: X.01hV
            @Override // X.InterfaceC447901hy
            public final List<Integer> LIZ() {
                this.LIZ.LIZ.getValue().getClass();
                return C444301hO.LIZIZ;
            }

            @Override // X.InterfaceC447901hy
            public final Set<Map<String, ?>> LIZIZ(int i2, Object[] objArr) {
                this.LIZ.LIZ.getValue().getClass();
                return C444301hO.LIZ(i2, objArr);
            }

            @Override // X.InterfaceC447901hy
            public final boolean LIZJ(int i2, Object[] objArr, Map<String, ? extends Object> map) {
                Object next;
                this.LIZ.LIZ.getValue().getClass();
                Iterator<T> it = C444301hO.LIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        InterfaceC444401hP interfaceC444401hP = (InterfaceC444401hP) next;
                        C444301hO c444301hO = C444301hO.LIZJ;
                        interfaceC444401hP.tag();
                        c444301hO.getClass();
                        if (interfaceC444401hP.LIZ().contains(Integer.valueOf(i2))) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                InterfaceC444401hP interfaceC444401hP2 = (InterfaceC444401hP) next;
                if (interfaceC444401hP2 != null) {
                    boolean zLIZLLL = interfaceC444401hP2.LIZLLL(objArr, map);
                    ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("helios downgrade api case  by params(");
                    sb.append(i2);
                    sb.append(") for ");
                    sb.append(interfaceC444401hP2.getClass().getName());
                    sb.append('.');
                    iLoggerLIZLLL.i("ApiFineAnalysis", StringBuilderCache.release(sb));
                    return zLIZLLL;
                }
                return false;
            }
        });
        C1245740iPh.LIZ().LJIIL(new InterfaceC1245790iPm() { // from class: X.0iPW
            @Override // X.InterfaceC1245790iPm
            public final boolean LIZ(int i2, Set set) {
                Unit unit;
                HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
                Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
                if (!heliosEnvImpl.LJIIL.LJIILIIL()) {
                    return MonitorLifecycleServiceImpl.LIZIZ.contains(Integer.valueOf(i2));
                }
                boolean z = false;
                if (set != null) {
                    try {
                        Iterator it = set.iterator();
                        loop0: while (true) {
                            z = false;
                            while (it.hasNext()) {
                                try {
                                    Map map = (Map) it.next();
                                    if (!z) {
                                        C444301hO c444301hO = (C444301hO) this.LIZ.LIZ.getValue();
                                        Application application2 = application;
                                        c444301hO.getClass();
                                        if (C444301hO.LIZIZ(application2, i2, map)) {
                                        }
                                    }
                                    z = true;
                                } catch (Throwable th) {
                                    th = th;
                                    CatcherTrace.reportThrowable(th, "c.b.timon_monitor_impl.MonitorLifecycleServiceImpl$init$6", "doEventSkip", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    return z;
                                }
                            }
                        }
                        unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
                return z;
            }
        });
        C1245740iPh.LIZ().LIZLLL(new InterfaceC1247880iT9() { // from class: X.0iPi
            @Override // X.InterfaceC1247880iT9
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1247880iT9
            public final /* synthetic */ void LIZIZ() {
            }

            @Override // X.InterfaceC1247880iT9
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1247880iT9
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1247880iT9
            public final int getAppId() {
                return i;
            }

            @Override // X.InterfaceC1247880iT9
            public final String getChannel() {
                return str;
            }

            @Override // X.InterfaceC1247880iT9
            public final Application getContext() {
                return application;
            }

            @Override // X.InterfaceC1247880iT9
            public final AbstractC1247490iSW getSettings() {
                return new AbstractC1247490iSW() { // from class: X.0iPk
                    @Override // X.AbstractC1247490iSW
                    public final C1248410iU0 LIZ() {
                        C1248410iU0 c1248410iU0 = ((HeliosSettings) HeliosSettings.LIZIZ.getValue()).LIZ;
                        if (c1248410iU0 == null && (c1248410iU0 = (C1248410iU0) HeliosSettings.LIZJ.getValue()) == null) {
                            Intrinsics.throwNpe();
                        }
                        return c1248410iU0;
                    }
                };
            }

            @Override // X.InterfaceC1247880iT9
            public final String getDeviceId() {
                return (String) function0.invoke();
            }
        }, new InterfaceC1246480iQt() { // from class: X.0iPb
            @Override // X.InterfaceC1246480iQt
            public final void LIZ() {
                MonitorLifecycleServiceImpl monitorLifecycleServiceImpl = this.LIZ;
                Application application2 = application;
                monitorLifecycleServiceImpl.getClass();
                C1245740iPh.LIZ().LJIIJ(new ApiStatisticsEventHandler(application2));
            }
        });
        if (TMEnv.LJIILJJIL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is_pipeline_opt = ");
            sb.append(C1244540iNl.LIZ);
            C1243720iMR.LIZ("gaming.dev", StringBuilderCache.release(sb));
            if (C1244540iNl.LIZ) {
                if (C1244540iNl.LIZJ) {
                    C1245800iPn.LIZ.addSystem(CollectionsKt__CollectionsKt.listOf((Object[]) new TimonSystem[]{C833420Wfx.LIZJ, new DelayActionSystem()}), "pipeline_root", false, (TimonSystem) new C1246140iQL("sensitive"));
                } else {
                    TimonPipeline.addSystem$default((TimonPipeline) C1245800iPn.LIZ, CollectionsKt__CollectionsKt.listOf((Object[]) new TimonSystem[]{C833420Wfx.LIZJ, new DelayActionSystem()}), (String) null, false, (Function0) null, 14, (Object) null);
                }
            } else {
                TimonPipeline.addSystem$default((TimonPipeline) C1245800iPn.LIZ, new TimonSystem() { // from class: X.0iQ2
                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final String name() {
                        return "FastPassSystem";
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean postInvoke(TimonEntity timonEntity) {
                        C1245740iPh c1245740iPhLIZ = C1245740iPh.LIZ();
                        Intrinsics.checkExpressionValueIsNotNull(c1245740iPhLIZ, "HeliosEnv.get()");
                        if (!c1245740iPhLIZ.LJFF()) {
                            return false;
                        }
                        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
                        if (c0itfLIZLLL != null) {
                            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
                            HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
                            Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
                            if (heliosEnvImpl.LJIIL.LJIJ().contains(Integer.valueOf(c1246130iQK.LIZ())) || HeliosEnvImpl.get().LJIIZILJ(c1246130iQK.LIZ())) {
                                return false;
                            }
                            return true;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean preInvoke(TimonEntity timonEntity) {
                        C1245740iPh c1245740iPhLIZ = C1245740iPh.LIZ();
                        Intrinsics.checkExpressionValueIsNotNull(c1245740iPhLIZ, "HeliosEnv.get()");
                        if (!c1245740iPhLIZ.LJFF()) {
                            return false;
                        }
                        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
                        if (c0itfLIZLLL != null) {
                            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
                            HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
                            Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
                            if (heliosEnvImpl.LJIIL.LJIJ().contains(Integer.valueOf(c1246130iQK.LIZ())) || HeliosEnvImpl.get().LJIIZILJ(c1246130iQK.LIZ())) {
                                return false;
                            }
                            return true;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
                    }
                }, (String) null, false, (Function0) null, 14, (Object) null);
            }
            C1245800iPn c1245800iPn = C1245800iPn.LIZ;
            boolean z = false;
            Function0 function02 = null;
            int i2 = 12;
            TimonPipeline.addSystem$default((TimonPipeline) c1245800iPn, (TimonSystem) new C1246890iRY(), "FastPassSystem", false, (Function0) null, 12, (Object) null);
            if (C1244540iNl.LIZ) {
                TimonPipeline.addSystem$default((TimonPipeline) c1245800iPn, (TimonSystem) new C1246820iRR(), "ShieldFilter", false, (Function0) null, 12, (Object) null);
            } else {
                c1245800iPn = c1245800iPn;
                z = false;
                function02 = null;
                i2 = 12;
                TimonPipeline.addSystem$default((TimonPipeline) c1245800iPn, new TimonSystem() { // from class: X.0iQJ
                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final String name() {
                        return "MakePrivacyEvent";
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean preInvoke(TimonEntity timonEntity) {
                        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
                        if (c0itfLIZLLL != null) {
                            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
                            PrivacyEventLegacy privacyEventLegacyLIZ = LIZ(c1246130iQK, null);
                            if (privacyEventLegacyLIZ != null) {
                                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                                Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
                                String name = threadCurrentThread.getName();
                                Intrinsics.checkExpressionValueIsNotNull(name, "Thread.currentThread().name");
                                privacyEventLegacyLIZ.H0 = name;
                                c1246130iQK.a = Integer.valueOf(privacyEventLegacyLIZ.K);
                                timonEntity.LIZ(PrivacyEvent.class, privacyEventLegacyLIZ);
                                return true;
                            }
                            return false;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean postInvoke(TimonEntity timonEntity) {
                        if (timonEntity.LIZJ(PrivacyEvent.class)) {
                            C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                            if (c0itfLIZLLL != null) {
                                timonEntity.LIZ(PrivacyEvent.class, ((PrivacyEvent) c0itfLIZLLL).LIZ());
                                return true;
                            }
                            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                        }
                        C0ITF c0itfLIZLLL2 = timonEntity.LIZLLL(C1246130iQK.class);
                        if (c0itfLIZLLL2 != null) {
                            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL2;
                            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
                            if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                                c0itfLIZIZ = null;
                            }
                            PrivacyEventLegacy privacyEventLegacyLIZ = LIZ(c1246130iQK, (C1245210iOq) c0itfLIZIZ);
                            if (privacyEventLegacyLIZ != null) {
                                c1246130iQK.a = Integer.valueOf(privacyEventLegacyLIZ.K);
                                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                                Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
                                String name = threadCurrentThread.getName();
                                Intrinsics.checkExpressionValueIsNotNull(name, "Thread.currentThread().name");
                                privacyEventLegacyLIZ.H0 = name;
                                timonEntity.LIZ(PrivacyEvent.class, privacyEventLegacyLIZ);
                                return true;
                            }
                            return false;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
                    }

                    public static PrivacyEventLegacy LIZ(C1246130iQK c1246130iQK, C1245210iOq c1245210iOq) {
                        Object obj;
                        String str2;
                        Method method;
                        Object declaringClass;
                        Object[] objArr;
                        Object obj2;
                        Object obj3 = null;
                        if (c1246130iQK.h) {
                            Object obj4 = c1246130iQK.e;
                            if (obj4 != null && (obj4 instanceof Method) && (method = (Method) obj4) != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                Class<?> declaringClass2 = method.getDeclaringClass();
                                Intrinsics.checkExpressionValueIsNotNull(declaringClass2, "method.declaringClass");
                                sb2.append(declaringClass2.getName());
                                sb2.append('.');
                                sb2.append(method.getName());
                                String strRelease = StringBuilderCache.release(sb2);
                                C1246840iRT.LJ.getClass();
                                Integer numLIZIZ = C1246840iRT.LIZIZ(C1246840iRT.LIZ.get(strRelease));
                                if (numLIZIZ != null) {
                                    int iIntValue = numLIZIZ.intValue();
                                    Object[] objArr2 = c1246130iQK.f;
                                    if (objArr2 != null && objArr2.length != 0) {
                                        declaringClass = objArr2[0];
                                        if (declaringClass == null) {
                                            declaringClass = method.getDeclaringClass();
                                        }
                                        Object[] objArr3 = c1246130iQK.f;
                                        if (objArr3 != null && objArr3.length > 1) {
                                            if (objArr3 != null) {
                                                obj2 = objArr3[1];
                                            } else {
                                                obj2 = null;
                                            }
                                            objArr = (Object[]) obj2;
                                        } else {
                                            objArr = null;
                                        }
                                    } else {
                                        declaringClass = null;
                                        objArr = null;
                                    }
                                    if (c1245210iOq != null) {
                                        obj3 = c1245210iOq.b;
                                    }
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    Class<?> returnType = method.getReturnType();
                                    Intrinsics.checkExpressionValueIsNotNull(returnType, "method.returnType");
                                    String canonicalName = returnType.getCanonicalName();
                                    Class<?> declaringClass3 = method.getDeclaringClass();
                                    Intrinsics.checkExpressionValueIsNotNull(declaringClass3, "method.declaringClass");
                                    String name = declaringClass3.getName();
                                    Intrinsics.checkExpressionValueIsNotNull(name, "method.declaringClass.name");
                                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(name, '.', '/', false, 4, (Object) null);
                                    String name2 = method.getName();
                                    Intrinsics.checkExpressionValueIsNotNull(name2, "method.name");
                                    return new ActionParam(obj3, declaringClass, objArr, iIntValue, jCurrentTimeMillis, true, canonicalName, strReplace$default, name2).LIZ();
                                }
                            }
                            return null;
                        }
                        if (c1245210iOq != null) {
                            obj = c1245210iOq.b;
                        } else {
                            obj = null;
                        }
                        Object obj5 = c1246130iQK.e;
                        Object[] objArr4 = c1246130iQK.f;
                        int iLIZ = c1246130iQK.LIZ();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        String str3 = c1246130iQK.g;
                        String str4 = c1246130iQK.c;
                        if (str4 == null || (str2 = c1246130iQK.d) == null) {
                            return null;
                        }
                        return new ActionParam(obj, obj5, objArr4, iLIZ, jCurrentTimeMillis2, false, str3, str4, str2).LIZ();
                    }
                }, "ShieldFilter", false, (Function0) null, 12, (Object) null);
            }
            TimonPipeline.addSystem$default(c1245800iPn, new TimonSystem() { // from class: X.0iPZ
                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return "SkipFilter";
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) {
                    C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                    if (c0itfLIZLLL != null) {
                        PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
                        InterfaceC1245790iPm interfaceC1245790iPm = HeliosEnvImpl.get().LJJIFFI;
                        if (interfaceC1245790iPm == null || !interfaceC1245790iPm.LIZ(privacyEvent.LJI(), privacyEvent.LJIILL())) {
                            return true;
                        }
                        return false;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean preInvoke(TimonEntity timonEntity) {
                    C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                    if (c0itfLIZLLL != null) {
                        PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
                        InterfaceC1245790iPm interfaceC1245790iPm = HeliosEnvImpl.get().LJJIFFI;
                        if (interfaceC1245790iPm == null || !interfaceC1245790iPm.LIZ(privacyEvent.LJI(), privacyEvent.LJIILL())) {
                            return true;
                        }
                        return false;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                }
            }, "MakePrivacyEvent", z, function02, i2, function02);
            final C1246970iRg c1246970iRg = C1246970iRg.LIZIZ;
            TimonPipeline.addSystem$default(c1245800iPn, new TimonSystem(c1246970iRg) { // from class: X.0iRZ
                public final C1246990iRi<C1246920iRb> LIZ;

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return "TimonCacheSystem";
                }

                {
                    this.LIZ = c1246970iRg;
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) {
                    C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
                    if (c0itfLIZLLL != null) {
                        C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
                        C1246910iRa<C1246920iRb> c1246910iRa = this.LIZ.LIZ.get(String.valueOf(c1246130iQK.LIZ()));
                        if (c1246910iRa != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("api ");
                            sb2.append(c1246130iQK.LIZ());
                            sb2.append(" update cache");
                            C1243720iMR.LIZ("CacheEnv", StringBuilderCache.release(sb2));
                            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
                            Object obj = null;
                            if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                                c0itfLIZIZ = null;
                            }
                            C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
                            C1246920iRb c1246920iRb = new C1246920iRb(c1246130iQK.LIZ(), c1246130iQK.c, c1246130iQK.d, c1246130iQK.e, c1246130iQK.f, null);
                            if (c1245210iOq != null) {
                                obj = c1245210iOq.b;
                            }
                            c1246910iRa.LIZIZ(c1246920iRb, obj);
                            return true;
                        }
                        return true;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean preInvoke(TimonEntity timonEntity) {
                    C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
                    if (c0itfLIZLLL != null) {
                        C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
                        C1246910iRa<C1246920iRb> c1246910iRa = this.LIZ.LIZ.get(String.valueOf(c1246130iQK.LIZ()));
                        if (c1246910iRa == null) {
                            return true;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("api cache check ");
                        sb2.append(c1246130iQK.LIZ());
                        sb2.append(" before call");
                        C1243720iMR.LIZ("CacheEnv", StringBuilderCache.release(sb2));
                        int iLIZ = c1246130iQK.LIZ();
                        C1246920iRb c1246920iRb = new C1246920iRb(iLIZ, c1246130iQK.c, c1246130iQK.d, c1246130iQK.e, c1246130iQK.f, c1246130iQK.g);
                        if (c1246910iRa.LIZ(c1246920iRb)) {
                            return true;
                        }
                        Object obj = c1246910iRa.LJ.get(c1246910iRa.LJFF.invoke(c1246920iRb));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("api ");
                        sb3.append(iLIZ);
                        sb3.append(" return with cached value: ");
                        C1243720iMR.LIZIZ("CacheEnv", StringBuilderCache.release(sb3), obj);
                        timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(obj, true, false));
                        return false;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
                }
            }, "MakePrivacyEvent", z, function02, i2, function02);
            TimonPipeline.addSystem$default(c1245800iPn, new C1244850iOG(), "MakePrivacyEvent", z, function02, i2, function02);
            TimonPipeline.addSystem$default(c1245800iPn, new TimonSystem() { // from class: X.0iOT
                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return "ApmAddonSystem";
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) throws JSONException {
                    C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C837850Wn6.class);
                    if (c0itfLIZLLL != null) {
                        C837850Wn6 c837850Wn6 = (C837850Wn6) c0itfLIZLLL;
                        C0ITF c0itfLIZLLL2 = timonEntity.LIZLLL(PrivacyEvent.class);
                        if (c0itfLIZLLL2 != null) {
                            LIZ(c837850Wn6, (PrivacyEvent) c0itfLIZLLL2);
                            return true;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon.pipeline.ApmParams");
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean preInvoke(TimonEntity timonEntity) throws JSONException {
                    int i3;
                    C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                    if (c0itfLIZLLL != null) {
                        PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
                        C0ITF c0itfLIZLLL2 = timonEntity.LIZLLL(C837850Wn6.class);
                        if (c0itfLIZLLL2 != null) {
                            C837850Wn6 c837850Wn6 = (C837850Wn6) c0itfLIZLLL2;
                            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
                            if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                                c0itfLIZIZ = null;
                            }
                            C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
                            LIZ(c837850Wn6, privacyEvent);
                            if (c1245210iOq != null && c1245210iOq.a) {
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                            c837850Wn6.put("is_intercept", i3);
                            if (c1245210iOq != null && c1245210iOq.a) {
                                boolean z2 = ScenesDetector.LIZ;
                                c837850Wn6.put("is_agreed_privacy", ScenesDetector.LJI() ? 1 : 0);
                                c837850Wn6.put("is_background", ScenesDetector.LJII() ? 1 : 0);
                                c837850Wn6.put("is_basic_mode", ScenesDetector.LJIIIIZZ() ? 1 : 0);
                                c837850Wn6.put("is_teen_mode", ScenesDetector.LJIIJJI() ? 1 : 0);
                            }
                            return true;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon.pipeline.ApmParams");
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                }

                public static void LIZ(C837850Wn6 c837850Wn6, PrivacyEvent privacyEvent) throws JSONException {
                    String certToken;
                    c837850Wn6.put("api_id", privacyEvent.LJI());
                    c837850Wn6.put("is_reflect", privacyEvent.LJIL() ? 1 : 0);
                    BPEAInfo bPEAInfoLIZIZ = privacyEvent.LIZIZ();
                    String entryToken = null;
                    if (bPEAInfoLIZIZ != null) {
                        certToken = bPEAInfoLIZIZ.getCertToken();
                    } else {
                        certToken = null;
                    }
                    c837850Wn6.put("cert_token", certToken);
                    BPEAInfo bPEAInfoLIZIZ2 = privacyEvent.LIZIZ();
                    if (bPEAInfoLIZIZ2 != null) {
                        entryToken = bPEAInfoLIZIZ2.getEntryToken();
                    }
                    c837850Wn6.put("entry_token", entryToken);
                    c837850Wn6.put("main_thread", TMThreadUtils.LIZJ() ? 1 : 0);
                }
            }, "MakePrivacyEvent", z, function02, i2, function02);
            TimonPipeline.addSystem$default(c1245800iPn, new ApmReportSystem(), "MakePrivacyEvent", z, function02, i2, function02);
            TimonPipeline.addSystem$default(c1245800iPn, new C1245670iPa(), "SkipFilter", z, function02, i2, function02);
            C1245110iOg c1245110iOg = new TimonSystem() { // from class: X.0iOg
                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return "EventId";
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) {
                    C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1244930iOO.class);
                    if (!(c0itfLIZIZ instanceof C1244930iOO) || c0itfLIZIZ == null) {
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                        timonEntity.LIZ(C1244930iOO.class, new C1244930iOO(StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null)));
                        return true;
                    }
                    return true;
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean preInvoke(TimonEntity timonEntity) {
                    C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1244930iOO.class);
                    if (!(c0itfLIZIZ instanceof C1244930iOO) || c0itfLIZIZ == null) {
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                        timonEntity.LIZ(C1244930iOO.class, new C1244930iOO(StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null)));
                        return true;
                    }
                    return true;
                }
            };
            TimonPipeline.addSystem$default(c1245800iPn, C1246170iQO.LIZ(c1245110iOg, TimonSystem.InvokeType.POST_INVOKE), "SamplerSystem", z, function02, i2, function02);
            TimonPipeline.addSystem$default(c1245800iPn, new TimonSystem() { // from class: X.0iPQ
                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return "FrequencySystem";
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) {
                    return true;
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean preInvoke(TimonEntity timonEntity) {
                    C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                    if (c0itfLIZLLL != null) {
                        PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
                        C1246790iRO.LJI(privacyEvent.LJIJJ(), privacyEvent.LJI(), privacyEvent.LIZJ());
                        return true;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                }
            }, "SamplerSystem", z, function02, i2, function02);
            if (C1244540iNl.LIZ) {
                TimonPipeline.addSystem$default(c1245800iPn, new TimonSystem() { // from class: X.0iPA
                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final String name() {
                        return "RuleEngineSystem";
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean postInvoke(TimonEntity timonEntity) {
                        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                        if (c0itfLIZLLL != null) {
                            PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
                            HashMap<Integer, AbstractC1246530iQy> map = C1246540iQz.LIZ;
                            ApiConfig config = C1246540iQz.LIZ(privacyEvent.LJI()).LIZLLL(privacyEvent.LJI());
                            StringBuilder sb2 = StringBuilderCache.get();
                            Intrinsics.checkExpressionValueIsNotNull(config, "config");
                            sb2.append(config.LIZLLL);
                            sb2.append(".");
                            sb2.append(privacyEvent.LJIIIIZZ());
                            sb2.append(" ");
                            sb2.append("SensitiveApiException");
                            timonEntity.LIZ(C1245290iOy.class, new C1245290iOy(new Throwable(StringBuilderCache.release(sb2))));
                            return true;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean preInvoke(TimonEntity timonEntity) throws JSONException {
                        Object obj;
                        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                        if (c0itfLIZLLL != null) {
                            PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
                            boolean zLIZ = C1246590iR4.LIZ(timonEntity, true);
                            List<String> list = privacyEvent.k;
                            boolean zBooleanValue = false;
                            if (!zLIZ && (list == null || !(!list.isEmpty()))) {
                                return false;
                            }
                            privacyEvent.LJJIII();
                            timonEntity.LIZ(C1245290iOy.class, new C1245290iOy(new Throwable("SensitiveApiInterceptException")));
                            Pair<Boolean, Object> pair = privacyEvent.q;
                            if (pair != null) {
                                Boolean bool = (Boolean) pair.first;
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                }
                                obj = pair.second;
                            } else {
                                obj = null;
                            }
                            timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(obj, zBooleanValue, true));
                            return true;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                    }
                }, "SamplerSystem", z, function02, i2, function02);
            } else {
                c1245800iPn = c1245800iPn;
                z = z;
                function02 = function02;
                i2 = i2;
                TimonPipeline.addSystem$default(c1245800iPn, new TimonSystem() { // from class: X.0iPS
                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final String name() {
                        return "RuleEngineSystem";
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean postInvoke(TimonEntity timonEntity) {
                        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                        if (c0itfLIZLLL != null) {
                            PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
                            HashMap<Integer, AbstractC1246530iQy> map = C1246540iQz.LIZ;
                            ApiConfig config = C1246540iQz.LIZ(privacyEvent.LJI()).LIZLLL(privacyEvent.LJI());
                            StringBuilder sb2 = StringBuilderCache.get();
                            Intrinsics.checkExpressionValueIsNotNull(config, "config");
                            sb2.append(config.LIZLLL);
                            sb2.append(".");
                            sb2.append(privacyEvent.LJIIIIZZ());
                            sb2.append(" ");
                            sb2.append("SensitiveApiException");
                            timonEntity.LIZ(C1245290iOy.class, new C1245290iOy(new Throwable(StringBuilderCache.release(sb2))));
                            return true;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean preInvoke(TimonEntity timonEntity) {
                        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                        if (c0itfLIZLLL != null) {
                            PrivacyEventLegacy privacyEventLegacy = (PrivacyEventLegacy) ((PrivacyEvent) c0itfLIZLLL);
                            boolean zLIZIZ = C1246580iR3.LIZ.LIZIZ(privacyEventLegacy, true);
                            Object obj = privacyEventLegacy.u1.getExtra().get("action");
                            if (!(obj instanceof List)) {
                                obj = null;
                            }
                            List list = (List) obj;
                            if (zLIZIZ || (list != null && (!list.isEmpty()))) {
                                privacyEventLegacy.f7556X = "SensitiveApiInterceptException";
                                ControlExtra controlExtra = privacyEventLegacy.u1;
                                Object obj2 = controlExtra.getInterceptResult().second;
                                if (obj2 != null) {
                                    privacyEventLegacy.V.put("returnResult", obj2.toString());
                                }
                                String returnType = controlExtra.getReturnType();
                                if (returnType != null) {
                                    privacyEventLegacy.V.put("returnType", returnType);
                                }
                                timonEntity.LIZ(C1245290iOy.class, new C1245290iOy(new Throwable("SensitiveApiInterceptException")));
                                Pair<Boolean, Object> interceptResult = privacyEventLegacy.u1.getInterceptResult();
                                Object obj3 = interceptResult.first;
                                Intrinsics.checkExpressionValueIsNotNull(obj3, "result.first");
                                timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(interceptResult.second, ((Boolean) obj3).booleanValue(), true));
                                return true;
                            }
                            return false;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                    }
                }, "SamplerSystem", z, function02, i2, function02);
            }
            TimonPipeline.addSystem$default(c1245800iPn, C1246170iQO.LIZ(c1245110iOg, TimonSystem.InvokeType.PRE_INVOKE), "RuleEngineSystem", z, function02, i2, function02);
            if (TMEnv.LJJ) {
                TimonPipeline.addSystem$default(c1245800iPn, new TimonSystem() { // from class: X.0iOM
                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final String name() {
                        return String.valueOf(Reflection.getOrCreateKotlinClass(C1244910iOM.class).getSimpleName());
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean postInvoke(TimonEntity timonEntity) {
                        C1244900iOL c1244900iOL = new C1244900iOL(null);
                        c1244900iOL.a = TMDataCollector.INSTANCE.getExtraParamsBuilder().invoke();
                        timonEntity.getClass();
                        timonEntity.LIZ(C1244900iOL.class, c1244900iOL);
                        return true;
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean preInvoke(TimonEntity timonEntity) {
                        C1244900iOL c1244900iOL = new C1244900iOL(null);
                        c1244900iOL.a = TMDataCollector.INSTANCE.getExtraParamsBuilder().invoke();
                        timonEntity.getClass();
                        timonEntity.LIZ(C1244900iOL.class, c1244900iOL);
                        return true;
                    }
                }, "RuleEngineSystem", z, function02, i2, function02);
            }
            TimonPipeline.addSystem$default(c1245800iPn, new TimonSystem() { // from class: X.0iRX
                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return "ShieldDowngrade";
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) {
                    return true;
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean preInvoke(TimonEntity timonEntity) {
                    C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
                    if (c0itfLIZLLL != null) {
                        C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
                        C1246990iRi c1246990iRi = (C1246990iRi) ShieldCache.LIZIZ.getValue();
                        C1246910iRa c1246910iRa = (C1246910iRa) c1246990iRi.LIZ.get(String.valueOf(c1246130iQK.LIZ()));
                        if (c1246910iRa != null) {
                            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
                            if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                                c0itfLIZIZ = null;
                            }
                            C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
                            if (c1245210iOq != null && c1245210iOq.a && !c1246910iRa.LJII) {
                                c1246910iRa.LIZ = true;
                                c1246910iRa.LIZIZ = ScenesDetector.LIZIZ(ScenesDetector.LJIILJJIL, false, false, false, false, false, 63);
                            } else {
                                if (c1246910iRa.LIZ && ScenesDetector.LIZIZ(ScenesDetector.LJIILJJIL, false, false, false, false, false, 63) != c1246910iRa.LIZIZ) {
                                    c1246910iRa.LIZ = false;
                                }
                                if (c1245210iOq != null) {
                                }
                            }
                            if (c1245210iOq.a) {
                                c1246910iRa.LIZIZ(new C1246920iRb(c1246130iQK.LIZ(), c1246130iQK.c, c1246130iQK.d, c1246130iQK.e, c1246130iQK.f, c1246130iQK.g), c1245210iOq.b);
                            }
                        }
                        return true;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
                }
            }, "SamplerSystem", z, function02, i2, function02);
            AsyncReportPipeline asyncReportPipeline = AsyncReportPipeline.LIZIZ;
            TimonPipeline.addSystem$default(c1245800iPn, asyncReportPipeline, "RuleEngineSystem", z, function02, i2, function02);
            int i3 = 14;
            TimonPipeline.addSystem$default((TimonPipeline) asyncReportPipeline, new TimonSystem() { // from class: X.0iPU
                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return "TraceAssignerSystem";
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean preInvoke(TimonEntity timonEntity) {
                    C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1245290iOy.class);
                    if (c0itfLIZLLL != null) {
                        C1245290iOy c1245290iOy = (C1245290iOy) c0itfLIZLLL;
                        C0ITF c0itfLIZLLL2 = timonEntity.LIZLLL(PrivacyEvent.class);
                        if (c0itfLIZLLL2 != null) {
                            ((PrivacyEvent) c0itfLIZLLL2).LJJIIZI(c1245290iOy.a);
                            return true;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiTraceInfo");
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) {
                    C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                    if (c0itfLIZLLL != null) {
                        PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
                        C0ITF c0itfLIZLLL2 = timonEntity.LIZLLL(C1245290iOy.class);
                        if (c0itfLIZLLL2 != null) {
                            C1245290iOy c1245290iOy = (C1245290iOy) c0itfLIZLLL2;
                            HashMap<Integer, AbstractC1246530iQy> map = C1246540iQz.LIZ;
                            AbstractC1246530iQy abstractC1246530iQyLIZ = C1246540iQz.LIZ(privacyEvent.LJI());
                            ApiConfig apiConfig = abstractC1246530iQyLIZ.LIZLLL(privacyEvent.LJI());
                            Throwable th = c1245290iOy.a;
                            String canonicalName = abstractC1246530iQyLIZ.getClass().getCanonicalName();
                            String strLJIIIIZZ = privacyEvent.LJIIIIZZ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            Intrinsics.checkExpressionValueIsNotNull(apiConfig, "apiConfig");
                            sb2.append(apiConfig.LIZLLL);
                            sb2.append(".kt");
                            AbstractC1246530iQy.LIZJ(canonicalName, strLJIIIIZZ, StringBuilderCache.release(sb2), th);
                            privacyEvent.LJJIIZI(c1245290iOy.a);
                            if (abstractC1246530iQyLIZ instanceof C1247200iS3) {
                                if (privacyEvent instanceof PrivacyEventLegacy) {
                                    PrivacyEventLegacy privacyEventLegacy = (PrivacyEventLegacy) privacyEvent;
                                    if (privacyEventLegacy.u1.getExtra().containsKey("permissionType")) {
                                        Object obj = privacyEventLegacy.u1.getExtra().get("permissionType");
                                        if (obj != null) {
                                            privacyEvent.LJJII((String) obj);
                                        } else {
                                            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                                        }
                                    }
                                } else if (privacyEvent.LJIJ().length() > 0) {
                                    privacyEvent.LJJII(privacyEvent.LJIJ());
                                    return true;
                                }
                            }
                            return true;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiTraceInfo");
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                }
            }, (String) function02, z, function02, 14, (Object) function02);
            if (C1244540iNl.LIZ) {
                TimonPipeline.addSystem$default((TimonPipeline) asyncReportPipeline, new TimonSystem() { // from class: X.0iPL
                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final String name() {
                        return "GuardRuleEngineSystem";
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean preInvoke(TimonEntity timonEntity) {
                        return true;
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean postInvoke(TimonEntity timonEntity) {
                        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                        if (c0itfLIZLLL != null) {
                            PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
                            if (!Intrinsics.areEqual(privacyEvent.LJIILIIL(), "SensitiveApiException")) {
                                return false;
                            }
                            C1246840iRT.LJ.getClass();
                            List<C1246360iQh> list = C1246840iRT.LIZLLL;
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(Integer.valueOf(((C1246360iQh) it.next()).LIZ));
                            }
                            if (arrayList.contains(Integer.valueOf(privacyEvent.LJI()))) {
                                C1246790iRO.LJI(privacyEvent.LJIJJ(), privacyEvent.LJI(), privacyEvent.LIZJ());
                            }
                            if (privacyEvent.LJI() == 102600 || privacyEvent.LJI() == 102601) {
                                if (privacyEvent.LJIILL().isEmpty()) {
                                    C1244830iOE.LIZJ();
                                } else {
                                    Iterator<T> it2 = privacyEvent.LJIILL().iterator();
                                    while (it2.hasNext()) {
                                        Object obj = ((Map) it2.next()).get("extra_parameter_permissions");
                                        if (!(obj instanceof String)) {
                                            obj = null;
                                        }
                                        C1244830iOE.LIZIZ((String) obj);
                                    }
                                }
                            }
                            return C1246590iR4.LIZ(timonEntity, false);
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                    }
                }, (String) function02, z, function02, 14, (Object) function02);
            } else {
                i3 = 14;
                TimonPipeline.addSystem$default((TimonPipeline) asyncReportPipeline, new TimonSystem() { // from class: X.0iPN
                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final String name() {
                        return "GuardRuleEngineSystem";
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean preInvoke(TimonEntity timonEntity) {
                        return true;
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean postInvoke(TimonEntity timonEntity) {
                        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                        if (c0itfLIZLLL != null) {
                            PrivacyEventLegacy privacyEventLegacy = (PrivacyEventLegacy) ((PrivacyEvent) c0itfLIZLLL);
                            if (!Intrinsics.areEqual(privacyEventLegacy.f7556X, "SensitiveApiException")) {
                                return false;
                            }
                            C1246840iRT.LJ.getClass();
                            List<C1246360iQh> list = C1246840iRT.LIZLLL;
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(Integer.valueOf(((C1246360iQh) it.next()).LIZ));
                            }
                            if (arrayList.contains(Integer.valueOf(privacyEventLegacy.K))) {
                                C1246790iRO.LJI(privacyEventLegacy.U, privacyEventLegacy.K, privacyEventLegacy.b2);
                            }
                            int i4 = privacyEventLegacy.K;
                            if (i4 == 102600 || i4 == 102601) {
                                if (privacyEventLegacy.u2.isEmpty()) {
                                    C1244830iOE.LIZJ();
                                } else {
                                    Iterator<T> it2 = privacyEventLegacy.u2.iterator();
                                    while (it2.hasNext()) {
                                        Object obj = ((Map) it2.next()).get("extra_parameter_permissions");
                                        if (!(obj instanceof String)) {
                                            obj = null;
                                        }
                                        C1244830iOE.LIZIZ((String) obj);
                                    }
                                }
                            }
                            return C1246580iR3.LIZ.LIZIZ(privacyEventLegacy, false);
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                    }
                }, (String) function02, z, function02, 14, (Object) function02);
            }
            if (!C1244540iNl.LIZ) {
                TimonPipeline.addSystem$default((TimonPipeline) asyncReportPipeline, new TimonSystem() { // from class: X.0iPz
                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final String name() {
                        return "EventFieldSystem";
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean postInvoke(TimonEntity timonEntity) {
                        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                        if (c0itfLIZLLL != null) {
                            PrivacyEventLegacy privacyEventLegacy = (PrivacyEventLegacy) ((PrivacyEvent) c0itfLIZLLL);
                            C1247100iRt.LIZ(privacyEventLegacy);
                            C1247100iRt.LIZIZ(privacyEventLegacy);
                            return true;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean preInvoke(TimonEntity timonEntity) {
                        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                        if (c0itfLIZLLL != null) {
                            PrivacyEventLegacy privacyEventLegacy = (PrivacyEventLegacy) ((PrivacyEvent) c0itfLIZLLL);
                            C1247100iRt.LIZ(privacyEventLegacy);
                            C1247100iRt.LIZIZ(privacyEventLegacy);
                            return true;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                    }
                }, (String) function02, z, function02, i3, (Object) function02);
            }
            TimonPipeline.addSystem$default((TimonPipeline) asyncReportPipeline, new TimonSystem(application) { // from class: X.0iPX
                public final Application LIZ;

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return "PermissionCheckerSystem";
                }

                {
                    this.LIZ = application;
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) {
                    return LIZ(timonEntity);
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean preInvoke(TimonEntity timonEntity) {
                    return LIZ(timonEntity);
                }

                public final boolean LIZ(TimonEntity timonEntity) {
                    HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
                    Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
                    int i4 = 0;
                    if (!heliosEnvImpl.LJIIL.LJJ()) {
                        return false;
                    }
                    C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                    if (c0itfLIZLLL != null) {
                        PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
                        if (privacyEvent.LJIIZILJ() != -3) {
                            return false;
                        }
                        C1246840iRT c1246840iRT = C1246840iRT.LJ;
                        int iLJI = privacyEvent.LJI();
                        c1246840iRT.getClass();
                        C1246360iQh c1246360iQhLIZ = C1246840iRT.LIZ(iLJI);
                        if (c1246360iQhLIZ == null) {
                            return false;
                        }
                        if (ArraysKt___ArraysKt.toList(c1246360iQhLIZ.LJ).isEmpty()) {
                            i4 = -4;
                        } else if (c1246360iQhLIZ.LJFF == 1) {
                            Application application2 = this.LIZ;
                            String[] strArr = c1246360iQhLIZ.LJ;
                            int length = strArr.length;
                            int i5 = 0;
                            while (true) {
                                if (i5 < length) {
                                    if (C1244830iOE.LIZ(application2, strArr[i5]) == 0) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    i4 = -1;
                                    break;
                                }
                            }
                        } else {
                            Application application3 = this.LIZ;
                            String[] strArr2 = c1246360iQhLIZ.LJ;
                            int length2 = strArr2.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length2) {
                                    break;
                                }
                                int iLIZ = C1244830iOE.LIZ(application3, strArr2[i6]);
                                if (iLIZ != 0) {
                                    i4 = iLIZ;
                                    break;
                                }
                                i6++;
                            }
                        }
                        privacyEvent.LJJIIZ(i4);
                        return true;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                }
            }, (String) null, false, (Function0) null, i3, (Object) null);
            TimonPipeline.addSystem$default((TimonPipeline) asyncReportPipeline, (TimonSystem) new C1244880iOJ(application), (String) null, false, (Function0) null, i3, (Object) null);
            if (!C1244540iNl.LIZ) {
                TimonPipeline.addSystem$default((TimonPipeline) asyncReportPipeline, new TimonSystem() { // from class: X.0iRw
                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final String name() {
                        return "JsbEventFetcherSystem";
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean postInvoke(TimonEntity timonEntity) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                        if (c0itfLIZLLL != null) {
                            LIZ((PrivacyEventLegacy) ((PrivacyEvent) c0itfLIZLLL));
                            return true;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean preInvoke(TimonEntity timonEntity) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                        if (c0itfLIZLLL != null) {
                            LIZ((PrivacyEventLegacy) ((PrivacyEvent) c0itfLIZLLL));
                            return true;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                    }

                    public static void LIZ(PrivacyEventLegacy privacyEventLegacy) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                        List<C1249210iVI> listEmptyList;
                        if (privacyEventLegacy.C1 == null) {
                            AbstractC1248690iUS.Companion.getClass();
                            AbstractC1248690iUS abstractC1248690iUSLIZ = C1248700iUT.LIZ();
                            if (abstractC1248690iUSLIZ == null || (listEmptyList = abstractC1248690iUSLIZ.getJsbEvents()) == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            if (!listEmptyList.isEmpty()) {
                                privacyEventLegacy.H1 = listEmptyList;
                                privacyEventLegacy.C1 = "jsb";
                            }
                        }
                    }
                }, (String) null, false, (Function0) null, i3, (Object) null);
            }
            TimonPipeline.addSystem$default((TimonPipeline) asyncReportPipeline, new TimonSystem(r3) { // from class: X.0iPx
                public final InterfaceC1248080iTT LIZ;

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return "NpthReportSystem";
                }

                {
                    this.LIZ = r3;
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) {
                    C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                    if (c0itfLIZLLL != null) {
                        PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
                        if (privacyEvent instanceof PrivacyEventLegacy) {
                            List<String> list = C1246400iQl.LIZIZ;
                            C1247060iRp.LIZIZ(this.LIZ, (PrivacyEventLegacy) privacyEvent);
                            return true;
                        }
                        C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
                        Object obj = null;
                        if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                            c0itfLIZIZ = null;
                        }
                        C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
                        List<String> list2 = C1246400iQl.LIZIZ;
                        InterfaceC1248080iTT interfaceC1248080iTT = this.LIZ;
                        if (c1245210iOq != null) {
                            obj = c1245210iOq.b;
                        }
                        C1247060iRp.LIZ(interfaceC1248080iTT, privacyEvent, obj);
                        return true;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean preInvoke(TimonEntity timonEntity) {
                    C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
                    if (c0itfLIZLLL != null) {
                        PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
                        if (privacyEvent instanceof PrivacyEventLegacy) {
                            List<String> list = C1246400iQl.LIZIZ;
                            C1247060iRp.LIZIZ(this.LIZ, (PrivacyEventLegacy) privacyEvent);
                            return true;
                        }
                        C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
                        Object obj = null;
                        if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                            c0itfLIZIZ = null;
                        }
                        C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
                        List<String> list2 = C1246400iQl.LIZIZ;
                        InterfaceC1248080iTT interfaceC1248080iTT = this.LIZ;
                        if (c1245210iOq != null) {
                            obj = c1245210iOq.b;
                        }
                        C1247060iRp.LIZ(interfaceC1248080iTT, privacyEvent, obj);
                        return true;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
                }
            }, (String) null, false, (Function0) null, i3, (Object) null);
            TimonPipeline.addSystem$default((TimonPipeline) asyncReportPipeline, (TimonSystem) new ValidateSystem(), (String) null, false, (Function0) null, i3, (Object) null);
            MonitorBusinessServiceImpl.LIZ().execute();
            c1245800iPn.markInitialed();
            asyncReportPipeline.markInitialed();
            FeatInitialReporter.LIZLLL(c1245800iPn, true);
            FeatInitialReporter.LIZLLL(asyncReportPipeline, true);
        }
        PermissionChecker.LIZ = new ALambdaS911S0100000_27(application, 15);
        FeatInitialReporter.LIZJ("monitor", "4.0.31");
        C1248410iU0 c1248410iU0 = ((HeliosSettings) HeliosSettings.LIZIZ.getValue()).LIZ;
        if (c1248410iU0 == null && (c1248410iU0 = (C1248410iU0) HeliosSettings.LIZJ.getValue()) == null) {
            Intrinsics.throwNpe();
        }
        if (c1248410iU0.LJJIFFI().LJ().getNormalRate() != 0.0d) {
            FeatInitialReporter.LIZIZ("privacy_action_collect");
        }
        if (c1248410iU0.LJIILIIL()) {
            FeatInitialReporter.LIZIZ("parameter_control");
        }
        Object obj = null;
        try {
            Object obj2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.timon.calendar.CalendarConstants").getDeclaredField(IHprofParserHandler.VERSION).get(null);
            if (!(obj2 instanceof String)) {
                obj2 = null;
            }
            String str2 = (String) obj2;
            if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
                FeatInitialReporter.LIZJ("permission_calender", str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.timon_monitor_impl.MonitorLifecycleServiceImpl", "reportFeatVersion", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            Object obj3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.timon.permission.storage.util.MediaConstants").getDeclaredField(IHprofParserHandler.VERSION).get(null);
            if (obj3 instanceof String) {
                obj = obj3;
            }
            String str3 = (String) obj;
            if (str3 != null && (!StringsKt__StringsKt.isBlank(str3))) {
                FeatInitialReporter.LIZJ("permission_storage", str3);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.timon_monitor_impl.MonitorLifecycleServiceImpl", "reportFeatVersion", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
