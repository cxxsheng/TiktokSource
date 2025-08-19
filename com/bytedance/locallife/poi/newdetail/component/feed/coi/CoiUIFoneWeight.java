package com.bytedance.locallife.poi.newdetail.component.feed.coi;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class CoiUIFoneWeight {
    public static final /* synthetic */ CoiUIFoneWeight[] $VALUES;
    public static final CoiUIFoneWeight BOLD;
    public final String weight = "bold";

    public static CoiUIFoneWeight valueOf(String str) {
        return (CoiUIFoneWeight) Enum.valueOf(CoiUIFoneWeight.class, str);
    }

    public static CoiUIFoneWeight[] values() {
        return (CoiUIFoneWeight[]) $VALUES.clone();
    }

    public final String getWeight() {
        return this.weight;
    }

    static {
        CoiUIFoneWeight coiUIFoneWeight = new CoiUIFoneWeight();
        BOLD = coiUIFoneWeight;
        $VALUES = new CoiUIFoneWeight[]{coiUIFoneWeight};
    }
}
