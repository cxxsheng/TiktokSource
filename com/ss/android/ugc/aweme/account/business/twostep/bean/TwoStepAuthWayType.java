package com.ss.android.ugc.aweme.account.business.twostep.bean;

import X.C800860VMz;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TwoStepAuthWayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TwoStepAuthWayType[] $VALUES;
    public static final TwoStepAuthWayType APPLE_OAUTH_VERIFY;
    public static final C800860VMz Companion;
    public static final TwoStepAuthWayType DOWN_SMS_VERIFY;
    public static final TwoStepAuthWayType FACELIVENESS_VERIFY;
    public static final TwoStepAuthWayType FACE_THREE_ELEMENT_MOBILE_VERIFY;
    public static final Map<String, TwoStepAuthWayType> MAP;
    public static final TwoStepAuthWayType NONE;
    public static final TwoStepAuthWayType PASSWORD_VERIFY;
    public static final TwoStepAuthWayType QQ_OAUTH_VERIFY;
    public static final TwoStepAuthWayType QUESTION_ANSWER_VERIFY;
    public static final TwoStepAuthWayType TT_OAUTH_VERIFY;
    public static final TwoStepAuthWayType UP_SMS_VERIFY;
    public static final TwoStepAuthWayType WEIBO_OAUTH_VERIFY;
    public static final TwoStepAuthWayType WX_OAUTH_VERIFY;
    public final String value;

    public static EnumEntries<TwoStepAuthWayType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static TwoStepAuthWayType[] values() {
        return (TwoStepAuthWayType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0VMz] */
    static {
        TwoStepAuthWayType twoStepAuthWayType = new TwoStepAuthWayType("NONE", 0, "none");
        NONE = twoStepAuthWayType;
        TwoStepAuthWayType twoStepAuthWayType2 = new TwoStepAuthWayType("DOWN_SMS_VERIFY", 1, "mobile_sms_verify");
        DOWN_SMS_VERIFY = twoStepAuthWayType2;
        TwoStepAuthWayType twoStepAuthWayType3 = new TwoStepAuthWayType("UP_SMS_VERIFY", 2, "mobile_up_sms_verify");
        UP_SMS_VERIFY = twoStepAuthWayType3;
        TwoStepAuthWayType twoStepAuthWayType4 = new TwoStepAuthWayType("FACELIVENESS_VERIFY", 3, "face_verify");
        FACELIVENESS_VERIFY = twoStepAuthWayType4;
        TwoStepAuthWayType twoStepAuthWayType5 = new TwoStepAuthWayType("FACE_THREE_ELEMENT_MOBILE_VERIFY", 4, "auth_three_element_mobile_verify");
        FACE_THREE_ELEMENT_MOBILE_VERIFY = twoStepAuthWayType5;
        TwoStepAuthWayType twoStepAuthWayType6 = new TwoStepAuthWayType("PASSWORD_VERIFY", 5, "pwd_verify");
        PASSWORD_VERIFY = twoStepAuthWayType6;
        TwoStepAuthWayType twoStepAuthWayType7 = new TwoStepAuthWayType("WX_OAUTH_VERIFY", 6, "oauth_weixin_verify");
        WX_OAUTH_VERIFY = twoStepAuthWayType7;
        TwoStepAuthWayType twoStepAuthWayType8 = new TwoStepAuthWayType("QQ_OAUTH_VERIFY", 7, "oauth_qq_verify");
        QQ_OAUTH_VERIFY = twoStepAuthWayType8;
        TwoStepAuthWayType twoStepAuthWayType9 = new TwoStepAuthWayType("TT_OAUTH_VERIFY", 8, "oauth_toutiao_verify");
        TT_OAUTH_VERIFY = twoStepAuthWayType9;
        TwoStepAuthWayType twoStepAuthWayType10 = new TwoStepAuthWayType("APPLE_OAUTH_VERIFY", 9, "oauth_apple_verify");
        APPLE_OAUTH_VERIFY = twoStepAuthWayType10;
        TwoStepAuthWayType twoStepAuthWayType11 = new TwoStepAuthWayType("WEIBO_OAUTH_VERIFY", 10, "oauth_weibo_verify");
        WEIBO_OAUTH_VERIFY = twoStepAuthWayType11;
        TwoStepAuthWayType twoStepAuthWayType12 = new TwoStepAuthWayType("QUESTION_ANSWER_VERIFY", 11, "qa_verify");
        QUESTION_ANSWER_VERIFY = twoStepAuthWayType12;
        TwoStepAuthWayType[] twoStepAuthWayTypeArr = {twoStepAuthWayType, twoStepAuthWayType2, twoStepAuthWayType3, twoStepAuthWayType4, twoStepAuthWayType5, twoStepAuthWayType6, twoStepAuthWayType7, twoStepAuthWayType8, twoStepAuthWayType9, twoStepAuthWayType10, twoStepAuthWayType11, twoStepAuthWayType12};
        $VALUES = twoStepAuthWayTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(twoStepAuthWayTypeArr);
        Companion = new Object() { // from class: X.0VMz
        };
        TwoStepAuthWayType[] twoStepAuthWayTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(twoStepAuthWayTypeArrValues.length), 16));
        for (TwoStepAuthWayType twoStepAuthWayType13 : twoStepAuthWayTypeArrValues) {
            linkedHashMap.put(twoStepAuthWayType13.value, twoStepAuthWayType13);
        }
        MAP = linkedHashMap;
    }

    public static TwoStepAuthWayType valueOf(String str) {
        return (TwoStepAuthWayType) Enum.valueOf(TwoStepAuthWayType.class, str);
    }

    public TwoStepAuthWayType(String str, int i, String str2) {
        this.value = str2;
    }
}
