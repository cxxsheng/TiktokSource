package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes49.dex */
public enum PlayerEvent {
    SELECT_AUDIO_TRACK_BEGIN(0),
    SELECT_AUDIO_TRACK_COMPLETED(1),
    SELECT_AUDIO_TRACK_FAILED(2),
    SEEK_BEGIN(3),
    SEEK_COMPLETED(4),
    SEEK_FAILED(5);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$PlayerEvent[ordinal()]) {
            case 1:
                return "SELECT_AUDIO_TRACK_BEGIN";
            case 2:
                return "SELECT_AUDIO_TRACK_COMPLETED";
            case 3:
                return "SELECT_AUDIO_TRACK_FAILED";
            case 4:
                return "SEEK_BEGIN";
            case 5:
                return "SEEK_COMPLETED";
            case 6:
                return "SEEK_FAILED";
            default:
                return "";
        }
    }

    /* renamed from: com.ss.bytertc.engine.data.PlayerEvent$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$PlayerEvent;

        static {
            int[] iArr = new int[PlayerEvent.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$PlayerEvent = iArr;
            try {
                iArr[PlayerEvent.SELECT_AUDIO_TRACK_BEGIN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.PlayerEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$PlayerEvent[PlayerEvent.SELECT_AUDIO_TRACK_COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.PlayerEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$PlayerEvent[PlayerEvent.SELECT_AUDIO_TRACK_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.dat.PlayerEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$PlayerEvent[PlayerEvent.SEEK_BEGIN.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.dat.PlayerEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$PlayerEvent[PlayerEvent.SEEK_COMPLETED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.dat.PlayerEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$PlayerEvent[PlayerEvent.SEEK_FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.byt.eng.dat.PlayerEvent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static PlayerEvent fromId(int i) {
        for (PlayerEvent playerEvent : values()) {
            if (playerEvent.value() == i) {
                return playerEvent;
            }
        }
        return null;
    }

    PlayerEvent(int i) {
        this.value = i;
    }
}
