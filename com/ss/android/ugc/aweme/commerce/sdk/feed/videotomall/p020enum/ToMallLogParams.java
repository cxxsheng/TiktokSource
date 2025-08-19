package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class ToMallLogParams {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ToMallLogParams[] $VALUES;
    public static final ToMallLogParams IMPLICIT_BEHAVIOR_LIST;
    public static final ToMallLogParams INTEREST_CHNID;
    public static final ToMallLogParams INTEREST_CID;
    public static final ToMallLogParams INTEREST_CONTENT_RECOMMEND_BEHAVIOR;
    public static final ToMallLogParams INTEREST_CONTENT_TYPE;
    public static final ToMallLogParams INTEREST_GROUP_ID;
    public static final ToMallLogParams INTEREST_PRODUCT_ID_GROUP;
    public static final ToMallLogParams INTEREST_REQUEST_ID;
    public static final ToMallLogParams PREDICT_PRODUCT_BEHAVIOR_LIST;
    public final String value;

    public static EnumEntries<ToMallLogParams> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ToMallLogParams[] values() {
        return (ToMallLogParams[]) $VALUES.clone();
    }

    static {
        ToMallLogParams toMallLogParams = new ToMallLogParams("INTEREST_GROUP_ID", 0, "interest_group_id");
        INTEREST_GROUP_ID = toMallLogParams;
        ToMallLogParams toMallLogParams2 = new ToMallLogParams("INTEREST_REQUEST_ID", 1, "interest_request_id");
        INTEREST_REQUEST_ID = toMallLogParams2;
        ToMallLogParams toMallLogParams3 = new ToMallLogParams("INTEREST_CID", 2, "interest_cid");
        INTEREST_CID = toMallLogParams3;
        ToMallLogParams toMallLogParams4 = new ToMallLogParams("INTEREST_CHNID", 3, "interest_chnid");
        INTEREST_CHNID = toMallLogParams4;
        ToMallLogParams toMallLogParams5 = new ToMallLogParams("INTEREST_CONTENT_TYPE", 4, "interest_content_type");
        INTEREST_CONTENT_TYPE = toMallLogParams5;
        ToMallLogParams toMallLogParams6 = new ToMallLogParams("INTEREST_PRODUCT_ID_GROUP", 5, "interest_product_id_group");
        INTEREST_PRODUCT_ID_GROUP = toMallLogParams6;
        ToMallLogParams toMallLogParams7 = new ToMallLogParams("INTEREST_CONTENT_RECOMMEND_BEHAVIOR", 6, "interest_content_recommend_behavior");
        INTEREST_CONTENT_RECOMMEND_BEHAVIOR = toMallLogParams7;
        ToMallLogParams toMallLogParams8 = new ToMallLogParams("IMPLICIT_BEHAVIOR_LIST", 7, "implicit_behavior_list");
        IMPLICIT_BEHAVIOR_LIST = toMallLogParams8;
        ToMallLogParams toMallLogParams9 = new ToMallLogParams("PREDICT_PRODUCT_BEHAVIOR_LIST", 8, "predict_product_behavior_list");
        PREDICT_PRODUCT_BEHAVIOR_LIST = toMallLogParams9;
        ToMallLogParams[] toMallLogParamsArr = {toMallLogParams, toMallLogParams2, toMallLogParams3, toMallLogParams4, toMallLogParams5, toMallLogParams6, toMallLogParams7, toMallLogParams8, toMallLogParams9};
        $VALUES = toMallLogParamsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(toMallLogParamsArr);
    }

    public static ToMallLogParams valueOf(String str) {
        return (ToMallLogParams) Enum.valueOf(ToMallLogParams.class, str);
    }

    public ToMallLogParams(String str, int i, String str2) {
        this.value = str2;
    }
}
