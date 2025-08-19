package com.ss.android.ugc.campaign.coin.task.common;

import com.byted.mgl.merge.local.BuildConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ShareTaskFailCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareTaskFailCode[] $VALUES;
    public static final ShareTaskFailCode REQ_PARAM_WRONG;
    public static final ShareTaskFailCode SERVER_READ_TASK_FAILED;
    public final int code;

    public static EnumEntries<ShareTaskFailCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static ShareTaskFailCode[] values() {
        return (ShareTaskFailCode[]) $VALUES.clone();
    }

    static {
        ShareTaskFailCode shareTaskFailCode = new ShareTaskFailCode("REQ_PARAM_WRONG", 0, BuildConfig.VERSION_CODE);
        REQ_PARAM_WRONG = shareTaskFailCode;
        ShareTaskFailCode shareTaskFailCode2 = new ShareTaskFailCode("SERVER_READ_TASK_FAILED", 1, 10001);
        SERVER_READ_TASK_FAILED = shareTaskFailCode2;
        ShareTaskFailCode[] shareTaskFailCodeArr = {shareTaskFailCode, shareTaskFailCode2};
        $VALUES = shareTaskFailCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareTaskFailCodeArr);
    }

    public static ShareTaskFailCode valueOf(String str) {
        return (ShareTaskFailCode) Enum.valueOf(ShareTaskFailCode.class, str);
    }

    public ShareTaskFailCode(String str, int i, int i2) {
        this.code = i2;
    }
}
