package com.ss.android.ugc.aweme.invite.model;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class DIAweTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DIAweTypeEnum[] $VALUES;
    public static final DIAweTypeEnum DI_AUDIENCE;

    @Deprecated(message = "朋友KTV已下线")
    public static final DIAweTypeEnum DI_FAMILIAR_KTV;
    public static final DIAweTypeEnum DI_GAME_ROOM;
    public static final DIAweTypeEnum DI_KTV;
    public static final DIAweTypeEnum DI_SHORT_VIDEO;
    public static final DIAweTypeEnum DI_VIDEO;
    public static final DIAweTypeEnum DI_VOICE;
    public final int aweType;
    public final String enterFrom;
    public final String enterMethod;
    public final String functionType;

    public static EnumEntries<DIAweTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getAweType() {
        return this.aweType;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getFunctionType() {
        return this.functionType;
    }

    public static DIAweTypeEnum[] values() {
        return (DIAweTypeEnum[]) $VALUES.clone();
    }

    static {
        DIAweTypeEnum dIAweTypeEnum = new DIAweTypeEnum("DI_VOICE", 0, "voice_chatroom", "live_voice_chatroom", "click", 7801);
        DI_VOICE = dIAweTypeEnum;
        DIAweTypeEnum dIAweTypeEnum2 = new DIAweTypeEnum("DI_VIDEO", 1, "video_chatroom", "live_video_chatroom", "click", 7803);
        DI_VIDEO = dIAweTypeEnum2;
        DIAweTypeEnum dIAweTypeEnum3 = new DIAweTypeEnum("DI_AUDIENCE", 2, "audience", "live_audience", "click", 7806);
        DI_AUDIENCE = dIAweTypeEnum3;
        DIAweTypeEnum dIAweTypeEnum4 = new DIAweTypeEnum("DI_KTV", 3, "ktv", "live_ktv", "click", 7802);
        DI_KTV = dIAweTypeEnum4;
        DIAweTypeEnum dIAweTypeEnum5 = new DIAweTypeEnum("DI_FAMILIAR_KTV", 4, "co_play_ktv", "message", "click", 7805);
        DI_FAMILIAR_KTV = dIAweTypeEnum5;
        DIAweTypeEnum dIAweTypeEnum6 = new DIAweTypeEnum("DI_SHORT_VIDEO", 5, "watch", "live_watch", "click", 7804);
        DI_SHORT_VIDEO = dIAweTypeEnum6;
        DIAweTypeEnum dIAweTypeEnum7 = new DIAweTypeEnum("DI_GAME_ROOM", 6, "", "", "", -10);
        DI_GAME_ROOM = dIAweTypeEnum7;
        DIAweTypeEnum[] dIAweTypeEnumArr = {dIAweTypeEnum, dIAweTypeEnum2, dIAweTypeEnum3, dIAweTypeEnum4, dIAweTypeEnum5, dIAweTypeEnum6, dIAweTypeEnum7};
        $VALUES = dIAweTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dIAweTypeEnumArr);
    }

    public static DIAweTypeEnum valueOf(String str) {
        return (DIAweTypeEnum) Enum.valueOf(DIAweTypeEnum.class, str);
    }

    public DIAweTypeEnum(String str, int i, String str2, String str3, String str4, int i2) {
        this.functionType = str2;
        this.enterFrom = str3;
        this.enterMethod = str4;
        this.aweType = i2;
    }
}
