package com.ss.android.ugc.gamora.recorder.smartscan.tips;

import X.C681610Qhg;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class TipsType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TipsType[] $VALUES;
    public static final TipsType BLOCKFACE_STICKER;
    public static final TipsType MULTIPLEXING_MUSIC_OR_STICKER;
    public static final TipsType MULTI_PICTURE_FRAME;
    public static final TipsType MUSIC_DURATION;
    public static final TipsType NONE;
    public static final TipsType QUICK_ACCESS;
    public static final TipsType SINGLE_GRAPH_SUPPORT_MUSIC;
    public static final TipsType SMARTSCAN_ENTRANCE_LONG_CLICK;
    public static final TipsType SMARTSCAN_ENTRANCE_POP_WINDOW;
    public static final TipsType TIME_STORY;
    public final int level;

    public static EnumEntries<TipsType> getEntries() {
        return $ENTRIES;
    }

    public static TipsType[] values() {
        return (TipsType[]) $VALUES.clone();
    }

    static {
        TipsType tipsType = new TipsType("NONE", 0, Integer.MIN_VALUE);
        NONE = tipsType;
        TipsType tipsType2 = new TipsType("MUSIC_DURATION", 1, UserPublishActiveness.INVALID_VALUE - C681610Qhg.LIZ());
        MUSIC_DURATION = tipsType2;
        TipsType tipsType3 = new TipsType("MULTIPLEXING_MUSIC_OR_STICKER", 2, UserPublishActiveness.INVALID_VALUE - C681610Qhg.LIZ());
        MULTIPLEXING_MUSIC_OR_STICKER = tipsType3;
        TipsType tipsType4 = new TipsType("MULTI_PICTURE_FRAME", 3, UserPublishActiveness.INVALID_VALUE - C681610Qhg.LIZ());
        MULTI_PICTURE_FRAME = tipsType4;
        TipsType tipsType5 = new TipsType("BLOCKFACE_STICKER", 4, UserPublishActiveness.INVALID_VALUE - C681610Qhg.LIZ());
        BLOCKFACE_STICKER = tipsType5;
        TipsType tipsType6 = new TipsType("QUICK_ACCESS", 5, UserPublishActiveness.INVALID_VALUE - C681610Qhg.LIZ());
        QUICK_ACCESS = tipsType6;
        TipsType tipsType7 = new TipsType("TIME_STORY", 6, UserPublishActiveness.INVALID_VALUE - C681610Qhg.LIZ());
        TIME_STORY = tipsType7;
        TipsType tipsType8 = new TipsType("SINGLE_GRAPH_SUPPORT_MUSIC", 7, UserPublishActiveness.INVALID_VALUE - C681610Qhg.LIZ());
        SINGLE_GRAPH_SUPPORT_MUSIC = tipsType8;
        TipsType tipsType9 = new TipsType("SMARTSCAN_ENTRANCE_POP_WINDOW", 8, UserPublishActiveness.INVALID_VALUE - C681610Qhg.LIZ());
        SMARTSCAN_ENTRANCE_POP_WINDOW = tipsType9;
        TipsType tipsType10 = new TipsType("SMARTSCAN_ENTRANCE_LONG_CLICK", 9, UserPublishActiveness.INVALID_VALUE - C681610Qhg.LIZ());
        SMARTSCAN_ENTRANCE_LONG_CLICK = tipsType10;
        TipsType[] tipsTypeArr = {tipsType, tipsType2, tipsType3, tipsType4, tipsType5, tipsType6, tipsType7, tipsType8, tipsType9, tipsType10};
        $VALUES = tipsTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tipsTypeArr);
    }

    public static TipsType valueOf(String str) {
        return (TipsType) Enum.valueOf(TipsType.class, str);
    }

    public final boolean isPrior(TipsType other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.level > other.level) {
            return true;
        }
        return false;
    }

    public TipsType(String str, int i, int i2) {
        this.level = i2;
    }
}
