package com.ss.android.ugc.aweme.innerpush.api.request;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class InnerPushPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InnerPushPriority[] $VALUES;
    public final int value;
    public static final InnerPushPriority PriorityMin = new InnerPushPriority("PriorityMin", 0, 10);
    public static final InnerPushPriority Priority20 = new InnerPushPriority("Priority20", 1, 20);
    public static final InnerPushPriority Priority30 = new InnerPushPriority("Priority30", 2, 30);
    public static final InnerPushPriority Priority40 = new InnerPushPriority("Priority40", 3, 40);
    public static final InnerPushPriority Priority50 = new InnerPushPriority("Priority50", 4, 50);
    public static final InnerPushPriority Priority60 = new InnerPushPriority("Priority60", 5, 60);
    public static final InnerPushPriority Priority70 = new InnerPushPriority("Priority70", 6, 70);
    public static final InnerPushPriority Priority80 = new InnerPushPriority("Priority80", 7, 80);
    public static final InnerPushPriority Priority90 = new InnerPushPriority("Priority90", 8, 90);
    public static final InnerPushPriority PriorityMax = new InnerPushPriority("PriorityMax", 9, 100);

    public static final /* synthetic */ InnerPushPriority[] $values() {
        return new InnerPushPriority[]{PriorityMin, Priority20, Priority30, Priority40, Priority50, Priority60, Priority70, Priority80, Priority90, PriorityMax};
    }

    public static EnumEntries<InnerPushPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static InnerPushPriority[] values() {
        return (InnerPushPriority[]) $VALUES.clone();
    }

    static {
        InnerPushPriority[] innerPushPriorityArr$values = $values();
        $VALUES = innerPushPriorityArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(innerPushPriorityArr$values);
    }

    public static InnerPushPriority valueOf(String str) {
        return (InnerPushPriority) Enum.valueOf(InnerPushPriority.class, str);
    }

    public InnerPushPriority(String str, int i, int i2) {
        this.value = i2;
    }
}
