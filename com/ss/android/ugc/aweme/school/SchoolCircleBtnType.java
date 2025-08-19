package com.ss.android.ugc.aweme.school;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SchoolCircleBtnType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SchoolCircleBtnType[] $VALUES;
    public static final SchoolCircleBtnType EDIT;
    public static final SchoolCircleBtnType PUBLISH;

    public static EnumEntries<SchoolCircleBtnType> getEntries() {
        return $ENTRIES;
    }

    public static SchoolCircleBtnType[] values() {
        return (SchoolCircleBtnType[]) $VALUES.clone();
    }

    static {
        SchoolCircleBtnType schoolCircleBtnType = new SchoolCircleBtnType("EDIT", 0);
        EDIT = schoolCircleBtnType;
        SchoolCircleBtnType schoolCircleBtnType2 = new SchoolCircleBtnType("PUBLISH", 1);
        PUBLISH = schoolCircleBtnType2;
        SchoolCircleBtnType[] schoolCircleBtnTypeArr = {schoolCircleBtnType, schoolCircleBtnType2};
        $VALUES = schoolCircleBtnTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(schoolCircleBtnTypeArr);
    }

    public static SchoolCircleBtnType valueOf(String str) {
        return (SchoolCircleBtnType) Enum.valueOf(SchoolCircleBtnType.class, str);
    }

    public SchoolCircleBtnType(String str, int i) {
    }
}
