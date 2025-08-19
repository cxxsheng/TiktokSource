package com.bytedance.android.livesdk.vscore_api.paid;

import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class PaidSceneEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PaidSceneEnum[] $VALUES;
    public static final PaidSceneEnum ALL;
    public static final PaidSceneEnum PAID_ANCHOR_ROOM;
    public static final PaidSceneEnum PAID_CAMERA;
    public static final PaidSceneEnum PAID_PRIVILEGE_CAMERA;
    public static final PaidSceneEnum PAID_PRIVILEGE_CLARITY;
    public static final PaidSceneEnum PAID_PRIVILEGE_MSG_BOARD;
    public static final PaidSceneEnum PAID_REPLAY_CAMERA;
    public static final PaidSceneEnum PAID_REPLAY_PRIVILEGE_CAMERA;
    public static final PaidSceneEnum PAID_REPLAY_PRIVILEGE_CLARITY;
    public static final PaidSceneEnum PAID_REPLAY_ROOM;
    public static final PaidSceneEnum PAID_ROOM;
    public static final PaidSceneEnum SUBSCRIBE_REPLAY_ROOM;
    public static final PaidSceneEnum SUBSCRIBE_ROOM;
    public final String desc;
    public final int paidLiveTypeInt;
    public final int priority;

    public static EnumEntries<PaidSceneEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getPaidLiveTypeInt() {
        return this.paidLiveTypeInt;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static PaidSceneEnum[] values() {
        return (PaidSceneEnum[]) $VALUES.clone();
    }

    public final boolean isReplay() {
        return ArraysKt___ArraysKt.contains(new PaidSceneEnum[]{PAID_REPLAY_ROOM, PAID_REPLAY_CAMERA, PAID_REPLAY_PRIVILEGE_CAMERA, PAID_REPLAY_PRIVILEGE_CLARITY}, this);
    }

    static {
        PaidSceneEnum paidSceneEnum = new PaidSceneEnum("ALL", 0, 0, "兜底场景", 0);
        ALL = paidSceneEnum;
        PaidSceneEnum paidSceneEnum2 = new PaidSceneEnum("PAID_ROOM", 1, 998, "付费直播", 1);
        PAID_ROOM = paidSceneEnum2;
        PaidSceneEnum paidSceneEnum3 = new PaidSceneEnum("SUBSCRIBE_ROOM", 2, 11, "会员直播", 101);
        SUBSCRIBE_ROOM = paidSceneEnum3;
        PaidSceneEnum paidSceneEnum4 = new PaidSceneEnum("PAID_CAMERA", 3, 12, "多机位单独付费", 3);
        PAID_CAMERA = paidSceneEnum4;
        PaidSceneEnum paidSceneEnum5 = new PaidSceneEnum("PAID_PRIVILEGE_CAMERA", 4, 100, "权益多机位付费", 6);
        PAID_PRIVILEGE_CAMERA = paidSceneEnum5;
        PaidSceneEnum paidSceneEnum6 = new PaidSceneEnum("PAID_PRIVILEGE_CLARITY", 5, 101, "权益清晰度付费", 4);
        PAID_PRIVILEGE_CLARITY = paidSceneEnum6;
        PaidSceneEnum paidSceneEnum7 = new PaidSceneEnum("PAID_PRIVILEGE_MSG_BOARD", 6, 102, "权益留言墙", 5);
        PAID_PRIVILEGE_MSG_BOARD = paidSceneEnum7;
        PaidSceneEnum paidSceneEnum8 = new PaidSceneEnum("PAID_ANCHOR_ROOM", 7, 999, "付费直播-主播房间", 99999);
        PAID_ANCHOR_ROOM = paidSceneEnum8;
        PaidSceneEnum paidSceneEnum9 = new PaidSceneEnum("PAID_REPLAY_ROOM", 8, 998, "付费直播回放", 1);
        PAID_REPLAY_ROOM = paidSceneEnum9;
        PaidSceneEnum paidSceneEnum10 = new PaidSceneEnum("SUBSCRIBE_REPLAY_ROOM", 9, 11, "会员直播回放", 101);
        SUBSCRIBE_REPLAY_ROOM = paidSceneEnum10;
        PaidSceneEnum paidSceneEnum11 = new PaidSceneEnum("PAID_REPLAY_CAMERA", 10, 12, "付费多机位回放", 3);
        PAID_REPLAY_CAMERA = paidSceneEnum11;
        PaidSceneEnum paidSceneEnum12 = new PaidSceneEnum("PAID_REPLAY_PRIVILEGE_CAMERA", 11, 100, "权益多机位回放", 6);
        PAID_REPLAY_PRIVILEGE_CAMERA = paidSceneEnum12;
        PaidSceneEnum paidSceneEnum13 = new PaidSceneEnum("PAID_REPLAY_PRIVILEGE_CLARITY", 12, 101, "权益清晰度回放", 4);
        PAID_REPLAY_PRIVILEGE_CLARITY = paidSceneEnum13;
        PaidSceneEnum[] paidSceneEnumArr = {paidSceneEnum, paidSceneEnum2, paidSceneEnum3, paidSceneEnum4, paidSceneEnum5, paidSceneEnum6, paidSceneEnum7, paidSceneEnum8, paidSceneEnum9, paidSceneEnum10, paidSceneEnum11, paidSceneEnum12, paidSceneEnum13};
        $VALUES = paidSceneEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(paidSceneEnumArr);
    }

    public static PaidSceneEnum valueOf(String str) {
        return (PaidSceneEnum) Enum.valueOf(PaidSceneEnum.class, str);
    }

    public PaidSceneEnum(String str, int i, int i2, String str2, int i3) {
        this.priority = i2;
        this.desc = str2;
        this.paidLiveTypeInt = i3;
    }
}
