package com.ss.android.ugc.aweme.profile.center;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class EntryIds {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntryIds[] $VALUES;
    public static final EntryIds ADD_FRIEND;
    public static final EntryIds CLONE_X;
    public static final EntryIds DOU_PLUS_V2;
    public static final EntryIds ENTERPRISE;
    public static final EntryIds ENTERPRISE_SERVICE;
    public static final EntryIds EXPLORE_STORE;
    public static final EntryIds FANS_TOOL;
    public static final EntryIds GROUP_BUYING;
    public static final EntryIds LIVE_DYNAMIC;
    public static final EntryIds MALL;
    public static final EntryIds MINI_APP;
    public static final EntryIds MORE_FUNCTION;
    public static final EntryIds MY_SUBSCRIPTION;
    public static final EntryIds NOTICE_COMMENT;
    public static final EntryIds NOTICE_LIKE;
    public static final EntryIds NOTICE_MORE;
    public static final EntryIds NOTICE_NOTIFY;
    public static final EntryIds NOVEL;
    public static final EntryIds ORDER;
    public static final EntryIds SHOP_WINDOW;
    public static final EntryIds VISITOR;
    public final int value;

    public static EnumEntries<EntryIds> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntryIds[] values() {
        return (EntryIds[]) $VALUES.clone();
    }

    static {
        EntryIds entryIds = new EntryIds("VISITOR", 0, 611);
        VISITOR = entryIds;
        EntryIds entryIds2 = new EntryIds("MALL", 1, 8);
        MALL = entryIds2;
        EntryIds entryIds3 = new EntryIds("MY_SUBSCRIPTION", 2, 29);
        MY_SUBSCRIPTION = entryIds3;
        EntryIds entryIds4 = new EntryIds("ORDER", 3, 45);
        ORDER = entryIds4;
        EntryIds entryIds5 = new EntryIds("NOTICE_LIKE", 4, 612);
        NOTICE_LIKE = entryIds5;
        EntryIds entryIds6 = new EntryIds("NOTICE_NOTIFY", 5, 613);
        NOTICE_NOTIFY = entryIds6;
        EntryIds entryIds7 = new EntryIds("NOTICE_COMMENT", 6, 614);
        NOTICE_COMMENT = entryIds7;
        EntryIds entryIds8 = new EntryIds("NOTICE_MORE", 7, 615);
        NOTICE_MORE = entryIds8;
        EntryIds entryIds9 = new EntryIds("ADD_FRIEND", 8, 616);
        ADD_FRIEND = entryIds9;
        EntryIds entryIds10 = new EntryIds("MORE_FUNCTION", 9, 700);
        MORE_FUNCTION = entryIds10;
        EntryIds entryIds11 = new EntryIds("MINI_APP", 10, 10);
        MINI_APP = entryIds11;
        EntryIds entryIds12 = new EntryIds("ENTERPRISE", 11, 12);
        ENTERPRISE = entryIds12;
        EntryIds entryIds13 = new EntryIds("ENTERPRISE_SERVICE", 12, 302);
        ENTERPRISE_SERVICE = entryIds13;
        EntryIds entryIds14 = new EntryIds("FANS_TOOL", 13, 14);
        FANS_TOOL = entryIds14;
        EntryIds entryIds15 = new EntryIds("NOVEL", 14, 16);
        NOVEL = entryIds15;
        EntryIds entryIds16 = new EntryIds("DOU_PLUS_V2", 15, 23);
        DOU_PLUS_V2 = entryIds16;
        EntryIds entryIds17 = new EntryIds("CLONE_X", 16, 42);
        CLONE_X = entryIds17;
        EntryIds entryIds18 = new EntryIds("SHOP_WINDOW", 17, 1);
        SHOP_WINDOW = entryIds18;
        EntryIds entryIds19 = new EntryIds("GROUP_BUYING", 18, 30);
        GROUP_BUYING = entryIds19;
        EntryIds entryIds20 = new EntryIds("EXPLORE_STORE", 19, 9);
        EXPLORE_STORE = entryIds20;
        EntryIds entryIds21 = new EntryIds("LIVE_DYNAMIC", 20, 6);
        LIVE_DYNAMIC = entryIds21;
        EntryIds[] entryIdsArr = {entryIds, entryIds2, entryIds3, entryIds4, entryIds5, entryIds6, entryIds7, entryIds8, entryIds9, entryIds10, entryIds11, entryIds12, entryIds13, entryIds14, entryIds15, entryIds16, entryIds17, entryIds18, entryIds19, entryIds20, entryIds21};
        $VALUES = entryIdsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entryIdsArr);
    }

    public static EntryIds valueOf(String str) {
        return (EntryIds) Enum.valueOf(EntryIds.class, str);
    }

    public EntryIds(String str, int i, int i2) {
        this.value = i2;
    }
}
