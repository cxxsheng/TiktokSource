package com.bytedance.crash.event;

import X.C0HTF;
import X.C1264300itd;
import X.C1264590iu6;
import X.C1264940iuf;
import X.C1264970iui;
import X.C1264990iuk;
import X.C1265380ivN;
import X.C1265400ivP;
import X.C1265410ivQ;
import X.C1265440ivT;
import X.C1278270jGA;
import X.C442860HIb;
import X.C442930HIi;
import X.InterfaceC1264110itK;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.monitor.EventMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class EnsureReportData {
    public static int pid = Process.myPid();
    public Map<String, String> data;
    public long eventTime;
    public String eventType;
    public String exceptionType;
    public boolean isCore;
    public String javaStack;
    public String logType;
    public String md5;
    public String message;
    public String nativeStack;
    public int stackDepth;
    public String threadName;
    public Throwable throwable;
    public JSONObject totalData;
    public StackTraceElement[] traceElements;

    public String getLogType() {
        return this.logType;
    }

    public String getMessage() {
        return this.message;
    }

    public String getNativeStack() {
        return this.nativeStack;
    }

    public String getJavaStack() {
        String currentJavaStack;
        String str = this.javaStack;
        if (str != null) {
            return str;
        }
        Throwable th = this.throwable;
        if (th != null) {
            currentJavaStack = C1278270jGA.LIZ(th);
        } else {
            currentJavaStack = getCurrentJavaStack(this.traceElements, this.stackDepth);
        }
        this.javaStack = currentJavaStack;
        return currentJavaStack;
    }

    public String getStackMD5() {
        String str = this.md5;
        if (str != null) {
            return str;
        }
        String str2 = this.nativeStack;
        if (str2 != null) {
            this.md5 = C1264300itd.LIZ(str2);
        } else {
            this.md5 = C1264300itd.LIZ(getJavaStack());
        }
        return this.md5;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnsureReportData{throwable=");
        sb.append(this.throwable);
        sb.append(", traceElements=");
        sb.append(Arrays.toString(this.traceElements));
        sb.append(", stackDepth=");
        sb.append(this.stackDepth);
        sb.append(", message='");
        sb.append(this.message);
        sb.append('\'');
        sb.append(", isCore=");
        sb.append(this.isCore);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", threadName='");
        sb.append(this.threadName);
        sb.append('\'');
        sb.append(", exceptionType='");
        sb.append(this.exceptionType);
        sb.append('\'');
        sb.append(", logType='");
        sb.append(this.logType);
        sb.append('\'');
        sb.append(", javaStack='");
        sb.append(this.javaStack);
        sb.append('\'');
        sb.append(", nativeStack='");
        sb.append(this.nativeStack);
        sb.append('\'');
        sb.append(", eventTime=");
        sb.append(this.eventTime);
        sb.append(", md5='");
        sb.append(this.md5);
        sb.append('\'');
        sb.append(", totalData=");
        sb.append(this.totalData);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public JSONObject toJsonObject(EventMonitor eventMonitor) {
        Map<String, String> mapLJJII;
        if (C1264590iu6.LJIJ) {
            return toJsonObject(eventMonitor, null);
        }
        C1264590iu6 userDataCenter = eventMonitor.getUserDataCenter();
        userDataCenter.getClass();
        if (NativeBridge.LJJIJIIJIL() && userDataCenter.LJIILLIIL) {
            mapLJJII = NativeBridge.LJJII();
        } else {
            mapLJJII = userDataCenter.LIZ;
        }
        Map<String, String> map = C1264970iui.LIZ;
        if (map != null) {
            HashMap map2 = new HashMap();
            map2.putAll(mapLJJII);
            map2.putAll(map);
            mapLJJII = map2;
        }
        return toJsonObject(eventMonitor, mapLJJII);
    }

    private void appendExtension(JSONObject jSONObject, EventMonitor eventMonitor) {
        try {
            InterfaceC1264110itK bodyDumper = eventMonitor.getBodyDumper();
            if (bodyDumper != null) {
                C1265410ivQ.LIZLLL(jSONObject, ((C1265380ivN) bodyDumper).LIZJ(CrashType.ENSURE));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.ev.EnsureReportData", "appendExtension", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private String getCurrentJavaStack(StackTraceElement[] stackTraceElementArr, int i) {
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            StringBuilder sb = new StringBuilder();
            while (i < stackTraceElementArr.length) {
                C1278270jGA.LIZJ(stackTraceElementArr[i], sb);
                i++;
            }
            return sb.toString();
        }
        return null;
    }

    private void appendCustomData(JSONObject jSONObject, EventMonitor eventMonitor) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            Map<String, String> map = this.data;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            if (eventMonitor != null) {
                for (Map.Entry entry2 : ((HashMap) eventMonitor.getUserDataCenter().LJ(CrashType.ENSURE)).entrySet()) {
                    jSONObject2.put((String) entry2.getKey(), entry2.getValue());
                }
            }
            if (!C1265410ivQ.LJII(jSONObject2)) {
                jSONObject.put("custom", jSONObject2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.ev.EnsureReportData", "appendCustomData", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static String getPackedNativeStack(String str, String str2) {
        if (str != null && !str.startsWith("Signal")) {
            StringBuilder sb = new StringBuilder();
            try {
                if (str2 == null) {
                    sb.append("Signal 111(NATIVE_EXCEPTION)\n");
                } else {
                    sb.append("Signal 111(");
                    if (str2.length() > 30) {
                        sb.append(str2.substring(0, 30));
                    } else {
                        sb.append(str2);
                    }
                    sb.append(")\n");
                }
                sb.append(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.ev.EnsureReportData", "getPackedNativeStack", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return sb.toString();
        }
        return str;
    }

    public JSONObject toJsonObject(EventMonitor eventMonitor, Map<String, String> map) throws JSONException {
        String str;
        JSONObject jSONObject = this.totalData;
        if (jSONObject != null) {
            try {
                if (!jSONObject.has("crash_md5")) {
                    this.totalData.put("crash_md5", getStackMD5());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.ev.EnsureReportData", "tjob", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return this.totalData;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("event_type", this.eventType);
            jSONObject2.put("crash_time", this.eventTime);
            if (TextUtils.isEmpty(this.logType)) {
                str = "core_exception_monitor";
            } else {
                str = this.logType;
            }
            jSONObject2.put("log_type", str);
            jSONObject2.put("timestamp", System.currentTimeMillis());
            jSONObject2.put("crash_md5", getStackMD5());
            jSONObject2.put("message", this.message);
            jSONObject2.put("crash_thread_name", this.threadName);
            jSONObject2.put("process_name", C442860HIb.LIZJ());
            jSONObject2.put("app_start_time", C1264990iuk.LIZIZ());
            int i = 1;
            jSONObject2.put("exception_type", 1);
            jSONObject2.put("pid", pid);
            if (this.nativeStack != null) {
                jSONObject2.put("class_ref", "Native");
                jSONObject2.put("method", "Native");
                jSONObject2.put("is_core", 1);
                jSONObject2.put("line_num", -1);
                jSONObject2.put("ensure_type", "EnsureNotReachHere");
                C442930HIi c442930HIiLIZ = C442930HIi.LIZ();
                String str2 = this.nativeStack;
                c442930HIiLIZ.getClass();
                jSONObject2.put("crash_lib_uuid", C442930HIi.LIZIZ(str2));
                jSONObject2.put("stack", this.nativeStack);
                jSONObject2.put("has_dump", "true");
                String str3 = this.javaStack;
                if (str3 != null) {
                    jSONObject2.put("java_data", str3);
                }
            } else {
                StackTraceElement[] stackTrace = this.traceElements;
                if (stackTrace == null) {
                    stackTrace = this.throwable.getStackTrace();
                }
                StackTraceElement stackTraceElement = stackTrace[this.stackDepth];
                jSONObject2.put("class_ref", stackTraceElement.getClassName());
                jSONObject2.put("method", stackTraceElement.getMethodName());
                jSONObject2.put("line_num", stackTraceElement.getLineNumber());
                jSONObject2.put("stack", getJavaStack());
                if (!this.isCore) {
                    i = 0;
                }
                jSONObject2.put("is_core", i);
                if (!TextUtils.isEmpty(this.exceptionType)) {
                    jSONObject2.put("ensure_type", this.exceptionType);
                }
            }
            String str4 = C1264990iuk.LJII;
            if (str4 != null) {
                jSONObject2.put("business", str4);
            }
            appendCustomData(jSONObject2, eventMonitor);
            appendFilters(jSONObject2, eventMonitor, map);
            C1265400ivP.LIZIZ(jSONObject2);
            jSONObject2.put("is_background", C1265440ivT.LIZLLL());
            C1265440ivT.LJII(jSONObject2);
            C1265440ivT.LJIIIIZZ(jSONObject2);
            appendExtension(jSONObject2, eventMonitor);
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.ev.EnsureReportData", "tjob", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject2;
        }
    }

    public void appendFilters(JSONObject jSONObject, EventMonitor eventMonitor, Map<String, String> map) {
        Map<String, String> map2;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("storage_free_range", C0HTF.LJ(C0HTF.LJFF()));
            jSONObject2.put("alog_inited", C1264940iuf.LIZJ());
            jSONObject.put("filters", jSONObject2);
            if (this.nativeStack != null) {
                jSONObject2.put("has_dump", "true");
            }
            if (eventMonitor == null) {
                return;
            }
            if (this.nativeStack != null && (map2 = this.data) != null) {
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey()) && entry.getValue() != null) {
                        jSONObject2.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry2.getKey()) && entry2.getValue() != null) {
                        jSONObject2.put(entry2.getKey(), entry2.getValue());
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.ev.EnsureReportData", "appendFilters", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public EnsureReportData(String str, String str2, String str3, JSONObject jSONObject, String str4) {
        this.totalData = jSONObject;
        this.logType = str;
        this.javaStack = str2;
        this.nativeStack = str3;
        this.eventType = str4;
        this.message = jSONObject.optString("message");
    }

    public EnsureReportData(String str, String str2, String str3, Map<String, String> map, String str4, String str5, String str6, int i) {
        this.javaStack = str;
        this.nativeStack = getPackedNativeStack(str2, str3);
        this.message = str3;
        this.threadName = str4;
        this.logType = str5;
        this.data = map;
        this.eventTime = System.currentTimeMillis();
        this.eventType = str6;
        pid = i;
    }

    public EnsureReportData(Throwable th, StackTraceElement[] stackTraceElementArr, int i, String str, boolean z, Map<String, String> map, String str2, String str3, String str4, String str5) {
        this.throwable = th;
        this.traceElements = stackTraceElementArr;
        this.stackDepth = i;
        this.message = str;
        this.isCore = z;
        this.data = map;
        this.threadName = str2;
        this.exceptionType = str3;
        this.logType = str4;
        this.eventTime = System.currentTimeMillis();
        this.eventType = str5;
    }
}
