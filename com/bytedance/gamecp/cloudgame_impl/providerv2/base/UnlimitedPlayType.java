package com.bytedance.gamecp.cloudgame_impl.providerv2.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UnlimitedPlayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UnlimitedPlayType[] $VALUES;
    public static final UnlimitedPlayType UPDATE_UNLIMITED_PLAY_INFO;
    public final int value = 0;

    public static EnumEntries<UnlimitedPlayType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UnlimitedPlayType[] values() {
        return (UnlimitedPlayType[]) $VALUES.clone();
    }

    static {
        UnlimitedPlayType unlimitedPlayType = new UnlimitedPlayType();
        UPDATE_UNLIMITED_PLAY_INFO = unlimitedPlayType;
        UnlimitedPlayType[] unlimitedPlayTypeArr = {unlimitedPlayType};
        $VALUES = unlimitedPlayTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(unlimitedPlayTypeArr);
    }

    public static UnlimitedPlayType valueOf(String str) {
        return (UnlimitedPlayType) Enum.valueOf(UnlimitedPlayType.class, str);
    }
}
