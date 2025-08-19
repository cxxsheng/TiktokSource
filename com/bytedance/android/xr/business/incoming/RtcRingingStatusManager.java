package com.bytedance.android.xr.business.incoming;

import X.C1822560xQ3;
import X.InterfaceC1818540xJZ;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.incoming.RtcRingingStatusManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RtcRingingStatusManager {
    public InterfaceC1818540xJZ LIZIZ;
    public ServerRoom LIZJ;
    public Status LIZ = Status.IDLE;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<Runnable>() { // from class: com.bytedance.android.xr.business.incoming.RtcRingingStatusManager$acceptRingingTimeoutJob$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Runnable invoke() {
            final RtcRingingStatusManager rtcRingingStatusManager = this.this$0;
            return new Runnable() { // from class: X.0xIn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String callId;
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTimeout ");
                    ServerRoom serverRoom = rtcRingingStatusManager.LIZJ;
                    if (serverRoom != null) {
                        callId = serverRoom.getCallId();
                    } else {
                        callId = null;
                    }
                    sb.append(callId);
                    C1822560xQ3.LIZLLL(xrRtcLogger, "RtcStatusManager", StringBuilderCache.release(sb), null, 4);
                    RtcRingingStatusManager rtcRingingStatusManager2 = rtcRingingStatusManager;
                    InterfaceC1818540xJZ interfaceC1818540xJZ = rtcRingingStatusManager2.LIZIZ;
                    if (interfaceC1818540xJZ != null) {
                        interfaceC1818540xJZ.LIZ(rtcRingingStatusManager2.LIZJ);
                    }
                }
            };
        }
    });

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status IDLE;
        public static final Status INCOMING_FULL_SCREEN_RINGING;
        public static final Status INCOMING_NOTIFICATION_RINGING;
        public static final Status ONTHECALL;
        public final int value;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("IDLE", 0, 0);
            IDLE = status;
            Status status2 = new Status("INCOMING_NOTIFICATION_RINGING", 1, 1);
            INCOMING_NOTIFICATION_RINGING = status2;
            Status status3 = new Status("INCOMING_FULL_SCREEN_RINGING", 2, 2);
            INCOMING_FULL_SCREEN_RINGING = status3;
            Status status4 = new Status("ONTHECALL", 3, 3);
            ONTHECALL = status4;
            Status[] statusArr = {status, status2, status3, status4};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i, int i2) {
            this.value = i2;
        }
    }

    static {
        new Object() { // from class: X.0xJz
        };
    }

    public final void LIZ(Status status) {
        String callId;
        String callId2;
        String callId3;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == this.LIZ) {
            return;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" update status current: ");
        sb.append(this.LIZ);
        sb.append(" new: ");
        sb.append(status);
        sb.append("  ");
        ServerRoom serverRoom = this.LIZJ;
        if (serverRoom != null) {
            callId = serverRoom.getCallId();
        } else {
            callId = null;
        }
        sb.append(callId);
        C1822560xQ3.LIZLLL(xrRtcLogger, "RtcStatusManager", StringBuilderCache.release(sb), null, 4);
        Status status2 = this.LIZ;
        if (status2 == Status.IDLE && status == Status.INCOMING_NOTIFICATION_RINGING) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" notification startTimer ");
            ServerRoom serverRoom2 = this.LIZJ;
            if (serverRoom2 != null) {
                callId3 = serverRoom2.getCallId();
            } else {
                callId3 = null;
            }
            sb2.append(callId3);
            C1822560xQ3.LIZLLL(xrRtcLogger, "RtcStatusManager", StringBuilderCache.release(sb2), null, 4);
            XQContext.INSTANCE.getMainHandler().postDelayed((Runnable) this.LIZLLL.getValue(), ((Number) RtcConfig.LJ.getValue()).longValue());
        } else {
            Status status3 = Status.INCOMING_NOTIFICATION_RINGING;
            if (status2 == status3 && status != status3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" notification stopTimer ，");
                ServerRoom serverRoom3 = this.LIZJ;
                if (serverRoom3 != null) {
                    callId2 = serverRoom3.getCallId();
                } else {
                    callId2 = null;
                }
                sb3.append(callId2);
                C1822560xQ3.LIZLLL(xrRtcLogger, "RtcStatusManager", StringBuilderCache.release(sb3), null, 4);
                QmiHandler.removeCallbacks2(XQContext.INSTANCE.getMainHandler(), (Runnable) this.LIZLLL.getValue());
            }
        }
        this.LIZ = status;
    }
}
