package com.ss.android.ugc.aweme.frontier.ws;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ConnectDurationManager {
    public static long lastConnectedTime;
    public static long lastConnectionDuration;
    public static final ConnectDurationManager INSTANCE = new ConnectDurationManager();
    public static ConnectionState lastConnectionState = ConnectionState.CONNECTION_UNKNOWN;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConnectionState.values().length];
            try {
                iArr[ConnectionState.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fro.ws.ConnectDurationManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ConnectionState.CONNECT_CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fro.ws.ConnectDurationManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final long getLastConnectionDuration() {
        return lastConnectionDuration;
    }

    public final void setLastConnectionDuration(long j) {
        lastConnectionDuration = j;
    }

    public final void onConnectEvent(ConnectionState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i != 1) {
            if (i == 2 && lastConnectionState == ConnectionState.CONNECTED) {
                lastConnectionDuration = SystemClock.uptimeMillis() - lastConnectedTime;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lastConnectionDuration： ");
                sb.append(lastConnectionDuration);
                IMLog.i("[aweme-frontier][WsConnectionLog]|ConnectionReport", StringBuilderCache.release(sb));
            }
        } else {
            lastConnectedTime = SystemClock.uptimeMillis();
        }
        lastConnectionState = state;
    }
}
