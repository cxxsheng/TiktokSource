package com.ss.android.ugc.bytex.async.stack.event;

import com.ss.android.ugc.bytex.async.stack.event.itf.IException;
import com.ss.android.ugc.bytex.async.stack.event.itf.IMonitorEvent;

/* loaded from: classes21.dex */
public final class EventManager {
    public static final EventManager INSTANCE = new EventManager();
    public static IException exceptionMonitor;
    public static IMonitorEvent transmitMonitorEvent;

    public final IException getExceptionMonitor() {
        return exceptionMonitor;
    }

    public final IMonitorEvent getTransmitMonitorEvent() {
        return transmitMonitorEvent;
    }

    public final void setExceptionMonitor(IException iException) {
        exceptionMonitor = iException;
    }

    public final void setTransmitMonitorEvent(IMonitorEvent iMonitorEvent) {
        transmitMonitorEvent = iMonitorEvent;
    }
}
