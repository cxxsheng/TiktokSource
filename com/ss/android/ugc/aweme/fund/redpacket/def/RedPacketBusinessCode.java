package com.ss.android.ugc.aweme.fund.redpacket.def;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class RedPacketBusinessCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketBusinessCode[] $VALUES;
    public static final RedPacketBusinessCode CREATE_LIMIT;
    public static final RedPacketBusinessCode DEFAULT_FAIL;
    public static final RedPacketBusinessCode FAIL_CJ;
    public static final RedPacketBusinessCode FORBIDDEN;
    public static final RedPacketBusinessCode GAMBLING_FAIL;
    public static final RedPacketBusinessCode NEED_REAL_NAME_VERIFY;
    public static final RedPacketBusinessCode OPEN_AUTH_VERIFY;
    public static final RedPacketBusinessCode OPEN_LIMIT;
    public static final RedPacketBusinessCode PUNISH_FORBIDDEN;
    public static final RedPacketBusinessCode SEND_FORBIDDEN_LOCK;
    public static final RedPacketBusinessCode SEND_NEED_CONFIRM;
    public static final RedPacketBusinessCode SLIDER_CODE;
    public static final RedPacketBusinessCode SUCCESS;
    public static final RedPacketBusinessCode VERIFICATION_CODE;
    public final int value;

    public static EnumEntries<RedPacketBusinessCode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RedPacketBusinessCode[] values() {
        return (RedPacketBusinessCode[]) $VALUES.clone();
    }

    static {
        RedPacketBusinessCode redPacketBusinessCode = new RedPacketBusinessCode("SUCCESS", 0, 0);
        SUCCESS = redPacketBusinessCode;
        RedPacketBusinessCode redPacketBusinessCode2 = new RedPacketBusinessCode("NEED_REAL_NAME_VERIFY", 1, 1000);
        NEED_REAL_NAME_VERIFY = redPacketBusinessCode2;
        RedPacketBusinessCode redPacketBusinessCode3 = new RedPacketBusinessCode("SEND_NEED_CONFIRM", 2, 1001);
        SEND_NEED_CONFIRM = redPacketBusinessCode3;
        RedPacketBusinessCode redPacketBusinessCode4 = new RedPacketBusinessCode("FORBIDDEN", 3, 1002);
        FORBIDDEN = redPacketBusinessCode4;
        RedPacketBusinessCode redPacketBusinessCode5 = new RedPacketBusinessCode("VERIFICATION_CODE", 4, 1003);
        VERIFICATION_CODE = redPacketBusinessCode5;
        RedPacketBusinessCode redPacketBusinessCode6 = new RedPacketBusinessCode("SLIDER_CODE", 5, 1004);
        SLIDER_CODE = redPacketBusinessCode6;
        RedPacketBusinessCode redPacketBusinessCode7 = new RedPacketBusinessCode("OPEN_AUTH_VERIFY", 6, 1005);
        OPEN_AUTH_VERIFY = redPacketBusinessCode7;
        RedPacketBusinessCode redPacketBusinessCode8 = new RedPacketBusinessCode("OPEN_LIMIT", 7, 1006);
        OPEN_LIMIT = redPacketBusinessCode8;
        RedPacketBusinessCode redPacketBusinessCode9 = new RedPacketBusinessCode("FAIL_CJ", 8, 1007);
        FAIL_CJ = redPacketBusinessCode9;
        RedPacketBusinessCode redPacketBusinessCode10 = new RedPacketBusinessCode("SEND_FORBIDDEN_LOCK", 9, 1008);
        SEND_FORBIDDEN_LOCK = redPacketBusinessCode10;
        RedPacketBusinessCode redPacketBusinessCode11 = new RedPacketBusinessCode("PUNISH_FORBIDDEN", 10, 1009);
        PUNISH_FORBIDDEN = redPacketBusinessCode11;
        RedPacketBusinessCode redPacketBusinessCode12 = new RedPacketBusinessCode("DEFAULT_FAIL", 11, 1010);
        DEFAULT_FAIL = redPacketBusinessCode12;
        RedPacketBusinessCode redPacketBusinessCode13 = new RedPacketBusinessCode("GAMBLING_FAIL", 12, 1018);
        GAMBLING_FAIL = redPacketBusinessCode13;
        RedPacketBusinessCode redPacketBusinessCode14 = new RedPacketBusinessCode("CREATE_LIMIT", 13, 1020);
        CREATE_LIMIT = redPacketBusinessCode14;
        RedPacketBusinessCode[] redPacketBusinessCodeArr = {redPacketBusinessCode, redPacketBusinessCode2, redPacketBusinessCode3, redPacketBusinessCode4, redPacketBusinessCode5, redPacketBusinessCode6, redPacketBusinessCode7, redPacketBusinessCode8, redPacketBusinessCode9, redPacketBusinessCode10, redPacketBusinessCode11, redPacketBusinessCode12, redPacketBusinessCode13, redPacketBusinessCode14};
        $VALUES = redPacketBusinessCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketBusinessCodeArr);
    }

    public static RedPacketBusinessCode valueOf(String str) {
        return (RedPacketBusinessCode) Enum.valueOf(RedPacketBusinessCode.class, str);
    }

    public RedPacketBusinessCode(String str, int i, int i2) {
        this.value = i2;
    }
}
