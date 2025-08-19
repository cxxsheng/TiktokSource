package com.bytedance.android.livesdk.livecommerce.network.response;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FlashPermissionStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FlashPermissionStatus[] $VALUES;
    public static final FlashPermissionStatus NOT_OPEN_YET;
    public static final FlashPermissionStatus OFF;
    public static final FlashPermissionStatus ON;
    public static final FlashPermissionStatus PAUSED;
    public final int status;

    public static EnumEntries<FlashPermissionStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static FlashPermissionStatus[] values() {
        return (FlashPermissionStatus[]) $VALUES.clone();
    }

    static {
        FlashPermissionStatus flashPermissionStatus = new FlashPermissionStatus("NOT_OPEN_YET", 0, -1);
        NOT_OPEN_YET = flashPermissionStatus;
        FlashPermissionStatus flashPermissionStatus2 = new FlashPermissionStatus("OFF", 1, 0);
        OFF = flashPermissionStatus2;
        FlashPermissionStatus flashPermissionStatus3 = new FlashPermissionStatus("ON", 2, 1);
        ON = flashPermissionStatus3;
        FlashPermissionStatus flashPermissionStatus4 = new FlashPermissionStatus("PAUSED", 3, 2);
        PAUSED = flashPermissionStatus4;
        FlashPermissionStatus[] flashPermissionStatusArr = {flashPermissionStatus, flashPermissionStatus2, flashPermissionStatus3, flashPermissionStatus4};
        $VALUES = flashPermissionStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(flashPermissionStatusArr);
    }

    public static FlashPermissionStatus valueOf(String str) {
        return (FlashPermissionStatus) Enum.valueOf(FlashPermissionStatus.class, str);
    }

    public FlashPermissionStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
