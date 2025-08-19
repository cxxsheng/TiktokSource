package com.ss.android.ugc.aweme.shortvideo.monitor.business.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class CreativeBizCoreMobEventName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CreativeBizCoreMobEventName[] $VALUES;
    public static final CreativeBizCoreMobEventName CLICK_ALBUM_UPLOAD;
    public static final CreativeBizCoreMobEventName DOWNLOAD;
    public static final CreativeBizCoreMobEventName ENTER_AI_CREATE_QUEUE;
    public static final CreativeBizCoreMobEventName ENTER_VIDEO_EDIT_PAGE;
    public static final CreativeBizCoreMobEventName ENTER_VIDEO_POST_PAGE;
    public static final CreativeBizCoreMobEventName ENTER_VIDEO_SHOOT_PAGE;
    public static final CreativeBizCoreMobEventName EXIT_AI_CREATE_QUEUE;
    public static final CreativeBizCoreMobEventName PUBLISH;
    public static final CreativeBizCoreMobEventName PUBLISH_FINISH;
    public static final CreativeBizCoreMobEventName RECORD_VIDEO;
    public static final CreativeBizCoreMobEventName SAVE_DRAFT;
    public static final CreativeBizCoreMobEventName SHOOT;

    public static EnumEntries<CreativeBizCoreMobEventName> getEntries() {
        return $ENTRIES;
    }

    public static CreativeBizCoreMobEventName[] values() {
        return (CreativeBizCoreMobEventName[]) $VALUES.clone();
    }

    static {
        CreativeBizCoreMobEventName creativeBizCoreMobEventName = new CreativeBizCoreMobEventName("SHOOT", 0);
        SHOOT = creativeBizCoreMobEventName;
        CreativeBizCoreMobEventName creativeBizCoreMobEventName2 = new CreativeBizCoreMobEventName("RECORD_VIDEO", 1);
        RECORD_VIDEO = creativeBizCoreMobEventName2;
        CreativeBizCoreMobEventName creativeBizCoreMobEventName3 = new CreativeBizCoreMobEventName("ENTER_VIDEO_SHOOT_PAGE", 2);
        ENTER_VIDEO_SHOOT_PAGE = creativeBizCoreMobEventName3;
        CreativeBizCoreMobEventName creativeBizCoreMobEventName4 = new CreativeBizCoreMobEventName("CLICK_ALBUM_UPLOAD", 3);
        CLICK_ALBUM_UPLOAD = creativeBizCoreMobEventName4;
        CreativeBizCoreMobEventName creativeBizCoreMobEventName5 = new CreativeBizCoreMobEventName("ENTER_VIDEO_EDIT_PAGE", 4);
        ENTER_VIDEO_EDIT_PAGE = creativeBizCoreMobEventName5;
        CreativeBizCoreMobEventName creativeBizCoreMobEventName6 = new CreativeBizCoreMobEventName("DOWNLOAD", 5);
        DOWNLOAD = creativeBizCoreMobEventName6;
        CreativeBizCoreMobEventName creativeBizCoreMobEventName7 = new CreativeBizCoreMobEventName("ENTER_VIDEO_POST_PAGE", 6);
        ENTER_VIDEO_POST_PAGE = creativeBizCoreMobEventName7;
        CreativeBizCoreMobEventName creativeBizCoreMobEventName8 = new CreativeBizCoreMobEventName("SAVE_DRAFT", 7);
        SAVE_DRAFT = creativeBizCoreMobEventName8;
        CreativeBizCoreMobEventName creativeBizCoreMobEventName9 = new CreativeBizCoreMobEventName("PUBLISH", 8);
        PUBLISH = creativeBizCoreMobEventName9;
        CreativeBizCoreMobEventName creativeBizCoreMobEventName10 = new CreativeBizCoreMobEventName("PUBLISH_FINISH", 9);
        PUBLISH_FINISH = creativeBizCoreMobEventName10;
        CreativeBizCoreMobEventName creativeBizCoreMobEventName11 = new CreativeBizCoreMobEventName("ENTER_AI_CREATE_QUEUE", 10);
        ENTER_AI_CREATE_QUEUE = creativeBizCoreMobEventName11;
        CreativeBizCoreMobEventName creativeBizCoreMobEventName12 = new CreativeBizCoreMobEventName("EXIT_AI_CREATE_QUEUE", 11);
        EXIT_AI_CREATE_QUEUE = creativeBizCoreMobEventName12;
        CreativeBizCoreMobEventName[] creativeBizCoreMobEventNameArr = {creativeBizCoreMobEventName, creativeBizCoreMobEventName2, creativeBizCoreMobEventName3, creativeBizCoreMobEventName4, creativeBizCoreMobEventName5, creativeBizCoreMobEventName6, creativeBizCoreMobEventName7, creativeBizCoreMobEventName8, creativeBizCoreMobEventName9, creativeBizCoreMobEventName10, creativeBizCoreMobEventName11, creativeBizCoreMobEventName12};
        $VALUES = creativeBizCoreMobEventNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(creativeBizCoreMobEventNameArr);
    }

    public static CreativeBizCoreMobEventName valueOf(String str) {
        return (CreativeBizCoreMobEventName) Enum.valueOf(CreativeBizCoreMobEventName.class, str);
    }

    public CreativeBizCoreMobEventName(String str, int i) {
    }
}
