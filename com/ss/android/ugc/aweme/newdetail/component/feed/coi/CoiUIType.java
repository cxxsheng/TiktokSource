package com.ss.android.ugc.aweme.newdetail.component.feed.coi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CoiUIType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoiUIType[] $VALUES;
    public static final CoiUIType ICON;
    public static final CoiUIType RANK;
    public static final CoiUIType TEXT;
    public final String type;

    public static EnumEntries<CoiUIType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static CoiUIType[] values() {
        return (CoiUIType[]) $VALUES.clone();
    }

    static {
        CoiUIType coiUIType = new CoiUIType("TEXT", 0, "text");
        TEXT = coiUIType;
        CoiUIType coiUIType2 = new CoiUIType("ICON", 1, "icon");
        ICON = coiUIType2;
        CoiUIType coiUIType3 = new CoiUIType("RANK", 2, "rank");
        RANK = coiUIType3;
        CoiUIType[] coiUITypeArr = {coiUIType, coiUIType2, coiUIType3};
        $VALUES = coiUITypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coiUITypeArr);
    }

    public static CoiUIType valueOf(String str) {
        return (CoiUIType) Enum.valueOf(CoiUIType.class, str);
    }

    public CoiUIType(String str, int i, String str2) {
        this.type = str2;
    }
}
