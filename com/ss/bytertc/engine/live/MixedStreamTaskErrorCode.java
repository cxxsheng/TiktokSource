package com.ss.bytertc.engine.live;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes50.dex */
public enum MixedStreamTaskErrorCode {
    OK(0),
    BASE(1090),
    TIMEOUT(1091),
    INVALID_PARAM_BY_SERVER(1092),
    SUB_TIMEOUT_BY_SERVER(1093),
    INVALID_STATE_BY_SERVER(1094),
    AUTHENTICATION_BY_CDN(1095),
    UNKNOWN_BY_SERVER(1096),
    SIGNAL_REQUEST_TIMEOUT(1097),
    MIX_IMAGE_FAIL(1098),
    STREAM_SYNC_WORSE(1099),
    PUSH_WTN_FAILED(1195),
    MAX(1199);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskErrorCode[ordinal()]) {
            case 1:
                return "OK";
            case 2:
                return "BASE";
            case 3:
                return "TIMEOUT";
            case 4:
                return "INVALID_PARAM_BY_SERVER";
            case 5:
                return "SUB_TIMEOUT_BY_SERVER";
            case 6:
                return "INVALID_STATE_BY_SERVER";
            case 7:
                return "AUTHENTICATION_BY_CDN";
            case 8:
                return "UNKNOWN_BY_SERVER";
            case 9:
                return "SIGNAL_REQUEST_TIMEOUT";
            case 10:
                return "MIX_IMAGE_FAIL";
            case 11:
                return "STREAM_SYNC_WORSE";
            case 12:
                return "PUSH_WTN_FAILED";
            case 13:
                return "MAX";
            default:
                return "";
        }
    }

    /* renamed from: com.ss.bytertc.engine.live.MixedStreamTaskErrorCode$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskErrorCode;

        static {
            int[] iArr = new int[MixedStreamTaskErrorCode.values().length];
            $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskErrorCode = iArr;
            try {
                iArr[MixedStreamTaskErrorCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.l.MixedStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskErrorCode[MixedStreamTaskErrorCode.BASE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.l.MixedStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskErrorCode[MixedStreamTaskErrorCode.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.l.MixedStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskErrorCode[MixedStreamTaskErrorCode.INVALID_PARAM_BY_SERVER.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.l.MixedStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskErrorCode[MixedStreamTaskErrorCode.SUB_TIMEOUT_BY_SERVER.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.l.MixedStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskErrorCode[MixedStreamTaskErrorCode.INVALID_STATE_BY_SERVER.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.byt.eng.l.MixedStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskErrorCode[MixedStreamTaskErrorCode.AUTHENTICATION_BY_CDN.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.byt.eng.l.MixedStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskErrorCode[MixedStreamTaskErrorCode.UNKNOWN_BY_SERVER.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.s.byt.eng.l.MixedStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskErrorCode[MixedStreamTaskErrorCode.SIGNAL_REQUEST_TIMEOUT.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.s.byt.eng.l.MixedStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskErrorCode[MixedStreamTaskErrorCode.MIX_IMAGE_FAIL.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
                CatcherTrace.reportThrowable(e10, "c.s.byt.eng.l.MixedStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskErrorCode[MixedStreamTaskErrorCode.STREAM_SYNC_WORSE.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
                CatcherTrace.reportThrowable(e11, "c.s.byt.eng.l.MixedStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskErrorCode[MixedStreamTaskErrorCode.PUSH_WTN_FAILED.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
                CatcherTrace.reportThrowable(e12, "c.s.byt.eng.l.MixedStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$live$MixedStreamTaskErrorCode[MixedStreamTaskErrorCode.MAX.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
                CatcherTrace.reportThrowable(e13, "c.s.byt.eng.l.MixedStreamTaskErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static MixedStreamTaskErrorCode fromId(int i) {
        for (MixedStreamTaskErrorCode mixedStreamTaskErrorCode : values()) {
            if (mixedStreamTaskErrorCode.value() == i) {
                return mixedStreamTaskErrorCode;
            }
        }
        return null;
    }

    MixedStreamTaskErrorCode(int i) {
        this.value = i;
    }
}
