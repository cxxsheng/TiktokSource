package com.bytedance.ies.nlemedia;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'VE_MESSAGE_TYPE_EDITOR_AND_COMPILE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes10.dex */
public final class NLEMessageType {
    public static final /* synthetic */ NLEMessageType[] $VALUES;
    public static final NLEMessageType VE_MESSAGE_TYPE_COMPILE;
    public static final NLEMessageType VE_MESSAGE_TYPE_EDITOR;
    public static final NLEMessageType VE_MESSAGE_TYPE_EDITOR_AND_COMPILE;
    public static final NLEMessageType VE_MESSAGE_TYPE_EDITOR_AND_GET_FRAMES;
    public static final NLEMessageType VE_MESSAGE_TYPE_GET_FRAMES;
    public static final NLEMessageType VE_MESSGAE_TYPE_ALL;
    public final int value;

    public static NLEMessageType valueOf(String str) {
        return (NLEMessageType) Enum.valueOf(NLEMessageType.class, str);
    }

    public static NLEMessageType[] values() {
        return (NLEMessageType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }

    static {
        NLEMessageType nLEMessageType = new NLEMessageType("VE_MESSGAE_TYPE_ALL", 0, 0);
        VE_MESSGAE_TYPE_ALL = nLEMessageType;
        NLEMessageType nLEMessageType2 = new NLEMessageType("VE_MESSAGE_TYPE_EDITOR", 1, 1);
        VE_MESSAGE_TYPE_EDITOR = nLEMessageType2;
        NLEMessageType nLEMessageType3 = new NLEMessageType("VE_MESSAGE_TYPE_COMPILE", 2, 2);
        VE_MESSAGE_TYPE_COMPILE = nLEMessageType3;
        NLEMessageType nLEMessageType4 = new NLEMessageType("VE_MESSAGE_TYPE_GET_FRAMES", 3, 4);
        VE_MESSAGE_TYPE_GET_FRAMES = nLEMessageType4;
        int i = nLEMessageType2.value;
        NLEMessageType nLEMessageType5 = new NLEMessageType("VE_MESSAGE_TYPE_EDITOR_AND_COMPILE", 4, nLEMessageType3.value | i);
        VE_MESSAGE_TYPE_EDITOR_AND_COMPILE = nLEMessageType5;
        NLEMessageType nLEMessageType6 = new NLEMessageType("VE_MESSAGE_TYPE_EDITOR_AND_GET_FRAMES", 5, i | nLEMessageType4.value);
        VE_MESSAGE_TYPE_EDITOR_AND_GET_FRAMES = nLEMessageType6;
        $VALUES = new NLEMessageType[]{nLEMessageType, nLEMessageType2, nLEMessageType3, nLEMessageType4, nLEMessageType5, nLEMessageType6};
    }

    public NLEMessageType(String str, int i, int i2) {
        this.value = i2;
    }
}
