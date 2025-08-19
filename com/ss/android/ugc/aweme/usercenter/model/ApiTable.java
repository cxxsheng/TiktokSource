package com.ss.android.ugc.aweme.usercenter.model;

import X.C381680Er5;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class ApiTable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ApiTable[] $VALUES;
    public static final ApiTable BasicUser;
    public static final ApiTable BasicUserV2;
    public static final ApiTable Block;
    public static final ApiTable CloseFriend;
    public static final ApiTable ColorRing;
    public static final C381680Er5 Companion;
    public static final ApiTable Familiar;
    public static final ApiTable FamiliarConfidence;
    public static final ApiTable Follow;
    public static final ApiTable Friend;
    public static final ApiTable Mate;
    public static final ApiTable NotOtherShow;
    public static final ApiTable NotShow;
    public static final ApiTable ReverseBlock;
    public static final ApiTable ReverseNotOtherShow;

    public static EnumEntries<ApiTable> getEntries() {
        return $ENTRIES;
    }

    public static ApiTable[] values() {
        return (ApiTable[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0Er5] */
    static {
        ApiTable apiTable = new ApiTable("Friend", 0);
        Friend = apiTable;
        ApiTable apiTable2 = new ApiTable("Familiar", 1);
        Familiar = apiTable2;
        ApiTable apiTable3 = new ApiTable("BasicUser", 2);
        BasicUser = apiTable3;
        ApiTable apiTable4 = new ApiTable("ColorRing", 3);
        ColorRing = apiTable4;
        ApiTable apiTable5 = new ApiTable("CloseFriend", 4);
        CloseFriend = apiTable5;
        ApiTable apiTable6 = new ApiTable("Block", 5);
        Block = apiTable6;
        ApiTable apiTable7 = new ApiTable("ReverseBlock", 6);
        ReverseBlock = apiTable7;
        ApiTable apiTable8 = new ApiTable("NotShow", 7);
        NotShow = apiTable8;
        ApiTable apiTable9 = new ApiTable("NotOtherShow", 8);
        NotOtherShow = apiTable9;
        ApiTable apiTable10 = new ApiTable("ReverseNotOtherShow", 9);
        ReverseNotOtherShow = apiTable10;
        ApiTable apiTable11 = new ApiTable("Mate", 10);
        Mate = apiTable11;
        ApiTable apiTable12 = new ApiTable("BasicUserV2", 11);
        BasicUserV2 = apiTable12;
        ApiTable apiTable13 = new ApiTable("FamiliarConfidence", 12);
        FamiliarConfidence = apiTable13;
        ApiTable apiTable14 = new ApiTable("Follow", 13);
        Follow = apiTable14;
        ApiTable[] apiTableArr = {apiTable, apiTable2, apiTable3, apiTable4, apiTable5, apiTable6, apiTable7, apiTable8, apiTable9, apiTable10, apiTable11, apiTable12, apiTable13, apiTable14};
        $VALUES = apiTableArr;
        $ENTRIES = EnumEntriesKt.enumEntries(apiTableArr);
        Companion = new Object() { // from class: X.0Er5
        };
    }

    public static ApiTable valueOf(String str) {
        return (ApiTable) Enum.valueOf(ApiTable.class, str);
    }

    public ApiTable(String str, int i) {
    }
}
