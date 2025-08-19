package com.edu.onetex.latex.graphic;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'BoldItalic' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes43.dex */
public final class FontStyle {
    public static final /* synthetic */ FontStyle[] $VALUES;
    public static final FontStyle Bold;
    public static final FontStyle BoldItalic;
    public static final FontStyle Italic;
    public static final FontStyle Regular;
    public final int value;

    public static FontStyle valueOf(String str) {
        return (FontStyle) Enum.valueOf(FontStyle.class, str);
    }

    public static FontStyle[] values() {
        return (FontStyle[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }

    static {
        FontStyle fontStyle = new FontStyle("Regular", 0, 0);
        Regular = fontStyle;
        FontStyle fontStyle2 = new FontStyle("Bold", 1, 2);
        Bold = fontStyle2;
        FontStyle fontStyle3 = new FontStyle("Italic", 2, 4);
        Italic = fontStyle3;
        FontStyle fontStyle4 = new FontStyle("BoldItalic", 3, fontStyle2.value | fontStyle3.value);
        BoldItalic = fontStyle4;
        $VALUES = new FontStyle[]{fontStyle, fontStyle2, fontStyle3, fontStyle4};
    }

    public FontStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
