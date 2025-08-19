package com.ss.bytertc.engine.live;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes42.dex */
public enum SingleStreamTaskErrorCode {
    OK(0),
    BASE(1090),
    UNKNOWN_BY_SERVER(1091),
    SIGNAL_REQUEST_TIMEOUT(1092);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$live$SingleStreamTaskErrorCode[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "";
                    }
                    return "SIGNAL_REQUEST_TIMEOUT";
                }
                return "UNKNOWN_BY_SERVER";
            }
            return "BASE";
        }
        return "OK";
    }

    /* renamed from: com.ss.bytertc.engine.live.SingleStreamTaskErrorCode$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$live$SingleStreamTaskErrorCode;

        static {
            int[] iArr = new int[SingleStreamTaskErrorCode.values().length];
            $SwitchMap$com$ss$bytertc$engine$live$SingleStreamTaskErrorCode = iArr;
            try {
                iArr[SingleStreamTaskErrorCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.l.SingleStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$SingleStreamTaskErrorCode[SingleStreamTaskErrorCode.BASE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.l.SingleStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$SingleStreamTaskErrorCode[SingleStreamTaskErrorCode.UNKNOWN_BY_SERVER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.l.SingleStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$SingleStreamTaskErrorCode[SingleStreamTaskErrorCode.SIGNAL_REQUEST_TIMEOUT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.l.SingleStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static SingleStreamTaskErrorCode fromId(int i) {
        for (SingleStreamTaskErrorCode singleStreamTaskErrorCode : values()) {
            if (singleStreamTaskErrorCode.value() == i) {
                return singleStreamTaskErrorCode;
            }
        }
        return null;
    }

    SingleStreamTaskErrorCode(int i) {
        this.value = i;
    }
}
