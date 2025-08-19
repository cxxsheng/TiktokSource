package com.ss.android.ugc.aweme.im.sdk.chat.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class ChapterStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChapterStatus[] $VALUES;
    public final int value;
    public static final ChapterStatus NO_SEE = new ChapterStatus("NO_SEE", 0, 0);
    public static final ChapterStatus VALID = new ChapterStatus("VALID", 1, 1);
    public static final ChapterStatus UPDATE_VALID = new ChapterStatus("UPDATE_VALID", 2, 2);
    public static final ChapterStatus UPDATE_INVALID = new ChapterStatus("UPDATE_INVALID", 3, 3);

    public static final /* synthetic */ ChapterStatus[] $values() {
        return new ChapterStatus[]{NO_SEE, VALID, UPDATE_VALID, UPDATE_INVALID};
    }

    public static EnumEntries<ChapterStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ChapterStatus[] values() {
        return (ChapterStatus[]) $VALUES.clone();
    }

    static {
        ChapterStatus[] chapterStatusArr$values = $values();
        $VALUES = chapterStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(chapterStatusArr$values);
    }

    public static ChapterStatus valueOf(String str) {
        return (ChapterStatus) Enum.valueOf(ChapterStatus.class, str);
    }

    public ChapterStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
