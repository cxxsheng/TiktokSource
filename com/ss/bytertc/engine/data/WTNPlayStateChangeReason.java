package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes49.dex */
public enum WTNPlayStateChangeReason {
    PlaySuccess(0),
    StartPlay(1),
    StopPlay(2),
    RemoteStop(3),
    RemoteFailure(4),
    StreamBanned(5),
    NoPlayPermission(6),
    StreamNotExist(7),
    InRetry(8),
    RetryFail(9),
    Internal(10);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$WTNPlayStateChangeReason[ordinal()]) {
            case 1:
                return "kWTNPlayStateChangeReasonPlaySuccess";
            case 2:
                return "kWTNPlayStateChangeReasonStartPlay";
            case 3:
                return "kWTNPlayStateChangeReasonStopPlay";
            case 4:
                return "kWTNPlayStateChangeReasonRemoteStop";
            case 5:
                return "kWTNPlayStateChangeReasonRemoteFailure";
            case 6:
                return "kWTNPlayStateChangeReasonStreamBanned";
            case 7:
                return "kWTNPlayStateChangeReasonNoPlayPermission";
            case 8:
                return "kWTNPlayStateChangeReasonStreamNotExist";
            case 9:
                return "kWTNPlayStateChangeReasonInRetry";
            case 10:
                return "kWTNPlayStateChangeReasonRetryFail";
            case 11:
                return "kWTNPlayStateChangeReasonInternal";
            default:
                return "";
        }
    }

    /* renamed from: com.ss.bytertc.engine.data.WTNPlayStateChangeReason$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$WTNPlayStateChangeReason;

        static {
            int[] iArr = new int[WTNPlayStateChangeReason.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$WTNPlayStateChangeReason = iArr;
            try {
                iArr[WTNPlayStateChangeReason.PlaySuccess.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.WTNPlayStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPlayStateChangeReason[WTNPlayStateChangeReason.StartPlay.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.WTNPlayStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPlayStateChangeReason[WTNPlayStateChangeReason.StopPlay.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.dat.WTNPlayStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPlayStateChangeReason[WTNPlayStateChangeReason.RemoteStop.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.dat.WTNPlayStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPlayStateChangeReason[WTNPlayStateChangeReason.RemoteFailure.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.dat.WTNPlayStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPlayStateChangeReason[WTNPlayStateChangeReason.StreamBanned.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.byt.eng.dat.WTNPlayStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPlayStateChangeReason[WTNPlayStateChangeReason.NoPlayPermission.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.byt.eng.dat.WTNPlayStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPlayStateChangeReason[WTNPlayStateChangeReason.StreamNotExist.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.s.byt.eng.dat.WTNPlayStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPlayStateChangeReason[WTNPlayStateChangeReason.InRetry.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.s.byt.eng.dat.WTNPlayStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPlayStateChangeReason[WTNPlayStateChangeReason.RetryFail.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
                CatcherTrace.reportThrowable(e10, "c.s.byt.eng.dat.WTNPlayStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPlayStateChangeReason[WTNPlayStateChangeReason.Internal.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
                CatcherTrace.reportThrowable(e11, "c.s.byt.eng.dat.WTNPlayStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static WTNPlayStateChangeReason fromId(int i) {
        for (WTNPlayStateChangeReason wTNPlayStateChangeReason : values()) {
            if (wTNPlayStateChangeReason.value() == i) {
                return wTNPlayStateChangeReason;
            }
        }
        return null;
    }

    WTNPlayStateChangeReason(int i) {
        this.value = i;
    }
}
