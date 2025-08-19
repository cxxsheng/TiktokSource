package com.bytedance.android.livesdk.livecommerce.iron.category.enums;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class NativeCategoryUniqueIndex {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NativeCategoryUniqueIndex[] $VALUES;
    public static final NativeCategoryUniqueIndex JUST_SEARCH_TAB_UNIQUE_INDEX;
    public final String uniqueIndex;

    public static EnumEntries<NativeCategoryUniqueIndex> getEntries() {
        return $ENTRIES;
    }

    public final String getUniqueIndex() {
        return this.uniqueIndex;
    }

    public static NativeCategoryUniqueIndex[] values() {
        return (NativeCategoryUniqueIndex[]) $VALUES.clone();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(NativeCategoryType.JUST_SEARCH_TAB_TYPE.getType());
        sb.append('_');
        sb.append(NativeCategoryId.JUST_SEARCH_TAB_ID.getId());
        NativeCategoryUniqueIndex nativeCategoryUniqueIndex = new NativeCategoryUniqueIndex(StringBuilderCache.release(sb));
        JUST_SEARCH_TAB_UNIQUE_INDEX = nativeCategoryUniqueIndex;
        NativeCategoryUniqueIndex[] nativeCategoryUniqueIndexArr = {nativeCategoryUniqueIndex};
        $VALUES = nativeCategoryUniqueIndexArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nativeCategoryUniqueIndexArr);
    }

    public NativeCategoryUniqueIndex(String str) {
        this.uniqueIndex = str;
    }

    public static NativeCategoryUniqueIndex valueOf(String str) {
        return (NativeCategoryUniqueIndex) Enum.valueOf(NativeCategoryUniqueIndex.class, str);
    }
}
