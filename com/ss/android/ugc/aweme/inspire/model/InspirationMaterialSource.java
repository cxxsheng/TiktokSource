package com.ss.android.ugc.aweme.inspire.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class InspirationMaterialSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InspirationMaterialSource[] $VALUES;
    public static final InspirationMaterialSource EMPTY;
    public static final InspirationMaterialSource RECOMMEND;
    public static final InspirationMaterialSource SEARCH;
    public final int type;

    public static EnumEntries<InspirationMaterialSource> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static InspirationMaterialSource[] values() {
        return (InspirationMaterialSource[]) $VALUES.clone();
    }

    static {
        InspirationMaterialSource inspirationMaterialSource = new InspirationMaterialSource("EMPTY", 0, 0);
        EMPTY = inspirationMaterialSource;
        InspirationMaterialSource inspirationMaterialSource2 = new InspirationMaterialSource("SEARCH", 1, 1);
        SEARCH = inspirationMaterialSource2;
        InspirationMaterialSource inspirationMaterialSource3 = new InspirationMaterialSource("RECOMMEND", 2, 2);
        RECOMMEND = inspirationMaterialSource3;
        InspirationMaterialSource[] inspirationMaterialSourceArr = {inspirationMaterialSource, inspirationMaterialSource2, inspirationMaterialSource3};
        $VALUES = inspirationMaterialSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inspirationMaterialSourceArr);
    }

    public static InspirationMaterialSource valueOf(String str) {
        return (InspirationMaterialSource) Enum.valueOf(InspirationMaterialSource.class, str);
    }

    public InspirationMaterialSource(String str, int i, int i2) {
        this.type = i2;
    }
}
