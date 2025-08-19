package com.ss.android.ugc.aweme.feed.danmaku.blocking;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ModifyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ModifyType[] $VALUES;
    public static final ModifyType ADD;
    public static final ModifyType CHANGE;
    public static final ModifyType DELETE;

    public static EnumEntries<ModifyType> getEntries() {
        return $ENTRIES;
    }

    public static ModifyType[] values() {
        return (ModifyType[]) $VALUES.clone();
    }

    static {
        ModifyType modifyType = new ModifyType("ADD", 0);
        ADD = modifyType;
        ModifyType modifyType2 = new ModifyType("DELETE", 1);
        DELETE = modifyType2;
        ModifyType modifyType3 = new ModifyType("CHANGE", 2);
        CHANGE = modifyType3;
        ModifyType[] modifyTypeArr = {modifyType, modifyType2, modifyType3};
        $VALUES = modifyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(modifyTypeArr);
    }

    public static ModifyType valueOf(String str) {
        return (ModifyType) Enum.valueOf(ModifyType.class, str);
    }

    public ModifyType(String str, int i) {
    }
}
