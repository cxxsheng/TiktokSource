package com.bytedance.ies.ugc.aweme.classroom.course.video.note;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class NotePageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NotePageType[] $VALUES;
    public static final NotePageType AllNotePage;
    public static final NotePageType MyNotePage;
    public static final NotePageType NoteEditPage;
    public static final NotePageType OtherNotePage;
    public final int value;

    public static EnumEntries<NotePageType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NotePageType[] values() {
        return (NotePageType[]) $VALUES.clone();
    }

    static {
        NotePageType notePageType = new NotePageType("MyNotePage", 0, 0);
        MyNotePage = notePageType;
        NotePageType notePageType2 = new NotePageType("AllNotePage", 1, 1);
        AllNotePage = notePageType2;
        NotePageType notePageType3 = new NotePageType("OtherNotePage", 2, 2);
        OtherNotePage = notePageType3;
        NotePageType notePageType4 = new NotePageType("NoteEditPage", 3, 3);
        NoteEditPage = notePageType4;
        NotePageType[] notePageTypeArr = {notePageType, notePageType2, notePageType3, notePageType4};
        $VALUES = notePageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(notePageTypeArr);
    }

    public static NotePageType valueOf(String str) {
        return (NotePageType) Enum.valueOf(NotePageType.class, str);
    }

    public NotePageType(String str, int i, int i2) {
        this.value = i2;
    }
}
