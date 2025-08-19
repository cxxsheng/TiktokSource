package com.ss.android.ugc.aweme.compliance.business.api.monitor;

import X.C025V;
import X.C025X;
import X.C5727025a;
import X.InterfaceC412901cK;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.runtime.assembly.ActivityDataManager;
import com.bytedance.crash.upload.EventUploadQueue;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.business.api.monitor.annotation.SafeCheck;
import com.ss.android.ugc.aweme.compliance.business.api.monitor.trace.StackTraceUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class ApiCallMonitorImpl extends ApiCallMonitor {
    public static final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[]", "{}", GeckoXAdapter.INVALID_BUCKET_ID, "null"});
    public final List<InterfaceC412901cK> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC412901cK[]{new InterfaceC412901cK() { // from class: X.01cM
        @Override // X.InterfaceC412901cK
        public final boolean LIZLLL() {
            return true;
        }

        @Override // X.InterfaceC412901cK
        public final boolean LIZ() {
            return C350301Hm.LIZ().LIZIZ();
        }

        @Override // X.InterfaceC412901cK
        public final void LIZIZ(C025V logEvent) throws JSONException {
            Intrinsics.checkNotNullParameter(logEvent, "logEvent");
            StackTraceElement stackTraceElement = new StackTraceElement(C413101cM.class.getName(), "", "", 0);
            String str = logEvent.LJIILIIL;
            if (str == null) {
                str = "ApiCalledMonitorException";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("privacy_api_call_monitor-");
            sb.append(logEvent.LJ);
            sb.append(':');
            sb.append(logEvent.LIZLLL);
            EventBody eventBodyWrapEnsure = EventBody.wrapEnsure(stackTraceElement, str, StringBuilderCache.release(sb), logEvent.LJFF, false, "EnsureNotReachHere", "privacy_api_call_monitor");
            Intrinsics.checkNotNullExpressionValue(eventBodyWrapEnsure, "wrapEnsure(...)");
            for (Map.Entry<String, String> entry : logEvent.LIZIZ().entrySet()) {
                eventBodyWrapEnsure.addCustom(entry.getKey(), entry.getValue());
            }
            eventBodyWrapEnsure.addCustom("rule_engine_param_sampleRate", String.valueOf(logEvent.LJIIJJI));
            HashMap map = new HashMap();
            map.put("EventType", logEvent.LIZ);
            for (Map.Entry entry2 : map.entrySet()) {
                eventBodyWrapEnsure.addFilter((String) entry2.getKey(), (String) entry2.getValue());
            }
            eventBodyWrapEnsure.setActivityTrace(ActivityDataManager.getInstance());
            EventUploadQueue.enqueue(eventBodyWrapEnsure);
        }

        @Override // X.InterfaceC412901cK
        public final boolean LIZJ(C025V logEvent) {
            int asInt;
            Intrinsics.checkNotNullParameter(logEvent, "logEvent");
            C350401Hn c350401HnLIZ = C350301Hm.LIZ();
            if (!c350401HnLIZ.LIZ()) {
                return false;
            }
            String str = logEvent.LIZJ + '#' + logEvent.LIZLLL;
            JsonObject jsonObjectLIZJ = c350401HnLIZ.LIZJ();
            Intrinsics.checkNotNull(jsonObjectLIZJ);
            try {
                if (jsonObjectLIZJ.keySet().contains(str)) {
                    asInt = jsonObjectLIZJ.get(str).getAsInt();
                } else if (jsonObjectLIZJ.keySet().contains(logEvent.LJ)) {
                    asInt = jsonObjectLIZJ.get(logEvent.LJ).getAsInt();
                } else {
                    asInt = jsonObjectLIZJ.get("default").getAsInt();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.api.mon.con37.api20", "issat1", "java/lang/Exception", ProfileManager.VERSION);
                asInt = 0;
            }
            logEvent.LJIIJJI = asInt;
            InterfaceC412901cK.LIZ.getClass();
            if (asInt <= 0 || SystemClock.elapsedRealtime() % asInt != 0) {
                return false;
            }
            return true;
        }
    }, new InterfaceC412901cK() { // from class: X.01cH
        @Override // X.InterfaceC412901cK
        public final boolean LIZ() {
            return false;
        }

        @Override // X.InterfaceC412901cK
        public final boolean LIZLLL() {
            return C350001Hj.LIZ().LIZJ();
        }

        @Override // X.InterfaceC412901cK
        public final void LIZIZ(C025V logEvent) {
            Intrinsics.checkNotNullParameter(logEvent, "logEvent");
            HashMap<String, String> mapLIZIZ = logEvent.LIZIZ();
            mapLIZIZ.put("rule_engine_param_sampleRate", String.valueOf(logEvent.LJIIJJI));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) mapLIZIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("timon_call_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.business.api.monitor.consumer.ApiCallApplogConsumer", "com.ss.android.ugc.aweme.compliance.business.api.monitor.consumer.ApiCallApplogConsumer", "handleEvent", "(Lcom/ss/android/ugc/aweme/compliance/business/api/monitor/PrivacyEvent;)V", "0");
            HashMap<String, String> mapLIZIZ2 = logEvent.LIZIZ();
            if (!mapLIZIZ2.isEmpty()) {
                StringBuilder sb = new StringBuilder("{");
                for (Map.Entry<String, String> entry : mapLIZIZ2.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    sb.append(key);
                    sb.append("=");
                    sb.append(value);
                    sb.append(", ");
                }
                sb.append("}");
                Intrinsics.checkNotNullExpressionValue(sb.toString(), "toString(...)");
            }
        }

        @Override // X.InterfaceC412901cK
        public final boolean LIZJ(C025V logEvent) {
            int asInt;
            Intrinsics.checkNotNullParameter(logEvent, "logEvent");
            C350201Hl c350201HlLIZ = C350001Hj.LIZ();
            if (!c350201HlLIZ.LIZ()) {
                return false;
            }
            String str = logEvent.LIZJ + '#' + logEvent.LIZLLL;
            JsonObject jsonObjectLIZIZ = c350201HlLIZ.LIZIZ();
            Intrinsics.checkNotNull(jsonObjectLIZIZ);
            try {
                if (jsonObjectLIZIZ.keySet().contains(str)) {
                    asInt = jsonObjectLIZIZ.get(str).getAsInt();
                } else if (jsonObjectLIZIZ.keySet().contains(logEvent.LJ)) {
                    asInt = jsonObjectLIZIZ.get(logEvent.LJ).getAsInt();
                } else {
                    asInt = jsonObjectLIZIZ.get("default").getAsInt();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.api.mon.con37.api27", "issat1", "java/lang/Exception", ProfileManager.VERSION);
                asInt = 0;
            }
            logEvent.LJIIL = asInt;
            InterfaceC412901cK.LIZ.getClass();
            if (asInt <= 0 || SystemClock.elapsedRealtime() % asInt != 0) {
                return false;
            }
            return true;
        }
    }});

    public static Map LIZIZ() {
        String string;
        HashMap map = new HashMap();
        for (Map.Entry<String, C025X<?>> entry : C5727025a.LIZ.entrySet()) {
            Object value = entry.getValue().getValue();
            if (value != null) {
                if (value instanceof Boolean) {
                    if (((Boolean) value).booleanValue()) {
                        string = ProfileManager.VERSION;
                    } else {
                        string = "0";
                    }
                } else {
                    Object value2 = entry.getValue().getValue();
                    if (value2 != null) {
                        string = value2.toString();
                    }
                }
                if (string != null && string.length() > 0 && !LIZJ.contains(string)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("rule_engine_param_");
                    sb.append(entry.getKey());
                    map.put(StringBuilderCache.release(sb), string);
                }
            }
        }
        return map;
    }

    public static String LIZJ(Throwable throwable) throws IllegalAccessException {
        Lazy lazy = StackTraceUtils.LIZ;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTrace = throwable.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        int i = 0;
        for (StackTraceElement stackTraceElement : stackTrace) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(stackTraceElement.getClassName());
            sb.append('.');
            sb.append(stackTraceElement.getMethodName());
            if (Intrinsics.areEqual(StringBuilderCache.release(sb), StackTraceUtils.LIZ.getValue()) && (i = i + 1) >= 2) {
                throw new IllegalAccessException("Over Stack Trace, force exit.");
            }
            String className = stackTraceElement.getClassName();
            if (className != null && className.length() != 0) {
                String className2 = stackTraceElement.getClassName();
                Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
                String name = StackTraceUtils.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (!StringsKt__StringsJVMKt.startsWith$default(className2, name, false, 2, null)) {
                    Intrinsics.checkNotNull(stackTraceElement);
                    arrayList.add(stackTraceElement);
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(throwable.getClass().getName());
        sb2.append(": ApiCalledMonitorException\n");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            StackTraceElement stackTraceElement2 = (StackTraceElement) it.next();
            sb2.append("at ");
            sb2.append(stackTraceElement2.toString());
            sb2.append('\n');
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.compliance.business.api.monitor.ApiCallMonitor
    @SafeCheck
    public void consume(C025V event) {
        Object next;
        Intrinsics.checkNotNullParameter(event, "event");
        List<InterfaceC412901cK> list = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC412901cK) obj).LIZJ(event)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!((InterfaceC412901cK) next).LIZ());
        if (next != null) {
            Throwable th = event.LJIIIZ;
            if (th == null) {
                th = new Throwable();
            }
            event.LJIIIZ = th;
            try {
                event.LJIILIIL = LIZJ(th);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.api.mon.api17", "con15", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                return;
            }
        } else {
            event.LJIILIIL = "ApiCalledMonitorException";
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (((InterfaceC412901cK) next2).LIZLLL()) {
                if (next2 != null) {
                    try {
                        Map<String, String> envParams = LIZIZ();
                        if (!((HashMap) envParams).isEmpty()) {
                            event.getClass();
                            Intrinsics.checkNotNullParameter(envParams, "envParams");
                            event.LJIIJ = envParams;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.bu.api.mon.api17", "con15", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((InterfaceC412901cK) it3.next()).LIZIZ(event);
        }
    }
}
