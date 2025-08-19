package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes49.dex */
public enum WTNPushStateChangeReason {
    PushSuccess(0),
    StartPush(1),
    StopPush(2),
    InRetry(3),
    RetryFail(4),
    NoPushPermission(5),
    StreamPushByOther(6),
    Internal(7);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$WTNPushStateChangeReason[ordinal()]) {
            case 1:
                return "kWTNPushStateChangeReasonPushSuccess";
            case 2:
                return "kWTNPushStateChangeReasonStartPush";
            case 3:
                return "kWTNPushStateChangeReasonStopPush";
            case 4:
                return "kWTNPushStateChangeReasonInRetry";
            case 5:
                return "kWTNPushStateChangeReasonRetryFail";
            case 6:
                return "kWTNPushStateChangeReasonNoPushPermission";
            case 7:
                return "kWTNPushStateChangeReasonStreamPushByOther";
            case 8:
                return "kWTNPushStateChangeReasonInternal";
            default:
                return "";
        }
    }

    /* renamed from: com.ss.bytertc.engine.data.WTNPushStateChangeReason$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$WTNPushStateChangeReason;

        static {
            int[] iArr = new int[WTNPushStateChangeReason.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$WTNPushStateChangeReason = iArr;
            try {
                iArr[WTNPushStateChangeReason.PushSuccess.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.WTNPushStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPushStateChangeReason[WTNPushStateChangeReason.StartPush.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.WTNPushStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPushStateChangeReason[WTNPushStateChangeReason.StopPush.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.dat.WTNPushStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPushStateChangeReason[WTNPushStateChangeReason.InRetry.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.dat.WTNPushStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPushStateChangeReason[WTNPushStateChangeReason.RetryFail.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.dat.WTNPushStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPushStateChangeReason[WTNPushStateChangeReason.NoPushPermission.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.byt.eng.dat.WTNPushStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPushStateChangeReason[WTNPushStateChangeReason.StreamPushByOther.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.byt.eng.dat.WTNPushStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPushStateChangeReason[WTNPushStateChangeReason.Internal.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.s.byt.eng.dat.WTNPushStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static WTNPushStateChangeReason fromId(int i) {
        for (WTNPushStateChangeReason wTNPushStateChangeReason : values()) {
            if (wTNPushStateChangeReason.value() == i) {
                return wTNPushStateChangeReason;
            }
        }
        return null;
    }

    WTNPushStateChangeReason(int i) {
        this.value = i;
    }
}
