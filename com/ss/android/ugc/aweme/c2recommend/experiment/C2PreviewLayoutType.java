package com.ss.android.ugc.aweme.c2recommend.experiment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class C2PreviewLayoutType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2PreviewLayoutType[] $VALUES;
    public static final C2PreviewLayoutType HORIZONTAL;
    public static final C2PreviewLayoutType VERTICAL;
    public static final C2PreviewLayoutType WINDOW;

    public static EnumEntries<C2PreviewLayoutType> getEntries() {
        return $ENTRIES;
    }

    public static C2PreviewLayoutType[] values() {
        return (C2PreviewLayoutType[]) $VALUES.clone();
    }

    static {
        C2PreviewLayoutType c2PreviewLayoutType = new C2PreviewLayoutType("HORIZONTAL", 0);
        HORIZONTAL = c2PreviewLayoutType;
        C2PreviewLayoutType c2PreviewLayoutType2 = new C2PreviewLayoutType("VERTICAL", 1);
        VERTICAL = c2PreviewLayoutType2;
        C2PreviewLayoutType c2PreviewLayoutType3 = new C2PreviewLayoutType("WINDOW", 2);
        WINDOW = c2PreviewLayoutType3;
        C2PreviewLayoutType[] c2PreviewLayoutTypeArr = {c2PreviewLayoutType, c2PreviewLayoutType2, c2PreviewLayoutType3};
        $VALUES = c2PreviewLayoutTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2PreviewLayoutTypeArr);
    }

    public static C2PreviewLayoutType valueOf(String str) {
        return (C2PreviewLayoutType) Enum.valueOf(C2PreviewLayoutType.class, str);
    }

    public C2PreviewLayoutType(String str, int i) {
    }
}
