package com.ss.bytertc.ktv.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes50.dex */
public enum KTVPlayerErrorCode {
    OK(0),
    FILE_NOT_EXIST(-3020),
    FILE_ERROR(-3021),
    NOT_JOIN_ROOM(-3022),
    PARAM(-3023),
    START_ERROR(-3024),
    MIX_ID_ERROR(-3025),
    POSITION_ERROR(-3026),
    AUDIO_VOLUME_ERROR(-3027),
    TYPE_ERROR(-3028),
    PITCH_ERROR(-3029),
    AUDIO_TRACK_ERROR(-3030),
    STARTING_ERROR(-3031);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$ss$bytertc$ktv$data$KTVPlayerErrorCode[ordinal()]) {
            case 1:
                return "KTV_PLAYER_ERROR_CODE_OK";
            case 2:
                return "KTV_PLAYER_ERROR_CODE_FILE_NOT_EXIST";
            case 3:
                return "KTV_PLAYER_ERROR_CODE_FILE_ERROR";
            case 4:
                return "KTV_PLAYER_ERROR_CODE_NOT_JOIN_ROOM";
            case 5:
                return "KTV_PLAYER_ERROR_CODE_PARAM";
            case 6:
                return "KTV_PLAYER_ERROR_CODE_START_ERROR";
            case 7:
                return "KTV_PLAYER_ERROR_CODE_MIX_ID_ERROR";
            case 8:
                return "KTV_PLAYER_ERROR_CODE_POSITION_ERROR";
            case 9:
                return "KTV_PLAYER_ERROR_CODE_AUDIO_VOLUME_ERROR";
            case 10:
                return "KTV_PLAYER_ERROR_CODE_TYPE_ERROR";
            case 11:
                return "KTV_PLAYER_ERROR_CODE_PITCH_ERROR";
            case 12:
                return "KTV_PLAYER_ERROR_CODE_AUDIO_TRACK_ERROR";
            case 13:
                return "KTV_PLAYER_ERROR_CODE_STARTING_ERROR";
            default:
                return "";
        }
    }

    /* renamed from: com.ss.bytertc.ktv.data.KTVPlayerErrorCode$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$ktv$data$KTVPlayerErrorCode;

        static {
            int[] iArr = new int[KTVPlayerErrorCode.values().length];
            $SwitchMap$com$ss$bytertc$ktv$data$KTVPlayerErrorCode = iArr;
            try {
                iArr[KTVPlayerErrorCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.kt.dat.KTVPlayerErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVPlayerErrorCode[KTVPlayerErrorCode.FILE_NOT_EXIST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.kt.dat.KTVPlayerErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVPlayerErrorCode[KTVPlayerErrorCode.FILE_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.kt.dat.KTVPlayerErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVPlayerErrorCode[KTVPlayerErrorCode.NOT_JOIN_ROOM.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.kt.dat.KTVPlayerErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVPlayerErrorCode[KTVPlayerErrorCode.PARAM.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.kt.dat.KTVPlayerErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVPlayerErrorCode[KTVPlayerErrorCode.START_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.byt.kt.dat.KTVPlayerErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVPlayerErrorCode[KTVPlayerErrorCode.MIX_ID_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.byt.kt.dat.KTVPlayerErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVPlayerErrorCode[KTVPlayerErrorCode.POSITION_ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.s.byt.kt.dat.KTVPlayerErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVPlayerErrorCode[KTVPlayerErrorCode.AUDIO_VOLUME_ERROR.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.s.byt.kt.dat.KTVPlayerErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVPlayerErrorCode[KTVPlayerErrorCode.TYPE_ERROR.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
                CatcherTrace.reportThrowable(e10, "c.s.byt.kt.dat.KTVPlayerErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVPlayerErrorCode[KTVPlayerErrorCode.PITCH_ERROR.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
                CatcherTrace.reportThrowable(e11, "c.s.byt.kt.dat.KTVPlayerErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVPlayerErrorCode[KTVPlayerErrorCode.AUDIO_TRACK_ERROR.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
                CatcherTrace.reportThrowable(e12, "c.s.byt.kt.dat.KTVPlayerErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVPlayerErrorCode[KTVPlayerErrorCode.STARTING_ERROR.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
                CatcherTrace.reportThrowable(e13, "c.s.byt.kt.dat.KTVPlayerErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static KTVPlayerErrorCode fromId(int i) {
        for (KTVPlayerErrorCode kTVPlayerErrorCode : values()) {
            if (kTVPlayerErrorCode.value() == i) {
                return kTVPlayerErrorCode;
            }
        }
        return null;
    }

    KTVPlayerErrorCode(int i) {
        this.value = i;
    }
}
