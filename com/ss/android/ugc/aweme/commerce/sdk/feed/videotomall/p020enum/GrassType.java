package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum;

import X.C1026690ciO;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class GrassType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GrassType[] $VALUES;
    public static final GrassType CLICK_LIVE_HEAD;
    public static final C1026690ciO Companion;
    public static final GrassType FINISH;
    public static final GrassType ILLEGAL;
    public static final GrassType IMAGE_PLAY;
    public static final GrassType PLAYED_TIME;
    public static final GrassType PLAY_TIME_T;
    public final String grassName;

    public static EnumEntries<GrassType> getEntries() {
        return $ENTRIES;
    }

    public final String getGrassName() {
        return this.grassName;
    }

    public static GrassType[] values() {
        return (GrassType[]) $VALUES.clone();
    }

    static {
        GrassType grassType = new GrassType("PLAYED_TIME", 0, "played_time");
        PLAYED_TIME = grassType;
        GrassType grassType2 = new GrassType("FINISH", 1, "finish");
        FINISH = grassType2;
        GrassType grassType3 = new GrassType("PLAY_TIME_T", 2, "play_time_t");
        PLAY_TIME_T = grassType3;
        GrassType grassType4 = new GrassType("CLICK_LIVE_HEAD", 3, "click_head");
        CLICK_LIVE_HEAD = grassType4;
        GrassType grassType5 = new GrassType("IMAGE_PLAY", 4, "image_play");
        IMAGE_PLAY = grassType5;
        GrassType grassType6 = new GrassType("ILLEGAL", 5, "Illegal");
        ILLEGAL = grassType6;
        GrassType[] grassTypeArr = {grassType, grassType2, grassType3, grassType4, grassType5, grassType6};
        $VALUES = grassTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(grassTypeArr);
        Companion = new C1026690ciO();
    }

    public static GrassType valueOf(String str) {
        return (GrassType) Enum.valueOf(GrassType.class, str);
    }

    public GrassType(String str, int i, String str2) {
        this.grassName = str2;
    }
}
