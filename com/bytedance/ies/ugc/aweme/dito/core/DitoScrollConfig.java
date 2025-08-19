package com.bytedance.ies.ugc.aweme.dito.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class DitoScrollConfig {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DitoScrollConfig[] $VALUES;
    public static final DitoScrollConfig DEFAULT;
    public static final DitoScrollConfig FOOTER;
    public static final DitoScrollConfig HEADER;
    public static final DitoScrollConfig HEADER_FOOTER;

    public static EnumEntries<DitoScrollConfig> getEntries() {
        return $ENTRIES;
    }

    public static DitoScrollConfig[] values() {
        return (DitoScrollConfig[]) $VALUES.clone();
    }

    static {
        DitoScrollConfig ditoScrollConfig = new DitoScrollConfig("DEFAULT", 0);
        DEFAULT = ditoScrollConfig;
        DitoScrollConfig ditoScrollConfig2 = new DitoScrollConfig("HEADER", 1);
        HEADER = ditoScrollConfig2;
        DitoScrollConfig ditoScrollConfig3 = new DitoScrollConfig("FOOTER", 2);
        FOOTER = ditoScrollConfig3;
        DitoScrollConfig ditoScrollConfig4 = new DitoScrollConfig("HEADER_FOOTER", 3);
        HEADER_FOOTER = ditoScrollConfig4;
        DitoScrollConfig[] ditoScrollConfigArr = {ditoScrollConfig, ditoScrollConfig2, ditoScrollConfig3, ditoScrollConfig4};
        $VALUES = ditoScrollConfigArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ditoScrollConfigArr);
    }

    public static DitoScrollConfig valueOf(String str) {
        return (DitoScrollConfig) Enum.valueOf(DitoScrollConfig.class, str);
    }

    public DitoScrollConfig(String str, int i) {
    }
}
