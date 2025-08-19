package com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UpdateGiftStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateGiftStatus[] $VALUES;
    public static final UpdateGiftStatus CouponUnusable;
    public static final UpdateGiftStatus StatusFail;
    public static final UpdateGiftStatus StatusSuccess;
    public final int value;

    public static EnumEntries<UpdateGiftStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UpdateGiftStatus[] values() {
        return (UpdateGiftStatus[]) $VALUES.clone();
    }

    static {
        UpdateGiftStatus updateGiftStatus = new UpdateGiftStatus("StatusSuccess", 0, 0);
        StatusSuccess = updateGiftStatus;
        UpdateGiftStatus updateGiftStatus2 = new UpdateGiftStatus("StatusFail", 1, 1);
        StatusFail = updateGiftStatus2;
        UpdateGiftStatus updateGiftStatus3 = new UpdateGiftStatus("CouponUnusable", 2, 2);
        CouponUnusable = updateGiftStatus3;
        UpdateGiftStatus[] updateGiftStatusArr = {updateGiftStatus, updateGiftStatus2, updateGiftStatus3};
        $VALUES = updateGiftStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateGiftStatusArr);
    }

    public static UpdateGiftStatus valueOf(String str) {
        return (UpdateGiftStatus) Enum.valueOf(UpdateGiftStatus.class, str);
    }

    public UpdateGiftStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
