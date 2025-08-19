package com.ss.android.ugc.aweme.feed.older_guide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class OlderGuideType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OlderGuideType[] $VALUES;
    public static final OlderGuideType COMMENT = new OlderGuideType("COMMENT", 0);
    public static final OlderGuideType LIKE = new OlderGuideType("LIKE", 1);
    public static final OlderGuideType PROFILE = new OlderGuideType("PROFILE", 2);

    public static final /* synthetic */ OlderGuideType[] $values() {
        return new OlderGuideType[]{COMMENT, LIKE, PROFILE};
    }

    public static EnumEntries<OlderGuideType> getEntries() {
        return $ENTRIES;
    }

    public static OlderGuideType[] values() {
        return (OlderGuideType[]) $VALUES.clone();
    }

    static {
        OlderGuideType[] olderGuideTypeArr$values = $values();
        $VALUES = olderGuideTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(olderGuideTypeArr$values);
    }

    public static OlderGuideType valueOf(String str) {
        return (OlderGuideType) Enum.valueOf(OlderGuideType.class, str);
    }

    public OlderGuideType(String str, int i) {
    }
}
