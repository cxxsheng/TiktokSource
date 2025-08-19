package com.ss.android.ugc.aweme.usercenter.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class NotesType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NotesType[] $VALUES;
    public static final NotesType TYPE_AUDIO;
    public static final NotesType TYPE_STORY_TEXT;
    public static final NotesType TYPE_TEXT;
    public final int value;

    public static EnumEntries<NotesType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NotesType[] values() {
        return (NotesType[]) $VALUES.clone();
    }

    static {
        NotesType notesType = new NotesType("TYPE_TEXT", 0, 0);
        TYPE_TEXT = notesType;
        NotesType notesType2 = new NotesType("TYPE_AUDIO", 1, 1);
        TYPE_AUDIO = notesType2;
        NotesType notesType3 = new NotesType("TYPE_STORY_TEXT", 2, 2);
        TYPE_STORY_TEXT = notesType3;
        NotesType[] notesTypeArr = {notesType, notesType2, notesType3};
        $VALUES = notesTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(notesTypeArr);
    }

    public static NotesType valueOf(String str) {
        return (NotesType) Enum.valueOf(NotesType.class, str);
    }

    public NotesType(String str, int i, int i2) {
        this.value = i2;
    }
}
