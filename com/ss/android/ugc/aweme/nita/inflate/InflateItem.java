package com.ss.android.ugc.aweme.nita.inflate;

import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class InflateItem {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InflateItem[] $VALUES;
    public static final InflateItem COMMON_FEED;
    public final String simpleName = "common_feed_item_feed";
    public final int layoutId = R.layout.__res_0x7f0d0888;

    public static EnumEntries<InflateItem> getEntries() {
        return $ENTRIES;
    }

    public final int getLayoutId() {
        return this.layoutId;
    }

    public final String getSimpleName() {
        return this.simpleName;
    }

    public static InflateItem[] values() {
        return (InflateItem[]) $VALUES.clone();
    }

    static {
        InflateItem inflateItem = new InflateItem();
        COMMON_FEED = inflateItem;
        InflateItem[] inflateItemArr = {inflateItem};
        $VALUES = inflateItemArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inflateItemArr);
    }

    public static InflateItem valueOf(String str) {
        return (InflateItem) Enum.valueOf(InflateItem.class, str);
    }
}
