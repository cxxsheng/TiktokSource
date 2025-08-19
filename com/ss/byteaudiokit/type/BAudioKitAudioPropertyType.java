package com.ss.byteaudiokit.type;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes48.dex */
public enum BAudioKitAudioPropertyType {
    NULL(0),
    BOOL(1),
    INT(2),
    UINT32(3),
    INT64(4),
    FLOAT(5),
    DOUBLE(6),
    POINTER(7),
    CSTRING(8);

    public final int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$ss$byteaudiokit$type$BAudioKitAudioPropertyType[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return "other types";
                }
                return "null";
            }
            return "cstring";
        }
        return "bool";
    }

    /* renamed from: com.ss.byteaudiokit.type.BAudioKitAudioPropertyType$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$byteaudiokit$type$BAudioKitAudioPropertyType;

        static {
            int[] iArr = new int[BAudioKitAudioPropertyType.values().length];
            $SwitchMap$com$ss$byteaudiokit$type$BAudioKitAudioPropertyType = iArr;
            try {
                iArr[BAudioKitAudioPropertyType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byteaudiokit.typ.BAudioKitAudioPropertyType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$byteaudiokit$type$BAudioKitAudioPropertyType[BAudioKitAudioPropertyType.CSTRING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byteaudiokit.typ.BAudioKitAudioPropertyType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$byteaudiokit$type$BAudioKitAudioPropertyType[BAudioKitAudioPropertyType.NULL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byteaudiokit.typ.BAudioKitAudioPropertyType$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static BAudioKitAudioPropertyType fromId(int i) {
        for (BAudioKitAudioPropertyType bAudioKitAudioPropertyType : values()) {
            if (bAudioKitAudioPropertyType.value() == i) {
                return bAudioKitAudioPropertyType;
            }
        }
        return NULL;
    }

    BAudioKitAudioPropertyType(int i) {
        this.value = i;
    }
}
