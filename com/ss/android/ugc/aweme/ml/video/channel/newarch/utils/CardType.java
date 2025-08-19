package com.ss.android.ugc.aweme.ml.video.channel.newarch.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class CardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardType[] $VALUES;
    public static final CardType AUTO_PLAY_NORMAL_VIDEO;
    public static final CardType PLAYABLE_COPY_RIGHT_VIDEO;
    public static final CardType PLAYABLE_NORMAL_VIDEO;
    public static final CardType STATIC_COPY_RIGHT_VIDEO;
    public static final CardType STATIC_NORMAL_VIDEO;
    public final String type;

    public static EnumEntries<CardType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static CardType[] values() {
        return (CardType[]) $VALUES.clone();
    }

    static {
        CardType cardType = new CardType("STATIC_NORMAL_VIDEO", 0, "ml_video_static_normal_video");
        STATIC_NORMAL_VIDEO = cardType;
        CardType cardType2 = new CardType("STATIC_COPY_RIGHT_VIDEO", 1, "ml_video_static_copy_right_video");
        STATIC_COPY_RIGHT_VIDEO = cardType2;
        CardType cardType3 = new CardType("PLAYABLE_NORMAL_VIDEO", 2, "ml_video_playable_normal_video");
        PLAYABLE_NORMAL_VIDEO = cardType3;
        CardType cardType4 = new CardType("PLAYABLE_COPY_RIGHT_VIDEO", 3, "ml_video_playable_copy_right_video");
        PLAYABLE_COPY_RIGHT_VIDEO = cardType4;
        CardType cardType5 = new CardType("AUTO_PLAY_NORMAL_VIDEO", 4, "ml_video_autoplay_normal_video");
        AUTO_PLAY_NORMAL_VIDEO = cardType5;
        CardType[] cardTypeArr = {cardType, cardType2, cardType3, cardType4, cardType5};
        $VALUES = cardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardTypeArr);
    }

    public static CardType valueOf(String str) {
        return (CardType) Enum.valueOf(CardType.class, str);
    }

    public CardType(String str, int i, String str2) {
        this.type = str2;
    }
}
