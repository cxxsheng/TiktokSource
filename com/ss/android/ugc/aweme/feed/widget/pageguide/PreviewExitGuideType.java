package com.ss.android.ugc.aweme.feed.widget.pageguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class PreviewExitGuideType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewExitGuideType[] $VALUES;
    public static final PreviewExitGuideType LIVE_BROADCAST_GUIDE;
    public static final PreviewExitGuideType LIVE_TAB_DEFAULT;
    public static final PreviewExitGuideType LIVE_TAB_FOLLOW;
    public static final PreviewExitGuideType LIVE_TAB_GUIDE;
    public static final PreviewExitGuideType LIVE_TAB_OFFEN;
    public static final PreviewExitGuideType LIVE_TAB_RESERVE;
    public static final PreviewExitGuideType LIVE_TAB_SIMILIAR;
    public final int type;

    public static EnumEntries<PreviewExitGuideType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static PreviewExitGuideType[] values() {
        return (PreviewExitGuideType[]) $VALUES.clone();
    }

    static {
        PreviewExitGuideType previewExitGuideType = new PreviewExitGuideType("LIVE_TAB_GUIDE", 0, 1);
        LIVE_TAB_GUIDE = previewExitGuideType;
        PreviewExitGuideType previewExitGuideType2 = new PreviewExitGuideType("LIVE_BROADCAST_GUIDE", 1, 2);
        LIVE_BROADCAST_GUIDE = previewExitGuideType2;
        PreviewExitGuideType previewExitGuideType3 = new PreviewExitGuideType("LIVE_TAB_RESERVE", 2, 3);
        LIVE_TAB_RESERVE = previewExitGuideType3;
        PreviewExitGuideType previewExitGuideType4 = new PreviewExitGuideType("LIVE_TAB_FOLLOW", 3, 4);
        LIVE_TAB_FOLLOW = previewExitGuideType4;
        PreviewExitGuideType previewExitGuideType5 = new PreviewExitGuideType("LIVE_TAB_OFFEN", 4, 5);
        LIVE_TAB_OFFEN = previewExitGuideType5;
        PreviewExitGuideType previewExitGuideType6 = new PreviewExitGuideType("LIVE_TAB_SIMILIAR", 5, 6);
        LIVE_TAB_SIMILIAR = previewExitGuideType6;
        PreviewExitGuideType previewExitGuideType7 = new PreviewExitGuideType("LIVE_TAB_DEFAULT", 6, 7);
        LIVE_TAB_DEFAULT = previewExitGuideType7;
        PreviewExitGuideType[] previewExitGuideTypeArr = {previewExitGuideType, previewExitGuideType2, previewExitGuideType3, previewExitGuideType4, previewExitGuideType5, previewExitGuideType6, previewExitGuideType7};
        $VALUES = previewExitGuideTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewExitGuideTypeArr);
    }

    public static PreviewExitGuideType valueOf(String str) {
        return (PreviewExitGuideType) Enum.valueOf(PreviewExitGuideType.class, str);
    }

    public PreviewExitGuideType(String str, int i, int i2) {
        this.type = i2;
    }
}
