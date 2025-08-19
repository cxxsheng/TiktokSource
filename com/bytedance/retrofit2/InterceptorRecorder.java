package com.bytedance.retrofit2;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class InterceptorRecorder {
    public Deque<LogEntry> interceptorLogStack = new ArrayDeque();
    public Deque<LogEntry> interceptorLogTrace = new ArrayDeque();

    public int size() {
        return this.interceptorLogStack.size();
    }

    public LogEntry peek() {
        return this.interceptorLogStack.peek();
    }

    public static class LogEntry {
        public String exception_name;
        public boolean isInternalInterceptor;
        public String name;
        public long reqStartNs;
        public long reqEndNs = -1;
        public long rspStartNs = -1;
        public long rspEndNs = -1;

        public LogEntry deepCopy() {
            LogEntry logEntry = new LogEntry(this.name, this.isInternalInterceptor, this.reqStartNs);
            logEntry.reqEndNs = this.reqEndNs;
            logEntry.rspStartNs = this.rspStartNs;
            logEntry.rspEndNs = this.rspEndNs;
            logEntry.exception_name = this.exception_name;
            return logEntry;
        }

        public LogEntry(String str, boolean z, long j) {
            this.name = str;
            this.isInternalInterceptor = z;
            this.reqStartNs = j;
        }
    }

    public LogEntry pop() {
        try {
            LogEntry logEntryPop = this.interceptorLogStack.pop();
            this.interceptorLogTrace.push(logEntryPop);
            return logEntryPop;
        } catch (NoSuchElementException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.InterceptorRecorder", "pop", "java/util/NoSuchElementException", ProfileManager.VERSION);
            return null;
        }
    }

    public InterceptorRecorder deepCopy() {
        InterceptorRecorder interceptorRecorder = new InterceptorRecorder();
        interceptorRecorder.interceptorLogStack = new ArrayDeque();
        Iterator<LogEntry> it = this.interceptorLogStack.iterator();
        while (it.hasNext()) {
            interceptorRecorder.interceptorLogStack.push(it.next().deepCopy());
        }
        interceptorRecorder.interceptorLogTrace = new ArrayDeque();
        Iterator<LogEntry> it2 = this.interceptorLogTrace.iterator();
        while (it2.hasNext()) {
            interceptorRecorder.interceptorLogTrace.push(it2.next().deepCopy());
        }
        return interceptorRecorder;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        new HashMap();
        long j = 0;
        long j2 = 0;
        for (LogEntry logEntry : this.interceptorLogTrace) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", logEntry.name);
            long jCalculateDurationUs = TTMetricsUtil.calculateDurationUs(logEntry.reqStartNs, logEntry.reqEndNs);
            if (jCalculateDurationUs > 0) {
                j += jCalculateDurationUs;
            }
            jSONObject2.put("req", jCalculateDurationUs);
            long jCalculateDurationUs2 = TTMetricsUtil.calculateDurationUs(logEntry.rspStartNs, logEntry.rspEndNs);
            if (jCalculateDurationUs2 > 0) {
                j2 += jCalculateDurationUs2;
            }
            jSONObject2.put("rsp", jCalculateDurationUs2);
            String str = logEntry.exception_name;
            if (str != null) {
                jSONObject2.put("ex", str);
            }
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("detail", jSONArray);
        jSONObject.put("req_total", j);
        jSONObject.put("rsp_total", j2);
        return jSONObject;
    }

    public void push(LogEntry logEntry) {
        this.interceptorLogStack.push(logEntry);
    }
}
