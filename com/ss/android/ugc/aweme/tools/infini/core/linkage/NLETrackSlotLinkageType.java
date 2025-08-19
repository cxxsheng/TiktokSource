package com.ss.android.ugc.aweme.tools.infini.core.linkage;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class NLETrackSlotLinkageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NLETrackSlotLinkageType[] $VALUES;
    public static final NLETrackSlotLinkageType EFFECT_FOLLOW_MAIN_TRACK;
    public static final NLETrackSlotLinkageType INFO_STICKER_FOLLOW_MAIN_TRACK;
    public static final NLETrackSlotLinkageType SOUND_EFFECT_FOLLOW_MAIN_TRACK;
    public static final NLETrackSlotLinkageType SUBTITLE_FOLLOW_MAIN_TRACK;
    public static final NLETrackSlotLinkageType SUBTITLE_TEXT_TEMPLATE_FOLLOW_MAIN_TRACK;
    public static final NLETrackSlotLinkageType SUB_TRACK_SLOT_FOLLOW_MAIN_TRACK_MUSIC_SYNC;
    public static final NLETrackSlotLinkageType TEXT_STICKER_FOLLOW_MAIN_TRACK;

    public static EnumEntries<NLETrackSlotLinkageType> getEntries() {
        return $ENTRIES;
    }

    public static NLETrackSlotLinkageType[] values() {
        return (NLETrackSlotLinkageType[]) $VALUES.clone();
    }

    static {
        NLETrackSlotLinkageType nLETrackSlotLinkageType = new NLETrackSlotLinkageType("TEXT_STICKER_FOLLOW_MAIN_TRACK", 0);
        TEXT_STICKER_FOLLOW_MAIN_TRACK = nLETrackSlotLinkageType;
        NLETrackSlotLinkageType nLETrackSlotLinkageType2 = new NLETrackSlotLinkageType("SUBTITLE_FOLLOW_MAIN_TRACK", 1);
        SUBTITLE_FOLLOW_MAIN_TRACK = nLETrackSlotLinkageType2;
        NLETrackSlotLinkageType nLETrackSlotLinkageType3 = new NLETrackSlotLinkageType("SUBTITLE_TEXT_TEMPLATE_FOLLOW_MAIN_TRACK", 2);
        SUBTITLE_TEXT_TEMPLATE_FOLLOW_MAIN_TRACK = nLETrackSlotLinkageType3;
        NLETrackSlotLinkageType nLETrackSlotLinkageType4 = new NLETrackSlotLinkageType("INFO_STICKER_FOLLOW_MAIN_TRACK", 3);
        INFO_STICKER_FOLLOW_MAIN_TRACK = nLETrackSlotLinkageType4;
        NLETrackSlotLinkageType nLETrackSlotLinkageType5 = new NLETrackSlotLinkageType("EFFECT_FOLLOW_MAIN_TRACK", 4);
        EFFECT_FOLLOW_MAIN_TRACK = nLETrackSlotLinkageType5;
        NLETrackSlotLinkageType nLETrackSlotLinkageType6 = new NLETrackSlotLinkageType("SOUND_EFFECT_FOLLOW_MAIN_TRACK", 5);
        SOUND_EFFECT_FOLLOW_MAIN_TRACK = nLETrackSlotLinkageType6;
        NLETrackSlotLinkageType nLETrackSlotLinkageType7 = new NLETrackSlotLinkageType("SUB_TRACK_SLOT_FOLLOW_MAIN_TRACK_MUSIC_SYNC", 6);
        SUB_TRACK_SLOT_FOLLOW_MAIN_TRACK_MUSIC_SYNC = nLETrackSlotLinkageType7;
        NLETrackSlotLinkageType[] nLETrackSlotLinkageTypeArr = {nLETrackSlotLinkageType, nLETrackSlotLinkageType2, nLETrackSlotLinkageType3, nLETrackSlotLinkageType4, nLETrackSlotLinkageType5, nLETrackSlotLinkageType6, nLETrackSlotLinkageType7};
        $VALUES = nLETrackSlotLinkageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nLETrackSlotLinkageTypeArr);
    }

    public static NLETrackSlotLinkageType valueOf(String str) {
        return (NLETrackSlotLinkageType) Enum.valueOf(NLETrackSlotLinkageType.class, str);
    }

    public NLETrackSlotLinkageType(String str, int i) {
    }
}
