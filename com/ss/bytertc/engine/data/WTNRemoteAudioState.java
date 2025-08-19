package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes49.dex */
public enum WTNRemoteAudioState {
    Stoped(0),
    Starting(1),
    Decoding(2),
    Frozen(3),
    Failed(4);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioState[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return "";
                        }
                        return "kWTNRemoteAudioStateFailed";
                    }
                    return "kWTNRemoteAudioStateFrozen";
                }
                return "kWTNRemoteAudioStateDecoding";
            }
            return "kWTNRemoteAudioStateStarting";
        }
        return "kWTNRemoteAudioStateStopped";
    }

    /* renamed from: com.ss.bytertc.engine.data.WTNRemoteAudioState$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioState;

        static {
            int[] iArr = new int[WTNRemoteAudioState.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioState = iArr;
            try {
                iArr[WTNRemoteAudioState.Stoped.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.WTNRemoteAudioState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioState[WTNRemoteAudioState.Starting.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.WTNRemoteAudioState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioState[WTNRemoteAudioState.Decoding.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.dat.WTNRemoteAudioState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioState[WTNRemoteAudioState.Frozen.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.dat.WTNRemoteAudioState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteAudioState[WTNRemoteAudioState.Failed.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.dat.WTNRemoteAudioState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static WTNRemoteAudioState fromId(int i) {
        for (WTNRemoteAudioState wTNRemoteAudioState : values()) {
            if (wTNRemoteAudioState.value() == i) {
                return wTNRemoteAudioState;
            }
        }
        return null;
    }

    WTNRemoteAudioState(int i) {
        this.value = i;
    }
}
