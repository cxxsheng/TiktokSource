package com.ss.android.ugc.aweme.comment.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class CmtVhUiUpdateEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CmtVhUiUpdateEvent[] $VALUES;
    public static final CmtVhUiUpdateEvent BURY;
    public static final CmtVhUiUpdateEvent DIGG;
    public static final CmtVhUiUpdateEvent DIGG_FAILED;
    public static final CmtVhUiUpdateEvent IMAGE;
    public static final CmtVhUiUpdateEvent IMAGE_PROGRESS;
    public static final CmtVhUiUpdateEvent IMAGE_PUBLISH;
    public static final CmtVhUiUpdateEvent MULTI_PUBLISH_SUCCESS;
    public static final CmtVhUiUpdateEvent POST_STATUS;
    public static final CmtVhUiUpdateEvent PUBLISH_EVALUATE_RESULT;
    public static final CmtVhUiUpdateEvent UPDATE_AVATAR;
    public static final CmtVhUiUpdateEvent UPDATE_HEADER;
    public static final CmtVhUiUpdateEvent VIDEO;

    public static EnumEntries<CmtVhUiUpdateEvent> getEntries() {
        return $ENTRIES;
    }

    public static CmtVhUiUpdateEvent[] values() {
        return (CmtVhUiUpdateEvent[]) $VALUES.clone();
    }

    static {
        CmtVhUiUpdateEvent cmtVhUiUpdateEvent = new CmtVhUiUpdateEvent("DIGG_FAILED", 0);
        DIGG_FAILED = cmtVhUiUpdateEvent;
        CmtVhUiUpdateEvent cmtVhUiUpdateEvent2 = new CmtVhUiUpdateEvent("DIGG", 1);
        DIGG = cmtVhUiUpdateEvent2;
        CmtVhUiUpdateEvent cmtVhUiUpdateEvent3 = new CmtVhUiUpdateEvent("BURY", 2);
        BURY = cmtVhUiUpdateEvent3;
        CmtVhUiUpdateEvent cmtVhUiUpdateEvent4 = new CmtVhUiUpdateEvent("POST_STATUS", 3);
        POST_STATUS = cmtVhUiUpdateEvent4;
        CmtVhUiUpdateEvent cmtVhUiUpdateEvent5 = new CmtVhUiUpdateEvent("VIDEO", 4);
        VIDEO = cmtVhUiUpdateEvent5;
        CmtVhUiUpdateEvent cmtVhUiUpdateEvent6 = new CmtVhUiUpdateEvent("IMAGE", 5);
        IMAGE = cmtVhUiUpdateEvent6;
        CmtVhUiUpdateEvent cmtVhUiUpdateEvent7 = new CmtVhUiUpdateEvent("IMAGE_PROGRESS", 6);
        IMAGE_PROGRESS = cmtVhUiUpdateEvent7;
        CmtVhUiUpdateEvent cmtVhUiUpdateEvent8 = new CmtVhUiUpdateEvent("IMAGE_PUBLISH", 7);
        IMAGE_PUBLISH = cmtVhUiUpdateEvent8;
        CmtVhUiUpdateEvent cmtVhUiUpdateEvent9 = new CmtVhUiUpdateEvent("UPDATE_HEADER", 8);
        UPDATE_HEADER = cmtVhUiUpdateEvent9;
        CmtVhUiUpdateEvent cmtVhUiUpdateEvent10 = new CmtVhUiUpdateEvent("UPDATE_AVATAR", 9);
        UPDATE_AVATAR = cmtVhUiUpdateEvent10;
        CmtVhUiUpdateEvent cmtVhUiUpdateEvent11 = new CmtVhUiUpdateEvent("MULTI_PUBLISH_SUCCESS", 10);
        MULTI_PUBLISH_SUCCESS = cmtVhUiUpdateEvent11;
        CmtVhUiUpdateEvent cmtVhUiUpdateEvent12 = new CmtVhUiUpdateEvent("PUBLISH_EVALUATE_RESULT", 11);
        PUBLISH_EVALUATE_RESULT = cmtVhUiUpdateEvent12;
        CmtVhUiUpdateEvent[] cmtVhUiUpdateEventArr = {cmtVhUiUpdateEvent, cmtVhUiUpdateEvent2, cmtVhUiUpdateEvent3, cmtVhUiUpdateEvent4, cmtVhUiUpdateEvent5, cmtVhUiUpdateEvent6, cmtVhUiUpdateEvent7, cmtVhUiUpdateEvent8, cmtVhUiUpdateEvent9, cmtVhUiUpdateEvent10, cmtVhUiUpdateEvent11, cmtVhUiUpdateEvent12};
        $VALUES = cmtVhUiUpdateEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cmtVhUiUpdateEventArr);
    }

    public static CmtVhUiUpdateEvent valueOf(String str) {
        return (CmtVhUiUpdateEvent) Enum.valueOf(CmtVhUiUpdateEvent.class, str);
    }

    public CmtVhUiUpdateEvent(String str, int i) {
    }
}
