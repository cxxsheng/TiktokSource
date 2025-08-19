package com.ss.android.ugc.aweme.api.popview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class NativeDynamicPopViewStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NativeDynamicPopViewStyle[] $VALUES;
    public static final NativeDynamicPopViewStyle BOTTOM;
    public static final NativeDynamicPopViewStyle CENTER;
    public static final NativeDynamicPopViewStyle CENTER_ENHANCE;
    public final int value;

    public static EnumEntries<NativeDynamicPopViewStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NativeDynamicPopViewStyle[] values() {
        return (NativeDynamicPopViewStyle[]) $VALUES.clone();
    }

    static {
        NativeDynamicPopViewStyle nativeDynamicPopViewStyle = new NativeDynamicPopViewStyle("CENTER", 0, 0);
        CENTER = nativeDynamicPopViewStyle;
        NativeDynamicPopViewStyle nativeDynamicPopViewStyle2 = new NativeDynamicPopViewStyle("CENTER_ENHANCE", 1, 1);
        CENTER_ENHANCE = nativeDynamicPopViewStyle2;
        NativeDynamicPopViewStyle nativeDynamicPopViewStyle3 = new NativeDynamicPopViewStyle("BOTTOM", 2, 2);
        BOTTOM = nativeDynamicPopViewStyle3;
        NativeDynamicPopViewStyle[] nativeDynamicPopViewStyleArr = {nativeDynamicPopViewStyle, nativeDynamicPopViewStyle2, nativeDynamicPopViewStyle3};
        $VALUES = nativeDynamicPopViewStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nativeDynamicPopViewStyleArr);
    }

    public static NativeDynamicPopViewStyle valueOf(String str) {
        return (NativeDynamicPopViewStyle) Enum.valueOf(NativeDynamicPopViewStyle.class, str);
    }

    public NativeDynamicPopViewStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
