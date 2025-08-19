package com.ss.android.ugc.aweme.shortvideo.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AdvancedSettingsEntry {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AdvancedSettingsEntry[] $VALUES;
    public static final AdvancedSettingsEntry EditPage;
    public static final AdvancedSettingsEntry Others;
    public static final AdvancedSettingsEntry PublishPage;
    public final String entry;

    public static EnumEntries<AdvancedSettingsEntry> getEntries() {
        return $ENTRIES;
    }

    public final String getEntry() {
        return this.entry;
    }

    public static AdvancedSettingsEntry[] values() {
        return (AdvancedSettingsEntry[]) $VALUES.clone();
    }

    static {
        AdvancedSettingsEntry advancedSettingsEntry = new AdvancedSettingsEntry("EditPage", 0, "video_edit_page");
        EditPage = advancedSettingsEntry;
        AdvancedSettingsEntry advancedSettingsEntry2 = new AdvancedSettingsEntry("PublishPage", 1, "video_post_page");
        PublishPage = advancedSettingsEntry2;
        AdvancedSettingsEntry advancedSettingsEntry3 = new AdvancedSettingsEntry("Others", 2, "others");
        Others = advancedSettingsEntry3;
        AdvancedSettingsEntry[] advancedSettingsEntryArr = {advancedSettingsEntry, advancedSettingsEntry2, advancedSettingsEntry3};
        $VALUES = advancedSettingsEntryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(advancedSettingsEntryArr);
    }

    public static AdvancedSettingsEntry valueOf(String str) {
        return (AdvancedSettingsEntry) Enum.valueOf(AdvancedSettingsEntry.class, str);
    }

    public AdvancedSettingsEntry(String str, int i, String str2) {
        this.entry = str2;
    }
}
