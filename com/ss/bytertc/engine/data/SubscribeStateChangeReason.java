package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes49.dex */
public enum SubscribeStateChangeReason {
    SUBSCRIBE(0),
    UNSUBSCRIBE(1),
    REMOTE_PUBLISH(2),
    REMOTE_UNPUBLISH(3),
    STREAM_FAILED_5XX(4),
    STREAM_FAILED_404(5),
    OVER_STREAM_SUBSCRIBE_LIMIT(6),
    NO_SUBSCRIBE_PERMISSION(7);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$SubscribeStateChangeReason[ordinal()]) {
            case 1:
                return "kSubscribeStateChangeReasonSubscribe";
            case 2:
                return "kSubscribeStateChangeReasonUnsubscribe";
            case 3:
                return "kSubscribeStateChangeReasonRemotePublish";
            case 4:
                return "kSubscribeStateChangeReasonRemoteUnpublish";
            case 5:
                return "kSubscribeStateChangeReasonStreamFailed5xx";
            case 6:
                return "kSubscribeStateChangeReasonStreamFailed404";
            case 7:
                return "kSubscribeStateChangeReasonOverStreamSubscribeLimit";
            case 8:
                return "kSubscribeStateChangeReasonNoSubscribePermission";
            default:
                return "";
        }
    }

    /* renamed from: com.ss.bytertc.engine.data.SubscribeStateChangeReason$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$SubscribeStateChangeReason;

        static {
            int[] iArr = new int[SubscribeStateChangeReason.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$SubscribeStateChangeReason = iArr;
            try {
                iArr[SubscribeStateChangeReason.SUBSCRIBE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.SubscribeStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$SubscribeStateChangeReason[SubscribeStateChangeReason.UNSUBSCRIBE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.SubscribeStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$SubscribeStateChangeReason[SubscribeStateChangeReason.REMOTE_PUBLISH.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.dat.SubscribeStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$SubscribeStateChangeReason[SubscribeStateChangeReason.REMOTE_UNPUBLISH.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.dat.SubscribeStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$SubscribeStateChangeReason[SubscribeStateChangeReason.STREAM_FAILED_5XX.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.dat.SubscribeStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$SubscribeStateChangeReason[SubscribeStateChangeReason.STREAM_FAILED_404.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.byt.eng.dat.SubscribeStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$SubscribeStateChangeReason[SubscribeStateChangeReason.OVER_STREAM_SUBSCRIBE_LIMIT.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.byt.eng.dat.SubscribeStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$SubscribeStateChangeReason[SubscribeStateChangeReason.NO_SUBSCRIBE_PERMISSION.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.s.byt.eng.dat.SubscribeStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static SubscribeStateChangeReason fromId(int i) {
        for (SubscribeStateChangeReason subscribeStateChangeReason : values()) {
            if (subscribeStateChangeReason.value() == i) {
                return subscribeStateChangeReason;
            }
        }
        return null;
    }

    SubscribeStateChangeReason(int i) {
        this.value = i;
    }
}
