package com.bytedance.salamander.endlive;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class EndLiveDynamicTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EndLiveDynamicTag[] $VALUES;
    public static final EndLiveDynamicTag ANNOUNCE_MENT;
    public static final EndLiveDynamicTag APPOINTMENT_V2;
    public static final EndLiveDynamicTag AVATAR;
    public static final EndLiveDynamicTag COUNT;
    public static final EndLiveDynamicTag LIVE_TAB;
    public static final EndLiveDynamicTag NAME;
    public static final EndLiveDynamicTag PREDICTION;
    public static final EndLiveDynamicTag RANK;
    public static final EndLiveDynamicTag RECOMMEND;
    public static final EndLiveDynamicTag REPLAY;
    public static final EndLiveDynamicTag RESERVATION;
    public static final EndLiveDynamicTag SUBSCRIPTION;
    public static final EndLiveDynamicTag TAG_OPEN_PUSH;
    public static final EndLiveDynamicTag TITLE;
    public static final EndLiveDynamicTag WINDOW;
    public final String value;

    public static EnumEntries<EndLiveDynamicTag> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static EndLiveDynamicTag[] values() {
        return (EndLiveDynamicTag[]) $VALUES.clone();
    }

    static {
        EndLiveDynamicTag endLiveDynamicTag = new EndLiveDynamicTag("TITLE", 0, MiPushMessage.KEY_TITLE);
        TITLE = endLiveDynamicTag;
        EndLiveDynamicTag endLiveDynamicTag2 = new EndLiveDynamicTag("COUNT", 1, "count");
        COUNT = endLiveDynamicTag2;
        EndLiveDynamicTag endLiveDynamicTag3 = new EndLiveDynamicTag("AVATAR", 2, "avatar");
        AVATAR = endLiveDynamicTag3;
        EndLiveDynamicTag endLiveDynamicTag4 = new EndLiveDynamicTag("NAME", 3, "name");
        NAME = endLiveDynamicTag4;
        EndLiveDynamicTag endLiveDynamicTag5 = new EndLiveDynamicTag("PREDICTION", 4, "prediction");
        PREDICTION = endLiveDynamicTag5;
        EndLiveDynamicTag endLiveDynamicTag6 = new EndLiveDynamicTag("SUBSCRIPTION", 5, "subscription");
        SUBSCRIPTION = endLiveDynamicTag6;
        EndLiveDynamicTag endLiveDynamicTag7 = new EndLiveDynamicTag("RANK", 6, "rank");
        RANK = endLiveDynamicTag7;
        EndLiveDynamicTag endLiveDynamicTag8 = new EndLiveDynamicTag("RESERVATION", 7, "reservation");
        RESERVATION = endLiveDynamicTag8;
        EndLiveDynamicTag endLiveDynamicTag9 = new EndLiveDynamicTag("LIVE_TAB", 8, "live_tab");
        LIVE_TAB = endLiveDynamicTag9;
        EndLiveDynamicTag endLiveDynamicTag10 = new EndLiveDynamicTag("RECOMMEND", 9, "recommend");
        RECOMMEND = endLiveDynamicTag10;
        EndLiveDynamicTag endLiveDynamicTag11 = new EndLiveDynamicTag("REPLAY", 10, "replay");
        REPLAY = endLiveDynamicTag11;
        EndLiveDynamicTag endLiveDynamicTag12 = new EndLiveDynamicTag("WINDOW", 11, "window");
        WINDOW = endLiveDynamicTag12;
        EndLiveDynamicTag endLiveDynamicTag13 = new EndLiveDynamicTag("APPOINTMENT_V2", 12, "appointment_v2");
        APPOINTMENT_V2 = endLiveDynamicTag13;
        EndLiveDynamicTag endLiveDynamicTag14 = new EndLiveDynamicTag("ANNOUNCE_MENT", 13, "announceMent");
        ANNOUNCE_MENT = endLiveDynamicTag14;
        EndLiveDynamicTag endLiveDynamicTag15 = new EndLiveDynamicTag("TAG_OPEN_PUSH", 14, "open_push");
        TAG_OPEN_PUSH = endLiveDynamicTag15;
        EndLiveDynamicTag[] endLiveDynamicTagArr = {endLiveDynamicTag, endLiveDynamicTag2, endLiveDynamicTag3, endLiveDynamicTag4, endLiveDynamicTag5, endLiveDynamicTag6, endLiveDynamicTag7, endLiveDynamicTag8, endLiveDynamicTag9, endLiveDynamicTag10, endLiveDynamicTag11, endLiveDynamicTag12, endLiveDynamicTag13, endLiveDynamicTag14, endLiveDynamicTag15};
        $VALUES = endLiveDynamicTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(endLiveDynamicTagArr);
    }

    public static EndLiveDynamicTag valueOf(String str) {
        return (EndLiveDynamicTag) Enum.valueOf(EndLiveDynamicTag.class, str);
    }

    public EndLiveDynamicTag(String str, int i, String str2) {
        this.value = str2;
    }
}
