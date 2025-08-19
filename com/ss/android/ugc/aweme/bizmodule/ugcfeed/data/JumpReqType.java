package com.ss.android.ugc.aweme.bizmodule.ugcfeed.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class JumpReqType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JumpReqType[] $VALUES;
    public static final JumpReqType JUMP_NEXT_HOT;
    public static final JumpReqType UNKNOWN;
    public final String str;

    public static EnumEntries<JumpReqType> getEntries() {
        return $ENTRIES;
    }

    public final String getStr() {
        return this.str;
    }

    public static JumpReqType[] values() {
        return (JumpReqType[]) $VALUES.clone();
    }

    static {
        JumpReqType jumpReqType = new JumpReqType("UNKNOWN", 0, "unknown");
        UNKNOWN = jumpReqType;
        JumpReqType jumpReqType2 = new JumpReqType("JUMP_NEXT_HOT", 1, "next_hot");
        JUMP_NEXT_HOT = jumpReqType2;
        JumpReqType[] jumpReqTypeArr = {jumpReqType, jumpReqType2};
        $VALUES = jumpReqTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jumpReqTypeArr);
    }

    public static JumpReqType valueOf(String str) {
        return (JumpReqType) Enum.valueOf(JumpReqType.class, str);
    }

    public JumpReqType(String str, int i, String str2) {
        this.str = str2;
    }
}
