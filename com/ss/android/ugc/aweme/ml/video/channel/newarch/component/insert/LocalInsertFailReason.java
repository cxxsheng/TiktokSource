package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LocalInsertFailReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LocalInsertFailReason[] $VALUES;
    public static final LocalInsertFailReason INVALID_INSERT_DATA;
    public static final LocalInsertFailReason LOW_PRIORITY;
    public static final LocalInsertFailReason NO_MATCH_POSITION;
    public static final LocalInsertFailReason QUESTIONNAIRE_CONFLICT;
    public final String reason;

    public static EnumEntries<LocalInsertFailReason> getEntries() {
        return $ENTRIES;
    }

    public final String getReason() {
        return this.reason;
    }

    public static LocalInsertFailReason[] values() {
        return (LocalInsertFailReason[]) $VALUES.clone();
    }

    static {
        LocalInsertFailReason localInsertFailReason = new LocalInsertFailReason("INVALID_INSERT_DATA", 0, "insert data invalid");
        INVALID_INSERT_DATA = localInsertFailReason;
        LocalInsertFailReason localInsertFailReason2 = new LocalInsertFailReason("NO_MATCH_POSITION", 1, "no matching position");
        NO_MATCH_POSITION = localInsertFailReason2;
        LocalInsertFailReason localInsertFailReason3 = new LocalInsertFailReason("LOW_PRIORITY", 2, "low priority");
        LOW_PRIORITY = localInsertFailReason3;
        LocalInsertFailReason localInsertFailReason4 = new LocalInsertFailReason("QUESTIONNAIRE_CONFLICT", 3, "questionnaire conflict");
        QUESTIONNAIRE_CONFLICT = localInsertFailReason4;
        LocalInsertFailReason[] localInsertFailReasonArr = {localInsertFailReason, localInsertFailReason2, localInsertFailReason3, localInsertFailReason4};
        $VALUES = localInsertFailReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(localInsertFailReasonArr);
    }

    public static LocalInsertFailReason valueOf(String str) {
        return (LocalInsertFailReason) Enum.valueOf(LocalInsertFailReason.class, str);
    }

    public LocalInsertFailReason(String str, int i, String str2) {
        this.reason = str2;
    }
}
