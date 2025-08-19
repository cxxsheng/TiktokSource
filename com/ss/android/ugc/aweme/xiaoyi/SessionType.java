package com.ss.android.ugc.aweme.xiaoyi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SessionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SessionType[] $VALUES;
    public static final SessionType DONATION;
    public static final SessionType REMOVE;
    public final String typeKey;

    public static EnumEntries<SessionType> getEntries() {
        return $ENTRIES;
    }

    public final String getTypeKey() {
        return this.typeKey;
    }

    public static SessionType[] values() {
        return (SessionType[]) $VALUES.clone();
    }

    static {
        SessionType sessionType = new SessionType("DONATION", 0, "featurePrediction");
        DONATION = sessionType;
        SessionType sessionType2 = new SessionType("REMOVE", 1, "controlProtocol");
        REMOVE = sessionType2;
        SessionType[] sessionTypeArr = {sessionType, sessionType2};
        $VALUES = sessionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sessionTypeArr);
    }

    public static SessionType valueOf(String str) {
        return (SessionType) Enum.valueOf(SessionType.class, str);
    }

    public SessionType(String str, int i, String str2) {
        this.typeKey = str2;
    }
}
