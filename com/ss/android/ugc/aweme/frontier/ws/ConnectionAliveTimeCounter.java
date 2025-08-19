package com.ss.android.ugc.aweme.frontier.ws;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ConnectionAliveTimeCounter {
    public long lastConnectedTime;
    public ConnectionState lastConnectionState = ConnectionState.CONNECT_CLOSED;
    public long lastDisconnectedTime;
    public long totalConnectedTime;
    public long totalDisconnectedTime;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConnectionState.values().length];
            try {
                iArr[ConnectionState.CONNECT_CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fro.ws.ConnectionAliveTimeCounter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ConnectionState.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fro.ws.ConnectionAliveTimeCounter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final long getConnectedTime() {
        return this.totalConnectedTime;
    }

    public final ConnectionState getLastConnectionState() {
        return this.lastConnectionState;
    }

    public final void clearData() {
        this.totalConnectedTime = 0L;
        this.totalDisconnectedTime = 0L;
    }

    public final long getAppActiveTime() {
        return this.totalConnectedTime + this.totalDisconnectedTime;
    }

    public final void reset() {
        this.lastConnectionState = ConnectionState.CONNECT_CLOSED;
        this.lastDisconnectedTime = SystemClock.uptimeMillis();
    }

    public final void setLastConnectionState(ConnectionState connectionState) {
        Intrinsics.checkNotNullParameter(connectionState, "<set-?>");
        this.lastConnectionState = connectionState;
    }

    public final void onConnectEvent(ConnectionState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i = iArr[state.ordinal()];
        if (i != 1) {
            if (i == 2) {
                int i2 = iArr[this.lastConnectionState.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        if (this.lastConnectedTime > 0) {
                            long jUptimeMillis = SystemClock.uptimeMillis() - this.lastConnectedTime;
                            if (jUptimeMillis > 0) {
                                this.totalConnectedTime += jUptimeMillis;
                            }
                        }
                        this.lastConnectedTime = SystemClock.uptimeMillis();
                        return;
                    }
                    return;
                }
                if (this.lastDisconnectedTime > 0) {
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - this.lastDisconnectedTime;
                    if (jUptimeMillis2 > 0) {
                        this.totalDisconnectedTime += jUptimeMillis2;
                    }
                }
                this.lastConnectedTime = SystemClock.uptimeMillis();
                this.lastConnectionState = ConnectionState.CONNECTED;
                return;
            }
            return;
        }
        int i3 = iArr[this.lastConnectionState.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                return;
            }
            if (this.lastConnectedTime > 0) {
                long jUptimeMillis3 = SystemClock.uptimeMillis() - this.lastConnectedTime;
                if (jUptimeMillis3 > 0) {
                    this.totalConnectedTime += jUptimeMillis3;
                }
            }
            this.lastDisconnectedTime = SystemClock.uptimeMillis();
            this.lastConnectionState = ConnectionState.CONNECT_CLOSED;
            return;
        }
        if (this.lastDisconnectedTime > 0) {
            long jUptimeMillis4 = SystemClock.uptimeMillis() - this.lastDisconnectedTime;
            if (jUptimeMillis4 > 0) {
                this.totalDisconnectedTime += jUptimeMillis4;
            }
        }
        this.lastDisconnectedTime = SystemClock.uptimeMillis();
    }
}
