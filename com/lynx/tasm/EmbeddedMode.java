package com.lynx.tasm;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EMBEDDED_MODE_ALL' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes42.dex */
public final class EmbeddedMode {
    public static final /* synthetic */ EmbeddedMode[] $VALUES;
    public static final EmbeddedMode EMBEDDED_MODE_ALL;
    public static final EmbeddedMode EMBEDDED_MODE_BASE;
    public static final EmbeddedMode ENGINE_POOL;
    public static final EmbeddedMode UNSET;
    public final int mMode;

    public int mode() {
        return this.mMode;
    }

    public static EmbeddedMode[] values() {
        return (EmbeddedMode[]) $VALUES.clone();
    }

    static {
        EmbeddedMode embeddedMode = new EmbeddedMode("UNSET", 0, 0);
        UNSET = embeddedMode;
        EmbeddedMode embeddedMode2 = new EmbeddedMode("EMBEDDED_MODE_BASE", 1, 1);
        EMBEDDED_MODE_BASE = embeddedMode2;
        EmbeddedMode embeddedMode3 = new EmbeddedMode("ENGINE_POOL", 2, 2);
        ENGINE_POOL = embeddedMode3;
        EmbeddedMode embeddedMode4 = new EmbeddedMode("EMBEDDED_MODE_ALL", 3, embeddedMode2.mode() | embeddedMode3.mode());
        EMBEDDED_MODE_ALL = embeddedMode4;
        $VALUES = new EmbeddedMode[]{embeddedMode, embeddedMode2, embeddedMode3, embeddedMode4};
    }

    public static EmbeddedMode valueOf(String str) {
        return (EmbeddedMode) Enum.valueOf(EmbeddedMode.class, str);
    }

    public EmbeddedMode(String str, int i, int i2) {
        this.mMode = i2;
    }
}
