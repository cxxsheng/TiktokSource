package com.ss.bytertc.ktv.data;

import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes50.dex */
public enum KTVErrorCode {
    OK(0),
    APPID_INVALID(-3000),
    PARAS_INVALID(-3001),
    GET_MUSIC_FAILED(-3002),
    GET_LYRIC_FAILED(-3003),
    MUSIC_TAKEDOWN(-3004),
    MUSIC_DOWNLOAD(-3005),
    MIDI_DOWNLOAD_FAILED(-3006),
    SYSTEM_BUSY(-3007),
    NETWORK(-3008),
    NOT_JOIN_ROOM(-3009),
    PARSE_DATA(-3010),
    DOWNLOAD(-3011),
    DOWNLOADING(-3012),
    INTERNAL_DOMAIN(-3013),
    INSUFFICIENT_DISK_SPACE(-3014),
    MUSIC_DECRYPTION_FAILED(-3015),
    FILE_RENAME_FAILED(-3016),
    DOWNLOAD_TIMEOUT(-3017),
    CLEAR_CACHE_FAILED(-3018),
    DOWNLOAD_CANCELED(-3019);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[ordinal()]) {
            case 1:
                return "KTV_ERROR_CODE_OK";
            case 2:
                return "KTV_ERROR_CODE_APPID_INVALID";
            case 3:
                return "KTV_ERROR_CODE_PARAS_INVALID";
            case 4:
                return "KTV_ERROR_CODE_GET_MUSIC_FAILED";
            case 5:
                return "KTV_ERROR_CODE_GET_LYRIC_FAILED";
            case 6:
                return "KTV_ERROR_CODE_MUSIC_TAKEDOWN";
            case 7:
                return "KTV_ERROR_CODE_MUSIC_DOWNLOAD";
            case 8:
                return "KTV_ERROR_CODE_MIDI_DOWNLOAD_FAILED";
            case 9:
                return "ERROR_CODE_KTV_SYSTEM_BUSY";
            case 10:
                return "KTV_ERROR_CODE_NETWORK";
            case 11:
                return "KTV_ERROR_CODE_NOT_JOIN_ROOM";
            case 12:
                return "KTV_ERROR_CODE_PARSE_DATA";
            case 13:
                return "KTV_ERROR_CODE_DOWNLOAD";
            case 14:
                return "KTV_ERROR_CODE_DOWNLOADING";
            case 15:
                return "KTV_ERROR_CODE_INTERNAL_DOMAIN";
            case 16:
                return "KTV_ERROR_CODE_INSUFFICIENT_DISK_SPACE";
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return "KTV_ERROR_CODE_MUSIC_DECRYPTION_FAILED";
            case 18:
                return "KTV_ERROR_CODE_FILE_RENAME_FAILED";
            case 19:
                return "KTV_ERROR_CODE_DOWNLOAD_TIMEOUT";
            case 20:
                return "KTV_ERROR_CODE_CLEAR_CACHE_FAILED";
            case 21:
                return "KTV_ERROR_CODE_DOWNLOAD_CANCELED";
            default:
                return "";
        }
    }

    /* renamed from: com.ss.bytertc.ktv.data.KTVErrorCode$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode;

        static {
            int[] iArr = new int[KTVErrorCode.values().length];
            $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode = iArr;
            try {
                iArr[KTVErrorCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.APPID_INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.PARAS_INVALID.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.GET_MUSIC_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.GET_LYRIC_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.MUSIC_TAKEDOWN.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.MUSIC_DOWNLOAD.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.MIDI_DOWNLOAD_FAILED.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.SYSTEM_BUSY.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.NETWORK.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
                CatcherTrace.reportThrowable(e10, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.NOT_JOIN_ROOM.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
                CatcherTrace.reportThrowable(e11, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.PARSE_DATA.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
                CatcherTrace.reportThrowable(e12, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.DOWNLOAD.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
                CatcherTrace.reportThrowable(e13, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.DOWNLOADING.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
                CatcherTrace.reportThrowable(e14, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.INTERNAL_DOMAIN.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
                CatcherTrace.reportThrowable(e15, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.INSUFFICIENT_DISK_SPACE.ordinal()] = 16;
            } catch (NoSuchFieldError e16) {
                CatcherTrace.reportThrowable(e16, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.MUSIC_DECRYPTION_FAILED.ordinal()] = 17;
            } catch (NoSuchFieldError e17) {
                CatcherTrace.reportThrowable(e17, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.FILE_RENAME_FAILED.ordinal()] = 18;
            } catch (NoSuchFieldError e18) {
                CatcherTrace.reportThrowable(e18, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.DOWNLOAD_TIMEOUT.ordinal()] = 19;
            } catch (NoSuchFieldError e19) {
                CatcherTrace.reportThrowable(e19, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.CLEAR_CACHE_FAILED.ordinal()] = 20;
            } catch (NoSuchFieldError e20) {
                CatcherTrace.reportThrowable(e20, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$ktv$data$KTVErrorCode[KTVErrorCode.DOWNLOAD_CANCELED.ordinal()] = 21;
            } catch (NoSuchFieldError e21) {
                CatcherTrace.reportThrowable(e21, "c.s.byt.kt.dat.KTVErrorCode$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static KTVErrorCode fromId(int i) {
        for (KTVErrorCode kTVErrorCode : values()) {
            if (kTVErrorCode.value() == i) {
                return kTVErrorCode;
            }
        }
        return null;
    }

    KTVErrorCode(int i) {
        this.value = i;
    }
}
