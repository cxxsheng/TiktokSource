package com.ss.android.ugc.campaign.coin.task.share.exception;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ShareFailCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareFailCode[] $VALUES;
    public static final ShareFailCode FREQ_FAILED_REASON_1;
    public static final ShareFailCode FREQ_FAILED_REASON_2;
    public final int code;

    public static EnumEntries<ShareFailCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static ShareFailCode[] values() {
        return (ShareFailCode[]) $VALUES.clone();
    }

    static {
        ShareFailCode shareFailCode = new ShareFailCode("FREQ_FAILED_REASON_1", 0, 10003);
        FREQ_FAILED_REASON_1 = shareFailCode;
        ShareFailCode shareFailCode2 = new ShareFailCode("FREQ_FAILED_REASON_2", 1, 10004);
        FREQ_FAILED_REASON_2 = shareFailCode2;
        ShareFailCode[] shareFailCodeArr = {shareFailCode, shareFailCode2};
        $VALUES = shareFailCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareFailCodeArr);
    }

    public static ShareFailCode valueOf(String str) {
        return (ShareFailCode) Enum.valueOf(ShareFailCode.class, str);
    }

    public ShareFailCode(String str, int i, int i2) {
        this.code = i2;
    }
}
