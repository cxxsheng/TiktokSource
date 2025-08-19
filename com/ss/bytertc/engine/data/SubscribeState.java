package com.ss.bytertc.engine.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes30.dex */
public enum SubscribeState {
    SUBSCRIBED(0),
    UNSUBSCRIBED(1);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$data$SubscribeState[ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "";
            }
            return "kSubscribeStateUnsubscribed";
        }
        return "kSubscribeStateSubscribed";
    }

    /* renamed from: com.ss.bytertc.engine.data.SubscribeState$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$data$SubscribeState;

        static {
            int[] iArr = new int[SubscribeState.values().length];
            $SwitchMap$com$ss$bytertc$engine$data$SubscribeState = iArr;
            try {
                iArr[SubscribeState.SUBSCRIBED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.dat.SubscribeState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$data$SubscribeState[SubscribeState.UNSUBSCRIBED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.dat.SubscribeState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static SubscribeState fromId(int i) {
        for (SubscribeState subscribeState : values()) {
            if (subscribeState.value() == i) {
                return subscribeState;
            }
        }
        return null;
    }

    SubscribeState(int i) {
        this.value = i;
    }
}
