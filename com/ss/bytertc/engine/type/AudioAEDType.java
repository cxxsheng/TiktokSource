package com.ss.bytertc.engine.type;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes30.dex */
public enum AudioAEDType {
    NO_MUSIC(0),
    MUSIC(1);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$ss$bytertc$engine$type$AudioAEDType[ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "";
            }
            return "kAudioAEDTypeMusic";
        }
        return "kAudioAEDTypeNoMusic";
    }

    /* renamed from: com.ss.bytertc.engine.type.AudioAEDType$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$engine$type$AudioAEDType;

        static {
            int[] iArr = new int[AudioAEDType.values().length];
            $SwitchMap$com$ss$bytertc$engine$type$AudioAEDType = iArr;
            try {
                iArr[AudioAEDType.NO_MUSIC.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.typ.AudioAEDType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$engine$type$AudioAEDType[AudioAEDType.MUSIC.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.typ.AudioAEDType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static AudioAEDType fromId(int i) {
        for (AudioAEDType audioAEDType : values()) {
            if (audioAEDType.value() == i) {
                return audioAEDType;
            }
        }
        return null;
    }

    AudioAEDType(int i) {
        this.value = i;
    }
}
