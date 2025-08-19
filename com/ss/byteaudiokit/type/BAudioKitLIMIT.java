package com.ss.byteaudiokit.type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'ASM_HANDLE_ID_MAX' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class BAudioKitLIMIT {
    public static final /* synthetic */ BAudioKitLIMIT[] $VALUES;
    public static final BAudioKitLIMIT ADM_HANDLE_ID_INVALID;
    public static final BAudioKitLIMIT ADM_HANDLE_ID_MAX;
    public static final BAudioKitLIMIT ASM_HANDLE_ID_INVALID;
    public static final BAudioKitLIMIT ASM_HANDLE_ID_MAX;
    public static final BAudioKitLIMIT DEVICE_VOLUME_MAX;
    public static final BAudioKitLIMIT FILE_PATH_LENGTH_MAX;
    public static final BAudioKitLIMIT LIB_NAME_LENGTH_MAX;
    public static final BAudioKitLIMIT PROCESSOR_NAME_LENGTH_MAX;
    public static final BAudioKitLIMIT PROCESSOR_UUID_LENGTH_MAX;
    public static final BAudioKitLIMIT PROCESSOR_VENDOR_LENGTH_MAX;
    public static final BAudioKitLIMIT STREAM_HANDLE_ID_INVALID;
    public static final BAudioKitLIMIT STREAM_HANDLE_ID_MAX;
    public static final BAudioKitLIMIT STREAM_VOLUME_MAX;
    public final int value;

    public int value() {
        return this.value;
    }

    public static BAudioKitLIMIT[] values() {
        return (BAudioKitLIMIT[]) $VALUES.clone();
    }

    static {
        BAudioKitLIMIT bAudioKitLIMIT = new BAudioKitLIMIT("ADM_HANDLE_ID_MAX", 0, 16);
        ADM_HANDLE_ID_MAX = bAudioKitLIMIT;
        BAudioKitLIMIT bAudioKitLIMIT2 = new BAudioKitLIMIT("ASM_HANDLE_ID_MAX", 1, bAudioKitLIMIT.value());
        ASM_HANDLE_ID_MAX = bAudioKitLIMIT2;
        BAudioKitLIMIT bAudioKitLIMIT3 = new BAudioKitLIMIT("ADM_HANDLE_ID_INVALID", 2, bAudioKitLIMIT.value() + 1);
        ADM_HANDLE_ID_INVALID = bAudioKitLIMIT3;
        BAudioKitLIMIT bAudioKitLIMIT4 = new BAudioKitLIMIT("ASM_HANDLE_ID_INVALID", 3, bAudioKitLIMIT2.value() + 1);
        ASM_HANDLE_ID_INVALID = bAudioKitLIMIT4;
        BAudioKitLIMIT bAudioKitLIMIT5 = new BAudioKitLIMIT("PROCESSOR_NAME_LENGTH_MAX", 4, 64);
        PROCESSOR_NAME_LENGTH_MAX = bAudioKitLIMIT5;
        BAudioKitLIMIT bAudioKitLIMIT6 = new BAudioKitLIMIT("PROCESSOR_VENDOR_LENGTH_MAX", 5, 64);
        PROCESSOR_VENDOR_LENGTH_MAX = bAudioKitLIMIT6;
        BAudioKitLIMIT bAudioKitLIMIT7 = new BAudioKitLIMIT("PROCESSOR_UUID_LENGTH_MAX", 6, 64);
        PROCESSOR_UUID_LENGTH_MAX = bAudioKitLIMIT7;
        BAudioKitLIMIT bAudioKitLIMIT8 = new BAudioKitLIMIT("FILE_PATH_LENGTH_MAX", 7, 128);
        FILE_PATH_LENGTH_MAX = bAudioKitLIMIT8;
        BAudioKitLIMIT bAudioKitLIMIT9 = new BAudioKitLIMIT("DEVICE_VOLUME_MAX", 8, 256);
        DEVICE_VOLUME_MAX = bAudioKitLIMIT9;
        BAudioKitLIMIT bAudioKitLIMIT10 = new BAudioKitLIMIT("STREAM_VOLUME_MAX", 9, bAudioKitLIMIT9.value());
        STREAM_VOLUME_MAX = bAudioKitLIMIT10;
        BAudioKitLIMIT bAudioKitLIMIT11 = new BAudioKitLIMIT("LIB_NAME_LENGTH_MAX", 10, 256);
        LIB_NAME_LENGTH_MAX = bAudioKitLIMIT11;
        BAudioKitLIMIT bAudioKitLIMIT12 = new BAudioKitLIMIT("STREAM_HANDLE_ID_MAX", 11, 16000);
        STREAM_HANDLE_ID_MAX = bAudioKitLIMIT12;
        BAudioKitLIMIT bAudioKitLIMIT13 = new BAudioKitLIMIT("STREAM_HANDLE_ID_INVALID", 12, bAudioKitLIMIT12.value() + 1);
        STREAM_HANDLE_ID_INVALID = bAudioKitLIMIT13;
        $VALUES = new BAudioKitLIMIT[]{bAudioKitLIMIT, bAudioKitLIMIT2, bAudioKitLIMIT3, bAudioKitLIMIT4, bAudioKitLIMIT5, bAudioKitLIMIT6, bAudioKitLIMIT7, bAudioKitLIMIT8, bAudioKitLIMIT9, bAudioKitLIMIT10, bAudioKitLIMIT11, bAudioKitLIMIT12, bAudioKitLIMIT13};
    }

    public static BAudioKitLIMIT valueOf(String str) {
        return (BAudioKitLIMIT) Enum.valueOf(BAudioKitLIMIT.class, str);
    }

    public BAudioKitLIMIT(String str, int i, int i2) {
        this.value = i2;
    }
}
