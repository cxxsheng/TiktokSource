package com.ss.byteaudiokit.type;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes8.dex */
public enum BAudioKitAudioVADStateType {
    NO_SPEECH(0),
    SPEECH(1);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$ss$byteaudiokit$type$BAudioKitAudioVADStateType[ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "valid";
            }
            return "kAudioVADTypeSpeech";
        }
        return "kAudioVADTypeNoSpeech";
    }

    /* renamed from: com.ss.byteaudiokit.type.BAudioKitAudioVADStateType$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$byteaudiokit$type$BAudioKitAudioVADStateType;

        static {
            int[] iArr = new int[BAudioKitAudioVADStateType.values().length];
            $SwitchMap$com$ss$byteaudiokit$type$BAudioKitAudioVADStateType = iArr;
            try {
                iArr[BAudioKitAudioVADStateType.NO_SPEECH.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byteaudiokit.typ.BAudioKitAudioVADStateType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$byteaudiokit$type$BAudioKitAudioVADStateType[BAudioKitAudioVADStateType.SPEECH.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byteaudiokit.typ.BAudioKitAudioVADStateType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static BAudioKitAudioVADStateType fromId(int i) {
        for (BAudioKitAudioVADStateType bAudioKitAudioVADStateType : values()) {
            if (bAudioKitAudioVADStateType.value() == i) {
                return bAudioKitAudioVADStateType;
            }
        }
        return null;
    }

    BAudioKitAudioVADStateType(int i) {
        this.value = i;
    }
}
