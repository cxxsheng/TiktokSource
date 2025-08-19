package com.ss.bytertc.engine.type;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes49.dex */
public enum AudioCodecType {
    NONE(0),
    OPUS(1),
    AAC(2),
    AACLC(3),
    AACHEV1(4),
    AACHEV2(5),
    AACLCADTS(6);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$type$AudioCodecType[ordinal()]) {
            case 1:
                return "kAudioCodecTypeNone";
            case 2:
                return "kAudioCodecTypeOpus";
            case 3:
                return "kAudioCodecTypeAAC";
            case 4:
                return "kAudioCodecTypeAACLC";
            case 5:
                return "kAudioCodecTypeAACHEv1";
            case 6:
                return "kAudioCodecTypeAACHEv2";
            case 7:
                return "kAudioCodecTypeAACLCadts";
            default:
                return "";
        }
    }

    /* renamed from: com.ss.bytertc.engine.type.AudioCodecType$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$type$AudioCodecType;

        static {
            int[] iArr = new int[AudioCodecType.values().length];
            $SwitchMap$com$ss$bytertc$engine$type$AudioCodecType = iArr;
            try {
                iArr[AudioCodecType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.typ.AudioCodecType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$AudioCodecType[AudioCodecType.OPUS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.typ.AudioCodecType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$AudioCodecType[AudioCodecType.AAC.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.eng.typ.AudioCodecType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$AudioCodecType[AudioCodecType.AACLC.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.byt.eng.typ.AudioCodecType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$AudioCodecType[AudioCodecType.AACHEV1.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.byt.eng.typ.AudioCodecType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$AudioCodecType[AudioCodecType.AACHEV2.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.byt.eng.typ.AudioCodecType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$AudioCodecType[AudioCodecType.AACLCADTS.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.byt.eng.typ.AudioCodecType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static AudioCodecType fromId(int i) {
        for (AudioCodecType audioCodecType : values()) {
            if (audioCodecType.value() == i) {
                return audioCodecType;
            }
        }
        return null;
    }

    AudioCodecType(int i) {
        this.value = i;
    }
}
