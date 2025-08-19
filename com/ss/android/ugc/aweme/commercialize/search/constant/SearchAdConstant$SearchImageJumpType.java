package com.ss.android.ugc.aweme.commercialize.search.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class SearchAdConstant$SearchImageJumpType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchAdConstant$SearchImageJumpType[] $VALUES;
    public static final SearchAdConstant$SearchImageJumpType JUMP_DRAW_DETAIL;
    public static final SearchAdConstant$SearchImageJumpType JUMP_DRAW_PIN_JIE_PAGE;
    public static final SearchAdConstant$SearchImageJumpType JUMP_LOAD_PAGE;
    public static final SearchAdConstant$SearchImageJumpType JUMP_PIN_JIE_PAGE;
    public final int id;

    public static EnumEntries<SearchAdConstant$SearchImageJumpType> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public static SearchAdConstant$SearchImageJumpType[] values() {
        return (SearchAdConstant$SearchImageJumpType[]) $VALUES.clone();
    }

    static {
        SearchAdConstant$SearchImageJumpType searchAdConstant$SearchImageJumpType = new SearchAdConstant$SearchImageJumpType("JUMP_DRAW_DETAIL", 0, 0);
        JUMP_DRAW_DETAIL = searchAdConstant$SearchImageJumpType;
        SearchAdConstant$SearchImageJumpType searchAdConstant$SearchImageJumpType2 = new SearchAdConstant$SearchImageJumpType("JUMP_PIN_JIE_PAGE", 1, 1);
        JUMP_PIN_JIE_PAGE = searchAdConstant$SearchImageJumpType2;
        SearchAdConstant$SearchImageJumpType searchAdConstant$SearchImageJumpType3 = new SearchAdConstant$SearchImageJumpType("JUMP_DRAW_PIN_JIE_PAGE", 2, 2);
        JUMP_DRAW_PIN_JIE_PAGE = searchAdConstant$SearchImageJumpType3;
        SearchAdConstant$SearchImageJumpType searchAdConstant$SearchImageJumpType4 = new SearchAdConstant$SearchImageJumpType("JUMP_LOAD_PAGE", 3, 3);
        JUMP_LOAD_PAGE = searchAdConstant$SearchImageJumpType4;
        SearchAdConstant$SearchImageJumpType[] searchAdConstant$SearchImageJumpTypeArr = {searchAdConstant$SearchImageJumpType, searchAdConstant$SearchImageJumpType2, searchAdConstant$SearchImageJumpType3, searchAdConstant$SearchImageJumpType4};
        $VALUES = searchAdConstant$SearchImageJumpTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchAdConstant$SearchImageJumpTypeArr);
    }

    public static SearchAdConstant$SearchImageJumpType valueOf(String str) {
        return (SearchAdConstant$SearchImageJumpType) Enum.valueOf(SearchAdConstant$SearchImageJumpType.class, str);
    }

    public SearchAdConstant$SearchImageJumpType(String str, int i, int i2) {
        this.id = i2;
    }
}
