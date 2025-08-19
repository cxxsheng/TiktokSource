package com.ss.bytertc.engine.type;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes8.dex */
public enum AudioVADType {
    NO_SPEECH(0),
    SPEECH(1);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$type$AudioVADType[ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "valid";
            }
            return "kAudioVADTypeSpeech";
        }
        return "kAudioVADTypeNoSpeech";
    }

    /* renamed from: com.ss.bytertc.engine.type.AudioVADType$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$type$AudioVADType;

        static {
            int[] iArr = new int[AudioVADType.values().length];
            $SwitchMap$com$ss$bytertc$engine$type$AudioVADType = iArr;
            try {
                iArr[AudioVADType.NO_SPEECH.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.typ.AudioVADType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$AudioVADType[AudioVADType.SPEECH.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.typ.AudioVADType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static AudioVADType fromId(int i) {
        for (AudioVADType audioVADType : values()) {
            if (audioVADType.value() == i) {
                return audioVADType;
            }
        }
        return null;
    }

    AudioVADType(int i) {
        this.value = i;
    }
}
