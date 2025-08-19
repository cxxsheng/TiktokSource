package com.ss.android.ugc.aweme.promotion.api.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class PromotionTaskType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PromotionTaskType[] $VALUES;
    public static final PromotionTaskType CONTACT;
    public static final PromotionTaskType F2F;
    public static final PromotionTaskType LIMITED_FOLLOW_PROMOTION;
    public static final PromotionTaskType MOMENT_SPRING;
    public static final PromotionTaskType RECOMMEND;
    public final String activityType;

    public static EnumEntries<PromotionTaskType> getEntries() {
        return $ENTRIES;
    }

    public final String getActivityType() {
        return this.activityType;
    }

    public static PromotionTaskType[] values() {
        return (PromotionTaskType[]) $VALUES.clone();
    }

    static {
        PromotionTaskType promotionTaskType = new PromotionTaskType("F2F", 0, "f2f_redpacket_daily");
        F2F = promotionTaskType;
        PromotionTaskType promotionTaskType2 = new PromotionTaskType("CONTACT", 1, "contact");
        CONTACT = promotionTaskType2;
        PromotionTaskType promotionTaskType3 = new PromotionTaskType("RECOMMEND", 2, "f_plan_activity");
        RECOMMEND = promotionTaskType3;
        PromotionTaskType promotionTaskType4 = new PromotionTaskType("LIMITED_FOLLOW_PROMOTION", 3, "limited_follow_promotion");
        LIMITED_FOLLOW_PROMOTION = promotionTaskType4;
        PromotionTaskType promotionTaskType5 = new PromotionTaskType("MOMENT_SPRING", 4, "pitaya_skii");
        MOMENT_SPRING = promotionTaskType5;
        PromotionTaskType[] promotionTaskTypeArr = {promotionTaskType, promotionTaskType2, promotionTaskType3, promotionTaskType4, promotionTaskType5};
        $VALUES = promotionTaskTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(promotionTaskTypeArr);
    }

    public static PromotionTaskType valueOf(String str) {
        return (PromotionTaskType) Enum.valueOf(PromotionTaskType.class, str);
    }

    public PromotionTaskType(String str, int i, String str2) {
        this.activityType = str2;
    }
}
