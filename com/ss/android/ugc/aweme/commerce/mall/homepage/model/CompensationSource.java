package com.ss.android.ugc.aweme.commerce.mall.homepage.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CompensationSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CompensationSource[] $VALUES;
    public static final CompensationSource MAIN_FRAMEWORK;
    public static final CompensationSource NOT_COMPENSATION;
    public final String source;

    public static EnumEntries<CompensationSource> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }

    public static CompensationSource[] values() {
        return (CompensationSource[]) $VALUES.clone();
    }

    static {
        CompensationSource compensationSource = new CompensationSource("MAIN_FRAMEWORK", 0, "main_framework");
        MAIN_FRAMEWORK = compensationSource;
        CompensationSource compensationSource2 = new CompensationSource("NOT_COMPENSATION", 1, "not_compensation");
        NOT_COMPENSATION = compensationSource2;
        CompensationSource[] compensationSourceArr = {compensationSource, compensationSource2};
        $VALUES = compensationSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(compensationSourceArr);
    }

    public static CompensationSource valueOf(String str) {
        return (CompensationSource) Enum.valueOf(CompensationSource.class, str);
    }

    public CompensationSource(String str, int i, String str2) {
        this.source = str2;
    }
}
