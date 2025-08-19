package com.ss.android.ugc.aweme.frontier.ws;

import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ConnectionAliveTimeManager {
    public static final ConnectionAliveTimeManager INSTANCE = new ConnectionAliveTimeManager();
    public static final ConnectionAliveTimeCounter totalCounter = new ConnectionAliveTimeCounter();
    public static final ConnectionAliveTimeCounter foregroundCounter = new ConnectionAliveTimeCounter();
    public static final ConnectionAliveTimeCounter backgroundCounter = new ConnectionAliveTimeCounter();

    public final ConnectionAliveTimeCounter getBackgroundCounter() {
        return backgroundCounter;
    }

    public final ConnectionAliveTimeCounter getForegroundCounter() {
        return foregroundCounter;
    }

    public final ConnectionAliveTimeCounter getTotalCounter() {
        return totalCounter;
    }

    public final void clearData() {
        foregroundCounter.clearData();
        backgroundCounter.clearData();
    }

    public final long getTotalAppActiveTime() {
        return foregroundCounter.getAppActiveTime() + backgroundCounter.getAppActiveTime();
    }

    public final long getTotalConnectedTime() {
        return foregroundCounter.getConnectedTime() + backgroundCounter.getConnectedTime();
    }

    public final void onAppStart() {
        totalCounter.reset();
        foregroundCounter.reset();
        backgroundCounter.reset();
    }

    public final void onAppEnterBackGround() {
        foregroundCounter.onConnectEvent(ConnectionState.CONNECT_CLOSED);
        ConnectionAliveTimeCounter connectionAliveTimeCounter = backgroundCounter;
        connectionAliveTimeCounter.reset();
        connectionAliveTimeCounter.onConnectEvent(totalCounter.getLastConnectionState());
    }

    public final void onAppEnterForeground() {
        backgroundCounter.onConnectEvent(ConnectionState.CONNECT_CLOSED);
        ConnectionAliveTimeCounter connectionAliveTimeCounter = foregroundCounter;
        connectionAliveTimeCounter.reset();
        connectionAliveTimeCounter.onConnectEvent(totalCounter.getLastConnectionState());
    }

    public final String getInfo() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("total: ");
        sb.append(getTotalConnectedTime());
        sb.append('|');
        sb.append(getTotalAppActiveTime());
        sb.append(" foreground: ");
        ConnectionAliveTimeCounter connectionAliveTimeCounter = foregroundCounter;
        sb.append(connectionAliveTimeCounter.getConnectedTime());
        sb.append('|');
        sb.append(connectionAliveTimeCounter.getAppActiveTime());
        sb.append(" background: ");
        ConnectionAliveTimeCounter connectionAliveTimeCounter2 = backgroundCounter;
        sb.append(connectionAliveTimeCounter2.getConnectedTime());
        sb.append('|');
        sb.append(connectionAliveTimeCounter2.getAppActiveTime());
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public final void onConnectEvent(ConnectionState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        totalCounter.onConnectEvent(state);
        if (AppMonitor.INSTANCE.isAppBackground()) {
            backgroundCounter.onConnectEvent(state);
        } else {
            foregroundCounter.onConnectEvent(state);
        }
    }
}
