package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SourceType[] $VALUES;
    public static final SourceType CLIENT_AUTO_UNLOCK;
    public final String type = "client_auto_unlock";

    public static EnumEntries<SourceType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static SourceType[] values() {
        return (SourceType[]) $VALUES.clone();
    }

    static {
        SourceType sourceType = new SourceType();
        CLIENT_AUTO_UNLOCK = sourceType;
        SourceType[] sourceTypeArr = {sourceType};
        $VALUES = sourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sourceTypeArr);
    }

    public static SourceType valueOf(String str) {
        return (SourceType) Enum.valueOf(SourceType.class, str);
    }
}
