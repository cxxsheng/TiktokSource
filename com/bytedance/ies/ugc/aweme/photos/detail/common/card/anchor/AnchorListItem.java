package com.bytedance.ies.ugc.aweme.photos.detail.common.card.anchor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AnchorListItem {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorListItem[] $VALUES;
    public static final AnchorListItem BASIC;
    public static final AnchorListItem GOODS;
    public final String desc;
    public final int priority;

    public static EnumEntries<AnchorListItem> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static AnchorListItem[] values() {
        return (AnchorListItem[]) $VALUES.clone();
    }

    static {
        AnchorListItem anchorListItem = new AnchorListItem("BASIC", 0, 10, "基础锚点");
        BASIC = anchorListItem;
        AnchorListItem anchorListItem2 = new AnchorListItem("GOODS", 1, 20, "商品锚点");
        GOODS = anchorListItem2;
        AnchorListItem[] anchorListItemArr = {anchorListItem, anchorListItem2};
        $VALUES = anchorListItemArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorListItemArr);
    }

    public static AnchorListItem valueOf(String str) {
        return (AnchorListItem) Enum.valueOf(AnchorListItem.class, str);
    }

    public AnchorListItem(String str, int i, int i2, String str2) {
        this.priority = i2;
        this.desc = str2;
    }
}
