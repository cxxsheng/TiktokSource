package com.ss.byteaudiokit.type;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes30.dex */
public enum BAudioKitAudioAEDStateType {
    NO_MUSIC(0),
    MUSIC(1);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$ss$byteaudiokit$type$BAudioKitAudioAEDStateType[ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "";
            }
            return "kAudioAEDTypeMusic";
        }
        return "kAudioAEDTypeNoMusic";
    }

    /* renamed from: com.ss.byteaudiokit.type.BAudioKitAudioAEDStateType$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$byteaudiokit$type$BAudioKitAudioAEDStateType;

        static {
            int[] iArr = new int[BAudioKitAudioAEDStateType.values().length];
            $SwitchMap$com$ss$byteaudiokit$type$BAudioKitAudioAEDStateType = iArr;
            try {
                iArr[BAudioKitAudioAEDStateType.NO_MUSIC.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byteaudiokit.typ.BAudioKitAudioAEDStateType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$byteaudiokit$type$BAudioKitAudioAEDStateType[BAudioKitAudioAEDStateType.MUSIC.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byteaudiokit.typ.BAudioKitAudioAEDStateType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static BAudioKitAudioAEDStateType fromId(int i) {
        for (BAudioKitAudioAEDStateType bAudioKitAudioAEDStateType : values()) {
            if (bAudioKitAudioAEDStateType.value() == i) {
                return bAudioKitAudioAEDStateType;
            }
        }
        return null;
    }

    BAudioKitAudioAEDStateType(int i) {
        this.value = i;
    }
}
