package com.ss.android.ugc.aweme.familiar.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class BottomListItemSelectSubType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BottomListItemSelectSubType[] $VALUES;
    public static final BottomListItemSelectSubType SAVE_SELECT_PART_MATERIAL_AI_EFFECT_IMAGES;

    public static EnumEntries<BottomListItemSelectSubType> getEntries() {
        return $ENTRIES;
    }

    public static BottomListItemSelectSubType[] values() {
        return (BottomListItemSelectSubType[]) $VALUES.clone();
    }

    static {
        BottomListItemSelectSubType bottomListItemSelectSubType = new BottomListItemSelectSubType();
        SAVE_SELECT_PART_MATERIAL_AI_EFFECT_IMAGES = bottomListItemSelectSubType;
        BottomListItemSelectSubType[] bottomListItemSelectSubTypeArr = {bottomListItemSelectSubType};
        $VALUES = bottomListItemSelectSubTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bottomListItemSelectSubTypeArr);
    }

    public static BottomListItemSelectSubType valueOf(String str) {
        return (BottomListItemSelectSubType) Enum.valueOf(BottomListItemSelectSubType.class, str);
    }
}
