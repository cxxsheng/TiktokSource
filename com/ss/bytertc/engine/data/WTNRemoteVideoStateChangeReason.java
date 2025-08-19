package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes49.dex */
public enum WTNRemoteVideoStateChangeReason {
    Internal(0),
    NetworkCongestion(1),
    NetworkRecovery(2),
    LocalUnmute(3),
    LocalMute(4),
    RemoteStart(5),
    RemoteStop(6);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoStateChangeReason[ordinal()]) {
            case 1:
                return "Internal";
            case 2:
                return "NetworkCongestion";
            case 3:
                return "NetworkRecovery";
            case 4:
                return "LocalUnmute";
            case 5:
                return "LocalMute";
            case 6:
                return "RemoteStart";
            case 7:
                return "RemoteStop";
            default:
                return "";
        }
    }

    /* renamed from: com.ss.bytertc.engine.data.WTNRemoteVideoStateChangeReason$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoStateChangeReason;

        static {
            int[] iArr = new int[WTNRemoteVideoStateChangeReason.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoStateChangeReason = iArr;
            try {
                iArr[WTNRemoteVideoStateChangeReason.Internal.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.WTNRemoteVideoStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoStateChangeReason[WTNRemoteVideoStateChangeReason.NetworkCongestion.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.WTNRemoteVideoStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoStateChangeReason[WTNRemoteVideoStateChangeReason.NetworkRecovery.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.dat.WTNRemoteVideoStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoStateChangeReason[WTNRemoteVideoStateChangeReason.LocalUnmute.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.dat.WTNRemoteVideoStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoStateChangeReason[WTNRemoteVideoStateChangeReason.LocalMute.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.dat.WTNRemoteVideoStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoStateChangeReason[WTNRemoteVideoStateChangeReason.RemoteStart.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.byt.eng.dat.WTNRemoteVideoStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoStateChangeReason[WTNRemoteVideoStateChangeReason.RemoteStop.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.byt.eng.dat.WTNRemoteVideoStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static WTNRemoteVideoStateChangeReason fromId(int i) {
        for (WTNRemoteVideoStateChangeReason wTNRemoteVideoStateChangeReason : values()) {
            if (wTNRemoteVideoStateChangeReason.value() == i) {
                return wTNRemoteVideoStateChangeReason;
            }
        }
        return null;
    }

    WTNRemoteVideoStateChangeReason(int i) {
        this.value = i;
    }
}
