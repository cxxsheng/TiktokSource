package com.bytedance.android.shopping.commentv3.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SliceHeight {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SliceHeight[] $VALUES;
    public static final SliceHeight MATCH_PARENT;
    public static final SliceHeight NA_CUSTOM;
    public static final SliceHeight WRAP_CONTENT;
    public final int height;

    public static EnumEntries<SliceHeight> getEntries() {
        return $ENTRIES;
    }

    public final int getHeight() {
        return this.height;
    }

    public static SliceHeight[] values() {
        return (SliceHeight[]) $VALUES.clone();
    }

    static {
        SliceHeight sliceHeight = new SliceHeight("NA_CUSTOM", 0, -2);
        NA_CUSTOM = sliceHeight;
        SliceHeight sliceHeight2 = new SliceHeight("MATCH_PARENT", 1, -1);
        MATCH_PARENT = sliceHeight2;
        SliceHeight sliceHeight3 = new SliceHeight("WRAP_CONTENT", 2, 0);
        WRAP_CONTENT = sliceHeight3;
        SliceHeight[] sliceHeightArr = {sliceHeight, sliceHeight2, sliceHeight3};
        $VALUES = sliceHeightArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sliceHeightArr);
    }

    public static SliceHeight valueOf(String str) {
        return (SliceHeight) Enum.valueOf(SliceHeight.class, str);
    }

    public SliceHeight(String str, int i, int i2) {
        this.height = i2;
    }
}
