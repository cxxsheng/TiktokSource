package com.ss.android.ugc.aweme.c2page.common.c2_image.scheduler;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class C2ImagePriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2ImagePriority[] $VALUES;
    public static final C2ImagePriority IMMEDIATE_AVATAR;
    public static final C2ImagePriority IMMEDIATE_COVER;
    public static final C2ImagePriority INNER_RES;
    public final int value;

    public static EnumEntries<C2ImagePriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static C2ImagePriority[] values() {
        return (C2ImagePriority[]) $VALUES.clone();
    }

    static {
        C2ImagePriority c2ImagePriority = new C2ImagePriority("IMMEDIATE_COVER", 0, 100);
        IMMEDIATE_COVER = c2ImagePriority;
        C2ImagePriority c2ImagePriority2 = new C2ImagePriority("IMMEDIATE_AVATAR", 1, 90);
        IMMEDIATE_AVATAR = c2ImagePriority2;
        C2ImagePriority c2ImagePriority3 = new C2ImagePriority("INNER_RES", 2, 80);
        INNER_RES = c2ImagePriority3;
        C2ImagePriority[] c2ImagePriorityArr = {c2ImagePriority, c2ImagePriority2, c2ImagePriority3};
        $VALUES = c2ImagePriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2ImagePriorityArr);
    }

    public static C2ImagePriority valueOf(String str) {
        return (C2ImagePriority) Enum.valueOf(C2ImagePriority.class, str);
    }

    public C2ImagePriority(String str, int i, int i2) {
        this.value = i2;
    }
}
