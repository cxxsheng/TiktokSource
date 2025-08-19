package com.ss.android.ugc.aweme.feed.generalvideoscaling;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class PanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelType[] $VALUES;
    public static final PanelType AD_LANDING_PAGE;
    public static final PanelType CHAPTER;
    public static final PanelType CHAPTER_HIGH;
    public static final PanelType COCREATE;
    public static final PanelType COMMENT;
    public static final PanelType DETAIL_PAGE;
    public static final PanelType FOLLOW_SHOOT_ANCHOR;
    public static final PanelType GAMECP_GAME_DETAIL;
    public static final PanelType IM_HALF_CHAT;
    public static final PanelType POI;
    public static final PanelType UNKNOWN;
    public static final PanelType VIDEO_ANAL;
    public static final PanelType VISUAL_SPEECH;

    public static EnumEntries<PanelType> getEntries() {
        return $ENTRIES;
    }

    public static PanelType[] values() {
        return (PanelType[]) $VALUES.clone();
    }

    static {
        PanelType panelType = new PanelType("UNKNOWN", 0);
        UNKNOWN = panelType;
        PanelType panelType2 = new PanelType("COMMENT", 1);
        COMMENT = panelType2;
        PanelType panelType3 = new PanelType("POI", 2);
        POI = panelType3;
        PanelType panelType4 = new PanelType("VIDEO_ANAL", 3);
        VIDEO_ANAL = panelType4;
        PanelType panelType5 = new PanelType("IM_HALF_CHAT", 4);
        IM_HALF_CHAT = panelType5;
        PanelType panelType6 = new PanelType("FOLLOW_SHOOT_ANCHOR", 5);
        FOLLOW_SHOOT_ANCHOR = panelType6;
        PanelType panelType7 = new PanelType("AD_LANDING_PAGE", 6);
        AD_LANDING_PAGE = panelType7;
        PanelType panelType8 = new PanelType("DETAIL_PAGE", 7);
        DETAIL_PAGE = panelType8;
        PanelType panelType9 = new PanelType("VISUAL_SPEECH", 8);
        VISUAL_SPEECH = panelType9;
        PanelType panelType10 = new PanelType("GAMECP_GAME_DETAIL", 9);
        GAMECP_GAME_DETAIL = panelType10;
        PanelType panelType11 = new PanelType("COCREATE", 10);
        COCREATE = panelType11;
        PanelType panelType12 = new PanelType("CHAPTER", 11);
        CHAPTER = panelType12;
        PanelType panelType13 = new PanelType("CHAPTER_HIGH", 12);
        CHAPTER_HIGH = panelType13;
        PanelType[] panelTypeArr = {panelType, panelType2, panelType3, panelType4, panelType5, panelType6, panelType7, panelType8, panelType9, panelType10, panelType11, panelType12, panelType13};
        $VALUES = panelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelTypeArr);
    }

    public static PanelType valueOf(String str) {
        return (PanelType) Enum.valueOf(PanelType.class, str);
    }

    public PanelType(String str, int i) {
    }
}
