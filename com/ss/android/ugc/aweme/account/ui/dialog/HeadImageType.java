package com.ss.android.ugc.aweme.account.ui.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class HeadImageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HeadImageType[] $VALUES;
    public static final HeadImageType OPAQUE;
    public static final HeadImageType TRANSPARENT;
    public final String type;

    public static EnumEntries<HeadImageType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static HeadImageType[] values() {
        return (HeadImageType[]) $VALUES.clone();
    }

    static {
        HeadImageType headImageType = new HeadImageType("TRANSPARENT", 0, "transparent");
        TRANSPARENT = headImageType;
        HeadImageType headImageType2 = new HeadImageType("OPAQUE", 1, "opaque");
        OPAQUE = headImageType2;
        HeadImageType[] headImageTypeArr = {headImageType, headImageType2};
        $VALUES = headImageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(headImageTypeArr);
    }

    public static HeadImageType valueOf(String str) {
        return (HeadImageType) Enum.valueOf(HeadImageType.class, str);
    }

    public HeadImageType(String str, int i, String str2) {
        this.type = str2;
    }
}
