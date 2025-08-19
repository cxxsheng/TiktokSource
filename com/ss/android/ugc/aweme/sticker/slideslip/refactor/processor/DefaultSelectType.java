package com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class DefaultSelectType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DefaultSelectType[] $VALUES;
    public static final DefaultSelectType DEFAULT_SELECT_TYPE_BY_AIGC_UGC_FUSION_INSERT_CONFIG;
    public static final DefaultSelectType DEFAULT_SELECT_TYPE_BY_INSERT_CONFIG;
    public static final DefaultSelectType DEFAULT_SELECT_TYPE_CANCEL;
    public static final DefaultSelectType DEFAULT_SELECT_TYPE_NONE;
    public static final DefaultSelectType DEFAULT_SELECT_TYPE_RIGHT;
    public final int value;

    public static EnumEntries<DefaultSelectType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DefaultSelectType[] values() {
        return (DefaultSelectType[]) $VALUES.clone();
    }

    static {
        DefaultSelectType defaultSelectType = new DefaultSelectType("DEFAULT_SELECT_TYPE_NONE", 0, -1);
        DEFAULT_SELECT_TYPE_NONE = defaultSelectType;
        DefaultSelectType defaultSelectType2 = new DefaultSelectType("DEFAULT_SELECT_TYPE_RIGHT", 1, 1);
        DEFAULT_SELECT_TYPE_RIGHT = defaultSelectType2;
        DefaultSelectType defaultSelectType3 = new DefaultSelectType("DEFAULT_SELECT_TYPE_CANCEL", 2, 0);
        DEFAULT_SELECT_TYPE_CANCEL = defaultSelectType3;
        DefaultSelectType defaultSelectType4 = new DefaultSelectType("DEFAULT_SELECT_TYPE_BY_INSERT_CONFIG", 3, 2);
        DEFAULT_SELECT_TYPE_BY_INSERT_CONFIG = defaultSelectType4;
        DefaultSelectType defaultSelectType5 = new DefaultSelectType("DEFAULT_SELECT_TYPE_BY_AIGC_UGC_FUSION_INSERT_CONFIG", 4, 3);
        DEFAULT_SELECT_TYPE_BY_AIGC_UGC_FUSION_INSERT_CONFIG = defaultSelectType5;
        DefaultSelectType[] defaultSelectTypeArr = {defaultSelectType, defaultSelectType2, defaultSelectType3, defaultSelectType4, defaultSelectType5};
        $VALUES = defaultSelectTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(defaultSelectTypeArr);
    }

    public static DefaultSelectType valueOf(String str) {
        return (DefaultSelectType) Enum.valueOf(DefaultSelectType.class, str);
    }

    public DefaultSelectType(String str, int i, int i2) {
        this.value = i2;
    }
}
