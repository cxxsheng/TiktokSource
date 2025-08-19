package com.bytedance.android.livesdk.livecommerce.iron.category.enums;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class NativeCategoryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NativeCategoryType[] $VALUES;
    public static final NativeCategoryType JUST_SEARCH_TAB_TYPE;
    public final String type = GeckoXAdapter.INVALID_BUCKET_ID;

    public static EnumEntries<NativeCategoryType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static NativeCategoryType[] values() {
        return (NativeCategoryType[]) $VALUES.clone();
    }

    static {
        NativeCategoryType nativeCategoryType = new NativeCategoryType();
        JUST_SEARCH_TAB_TYPE = nativeCategoryType;
        NativeCategoryType[] nativeCategoryTypeArr = {nativeCategoryType};
        $VALUES = nativeCategoryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nativeCategoryTypeArr);
    }

    public static NativeCategoryType valueOf(String str) {
        return (NativeCategoryType) Enum.valueOf(NativeCategoryType.class, str);
    }
}
