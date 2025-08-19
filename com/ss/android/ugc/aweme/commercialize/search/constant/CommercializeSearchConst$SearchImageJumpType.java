package com.ss.android.ugc.aweme.commercialize.search.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class CommercializeSearchConst$SearchImageJumpType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommercializeSearchConst$SearchImageJumpType[] $VALUES;
    public static final CommercializeSearchConst$SearchImageJumpType JUMP_DRAW_DETAIL;
    public static final CommercializeSearchConst$SearchImageJumpType JUMP_DRAW_PIN_JIE_PAGE;
    public static final CommercializeSearchConst$SearchImageJumpType JUMP_LOAD_PAGE;
    public static final CommercializeSearchConst$SearchImageJumpType JUMP_PIN_JIE_PAGE;
    public final int id;

    public static EnumEntries<CommercializeSearchConst$SearchImageJumpType> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public static CommercializeSearchConst$SearchImageJumpType[] values() {
        return (CommercializeSearchConst$SearchImageJumpType[]) $VALUES.clone();
    }

    static {
        CommercializeSearchConst$SearchImageJumpType commercializeSearchConst$SearchImageJumpType = new CommercializeSearchConst$SearchImageJumpType("JUMP_DRAW_DETAIL", 0, 0);
        JUMP_DRAW_DETAIL = commercializeSearchConst$SearchImageJumpType;
        CommercializeSearchConst$SearchImageJumpType commercializeSearchConst$SearchImageJumpType2 = new CommercializeSearchConst$SearchImageJumpType("JUMP_PIN_JIE_PAGE", 1, 1);
        JUMP_PIN_JIE_PAGE = commercializeSearchConst$SearchImageJumpType2;
        CommercializeSearchConst$SearchImageJumpType commercializeSearchConst$SearchImageJumpType3 = new CommercializeSearchConst$SearchImageJumpType("JUMP_DRAW_PIN_JIE_PAGE", 2, 2);
        JUMP_DRAW_PIN_JIE_PAGE = commercializeSearchConst$SearchImageJumpType3;
        CommercializeSearchConst$SearchImageJumpType commercializeSearchConst$SearchImageJumpType4 = new CommercializeSearchConst$SearchImageJumpType("JUMP_LOAD_PAGE", 3, 3);
        JUMP_LOAD_PAGE = commercializeSearchConst$SearchImageJumpType4;
        CommercializeSearchConst$SearchImageJumpType[] commercializeSearchConst$SearchImageJumpTypeArr = {commercializeSearchConst$SearchImageJumpType, commercializeSearchConst$SearchImageJumpType2, commercializeSearchConst$SearchImageJumpType3, commercializeSearchConst$SearchImageJumpType4};
        $VALUES = commercializeSearchConst$SearchImageJumpTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commercializeSearchConst$SearchImageJumpTypeArr);
    }

    public static CommercializeSearchConst$SearchImageJumpType valueOf(String str) {
        return (CommercializeSearchConst$SearchImageJumpType) Enum.valueOf(CommercializeSearchConst$SearchImageJumpType.class, str);
    }

    public CommercializeSearchConst$SearchImageJumpType(String str, int i, int i2) {
        this.id = i2;
    }
}
