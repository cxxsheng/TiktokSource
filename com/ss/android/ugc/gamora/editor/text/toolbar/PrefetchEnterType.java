package com.ss.android.ugc.gamora.editor.text.toolbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class PrefetchEnterType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrefetchEnterType[] $VALUES;
    public static final PrefetchEnterType DOMREADY;
    public static final PrefetchEnterType RECORD;
    public static final PrefetchEnterType SHOW;
    public final String type;

    public static EnumEntries<PrefetchEnterType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static PrefetchEnterType[] values() {
        return (PrefetchEnterType[]) $VALUES.clone();
    }

    static {
        PrefetchEnterType prefetchEnterType = new PrefetchEnterType("RECORD", 0, "record");
        RECORD = prefetchEnterType;
        PrefetchEnterType prefetchEnterType2 = new PrefetchEnterType("DOMREADY", 1, "dom_ready");
        DOMREADY = prefetchEnterType2;
        PrefetchEnterType prefetchEnterType3 = new PrefetchEnterType("SHOW", 2, "show");
        SHOW = prefetchEnterType3;
        PrefetchEnterType[] prefetchEnterTypeArr = {prefetchEnterType, prefetchEnterType2, prefetchEnterType3};
        $VALUES = prefetchEnterTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(prefetchEnterTypeArr);
    }

    public static PrefetchEnterType valueOf(String str) {
        return (PrefetchEnterType) Enum.valueOf(PrefetchEnterType.class, str);
    }

    public PrefetchEnterType(String str, int i, String str2) {
        this.type = str2;
    }
}
