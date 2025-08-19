package com.bytedance.ies.ugc.aweme.photos.extend;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PhotoEntrancePriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PhotoEntrancePriority[] $VALUES;
    public static final PhotoEntrancePriority DEFAULT;
    public static final PhotoEntrancePriority GOOD_EVALUATE;
    public static final PhotoEntrancePriority NORMAL;
    public static final PhotoEntrancePriority PRODUCT;
    public final int value;

    public static EnumEntries<PhotoEntrancePriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PhotoEntrancePriority[] values() {
        return (PhotoEntrancePriority[]) $VALUES.clone();
    }

    static {
        PhotoEntrancePriority photoEntrancePriority = new PhotoEntrancePriority("DEFAULT", 0, 0);
        DEFAULT = photoEntrancePriority;
        PhotoEntrancePriority photoEntrancePriority2 = new PhotoEntrancePriority("GOOD_EVALUATE", 1, 100);
        GOOD_EVALUATE = photoEntrancePriority2;
        PhotoEntrancePriority photoEntrancePriority3 = new PhotoEntrancePriority("PRODUCT", 2, 300);
        PRODUCT = photoEntrancePriority3;
        PhotoEntrancePriority photoEntrancePriority4 = new PhotoEntrancePriority("NORMAL", 3, 1000);
        NORMAL = photoEntrancePriority4;
        PhotoEntrancePriority[] photoEntrancePriorityArr = {photoEntrancePriority, photoEntrancePriority2, photoEntrancePriority3, photoEntrancePriority4};
        $VALUES = photoEntrancePriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(photoEntrancePriorityArr);
    }

    public static PhotoEntrancePriority valueOf(String str) {
        return (PhotoEntrancePriority) Enum.valueOf(PhotoEntrancePriority.class, str);
    }

    public PhotoEntrancePriority(String str, int i, int i2) {
        this.value = i2;
    }
}
