package com.ss.android.ugc.aweme.feed.model.ecom;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class CommerceLabelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommerceLabelType[] $VALUES;
    public static final CommerceLabelType LABEL_FRIEND_BOUGHT_TOP;
    public static final CommerceLabelType LABEL_SHOP_ENTRY_BELOW;
    public static final CommerceLabelType LABEL_SHOP_ENTRY_TOP;
    public final int type;

    public static EnumEntries<CommerceLabelType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static CommerceLabelType[] values() {
        return (CommerceLabelType[]) $VALUES.clone();
    }

    static {
        CommerceLabelType commerceLabelType = new CommerceLabelType("LABEL_SHOP_ENTRY_TOP", 0, 1);
        LABEL_SHOP_ENTRY_TOP = commerceLabelType;
        CommerceLabelType commerceLabelType2 = new CommerceLabelType("LABEL_SHOP_ENTRY_BELOW", 1, 2);
        LABEL_SHOP_ENTRY_BELOW = commerceLabelType2;
        CommerceLabelType commerceLabelType3 = new CommerceLabelType("LABEL_FRIEND_BOUGHT_TOP", 2, 3);
        LABEL_FRIEND_BOUGHT_TOP = commerceLabelType3;
        CommerceLabelType[] commerceLabelTypeArr = {commerceLabelType, commerceLabelType2, commerceLabelType3};
        $VALUES = commerceLabelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commerceLabelTypeArr);
    }

    public static CommerceLabelType valueOf(String str) {
        return (CommerceLabelType) Enum.valueOf(CommerceLabelType.class, str);
    }

    public CommerceLabelType(String str, int i, int i2) {
        this.type = i2;
    }
}
