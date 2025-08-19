package com.ss.android.ugc.aweme.poi.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class DCardProvideParam {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DCardProvideParam[] $VALUES;
    public static final DCardProvideParam FRESH_FEED_API_PARAM_ACCEPT;
    public static final DCardProvideParam FRESH_FEED_API_PARAM_UNEXPOSED;
    public static final DCardProvideParam RECOMMEND_FEED_API_PARAM_ACCEPT;
    public static final DCardProvideParam RECOMMEND_FEED_API_PARAM_UNEXPOSED;
    public final String paramName;

    public static EnumEntries<DCardProvideParam> getEntries() {
        return $ENTRIES;
    }

    public final String getParamName() {
        return this.paramName;
    }

    public static DCardProvideParam[] values() {
        return (DCardProvideParam[]) $VALUES.clone();
    }

    static {
        DCardProvideParam dCardProvideParam = new DCardProvideParam("RECOMMEND_FEED_API_PARAM_ACCEPT", 0, "life_card_accept");
        RECOMMEND_FEED_API_PARAM_ACCEPT = dCardProvideParam;
        DCardProvideParam dCardProvideParam2 = new DCardProvideParam("RECOMMEND_FEED_API_PARAM_UNEXPOSED", 1, "life_card_unexposed_cards");
        RECOMMEND_FEED_API_PARAM_UNEXPOSED = dCardProvideParam2;
        DCardProvideParam dCardProvideParam3 = new DCardProvideParam("FRESH_FEED_API_PARAM_ACCEPT", 2, "life_card_accept");
        FRESH_FEED_API_PARAM_ACCEPT = dCardProvideParam3;
        DCardProvideParam dCardProvideParam4 = new DCardProvideParam("FRESH_FEED_API_PARAM_UNEXPOSED", 3, "life_card_unexposed_cards");
        FRESH_FEED_API_PARAM_UNEXPOSED = dCardProvideParam4;
        DCardProvideParam[] dCardProvideParamArr = {dCardProvideParam, dCardProvideParam2, dCardProvideParam3, dCardProvideParam4};
        $VALUES = dCardProvideParamArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dCardProvideParamArr);
    }

    public static DCardProvideParam valueOf(String str) {
        return (DCardProvideParam) Enum.valueOf(DCardProvideParam.class, str);
    }

    public DCardProvideParam(String str, int i, String str2) {
        this.paramName = str2;
    }
}
