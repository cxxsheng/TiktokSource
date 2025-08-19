package com.bytedance.mt.precisefuse;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class BusinessTagType {
    public static final /* synthetic */ BusinessTagType[] $VALUES;
    public static final BusinessTagType HOTSPOT_ID;
    public String name = "hotspot_id";

    public String getName() {
        return this.name;
    }

    static {
        BusinessTagType businessTagType = new BusinessTagType();
        HOTSPOT_ID = businessTagType;
        $VALUES = new BusinessTagType[]{businessTagType};
    }

    public static BusinessTagType[] values() {
        return (BusinessTagType[]) $VALUES.clone();
    }

    public static BusinessTagType valueOf(String str) {
        return (BusinessTagType) Enum.valueOf(BusinessTagType.class, str);
    }
}
