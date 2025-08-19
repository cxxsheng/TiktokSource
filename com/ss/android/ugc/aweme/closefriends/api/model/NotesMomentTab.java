package com.ss.android.ugc.aweme.closefriends.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class NotesMomentTab {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NotesMomentTab[] $VALUES;
    public static final NotesMomentTab AUDIO;
    public static final NotesMomentTab TEXT;
    public final int flag;
    public final String tag;

    public static EnumEntries<NotesMomentTab> getEntries() {
        return $ENTRIES;
    }

    public final int getFlag() {
        return this.flag;
    }

    public final String getTag() {
        return this.tag;
    }

    public static NotesMomentTab[] values() {
        return (NotesMomentTab[]) $VALUES.clone();
    }

    static {
        NotesMomentTab notesMomentTab = new NotesMomentTab("TEXT", 0, 0, "text");
        TEXT = notesMomentTab;
        NotesMomentTab notesMomentTab2 = new NotesMomentTab("AUDIO", 1, 1, "voice");
        AUDIO = notesMomentTab2;
        NotesMomentTab[] notesMomentTabArr = {notesMomentTab, notesMomentTab2};
        $VALUES = notesMomentTabArr;
        $ENTRIES = EnumEntriesKt.enumEntries(notesMomentTabArr);
    }

    public static NotesMomentTab valueOf(String str) {
        return (NotesMomentTab) Enum.valueOf(NotesMomentTab.class, str);
    }

    public NotesMomentTab(String str, int i, int i2, String str2) {
        this.flag = i2;
        this.tag = str2;
    }
}
