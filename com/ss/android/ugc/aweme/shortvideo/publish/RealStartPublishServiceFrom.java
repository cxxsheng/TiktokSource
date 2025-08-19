package com.ss.android.ugc.aweme.shortvideo.publish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class RealStartPublishServiceFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RealStartPublishServiceFrom[] $VALUES;
    public static final RealStartPublishServiceFrom APP_RESTART_AUTO_RETRY;
    public static final RealStartPublishServiceFrom AUTO_RETRY;
    public static final RealStartPublishServiceFrom DRAFT;
    public static final RealStartPublishServiceFrom DYNAMIC_PUBLISH_PAGE;
    public static final RealStartPublishServiceFrom EDIT_AWEME;
    public static final RealStartPublishServiceFrom EDIT_PAGE_NORMAL;
    public static final RealStartPublishServiceFrom EDIT_PAGE_STORY;
    public static final RealStartPublishServiceFrom NOTIFICATION_AUTO_RETRY;
    public static final RealStartPublishServiceFrom NOT_START;
    public static final RealStartPublishServiceFrom ORIGIN_TEXT;
    public static final RealStartPublishServiceFrom OUTER;
    public static final RealStartPublishServiceFrom PUBLISH_PAGE_NORMAL;
    public static final RealStartPublishServiceFrom PUBLISH_PAGE_STORY;
    public static final RealStartPublishServiceFrom USER_RETRY;
    public static final RealStartPublishServiceFrom XIGUA;

    public static EnumEntries<RealStartPublishServiceFrom> getEntries() {
        return $ENTRIES;
    }

    public static RealStartPublishServiceFrom[] values() {
        return (RealStartPublishServiceFrom[]) $VALUES.clone();
    }

    static {
        RealStartPublishServiceFrom realStartPublishServiceFrom = new RealStartPublishServiceFrom("AUTO_RETRY", 0);
        AUTO_RETRY = realStartPublishServiceFrom;
        RealStartPublishServiceFrom realStartPublishServiceFrom2 = new RealStartPublishServiceFrom("APP_RESTART_AUTO_RETRY", 1);
        APP_RESTART_AUTO_RETRY = realStartPublishServiceFrom2;
        RealStartPublishServiceFrom realStartPublishServiceFrom3 = new RealStartPublishServiceFrom("NOTIFICATION_AUTO_RETRY", 2);
        NOTIFICATION_AUTO_RETRY = realStartPublishServiceFrom3;
        RealStartPublishServiceFrom realStartPublishServiceFrom4 = new RealStartPublishServiceFrom("USER_RETRY", 3);
        USER_RETRY = realStartPublishServiceFrom4;
        RealStartPublishServiceFrom realStartPublishServiceFrom5 = new RealStartPublishServiceFrom("EDIT_PAGE_NORMAL", 4);
        EDIT_PAGE_NORMAL = realStartPublishServiceFrom5;
        RealStartPublishServiceFrom realStartPublishServiceFrom6 = new RealStartPublishServiceFrom("EDIT_PAGE_STORY", 5);
        EDIT_PAGE_STORY = realStartPublishServiceFrom6;
        RealStartPublishServiceFrom realStartPublishServiceFrom7 = new RealStartPublishServiceFrom("PUBLISH_PAGE_NORMAL", 6);
        PUBLISH_PAGE_NORMAL = realStartPublishServiceFrom7;
        RealStartPublishServiceFrom realStartPublishServiceFrom8 = new RealStartPublishServiceFrom("PUBLISH_PAGE_STORY", 7);
        PUBLISH_PAGE_STORY = realStartPublishServiceFrom8;
        RealStartPublishServiceFrom realStartPublishServiceFrom9 = new RealStartPublishServiceFrom("DYNAMIC_PUBLISH_PAGE", 8);
        DYNAMIC_PUBLISH_PAGE = realStartPublishServiceFrom9;
        RealStartPublishServiceFrom realStartPublishServiceFrom10 = new RealStartPublishServiceFrom("DRAFT", 9);
        DRAFT = realStartPublishServiceFrom10;
        RealStartPublishServiceFrom realStartPublishServiceFrom11 = new RealStartPublishServiceFrom("OUTER", 10);
        OUTER = realStartPublishServiceFrom11;
        RealStartPublishServiceFrom realStartPublishServiceFrom12 = new RealStartPublishServiceFrom("EDIT_AWEME", 11);
        EDIT_AWEME = realStartPublishServiceFrom12;
        RealStartPublishServiceFrom realStartPublishServiceFrom13 = new RealStartPublishServiceFrom("ORIGIN_TEXT", 12);
        ORIGIN_TEXT = realStartPublishServiceFrom13;
        RealStartPublishServiceFrom realStartPublishServiceFrom14 = new RealStartPublishServiceFrom("XIGUA", 13);
        XIGUA = realStartPublishServiceFrom14;
        RealStartPublishServiceFrom realStartPublishServiceFrom15 = new RealStartPublishServiceFrom("NOT_START", 14);
        NOT_START = realStartPublishServiceFrom15;
        RealStartPublishServiceFrom[] realStartPublishServiceFromArr = {realStartPublishServiceFrom, realStartPublishServiceFrom2, realStartPublishServiceFrom3, realStartPublishServiceFrom4, realStartPublishServiceFrom5, realStartPublishServiceFrom6, realStartPublishServiceFrom7, realStartPublishServiceFrom8, realStartPublishServiceFrom9, realStartPublishServiceFrom10, realStartPublishServiceFrom11, realStartPublishServiceFrom12, realStartPublishServiceFrom13, realStartPublishServiceFrom14, realStartPublishServiceFrom15};
        $VALUES = realStartPublishServiceFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(realStartPublishServiceFromArr);
    }

    public static RealStartPublishServiceFrom valueOf(String str) {
        return (RealStartPublishServiceFrom) Enum.valueOf(RealStartPublishServiceFrom.class, str);
    }

    public RealStartPublishServiceFrom(String str, int i) {
    }
}
