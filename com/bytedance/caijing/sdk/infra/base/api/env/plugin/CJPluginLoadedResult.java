package com.bytedance.caijing.sdk.infra.base.api.env.plugin;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CJPluginLoadedResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CJPluginLoadedResult[] $VALUES;
    public static final CJPluginLoadedResult SUCCESS = new CJPluginLoadedResult("SUCCESS", 0);
    public static final CJPluginLoadedResult FAIL = new CJPluginLoadedResult("FAIL", 1);

    public static final /* synthetic */ CJPluginLoadedResult[] $values() {
        return new CJPluginLoadedResult[]{SUCCESS, FAIL};
    }

    public static EnumEntries<CJPluginLoadedResult> getEntries() {
        return $ENTRIES;
    }

    public static CJPluginLoadedResult[] values() {
        return (CJPluginLoadedResult[]) $VALUES.clone();
    }

    static {
        CJPluginLoadedResult[] cJPluginLoadedResultArr$values = $values();
        $VALUES = cJPluginLoadedResultArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(cJPluginLoadedResultArr$values);
    }

    public static CJPluginLoadedResult valueOf(String str) {
        return (CJPluginLoadedResult) Enum.valueOf(CJPluginLoadedResult.class, str);
    }

    public CJPluginLoadedResult(String str, int i) {
    }
}
