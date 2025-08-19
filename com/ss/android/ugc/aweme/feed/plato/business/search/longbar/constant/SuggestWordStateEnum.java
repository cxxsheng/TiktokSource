package com.ss.android.ugc.aweme.feed.plato.business.search.longbar.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class SuggestWordStateEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SuggestWordStateEnum[] $VALUES;
    public static final SuggestWordStateEnum CLEAR;
    public static final SuggestWordStateEnum DISABLE;
    public static final SuggestWordStateEnum FAIL;
    public static final SuggestWordStateEnum NOT_MATCHED;
    public static final SuggestWordStateEnum NULL;
    public static final SuggestWordStateEnum SUCCESS;
    public static final SuggestWordStateEnum TIMEOUT;
    public final int code;
    public final int priority;

    public static EnumEntries<SuggestWordStateEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static SuggestWordStateEnum[] values() {
        return (SuggestWordStateEnum[]) $VALUES.clone();
    }

    static {
        SuggestWordStateEnum suggestWordStateEnum = new SuggestWordStateEnum("CLEAR", 0, -1, 0);
        CLEAR = suggestWordStateEnum;
        SuggestWordStateEnum suggestWordStateEnum2 = new SuggestWordStateEnum("SUCCESS", 1, 1, 1);
        SUCCESS = suggestWordStateEnum2;
        SuggestWordStateEnum suggestWordStateEnum3 = new SuggestWordStateEnum("FAIL", 2, 4, 1);
        FAIL = suggestWordStateEnum3;
        SuggestWordStateEnum suggestWordStateEnum4 = new SuggestWordStateEnum("NULL", 3, 3, 1);
        NULL = suggestWordStateEnum4;
        SuggestWordStateEnum suggestWordStateEnum5 = new SuggestWordStateEnum("TIMEOUT", 4, 2, 1);
        TIMEOUT = suggestWordStateEnum5;
        SuggestWordStateEnum suggestWordStateEnum6 = new SuggestWordStateEnum("NOT_MATCHED", 5, 5, 1);
        NOT_MATCHED = suggestWordStateEnum6;
        SuggestWordStateEnum suggestWordStateEnum7 = new SuggestWordStateEnum("DISABLE", 6, 6, 2);
        DISABLE = suggestWordStateEnum7;
        SuggestWordStateEnum[] suggestWordStateEnumArr = {suggestWordStateEnum, suggestWordStateEnum2, suggestWordStateEnum3, suggestWordStateEnum4, suggestWordStateEnum5, suggestWordStateEnum6, suggestWordStateEnum7};
        $VALUES = suggestWordStateEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(suggestWordStateEnumArr);
    }

    public static SuggestWordStateEnum valueOf(String str) {
        return (SuggestWordStateEnum) Enum.valueOf(SuggestWordStateEnum.class, str);
    }

    public SuggestWordStateEnum(String str, int i, int i2, int i3) {
        this.code = i2;
        this.priority = i3;
    }
}
