package com.ss.android.ugc.aweme.shortvideo.monitor;

import X.C1257840ijD;
import X.C1898580zOf;
import X.InterfaceC1883220yzt;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.property.EnableCreativeMobMonitor;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.track.TrackParamsCondition;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.downgrade.CreativeMonitorDowngradeConfig;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class CreativeMonitorExperiment {
    public static final CreativeMonitorExperiment LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;

    public final InterfaceC1883220yzt LJIIL() {
        return (InterfaceC1883220yzt) LIZJ.getValue(this, LIZIZ[0]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CreativeMonitorExperiment.class, "interceptor", "getInterceptor()Lcom/ss/android/ugc/aweme/shortvideo/monitor/ICreativeMonitorInterceptor;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new CreativeMonitorExperiment();
        LIZJ = new C1257840ijD(AFLambdaS335S0000000_37.get$arr$(666));
    }

    @JvmStatic
    public static final boolean LIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Lazy lazy = CreativeMonitorDowngradeConfig.LIZ;
        HashSet hashSet = (HashSet) CreativeMonitorDowngradeConfig.LIZ.getValue();
        if (hashSet != null && hashSet.contains(eventName)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        CreativeMonitorExperiment creativeMonitorExperiment = LIZ;
        InterfaceC1883220yzt interfaceC1883220yztLJIIL = creativeMonitorExperiment.LJIIL();
        if (interfaceC1883220yztLJIIL != null && interfaceC1883220yztLJIIL.beforeInterceptor(eventName)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC1883220yzt interfaceC1883220yztLJIIL2 = creativeMonitorExperiment.LJIIL();
        if (interfaceC1883220yztLJIIL2 != null && interfaceC1883220yztLJIIL2.interceptor(eventName, MapsKt__MapsKt.emptyMap())) {
            return;
        }
        Lazy lazy = CreativePausableMob.LIZ;
        CreativePausableMob.LIZIZ(eventName, MapsKt__MapsKt.emptyMap());
        LJIILIIL(jCurrentTimeMillis, eventName);
    }

    @JvmStatic
    public static final Map<String, String> LJIILJJIL(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames != null) {
            int length = jSONArrayNames.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArrayNames.get(i);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                Object obj2 = jSONObject.get(str);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                linkedHashMap.put(str, obj2.toString());
            }
        }
        return linkedHashMap;
    }

    @Deprecated(message = "方法已经废弃，后续会删除，请勿用", replaceWith = @ReplaceWith(expression = "null", imports = {"null"}))
    @JvmStatic
    public static final void LJIIJ(String str, Function1<? super JSONObject, Unit> put) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(put, "put");
        try {
            JSONObject jSONObject = new JSONObject();
            put.invoke(jSONObject);
            TerminalMonitor.monitorDuration(str, new JSONObject().put("duration", 0), jSONObject);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mon.cre5", "cre1mo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1865boximpl(objCreateFailure);
    }

    @Deprecated(message = "方法已经废弃，后续会删除，请勿用", replaceWith = @ReplaceWith(expression = "null", imports = {"null"}))
    @JvmStatic
    public static final void LJIIJJI(String str, JSONObject jSONObject) {
        Object objCreateFailure;
        if (str != null) {
            try {
                TerminalMonitor.monitorDuration(str, new JSONObject().put("duration", 0), jSONObject);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mon.cre5", "cre1mo", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    @JvmStatic
    public static final void LJII(String eventName, Function1<? super EventMapBuilder, Unit> appendParams) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(appendParams, "appendParams");
        CreativeMonitorExperiment creativeMonitorExperiment = LIZ;
        InterfaceC1883220yzt interfaceC1883220yztLJIIL = creativeMonitorExperiment.LJIIL();
        if (interfaceC1883220yztLJIIL != null && interfaceC1883220yztLJIIL.beforeInterceptor(eventName)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        appendParams.invoke(eventMapBuilderNewBuilder);
        InterfaceC1883220yzt interfaceC1883220yztLJIIL2 = creativeMonitorExperiment.LJIIL();
        if (interfaceC1883220yztLJIIL2 != null) {
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            if (interfaceC1883220yztLJIIL2.interceptor(eventName, mapBuilder)) {
                return;
            }
        }
        Lazy lazy = CreativePausableMob.LIZ;
        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
        CreativePausableMob.LIZIZ(eventName, mapBuilder2);
        LJIILIIL(jCurrentTimeMillis, eventName);
    }

    public static void LJIILIIL(long j, String str) {
        if (!((Boolean) EnableCreativeMobMonitor.LIZ.getValue()).booleanValue()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_name", str);
        eventMapBuilderNewBuilder.appendParam("dur", System.currentTimeMillis() - j);
        eventMapBuilderNewBuilder.appendParam("is_main_thread", Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("creative_tools_mob_perf_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment", "com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment", "monitorMobPerf", "(Ljava/lang/String;J)V", "0");
    }

    public static void LIZLLL(Throwable throwable, int i, String str) {
        if ((i & 1) != 0) {
            throwable = new Throwable();
        }
        if ((i & 2) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        EnsureManager.ensureNotReachHere(throwable, str);
    }

    @Deprecated(message = "方法已经废弃，后续会删除，请勿用", replaceWith = @ReplaceWith(expression = "null", imports = {"null"}))
    @JvmStatic
    public static final void LJIIIIZZ(int i, String str, Function1 put) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(put, "put");
        try {
            JSONObject jSONObject = new JSONObject();
            put.invoke(jSONObject);
            TerminalMonitor.monitorStatusRate(str, i, jSONObject);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mon.cre5", "cre1mo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1865boximpl(objCreateFailure);
    }

    @Deprecated(message = "方法已经废弃，后续会删除，请勿用", replaceWith = @ReplaceWith(expression = "null", imports = {"null"}))
    @JvmStatic
    public static final void LJIIIZ(int i, String str, JSONObject jSONObject) {
        Object objCreateFailure;
        if (str != null) {
            try {
                TerminalMonitor.monitorStatusRate(str, i, jSONObject);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mon.cre5", "cre1mo", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    @JvmStatic
    public static final void LIZIZ(int i, String str, String str2) {
        if (CrashlyticsWrapper.isInit) {
            ALog.LogInstance logInstanceLIZ = C1898580zOf.LIZ();
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i == 6 && logInstanceLIZ != null) {
                                if (str == null) {
                                    str = "creative-tools";
                                }
                                logInstanceLIZ.e(str, str2);
                                return;
                            }
                            return;
                        }
                        if (logInstanceLIZ == null) {
                            return;
                        }
                        if (str == null) {
                            str = "creative-tools";
                        }
                        logInstanceLIZ.w(str, str2);
                        return;
                    }
                    if (logInstanceLIZ == null) {
                        return;
                    }
                    if (str == null) {
                        str = "creative-tools";
                    }
                    logInstanceLIZ.i(str, str2);
                    return;
                }
                if (logInstanceLIZ == null) {
                    return;
                }
                if (str == null) {
                    str = "creative-tools";
                }
                logInstanceLIZ.d(str, str2);
                return;
            }
            if (logInstanceLIZ == null) {
                return;
            }
            if (str == null) {
                str = "creative-tools";
            }
            logInstanceLIZ.LIZJ(str, str2);
            return;
        }
        if (str == null) {
            str = "creative-tools";
        }
        CrashlyticsWrapper.log(i, str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e A[Catch: JSONException -> 0x0068, TryCatch #0 {JSONException -> 0x0068, blocks: (B:9:0x0022, B:11:0x0028, B:13:0x0033, B:15:0x0040, B:18:0x0047, B:20:0x004f, B:22:0x0055, B:23:0x005a, B:12:0x002e), top: B:28:0x0022 }] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJI(java.lang.String r11, java.lang.String r12, kotlin.jvm.functions.Function1<? super org.json.JSONObject, kotlin.Unit> r13) {
        /*
            java.lang.String r0 = "eventName"
            r7 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "put"
            r3 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment r5 = com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LIZ
            X.0yzt r0 = r5.LJIIL()
            r4 = 1
            if (r0 == 0) goto L1c
            boolean r0 = r0.beforeInterceptor(r7)
            if (r0 != r4) goto L1c
            return
        L1c:
            long r0 = java.lang.System.currentTimeMillis()
            if (r12 == 0) goto L2e
            int r2 = r12.length()     // Catch: org.json.JSONException -> L68
            if (r2 == 0) goto L2e
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: org.json.JSONException -> L68
            r8.<init>(r12)     // Catch: org.json.JSONException -> L68
            goto L33
        L2e:
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: org.json.JSONException -> L68
            r8.<init>()     // Catch: org.json.JSONException -> L68
        L33:
            r3.invoke(r8)     // Catch: org.json.JSONException -> L68
            java.util.Map r3 = LJIILJJIL(r8)     // Catch: org.json.JSONException -> L68
            X.0yzt r2 = r5.LJIIL()     // Catch: org.json.JSONException -> L68
            if (r2 == 0) goto L47
            boolean r2 = r2.interceptor(r7, r3)     // Catch: org.json.JSONException -> L68
            if (r2 != r4) goto L47
            return
        L47:
            kotlin.Lazy r2 = com.ss.android.ugc.aweme.shortvideo.monitor.CreativePausableMob.LIZ     // Catch: org.json.JSONException -> L68
            X.0ano r2 = com.ss.android.ugc.aweme.shortvideo.monitor.CreativePausableMob.LIZ()     // Catch: org.json.JSONException -> L68
            if (r2 == 0) goto L5a
            X.0ano r3 = com.ss.android.ugc.aweme.shortvideo.monitor.CreativePausableMob.LIZ()     // Catch: org.json.JSONException -> L68
            if (r3 == 0) goto L74
            r2 = 0
            r3.LIZ(r7, r2, r8)     // Catch: org.json.JSONException -> L68
            goto L74
        L5a:
            java.lang.String r9 = "com.ss.android.ugc.aweme.shortvideo.monitor.CreativePausableMob"
            java.lang.String r10 = "com.ss.android.ugc.aweme.shortvideo.monitor.CreativePausableMob"
            java.lang.String r11 = "mob"
            java.lang.String r12 = "(Ljava/lang/String;Lorg/json/JSONObject;)V"
            java.lang.String r13 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)     // Catch: org.json.JSONException -> L68
            goto L74
        L68:
            r6 = move-exception
            java.lang.String r5 = "c.s.a.u.aw.sho.mon.cre5"
            java.lang.String r4 = "cre1me"
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r4, r3, r2)
        L74:
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment r2 = com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LIZ
            r2.getClass()
            LJIILIIL(r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJI(java.lang.String, java.lang.String, kotlin.jvm.functions.Function1):void");
    }

    @JvmStatic
    public static final void LJFF(String eventName, TrackingContext trackingContext, Function1<? super EventMapBuilder, Unit> appendParams) {
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(appendParams, "appendParams");
        InterfaceC1883220yzt interfaceC1883220yztLJIIL = LIZ.LJIIL();
        if (interfaceC1883220yztLJIIL != null && interfaceC1883220yztLJIIL.beforeInterceptor(eventName)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        appendParams.invoke(eventMapBuilderNewBuilder);
        if (trackingContext != null) {
            Map<String, Map<String, String>> presetTrackParams = trackingContext.getPresetTrackParams();
            if (presetTrackParams != null && (map = presetTrackParams.get(eventName)) != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                }
            }
            for (TrackParamsCondition trackParamsCondition : IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().getTrackConditions(eventName)) {
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                if (trackParamsCondition.shouldAppendParams(trackingContext, MapsKt__MapsKt.toMap(mapBuilder))) {
                    for (Map.Entry<String, String> entry2 : trackParamsCondition.getPresetEventTrackParams(trackingContext).entrySet()) {
                        eventMapBuilderNewBuilder.appendParam(entry2.getKey(), entry2.getValue());
                    }
                }
            }
        }
        InterfaceC1883220yzt interfaceC1883220yztLJIIL2 = LIZ.LJIIL();
        if (interfaceC1883220yztLJIIL2 != null) {
            Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            if (interfaceC1883220yztLJIIL2.interceptor(eventName, mapBuilder2)) {
                return;
            }
        }
        Lazy lazy = CreativePausableMob.LIZ;
        Map<String, String> mapBuilder3 = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder3, "builder(...)");
        CreativePausableMob.LIZIZ(eventName, mapBuilder3);
        LJIILIIL(jCurrentTimeMillis, eventName);
    }
}
