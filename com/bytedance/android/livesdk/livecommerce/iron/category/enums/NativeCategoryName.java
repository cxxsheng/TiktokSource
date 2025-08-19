package com.bytedance.android.livesdk.livecommerce.iron.category.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class NativeCategoryName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NativeCategoryName[] $VALUES;
    public static final NativeCategoryName JUST_SEARCH_TAB_NAME;
    public final String nameStr = "刚刚搜过";

    public static EnumEntries<NativeCategoryName> getEntries() {
        return $ENTRIES;
    }

    public final String getNameStr() {
        return this.nameStr;
    }

    public static NativeCategoryName[] values() {
        return (NativeCategoryName[]) $VALUES.clone();
    }

    static {
        NativeCategoryName nativeCategoryName = new NativeCategoryName();
        JUST_SEARCH_TAB_NAME = nativeCategoryName;
        NativeCategoryName[] nativeCategoryNameArr = {nativeCategoryName};
        $VALUES = nativeCategoryNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nativeCategoryNameArr);
    }

    public static NativeCategoryName valueOf(String str) {
        return (NativeCategoryName) Enum.valueOf(NativeCategoryName.class, str);
    }
}
