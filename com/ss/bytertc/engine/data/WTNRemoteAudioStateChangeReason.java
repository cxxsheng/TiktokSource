package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes49.dex */
public enum WTNRemoteAudioStateChangeReason {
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
        switch (AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioStateChangeReason[ordinal()]) {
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

    /* renamed from: com.ss.bytertc.engine.data.WTNRemoteAudioStateChangeReason$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioStateChangeReason;

        static {
            int[] iArr = new int[WTNRemoteAudioStateChangeReason.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioStateChangeReason = iArr;
            try {
                iArr[WTNRemoteAudioStateChangeReason.Internal.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.WTNRemoteAudioStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioStateChangeReason[WTNRemoteAudioStateChangeReason.NetworkCongestion.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.WTNRemoteAudioStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioStateChangeReason[WTNRemoteAudioStateChangeReason.NetworkRecovery.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.dat.WTNRemoteAudioStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioStateChangeReason[WTNRemoteAudioStateChangeReason.LocalUnmute.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.dat.WTNRemoteAudioStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioStateChangeReason[WTNRemoteAudioStateChangeReason.LocalMute.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.dat.WTNRemoteAudioStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioStateChangeReason[WTNRemoteAudioStateChangeReason.RemoteStart.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.byt.eng.dat.WTNRemoteAudioStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioStateChangeReason[WTNRemoteAudioStateChangeReason.RemoteStop.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.byt.eng.dat.WTNRemoteAudioStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static WTNRemoteAudioStateChangeReason fromId(int i) {
        for (WTNRemoteAudioStateChangeReason wTNRemoteAudioStateChangeReason : values()) {
            if (wTNRemoteAudioStateChangeReason.value() == i) {
                return wTNRemoteAudioStateChangeReason;
            }
        }
        return null;
    }

    WTNRemoteAudioStateChangeReason(int i) {
        this.value = i;
    }
}
