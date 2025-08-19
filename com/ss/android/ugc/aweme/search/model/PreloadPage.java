package com.ss.android.ugc.aweme.search.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class PreloadPage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadPage[] $VALUES;
    public static final PreloadPage GOODS_DETAIL;
    public static final PreloadPage POI;
    public final String value;

    public static EnumEntries<PreloadPage> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PreloadPage[] values() {
        return (PreloadPage[]) $VALUES.clone();
    }

    static {
        PreloadPage preloadPage = new PreloadPage("GOODS_DETAIL", 0, "goods_detail");
        GOODS_DETAIL = preloadPage;
        PreloadPage preloadPage2 = new PreloadPage("POI", 1, "poi");
        POI = preloadPage2;
        PreloadPage[] preloadPageArr = {preloadPage, preloadPage2};
        $VALUES = preloadPageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadPageArr);
    }

    public static PreloadPage valueOf(String str) {
        return (PreloadPage) Enum.valueOf(PreloadPage.class, str);
    }

    public PreloadPage(String str, int i, String str2) {
        this.value = str2;
    }
}
