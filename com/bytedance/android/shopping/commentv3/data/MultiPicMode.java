package com.bytedance.android.shopping.commentv3.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MultiPicMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiPicMode[] $VALUES;
    public static final MultiPicMode LIST;
    public static final MultiPicMode PIC;
    public final int mode;

    public static EnumEntries<MultiPicMode> getEntries() {
        return $ENTRIES;
    }

    public final int getMode() {
        return this.mode;
    }

    public static MultiPicMode[] values() {
        return (MultiPicMode[]) $VALUES.clone();
    }

    static {
        MultiPicMode multiPicMode = new MultiPicMode("LIST", 0, 0);
        LIST = multiPicMode;
        MultiPicMode multiPicMode2 = new MultiPicMode("PIC", 1, 1);
        PIC = multiPicMode2;
        MultiPicMode[] multiPicModeArr = {multiPicMode, multiPicMode2};
        $VALUES = multiPicModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiPicModeArr);
    }

    public static MultiPicMode valueOf(String str) {
        return (MultiPicMode) Enum.valueOf(MultiPicMode.class, str);
    }

    public MultiPicMode(String str, int i, int i2) {
        this.mode = i2;
    }
}
