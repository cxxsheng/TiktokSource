package com.ss.android.ugc.bytex.async.stack.event;

import com.ss.android.ugc.bytex.async.stack.event.itf.IException;
import com.ss.android.ugc.bytex.async.stack.event.itf.IMonitorEvent;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class EventReporter {
    public static final EventReporter INSTANCE = new EventReporter();

    public final void reportException(Throwable th, String str, Map<String, String> map) {
        IException exceptionMonitor = EventManager.INSTANCE.getExceptionMonitor();
        if (exceptionMonitor != null) {
            exceptionMonitor.monitorThrowable(th, str, map);
        }
    }

    public final boolean reportMonitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i, boolean z) {
        IMonitorEvent transmitMonitorEvent = EventManager.INSTANCE.getTransmitMonitorEvent();
        if (transmitMonitorEvent != null) {
            return transmitMonitorEvent.reportMonitorEvent(str, jSONObject, jSONObject2, jSONObject3, i, z);
        }
        return false;
    }
}
