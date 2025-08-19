package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class MobEventParamsKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MobEventParamsKey[] $VALUES;
    public static final MobEventParamsKey AuthorID;
    public static final MobEventParamsKey BookId;
    public static final MobEventParamsKey EnterFrom;
    public static final MobEventParamsKey EnterMethod;
    public static final MobEventParamsKey GroupID;
    public static final MobEventParamsKey IsNovel;
    public static final MobEventParamsKey SourceType;
    public static final MobEventParamsKey TransTab;
    public static final MobEventParamsKey TransType;
    public static final MobEventParamsKey TransTypeBottomBtn;
    public static final MobEventParamsKey TransTypeBtn;
    public static final MobEventParamsKey TransTypeBubble;
    public final String value;

    public static EnumEntries<MobEventParamsKey> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MobEventParamsKey[] values() {
        return (MobEventParamsKey[]) $VALUES.clone();
    }

    static {
        MobEventParamsKey mobEventParamsKey = new MobEventParamsKey("EnterFrom", 0, "enter_from");
        EnterFrom = mobEventParamsKey;
        MobEventParamsKey mobEventParamsKey2 = new MobEventParamsKey("GroupID", 1, "group_id");
        GroupID = mobEventParamsKey2;
        MobEventParamsKey mobEventParamsKey3 = new MobEventParamsKey("AuthorID", 2, "author_id");
        AuthorID = mobEventParamsKey3;
        MobEventParamsKey mobEventParamsKey4 = new MobEventParamsKey("TransTab", 3, "trans_tab");
        TransTab = mobEventParamsKey4;
        MobEventParamsKey mobEventParamsKey5 = new MobEventParamsKey("TransType", 4, "trans_type");
        TransType = mobEventParamsKey5;
        MobEventParamsKey mobEventParamsKey6 = new MobEventParamsKey("EnterMethod", 5, "click_trans_tab");
        EnterMethod = mobEventParamsKey6;
        MobEventParamsKey mobEventParamsKey7 = new MobEventParamsKey("TransTypeBtn", 6, "btn");
        TransTypeBtn = mobEventParamsKey7;
        MobEventParamsKey mobEventParamsKey8 = new MobEventParamsKey("TransTypeBottomBtn", 7, "left_bottom_btn");
        TransTypeBottomBtn = mobEventParamsKey8;
        MobEventParamsKey mobEventParamsKey9 = new MobEventParamsKey("TransTypeBubble", 8, "bubble");
        TransTypeBubble = mobEventParamsKey9;
        MobEventParamsKey mobEventParamsKey10 = new MobEventParamsKey("SourceType", 9, "source_type");
        SourceType = mobEventParamsKey10;
        MobEventParamsKey mobEventParamsKey11 = new MobEventParamsKey("BookId", 10, "book_id");
        BookId = mobEventParamsKey11;
        MobEventParamsKey mobEventParamsKey12 = new MobEventParamsKey("IsNovel", 11, "is_novel");
        IsNovel = mobEventParamsKey12;
        MobEventParamsKey[] mobEventParamsKeyArr = {mobEventParamsKey, mobEventParamsKey2, mobEventParamsKey3, mobEventParamsKey4, mobEventParamsKey5, mobEventParamsKey6, mobEventParamsKey7, mobEventParamsKey8, mobEventParamsKey9, mobEventParamsKey10, mobEventParamsKey11, mobEventParamsKey12};
        $VALUES = mobEventParamsKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mobEventParamsKeyArr);
    }

    public static MobEventParamsKey valueOf(String str) {
        return (MobEventParamsKey) Enum.valueOf(MobEventParamsKey.class, str);
    }

    public MobEventParamsKey(String str, int i, String str2) {
        this.value = str2;
    }
}
