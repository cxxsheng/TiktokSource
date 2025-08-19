package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes49.dex */
public enum WTNSubscribeStateChangeReason {
    SUBSCRIBE(0),
    UNSUBSCRIBE(1300),
    REMOTE_UNPUBLISH(1301),
    OVER_CLIENT_SUBSCRIBE_STREAM_LIMIT(1310),
    OVER_STREAM_SUBSCRIBE_USER_LIMIT(1311),
    OVER_STREAM_SUBSCRIBE_REQUEST_LIMIT(1312);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$WTNSubscribeStateChangeReason[ordinal()]) {
            case 1:
                return "kWTNSubscribeStateChangeReasonSubscribe";
            case 2:
                return "kWTNSubscribeStateChangeReasonUnsubscribe";
            case 3:
                return "kWTNSubscribeStateChangeReasonRemoteUnpublish";
            case 4:
                return "kWTNSubscribeStateChangeReasonOverClientSubscribeStreamLimit";
            case 5:
                return "kWTNSubscribeStateChangeReasonOverStreamSubscribeUserLimit";
            case 6:
                return "kWTNSubscribeStateChangeReasonOverStreamSubscribeRequestLimit";
            default:
                return "";
        }
    }

    /* renamed from: com.ss.bytertc.engine.data.WTNSubscribeStateChangeReason$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$WTNSubscribeStateChangeReason;

        static {
            int[] iArr = new int[WTNSubscribeStateChangeReason.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$WTNSubscribeStateChangeReason = iArr;
            try {
                iArr[WTNSubscribeStateChangeReason.SUBSCRIBE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.WTNSubscribeStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNSubscribeStateChangeReason[WTNSubscribeStateChangeReason.UNSUBSCRIBE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.WTNSubscribeStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNSubscribeStateChangeReason[WTNSubscribeStateChangeReason.REMOTE_UNPUBLISH.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.dat.WTNSubscribeStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNSubscribeStateChangeReason[WTNSubscribeStateChangeReason.OVER_CLIENT_SUBSCRIBE_STREAM_LIMIT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.dat.WTNSubscribeStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNSubscribeStateChangeReason[WTNSubscribeStateChangeReason.OVER_STREAM_SUBSCRIBE_USER_LIMIT.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.dat.WTNSubscribeStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNSubscribeStateChangeReason[WTNSubscribeStateChangeReason.OVER_STREAM_SUBSCRIBE_REQUEST_LIMIT.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.byt.eng.dat.WTNSubscribeStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static WTNSubscribeStateChangeReason fromId(int i) {
        for (WTNSubscribeStateChangeReason wTNSubscribeStateChangeReason : values()) {
            if (wTNSubscribeStateChangeReason.value() == i) {
                return wTNSubscribeStateChangeReason;
            }
        }
        return null;
    }

    WTNSubscribeStateChangeReason(int i) {
        this.value = i;
    }
}
