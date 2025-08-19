package com.bytedance.locallife.aweme.groupon.basic.session;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SessionParamsType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SessionParamsType[] $VALUES;
    public static final SessionParamsType COMMON_PARAMS;
    public static final SessionParamsType EXTRA_PARAMS;
    public static final SessionParamsType SCHEMA_PARAMS;
    public static final SessionParamsType TRACK_PARAMS;

    public static EnumEntries<SessionParamsType> getEntries() {
        return $ENTRIES;
    }

    public static SessionParamsType[] values() {
        return (SessionParamsType[]) $VALUES.clone();
    }

    static {
        SessionParamsType sessionParamsType = new SessionParamsType("COMMON_PARAMS", 0);
        COMMON_PARAMS = sessionParamsType;
        SessionParamsType sessionParamsType2 = new SessionParamsType("TRACK_PARAMS", 1);
        TRACK_PARAMS = sessionParamsType2;
        SessionParamsType sessionParamsType3 = new SessionParamsType("SCHEMA_PARAMS", 2);
        SCHEMA_PARAMS = sessionParamsType3;
        SessionParamsType sessionParamsType4 = new SessionParamsType("EXTRA_PARAMS", 3);
        EXTRA_PARAMS = sessionParamsType4;
        SessionParamsType[] sessionParamsTypeArr = {sessionParamsType, sessionParamsType2, sessionParamsType3, sessionParamsType4};
        $VALUES = sessionParamsTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sessionParamsTypeArr);
    }

    public static SessionParamsType valueOf(String str) {
        return (SessionParamsType) Enum.valueOf(SessionParamsType.class, str);
    }

    public SessionParamsType(String str, int i) {
    }
}
