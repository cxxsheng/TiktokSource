package com.ss.android.ugc.aweme.enterprise.messagecard.model;

import X.C1704880uMF;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class EnterpriseMessageCardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterpriseMessageCardType[] $VALUES;
    public static final EnterpriseMessageCardType CONNECTION;
    public static final EnterpriseMessageCardType CONTENT_EVALUATION;
    public static final EnterpriseMessageCardType CUSTOMIZED_CARD;
    public static final EnterpriseMessageCardType CUSTOMIZED_CARD_WITH_FIXED_HEIGHT;
    public static final EnterpriseMessageCardType CUSTOMIZED_IMAGE_CARD;
    public static final EnterpriseMessageCardType CUSTOM_INFORMATION_INPUT;
    public static final C1704880uMF Companion;
    public static final EnterpriseMessageCardType ENTER_CHAT_FROM_VIDEO_COMMENT_LINK;
    public static final EnterpriseMessageCardType PHONE_VERIFICATION;
    public static final EnterpriseMessageCardType PRODUCT_LIST_CARD;
    public static final EnterpriseMessageCardType SERVICE_RATING;
    public final String cardName;
    public final int id;

    @JvmStatic
    public static final EnterpriseMessageCardType fromInt(int i) {
        Companion.getClass();
        return C1704880uMF.LIZ(i);
    }

    public static EnumEntries<EnterpriseMessageCardType> getEntries() {
        return $ENTRIES;
    }

    public final String getCardName() {
        return this.cardName;
    }

    public final int getId() {
        return this.id;
    }

    public static EnterpriseMessageCardType[] values() {
        return (EnterpriseMessageCardType[]) $VALUES.clone();
    }

    static {
        EnterpriseMessageCardType enterpriseMessageCardType = new EnterpriseMessageCardType("CONTENT_EVALUATION", 0, 9301, "content_evaluation");
        CONTENT_EVALUATION = enterpriseMessageCardType;
        EnterpriseMessageCardType enterpriseMessageCardType2 = new EnterpriseMessageCardType("SERVICE_RATING", 1, 9302, "service_rating");
        SERVICE_RATING = enterpriseMessageCardType2;
        EnterpriseMessageCardType enterpriseMessageCardType3 = new EnterpriseMessageCardType("CUSTOM_INFORMATION_INPUT", 2, 9303, "custom_information");
        CUSTOM_INFORMATION_INPUT = enterpriseMessageCardType3;
        EnterpriseMessageCardType enterpriseMessageCardType4 = new EnterpriseMessageCardType("PHONE_VERIFICATION", 3, 9304, "phone_verification");
        PHONE_VERIFICATION = enterpriseMessageCardType4;
        EnterpriseMessageCardType enterpriseMessageCardType5 = new EnterpriseMessageCardType("CUSTOMIZED_CARD", 4, -1, "customized_card");
        CUSTOMIZED_CARD = enterpriseMessageCardType5;
        EnterpriseMessageCardType enterpriseMessageCardType6 = new EnterpriseMessageCardType("CUSTOMIZED_CARD_WITH_FIXED_HEIGHT", 5, -1, "customized_fixed_height_card");
        CUSTOMIZED_CARD_WITH_FIXED_HEIGHT = enterpriseMessageCardType6;
        EnterpriseMessageCardType enterpriseMessageCardType7 = new EnterpriseMessageCardType("ENTER_CHAT_FROM_VIDEO_COMMENT_LINK", 6, -1, "enter_chat_from_video_comment_link");
        ENTER_CHAT_FROM_VIDEO_COMMENT_LINK = enterpriseMessageCardType7;
        EnterpriseMessageCardType enterpriseMessageCardType8 = new EnterpriseMessageCardType("PRODUCT_LIST_CARD", 7, -1, "product_list_card");
        PRODUCT_LIST_CARD = enterpriseMessageCardType8;
        EnterpriseMessageCardType enterpriseMessageCardType9 = new EnterpriseMessageCardType("CUSTOMIZED_IMAGE_CARD", 8, -1, "image_card");
        CUSTOMIZED_IMAGE_CARD = enterpriseMessageCardType9;
        EnterpriseMessageCardType enterpriseMessageCardType10 = new EnterpriseMessageCardType("CONNECTION", 9, -1, "connection");
        CONNECTION = enterpriseMessageCardType10;
        EnterpriseMessageCardType[] enterpriseMessageCardTypeArr = {enterpriseMessageCardType, enterpriseMessageCardType2, enterpriseMessageCardType3, enterpriseMessageCardType4, enterpriseMessageCardType5, enterpriseMessageCardType6, enterpriseMessageCardType7, enterpriseMessageCardType8, enterpriseMessageCardType9, enterpriseMessageCardType10};
        $VALUES = enterpriseMessageCardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enterpriseMessageCardTypeArr);
        Companion = new C1704880uMF();
    }

    public static EnterpriseMessageCardType valueOf(String str) {
        return (EnterpriseMessageCardType) Enum.valueOf(EnterpriseMessageCardType.class, str);
    }

    public EnterpriseMessageCardType(String str, int i, int i2, String str2) {
        this.id = i2;
        this.cardName = str2;
    }
}
