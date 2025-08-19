package com.bytedance.android.livesdkapi.minigame;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class CanStartLiveStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CanStartLiveStatus[] $VALUES;
    public final int code;
    public static final CanStartLiveStatus CAN_LIVE = new CanStartLiveStatus("CAN_LIVE", 0, 0);
    public static final CanStartLiveStatus ANCHOR_BLOCKED = new CanStartLiveStatus("ANCHOR_BLOCKED", 1, 1);
    public static final CanStartLiveStatus USER_NOT_LOGIN = new CanStartLiveStatus("USER_NOT_LOGIN", 2, 2);
    public static final CanStartLiveStatus USER_NOT_VERIFIED = new CanStartLiveStatus("USER_NOT_VERIFIED", 3, 3);
    public static final CanStartLiveStatus USER_IS_CHILDREN = new CanStartLiveStatus("USER_IS_CHILDREN", 4, 4);
    public static final CanStartLiveStatus BAD_NETWORK = new CanStartLiveStatus("BAD_NETWORK", 5, 5);
    public static final CanStartLiveStatus NO_NETWORK = new CanStartLiveStatus("NO_NETWORK", 6, 6);

    public static final /* synthetic */ CanStartLiveStatus[] $values() {
        return new CanStartLiveStatus[]{CAN_LIVE, ANCHOR_BLOCKED, USER_NOT_LOGIN, USER_NOT_VERIFIED, USER_IS_CHILDREN, BAD_NETWORK, NO_NETWORK};
    }

    public static EnumEntries<CanStartLiveStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static CanStartLiveStatus[] values() {
        return (CanStartLiveStatus[]) $VALUES.clone();
    }

    static {
        CanStartLiveStatus[] canStartLiveStatusArr$values = $values();
        $VALUES = canStartLiveStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(canStartLiveStatusArr$values);
    }

    public static CanStartLiveStatus valueOf(String str) {
        return (CanStartLiveStatus) Enum.valueOf(CanStartLiveStatus.class, str);
    }

    public CanStartLiveStatus(String str, int i, int i2) {
        this.code = i2;
    }
}
