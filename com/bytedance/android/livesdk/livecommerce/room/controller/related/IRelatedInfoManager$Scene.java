package com.bytedance.android.livesdk.livecommerce.room.controller.related;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class IRelatedInfoManager$Scene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IRelatedInfoManager$Scene[] $VALUES;
    public static final IRelatedInfoManager$Scene CARRY_ON_CARD;
    public static final IRelatedInfoManager$Scene ENTER_ROOM_API;
    public static final IRelatedInfoManager$Scene GOODS_LIST_SEARCH_HINT;
    public static final IRelatedInfoManager$Scene GOODS_LIST_TAB;
    public static final IRelatedInfoManager$Scene PROMOTION_LIST;
    public final String value;

    public static EnumEntries<IRelatedInfoManager$Scene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static IRelatedInfoManager$Scene[] values() {
        return (IRelatedInfoManager$Scene[]) $VALUES.clone();
    }

    static {
        IRelatedInfoManager$Scene iRelatedInfoManager$Scene = new IRelatedInfoManager$Scene("ENTER_ROOM_API", 0, "enter_room");
        ENTER_ROOM_API = iRelatedInfoManager$Scene;
        IRelatedInfoManager$Scene iRelatedInfoManager$Scene2 = new IRelatedInfoManager$Scene("PROMOTION_LIST", 1, "promotion_list_top");
        PROMOTION_LIST = iRelatedInfoManager$Scene2;
        IRelatedInfoManager$Scene iRelatedInfoManager$Scene3 = new IRelatedInfoManager$Scene("CARRY_ON_CARD", 2, "related_card");
        CARRY_ON_CARD = iRelatedInfoManager$Scene3;
        IRelatedInfoManager$Scene iRelatedInfoManager$Scene4 = new IRelatedInfoManager$Scene("GOODS_LIST_TAB", 3, "goods_list_tab");
        GOODS_LIST_TAB = iRelatedInfoManager$Scene4;
        IRelatedInfoManager$Scene iRelatedInfoManager$Scene5 = new IRelatedInfoManager$Scene("GOODS_LIST_SEARCH_HINT", 4, "goods_list_search_hint");
        GOODS_LIST_SEARCH_HINT = iRelatedInfoManager$Scene5;
        IRelatedInfoManager$Scene[] iRelatedInfoManager$SceneArr = {iRelatedInfoManager$Scene, iRelatedInfoManager$Scene2, iRelatedInfoManager$Scene3, iRelatedInfoManager$Scene4, iRelatedInfoManager$Scene5};
        $VALUES = iRelatedInfoManager$SceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iRelatedInfoManager$SceneArr);
    }

    public static IRelatedInfoManager$Scene valueOf(String str) {
        return (IRelatedInfoManager$Scene) Enum.valueOf(IRelatedInfoManager$Scene.class, str);
    }

    public IRelatedInfoManager$Scene(String str, int i, String str2) {
        this.value = str2;
    }
}
