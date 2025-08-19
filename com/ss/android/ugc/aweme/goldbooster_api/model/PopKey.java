package com.ss.android.ugc.aweme.goldbooster_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class PopKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PopKey[] $VALUES;
    public static final PopKey ACTIVITY_RED_PACKET;
    public static final PopKey CREATION_PUBLISH_REWARD_POPUP;
    public static final PopKey DYNAMIC_PRE_LINK;
    public static final PopKey GOLD_INTERACTION;
    public static final PopKey INVITE_CODE;
    public static final PopKey MONEY_AWARD;
    public static final PopKey MONEY_AWARD_STYLE;
    public static final PopKey NEW_INVITE_CODE;
    public static final PopKey NEW_STYLE_PUBLISH;
    public static final PopKey NO_GOLD_ITEM;
    public static final PopKey REQUEST_PERMISSION;
    public static final PopKey RETAIN;
    public static final PopKey TASK_REWARD;
    public static final PopKey VIDEO_RED_PACK;
    public static final PopKey VIDEO_RED_PACK_PUBLISH;
    public static final PopKey VIDEO_RED_PACK_SHARE;
    public static final PopKey WEEKEND_VIDEO_RED_PACK_PUBLISH;
    public final String value;

    public static EnumEntries<PopKey> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PopKey[] values() {
        return (PopKey[]) $VALUES.clone();
    }

    static {
        PopKey popKey = new PopKey("DYNAMIC_PRE_LINK", 0, "dynamic_pre_link");
        DYNAMIC_PRE_LINK = popKey;
        PopKey popKey2 = new PopKey("VIDEO_RED_PACK_PUBLISH", 1, "native_video_red_pack_publish");
        VIDEO_RED_PACK_PUBLISH = popKey2;
        PopKey popKey3 = new PopKey("VIDEO_RED_PACK", 2, "native_video_red_pack");
        VIDEO_RED_PACK = popKey3;
        PopKey popKey4 = new PopKey("VIDEO_RED_PACK_SHARE", 3, "native_video_red_pack_share");
        VIDEO_RED_PACK_SHARE = popKey4;
        PopKey popKey5 = new PopKey("WEEKEND_VIDEO_RED_PACK_PUBLISH", 4, "native_weekend_video_red_pack_publish");
        WEEKEND_VIDEO_RED_PACK_PUBLISH = popKey5;
        PopKey popKey6 = new PopKey("NEW_STYLE_PUBLISH", 5, "native_new_style_publish");
        NEW_STYLE_PUBLISH = popKey6;
        PopKey popKey7 = new PopKey("GOLD_INTERACTION", 6, "native_gold_interaction");
        GOLD_INTERACTION = popKey7;
        PopKey popKey8 = new PopKey("NO_GOLD_ITEM", 7, "native_no_gold_item");
        NO_GOLD_ITEM = popKey8;
        PopKey popKey9 = new PopKey("TASK_REWARD", 8, "native_task_reward");
        TASK_REWARD = popKey9;
        PopKey popKey10 = new PopKey("INVITE_CODE", 9, "native_invite_code");
        INVITE_CODE = popKey10;
        PopKey popKey11 = new PopKey("NEW_INVITE_CODE", 10, "native_new_invite_code");
        NEW_INVITE_CODE = popKey11;
        PopKey popKey12 = new PopKey("MONEY_AWARD", 11, "native_money_award");
        MONEY_AWARD = popKey12;
        PopKey popKey13 = new PopKey("MONEY_AWARD_STYLE", 12, "native_money_award_style");
        MONEY_AWARD_STYLE = popKey13;
        PopKey popKey14 = new PopKey("ACTIVITY_RED_PACKET", 13, "activity_red_packet");
        ACTIVITY_RED_PACKET = popKey14;
        PopKey popKey15 = new PopKey("REQUEST_PERMISSION", 14, "native_request_permission");
        REQUEST_PERMISSION = popKey15;
        PopKey popKey16 = new PopKey("RETAIN", 15, "native_retain");
        RETAIN = popKey16;
        PopKey popKey17 = new PopKey("CREATION_PUBLISH_REWARD_POPUP", 16, "creation_publish_reward_popup");
        CREATION_PUBLISH_REWARD_POPUP = popKey17;
        PopKey[] popKeyArr = {popKey, popKey2, popKey3, popKey4, popKey5, popKey6, popKey7, popKey8, popKey9, popKey10, popKey11, popKey12, popKey13, popKey14, popKey15, popKey16, popKey17};
        $VALUES = popKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popKeyArr);
    }

    public static PopKey valueOf(String str) {
        return (PopKey) Enum.valueOf(PopKey.class, str);
    }

    public PopKey(String str, int i, String str2) {
        this.value = str2;
    }
}
