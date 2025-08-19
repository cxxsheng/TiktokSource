package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes49.dex */
public enum WTNPushState {
    Init(0),
    Start(1),
    Success(2),
    Stop(3),
    Failed(4);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$WTNPushState[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return "";
                        }
                        return "kWTNPushStateFailed";
                    }
                    return "kWTNPushStateStop";
                }
                return "kWTNPushStateSuccess";
            }
            return "kWTNPushStateStart";
        }
        return "kWTNPushStateInit";
    }

    /* renamed from: com.ss.bytertc.engine.data.WTNPushState$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$WTNPushState;

        static {
            int[] iArr = new int[WTNPushState.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$WTNPushState = iArr;
            try {
                iArr[WTNPushState.Init.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.WTNPushState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPushState[WTNPushState.Start.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.WTNPushState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPushState[WTNPushState.Success.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.dat.WTNPushState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPushState[WTNPushState.Stop.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.dat.WTNPushState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNPushState[WTNPushState.Failed.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.dat.WTNPushState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static WTNPushState fromId(int i) {
        for (WTNPushState wTNPushState : values()) {
            if (wTNPushState.value() == i) {
                return wTNPushState;
            }
        }
        return null;
    }

    WTNPushState(int i) {
        this.value = i;
    }
}
