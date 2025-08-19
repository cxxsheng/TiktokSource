package com.example.ug.explore.api.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class FakeIconType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FakeIconType[] $VALUES;
    public static final FakeIconType FRIEND;
    public final String type = "friend";

    public static EnumEntries<FakeIconType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static FakeIconType[] values() {
        return (FakeIconType[]) $VALUES.clone();
    }

    static {
        FakeIconType fakeIconType = new FakeIconType();
        FRIEND = fakeIconType;
        FakeIconType[] fakeIconTypeArr = {fakeIconType};
        $VALUES = fakeIconTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fakeIconTypeArr);
    }

    public static FakeIconType valueOf(String str) {
        return (FakeIconType) Enum.valueOf(FakeIconType.class, str);
    }
}
