package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C1388980m8j;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class FlashbackSubtype {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FlashbackSubtype[] $VALUES;
    public static final FlashbackSubtype ACTIVITY;
    public static final FlashbackSubtype ANNIVERSARY;
    public static final C1388980m8j Companion;
    public static final FlashbackSubtype FLASHBACK;
    public static final FlashbackSubtype LOCAL;
    public static final FlashbackSubtype MILESTONE;
    public static final FlashbackSubtype MONTH_RECALL;
    public static final FlashbackSubtype PROMOTE;
    public static final FlashbackSubtype RANDOM_DAY;
    public static final FlashbackSubtype SPECIFIC_MEMORY;
    public static final FlashbackSubtype THEME_STORY;
    public final int subtype;

    public static EnumEntries<FlashbackSubtype> getEntries() {
        return $ENTRIES;
    }

    public final int getSubtype() {
        return this.subtype;
    }

    public static FlashbackSubtype[] values() {
        return (FlashbackSubtype[]) $VALUES.clone();
    }

    static {
        FlashbackSubtype flashbackSubtype = new FlashbackSubtype("ACTIVITY", 0, 1);
        ACTIVITY = flashbackSubtype;
        FlashbackSubtype flashbackSubtype2 = new FlashbackSubtype("PROMOTE", 1, 2);
        PROMOTE = flashbackSubtype2;
        FlashbackSubtype flashbackSubtype3 = new FlashbackSubtype("FLASHBACK", 2, 3);
        FLASHBACK = flashbackSubtype3;
        FlashbackSubtype flashbackSubtype4 = new FlashbackSubtype("LOCAL", 3, 4);
        LOCAL = flashbackSubtype4;
        FlashbackSubtype flashbackSubtype5 = new FlashbackSubtype("MONTH_RECALL", 4, 5);
        MONTH_RECALL = flashbackSubtype5;
        FlashbackSubtype flashbackSubtype6 = new FlashbackSubtype("RANDOM_DAY", 5, 6);
        RANDOM_DAY = flashbackSubtype6;
        FlashbackSubtype flashbackSubtype7 = new FlashbackSubtype("SPECIFIC_MEMORY", 6, 7);
        SPECIFIC_MEMORY = flashbackSubtype7;
        FlashbackSubtype flashbackSubtype8 = new FlashbackSubtype("ANNIVERSARY", 7, 8);
        ANNIVERSARY = flashbackSubtype8;
        FlashbackSubtype flashbackSubtype9 = new FlashbackSubtype("MILESTONE", 8, 9);
        MILESTONE = flashbackSubtype9;
        FlashbackSubtype flashbackSubtype10 = new FlashbackSubtype("THEME_STORY", 9, 10);
        THEME_STORY = flashbackSubtype10;
        FlashbackSubtype[] flashbackSubtypeArr = {flashbackSubtype, flashbackSubtype2, flashbackSubtype3, flashbackSubtype4, flashbackSubtype5, flashbackSubtype6, flashbackSubtype7, flashbackSubtype8, flashbackSubtype9, flashbackSubtype10};
        $VALUES = flashbackSubtypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(flashbackSubtypeArr);
        Companion = new C1388980m8j();
    }

    public static FlashbackSubtype valueOf(String str) {
        return (FlashbackSubtype) Enum.valueOf(FlashbackSubtype.class, str);
    }

    public FlashbackSubtype(String str, int i, int i2) {
        this.subtype = i2;
    }
}
