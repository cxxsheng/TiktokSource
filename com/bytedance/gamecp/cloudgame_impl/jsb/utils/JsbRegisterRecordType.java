package com.bytedance.gamecp.cloudgame_impl.jsb.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class JsbRegisterRecordType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JsbRegisterRecordType[] $VALUES;
    public static final JsbRegisterRecordType ACTIVITY;
    public static final JsbRegisterRecordType RUNTIME;

    public static EnumEntries<JsbRegisterRecordType> getEntries() {
        return $ENTRIES;
    }

    public static JsbRegisterRecordType[] values() {
        return (JsbRegisterRecordType[]) $VALUES.clone();
    }

    static {
        JsbRegisterRecordType jsbRegisterRecordType = new JsbRegisterRecordType("ACTIVITY", 0);
        ACTIVITY = jsbRegisterRecordType;
        JsbRegisterRecordType jsbRegisterRecordType2 = new JsbRegisterRecordType("RUNTIME", 1);
        RUNTIME = jsbRegisterRecordType2;
        JsbRegisterRecordType[] jsbRegisterRecordTypeArr = {jsbRegisterRecordType, jsbRegisterRecordType2};
        $VALUES = jsbRegisterRecordTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jsbRegisterRecordTypeArr);
    }

    public static JsbRegisterRecordType valueOf(String str) {
        return (JsbRegisterRecordType) Enum.valueOf(JsbRegisterRecordType.class, str);
    }

    public JsbRegisterRecordType(String str, int i) {
    }
}
