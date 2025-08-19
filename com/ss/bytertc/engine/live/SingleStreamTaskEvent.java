package com.ss.bytertc.engine.live;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes8.dex */
public enum SingleStreamTaskEvent {
    BASE(0),
    START_SUCCESS(1),
    START_FAILED(2),
    STOP_SUCCESS(3),
    STOP_FAILED(4),
    WARNING(5);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$live$SingleStreamTaskEvent[ordinal()]) {
            case 1:
                return "BASE";
            case 2:
                return "START_SUCCESS";
            case 3:
                return "START_FAILED";
            case 4:
                return "STREAM_MIXING_STOP_SUCCESS";
            case 5:
                return "STREAM_MIXING_STOP_FAILED";
            case 6:
                return "WARNING";
            default:
                return "";
        }
    }

    /* renamed from: com.ss.bytertc.engine.live.SingleStreamTaskEvent$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$live$SingleStreamTaskEvent;

        static {
            int[] iArr = new int[SingleStreamTaskEvent.values().length];
            $SwitchMap$com$ss$bytertc$engine$live$SingleStreamTaskEvent = iArr;
            try {
                iArr[SingleStreamTaskEvent.BASE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.l.SingleStreamTaskEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$SingleStreamTaskEvent[SingleStreamTaskEvent.START_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.l.SingleStreamTaskEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$SingleStreamTaskEvent[SingleStreamTaskEvent.START_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.l.SingleStreamTaskEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$SingleStreamTaskEvent[SingleStreamTaskEvent.STOP_SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.l.SingleStreamTaskEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$SingleStreamTaskEvent[SingleStreamTaskEvent.STOP_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.l.SingleStreamTaskEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$SingleStreamTaskEvent[SingleStreamTaskEvent.WARNING.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.byt.eng.l.SingleStreamTaskEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static SingleStreamTaskEvent fromId(int i) {
        for (SingleStreamTaskEvent singleStreamTaskEvent : values()) {
            if (singleStreamTaskEvent.value() == i) {
                return singleStreamTaskEvent;
            }
        }
        return null;
    }

    SingleStreamTaskEvent(int i) {
        this.value = i;
    }
}
