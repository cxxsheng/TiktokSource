package com.ss.bytertc.engine.live;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes8.dex */
public enum MixedStreamTaskEvent {
    BASE(0),
    START_SUCCESS(1),
    START_FAILED(2),
    UPDATE_SUCCESS(3),
    UPDATE_FAILED(4),
    STOP_SUCCESS(5),
    STOP_FAILED(6),
    WARNING(7);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskEvent[ordinal()]) {
            case 1:
                return "BASE";
            case 2:
                return "START_SUCCESS";
            case 3:
                return "START_FAILED";
            case 4:
                return "UPDATE_SUCCESS";
            case 5:
                return "UPDATE_FAILED";
            case 6:
                return "STREAM_MIXING_STOP_SUCCESS";
            case 7:
                return "STREAM_MIXING_STOP_FAILED";
            case 8:
                return "WARNING";
            default:
                return "";
        }
    }

    /* renamed from: com.ss.bytertc.engine.live.MixedStreamTaskEvent$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskEvent;

        static {
            int[] iArr = new int[MixedStreamTaskEvent.values().length];
            $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskEvent = iArr;
            try {
                iArr[MixedStreamTaskEvent.BASE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.l.MixedStreamTaskEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskEvent[MixedStreamTaskEvent.START_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.l.MixedStreamTaskEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskEvent[MixedStreamTaskEvent.START_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.l.MixedStreamTaskEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskEvent[MixedStreamTaskEvent.UPDATE_SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.l.MixedStreamTaskEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskEvent[MixedStreamTaskEvent.UPDATE_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.l.MixedStreamTaskEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskEvent[MixedStreamTaskEvent.STOP_SUCCESS.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.byt.eng.l.MixedStreamTaskEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskEvent[MixedStreamTaskEvent.STOP_FAILED.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.byt.eng.l.MixedStreamTaskEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskEvent[MixedStreamTaskEvent.WARNING.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.s.byt.eng.l.MixedStreamTaskEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static MixedStreamTaskEvent fromId(int i) {
        for (MixedStreamTaskEvent mixedStreamTaskEvent : values()) {
            if (mixedStreamTaskEvent.value() == i) {
                return mixedStreamTaskEvent;
            }
        }
        return null;
    }

    MixedStreamTaskEvent(int i) {
        this.value = i;
    }
}
