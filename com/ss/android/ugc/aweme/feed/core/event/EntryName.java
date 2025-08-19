package com.ss.android.ugc.aweme.feed.core.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class EntryName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntryName[] $VALUES;
    public static final EntryName Anchor;
    public final String value = "anchor";

    public static EnumEntries<EntryName> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static EntryName[] values() {
        return (EntryName[]) $VALUES.clone();
    }

    static {
        EntryName entryName = new EntryName();
        Anchor = entryName;
        EntryName[] entryNameArr = {entryName};
        $VALUES = entryNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entryNameArr);
    }

    public static EntryName valueOf(String str) {
        return (EntryName) Enum.valueOf(EntryName.class, str);
    }
}
