package com.ss.android.ugc.aweme.miniluna.share;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class DisLikeIconType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DisLikeIconType[] $VALUES;
    public static final DisLikeIconType MINI;
    public static final DisLikeIconType MUSIC_CARD;

    public static EnumEntries<DisLikeIconType> getEntries() {
        return $ENTRIES;
    }

    public static DisLikeIconType[] values() {
        return (DisLikeIconType[]) $VALUES.clone();
    }

    static {
        DisLikeIconType disLikeIconType = new DisLikeIconType("MINI", 0);
        MINI = disLikeIconType;
        DisLikeIconType disLikeIconType2 = new DisLikeIconType("MUSIC_CARD", 1);
        MUSIC_CARD = disLikeIconType2;
        DisLikeIconType[] disLikeIconTypeArr = {disLikeIconType, disLikeIconType2};
        $VALUES = disLikeIconTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(disLikeIconTypeArr);
    }

    public static DisLikeIconType valueOf(String str) {
        return (DisLikeIconType) Enum.valueOf(DisLikeIconType.class, str);
    }

    public DisLikeIconType(String str, int i) {
    }
}
