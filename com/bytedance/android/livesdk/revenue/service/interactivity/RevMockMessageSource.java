package com.bytedance.android.livesdk.revenue.service.interactivity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RevMockMessageSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevMockMessageSource[] $VALUES;
    public static final RevMockMessageSource GIFT;

    public static EnumEntries<RevMockMessageSource> getEntries() {
        return $ENTRIES;
    }

    public static RevMockMessageSource[] values() {
        return (RevMockMessageSource[]) $VALUES.clone();
    }

    static {
        RevMockMessageSource revMockMessageSource = new RevMockMessageSource();
        GIFT = revMockMessageSource;
        RevMockMessageSource[] revMockMessageSourceArr = {revMockMessageSource};
        $VALUES = revMockMessageSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revMockMessageSourceArr);
    }

    public static RevMockMessageSource valueOf(String str) {
        return (RevMockMessageSource) Enum.valueOf(RevMockMessageSource.class, str);
    }
}
