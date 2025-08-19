package com.bytedance.android.livesdk.livecommerce.iron.category.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class NativeCategoryTabIndex {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NativeCategoryTabIndex[] $VALUES;
    public static final NativeCategoryTabIndex JUST_SEARCH_TAB_INDEX;
    public final int index = 1;

    public static EnumEntries<NativeCategoryTabIndex> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    public static NativeCategoryTabIndex[] values() {
        return (NativeCategoryTabIndex[]) $VALUES.clone();
    }

    static {
        NativeCategoryTabIndex nativeCategoryTabIndex = new NativeCategoryTabIndex();
        JUST_SEARCH_TAB_INDEX = nativeCategoryTabIndex;
        NativeCategoryTabIndex[] nativeCategoryTabIndexArr = {nativeCategoryTabIndex};
        $VALUES = nativeCategoryTabIndexArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nativeCategoryTabIndexArr);
    }

    public static NativeCategoryTabIndex valueOf(String str) {
        return (NativeCategoryTabIndex) Enum.valueOf(NativeCategoryTabIndex.class, str);
    }
}
