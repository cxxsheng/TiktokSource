package com.bytedance.android.shopping.store.aggregate;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class AggregatePageTypes {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AggregatePageTypes[] $VALUES;
    public static final AggregatePageTypes CLASSIFICATION;
    public static final AggregatePageTypes FOLLOW_COUPON;
    public static final AggregatePageTypes FULL_DISCOUNT;
    public static final AggregatePageTypes LIVE_STORE;
    public final String type;

    public static EnumEntries<AggregatePageTypes> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static AggregatePageTypes[] values() {
        return (AggregatePageTypes[]) $VALUES.clone();
    }

    static {
        AggregatePageTypes aggregatePageTypes = new AggregatePageTypes("FULL_DISCOUNT", 0, ProfileManager.VERSION);
        FULL_DISCOUNT = aggregatePageTypes;
        AggregatePageTypes aggregatePageTypes2 = new AggregatePageTypes("CLASSIFICATION", 1, "2");
        CLASSIFICATION = aggregatePageTypes2;
        AggregatePageTypes aggregatePageTypes3 = new AggregatePageTypes("FOLLOW_COUPON", 2, "3");
        FOLLOW_COUPON = aggregatePageTypes3;
        AggregatePageTypes aggregatePageTypes4 = new AggregatePageTypes("LIVE_STORE", 3, "4");
        LIVE_STORE = aggregatePageTypes4;
        AggregatePageTypes[] aggregatePageTypesArr = {aggregatePageTypes, aggregatePageTypes2, aggregatePageTypes3, aggregatePageTypes4};
        $VALUES = aggregatePageTypesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aggregatePageTypesArr);
    }

    public static AggregatePageTypes valueOf(String str) {
        return (AggregatePageTypes) Enum.valueOf(AggregatePageTypes.class, str);
    }

    public AggregatePageTypes(String str, int i, String str2) {
        this.type = str2;
    }
}
