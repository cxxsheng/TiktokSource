package com.ss.android.ugc.aweme.comment.root;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class HeaderConfig {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HeaderConfig[] $VALUES;
    public static final HeaderConfig HEADER_ANCHOR;
    public static final HeaderConfig HEADER_EXT;
    public static final HeaderConfig HEADER_NOR;
    public static final HeaderConfig NO_HEADER;

    public static EnumEntries<HeaderConfig> getEntries() {
        return $ENTRIES;
    }

    public static HeaderConfig[] values() {
        return (HeaderConfig[]) $VALUES.clone();
    }

    static {
        HeaderConfig headerConfig = new HeaderConfig("NO_HEADER", 0);
        NO_HEADER = headerConfig;
        HeaderConfig headerConfig2 = new HeaderConfig("HEADER_NOR", 1);
        HEADER_NOR = headerConfig2;
        HeaderConfig headerConfig3 = new HeaderConfig("HEADER_EXT", 2);
        HEADER_EXT = headerConfig3;
        HeaderConfig headerConfig4 = new HeaderConfig("HEADER_ANCHOR", 3);
        HEADER_ANCHOR = headerConfig4;
        HeaderConfig[] headerConfigArr = {headerConfig, headerConfig2, headerConfig3, headerConfig4};
        $VALUES = headerConfigArr;
        $ENTRIES = EnumEntriesKt.enumEntries(headerConfigArr);
    }

    public static HeaderConfig valueOf(String str) {
        return (HeaderConfig) Enum.valueOf(HeaderConfig.class, str);
    }

    public HeaderConfig(String str, int i) {
    }
}
