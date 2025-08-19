package com.bytedance.salamander.endlive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class TitleStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TitleStatus[] $VALUES;
    public static final TitleStatus Animation;
    public static final TitleStatus CountDownTitle;
    public static final TitleStatus Title;
    public final long value;

    public static EnumEntries<TitleStatus> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static TitleStatus[] values() {
        return (TitleStatus[]) $VALUES.clone();
    }

    static {
        TitleStatus titleStatus = new TitleStatus("Title", 0, 0L);
        Title = titleStatus;
        TitleStatus titleStatus2 = new TitleStatus("Animation", 1, 1L);
        Animation = titleStatus2;
        TitleStatus titleStatus3 = new TitleStatus("CountDownTitle", 2, 2L);
        CountDownTitle = titleStatus3;
        TitleStatus[] titleStatusArr = {titleStatus, titleStatus2, titleStatus3};
        $VALUES = titleStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(titleStatusArr);
    }

    public static TitleStatus valueOf(String str) {
        return (TitleStatus) Enum.valueOf(TitleStatus.class, str);
    }

    public TitleStatus(String str, int i, long j) {
        this.value = j;
    }
}
