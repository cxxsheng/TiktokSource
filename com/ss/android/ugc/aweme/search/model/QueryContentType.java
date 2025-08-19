package com.ss.android.ugc.aweme.search.model;

import X.C788660Upx;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class QueryContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QueryContentType[] $VALUES;
    public static final C788660Upx Companion;
    public static final QueryContentType IMAGE_TEXT;
    public static final QueryContentType TEXT;
    public static final QueryContentType VOICE;
    public static final Map<String, QueryContentType> valueToEnumMap;
    public final String value;

    public static EnumEntries<QueryContentType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static QueryContentType[] values() {
        return (QueryContentType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Upx] */
    static {
        QueryContentType queryContentType = new QueryContentType("TEXT", 0, "text");
        TEXT = queryContentType;
        QueryContentType queryContentType2 = new QueryContentType("VOICE", 1, "voice");
        VOICE = queryContentType2;
        QueryContentType queryContentType3 = new QueryContentType("IMAGE_TEXT", 2, "image_text");
        IMAGE_TEXT = queryContentType3;
        QueryContentType[] queryContentTypeArr = {queryContentType, queryContentType2, queryContentType3};
        $VALUES = queryContentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(queryContentTypeArr);
        Companion = new Object() { // from class: X.0Upx
        };
        EnumEntries<QueryContentType> entries = getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(entries, 10)), 16));
        for (QueryContentType queryContentType4 : entries) {
            linkedHashMap.put(queryContentType4.value, queryContentType4);
        }
        valueToEnumMap = linkedHashMap;
    }

    public static QueryContentType valueOf(String str) {
        return (QueryContentType) Enum.valueOf(QueryContentType.class, str);
    }

    public QueryContentType(String str, int i, String str2) {
        this.value = str2;
    }
}
