package io.github.alexzhirkevich.compottie.internal.animation.expressions;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class NumberFormat {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NumberFormat[] $VALUES;
    public static final NumberFormat Bin;
    public static final NumberFormat Dec;
    public static final NumberFormat Hex;
    public static final NumberFormat Oct;
    public final String alphabet;
    public final Character prefix;
    public final int radix;

    public static EnumEntries<NumberFormat> getEntries() {
        return $ENTRIES;
    }

    public final String getAlphabet() {
        return this.alphabet;
    }

    public final Character getPrefix() {
        return this.prefix;
    }

    public final int getRadix() {
        return this.radix;
    }

    public static NumberFormat[] values() {
        return (NumberFormat[]) $VALUES.clone();
    }

    static {
        NumberFormat numberFormat = new NumberFormat("Dec", 0, 10, ".0123456789", null);
        Dec = numberFormat;
        NumberFormat numberFormat2 = new NumberFormat("Hex", 1, 16, "0123456789abcdef", 'x');
        Hex = numberFormat2;
        NumberFormat numberFormat3 = new NumberFormat("Oct", 2, 8, "01234567", 'o');
        Oct = numberFormat3;
        NumberFormat numberFormat4 = new NumberFormat("Bin", 3, 2, "01", 'b');
        Bin = numberFormat4;
        NumberFormat[] numberFormatArr = {numberFormat, numberFormat2, numberFormat3, numberFormat4};
        $VALUES = numberFormatArr;
        $ENTRIES = EnumEntriesKt.enumEntries(numberFormatArr);
    }

    public static NumberFormat valueOf(String str) {
        return (NumberFormat) Enum.valueOf(NumberFormat.class, str);
    }

    public NumberFormat(String str, int i, int i2, String str2, Character ch) {
        this.radix = i2;
        this.alphabet = str2;
        this.prefix = ch;
    }
}
