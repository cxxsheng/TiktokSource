package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes49.dex */
public enum WTNRemoteVideoState {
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
        int i = AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoState[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return "";
                        }
                        return "kWTNRemoteVideoStateFailed";
                    }
                    return "kWTNRemoteVideoStateFrozen";
                }
                return "kWTNRemoteVideoStateDecoding";
            }
            return "kWTNRemoteVideoStateStarting";
        }
        return "kWTNRemoteVideoStateStopped";
    }

    /* renamed from: com.ss.bytertc.engine.data.WTNRemoteVideoState$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoState;

        static {
            int[] iArr = new int[WTNRemoteVideoState.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoState = iArr;
            try {
                iArr[WTNRemoteVideoState.Stoped.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.WTNRemoteVideoState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoState[WTNRemoteVideoState.Starting.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.WTNRemoteVideoState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoState[WTNRemoteVideoState.Decoding.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.dat.WTNRemoteVideoState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoState[WTNRemoteVideoState.Frozen.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.dat.WTNRemoteVideoState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNRemoteVideoState[WTNRemoteVideoState.Failed.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.dat.WTNRemoteVideoState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static WTNRemoteVideoState fromId(int i) {
        for (WTNRemoteVideoState wTNRemoteVideoState : values()) {
            if (wTNRemoteVideoState.value() == i) {
                return wTNRemoteVideoState;
            }
        }
        return null;
    }

    WTNRemoteVideoState(int i) {
        this.value = i;
    }
}
