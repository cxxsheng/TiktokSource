package com.bytedance.android.livesdkapi.minigame;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SeiMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeiMessageType[] $VALUES;
    public final int code;
    public static final SeiMessageType CHANGE_GAME = new SeiMessageType("CHANGE_GAME", 0, 0);
    public static final SeiMessageType ADS = new SeiMessageType("ADS", 1, 1);
    public static final SeiMessageType RECHARGE = new SeiMessageType("RECHARGE", 2, 2);
    public static final SeiMessageType REAL_NAME_AUTH = new SeiMessageType("REAL_NAME_AUTH", 3, 3);

    public static final /* synthetic */ SeiMessageType[] $values() {
        return new SeiMessageType[]{CHANGE_GAME, ADS, RECHARGE, REAL_NAME_AUTH};
    }

    public static EnumEntries<SeiMessageType> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static SeiMessageType[] values() {
        return (SeiMessageType[]) $VALUES.clone();
    }

    static {
        SeiMessageType[] seiMessageTypeArr$values = $values();
        $VALUES = seiMessageTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(seiMessageTypeArr$values);
    }

    public static SeiMessageType valueOf(String str) {
        return (SeiMessageType) Enum.valueOf(SeiMessageType.class, str);
    }

    public SeiMessageType(String str, int i, int i2) {
        this.code = i2;
    }
}
