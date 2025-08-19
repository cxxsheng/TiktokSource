package com.ss.ugc.android.editor.track.fuctiontrack;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class TrackPanelSlotType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrackPanelSlotType[] $VALUES;
    public static final TrackPanelSlotType EFFECT;
    public static final TrackPanelSlotType MUSIC;
    public static final TrackPanelSlotType NLE_RENDER_INFO_STICKER;
    public static final TrackPanelSlotType SUBTITLE;
    public static final TrackPanelSlotType SUBTITLE_TEXT_TEMPLATE;
    public static final TrackPanelSlotType TEXT;

    public static EnumEntries<TrackPanelSlotType> getEntries() {
        return $ENTRIES;
    }

    public static TrackPanelSlotType[] values() {
        return (TrackPanelSlotType[]) $VALUES.clone();
    }

    static {
        TrackPanelSlotType trackPanelSlotType = new TrackPanelSlotType("MUSIC", 0);
        MUSIC = trackPanelSlotType;
        TrackPanelSlotType trackPanelSlotType2 = new TrackPanelSlotType("NLE_RENDER_INFO_STICKER", 1);
        NLE_RENDER_INFO_STICKER = trackPanelSlotType2;
        TrackPanelSlotType trackPanelSlotType3 = new TrackPanelSlotType("TEXT", 2);
        TEXT = trackPanelSlotType3;
        TrackPanelSlotType trackPanelSlotType4 = new TrackPanelSlotType("SUBTITLE", 3);
        SUBTITLE = trackPanelSlotType4;
        TrackPanelSlotType trackPanelSlotType5 = new TrackPanelSlotType("EFFECT", 4);
        EFFECT = trackPanelSlotType5;
        TrackPanelSlotType trackPanelSlotType6 = new TrackPanelSlotType("SUBTITLE_TEXT_TEMPLATE", 5);
        SUBTITLE_TEXT_TEMPLATE = trackPanelSlotType6;
        TrackPanelSlotType[] trackPanelSlotTypeArr = {trackPanelSlotType, trackPanelSlotType2, trackPanelSlotType3, trackPanelSlotType4, trackPanelSlotType5, trackPanelSlotType6};
        $VALUES = trackPanelSlotTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trackPanelSlotTypeArr);
    }

    public static TrackPanelSlotType valueOf(String str) {
        return (TrackPanelSlotType) Enum.valueOf(TrackPanelSlotType.class, str);
    }

    public TrackPanelSlotType(String str, int i) {
    }
}
