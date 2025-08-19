package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes50.dex */
public enum PublishStateChangeReason {
    PUBLISH(0),
    UNPUBLISH(1),
    NO_PUBLISH_PERMISSION(2),
    OVER_STREAM_PUBLISH_LIMIT(3),
    MULTIROOM_UNPUBLISH_FAILED(4),
    PUBLISH_STREAM_FAILED(5),
    PUBLISH_STREAM_FORBIDEN(6),
    USER_IN_PUBLISH(7);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$PublishStateChangeReason[ordinal()]) {
            case 1:
                return "kPublishStateChangeReasonPublish";
            case 2:
                return "kPublishStateChangeReasonUnpublish";
            case 3:
                return "kPublishStateChangeReasonNoPublishPermission";
            case 4:
                return "kPublishStateChangeReasonOverStreamPublishLimit";
            case 5:
                return "kPublishStateChangeReasonMultiRoomUnpublishFailed";
            case 6:
                return "kPublishStateChangeReasonPublishStreamFailed";
            case 7:
                return "kPublishStateChangeReasonPublishStreamForbidden";
            case 8:
                return "kPublishStateChangeReasonUserInPublish";
            default:
                return "";
        }
    }

    /* renamed from: com.ss.bytertc.engine.data.PublishStateChangeReason$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$PublishStateChangeReason;

        static {
            int[] iArr = new int[PublishStateChangeReason.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$PublishStateChangeReason = iArr;
            try {
                iArr[PublishStateChangeReason.PUBLISH.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.PublishStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$PublishStateChangeReason[PublishStateChangeReason.UNPUBLISH.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.PublishStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$PublishStateChangeReason[PublishStateChangeReason.NO_PUBLISH_PERMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.dat.PublishStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$PublishStateChangeReason[PublishStateChangeReason.OVER_STREAM_PUBLISH_LIMIT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.dat.PublishStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$PublishStateChangeReason[PublishStateChangeReason.MULTIROOM_UNPUBLISH_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.dat.PublishStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$PublishStateChangeReason[PublishStateChangeReason.PUBLISH_STREAM_FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.byt.eng.dat.PublishStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$PublishStateChangeReason[PublishStateChangeReason.PUBLISH_STREAM_FORBIDEN.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.byt.eng.dat.PublishStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$PublishStateChangeReason[PublishStateChangeReason.USER_IN_PUBLISH.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.s.byt.eng.dat.PublishStateChangeReason$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static PublishStateChangeReason fromId(int i) {
        for (PublishStateChangeReason publishStateChangeReason : values()) {
            if (publishStateChangeReason.value() == i) {
                return publishStateChangeReason;
            }
        }
        return null;
    }

    PublishStateChangeReason(int i) {
        this.value = i;
    }
}
