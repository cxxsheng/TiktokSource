package com.bytedance.android.livesdk.livecommerce.iron.category.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class NativeCategoryId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NativeCategoryId[] $VALUES;
    public static final NativeCategoryId JUST_SEARCH_TAB_ID;
    public final String id = "-100";

    public static EnumEntries<NativeCategoryId> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public static NativeCategoryId[] values() {
        return (NativeCategoryId[]) $VALUES.clone();
    }

    static {
        NativeCategoryId nativeCategoryId = new NativeCategoryId();
        JUST_SEARCH_TAB_ID = nativeCategoryId;
        NativeCategoryId[] nativeCategoryIdArr = {nativeCategoryId};
        $VALUES = nativeCategoryIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nativeCategoryIdArr);
    }

    public static NativeCategoryId valueOf(String str) {
        return (NativeCategoryId) Enum.valueOf(NativeCategoryId.class, str);
    }
}
