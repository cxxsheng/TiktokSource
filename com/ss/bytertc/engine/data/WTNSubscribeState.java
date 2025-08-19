package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes30.dex */
public enum WTNSubscribeState {
    SUBSCRIBED(0),
    UNSUBSCRIBED(1);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$WTNSubscribeState[ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "";
            }
            return "kWTNSubscribeStateUnsubscribed";
        }
        return "kWTNSubscribeStateSubscribed";
    }

    /* renamed from: com.ss.bytertc.engine.data.WTNSubscribeState$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$WTNSubscribeState;

        static {
            int[] iArr = new int[WTNSubscribeState.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$WTNSubscribeState = iArr;
            try {
                iArr[WTNSubscribeState.SUBSCRIBED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.WTNSubscribeState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$WTNSubscribeState[WTNSubscribeState.UNSUBSCRIBED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.WTNSubscribeState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static WTNSubscribeState fromId(int i) {
        for (WTNSubscribeState wTNSubscribeState : values()) {
            if (wTNSubscribeState.value() == i) {
                return wTNSubscribeState;
            }
        }
        return null;
    }

    WTNSubscribeState(int i) {
        this.value = i;
    }
}
