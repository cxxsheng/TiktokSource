package com.bytedance.creativex.camerakit.camera.bytebench;

import com.benchmark.port.BTCFeature;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class DynamicFactorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DynamicFactorType[] $VALUES;
    public static final DynamicFactorType BOOLEAN;
    public static final DynamicFactorType FLOAT;
    public static final DynamicFactorType STRING;
    public static final DynamicFactorType UNKNOWN;
    public final BTCFeature.BTCFeatureKind btcFeatureKind;

    public static EnumEntries<DynamicFactorType> getEntries() {
        return $ENTRIES;
    }

    public final BTCFeature.BTCFeatureKind getBtcFeatureKind() {
        return this.btcFeatureKind;
    }

    public static DynamicFactorType[] values() {
        return (DynamicFactorType[]) $VALUES.clone();
    }

    static {
        DynamicFactorType dynamicFactorType = new DynamicFactorType("FLOAT", 0, BTCFeature.BTCFeatureKind.FLOAT);
        FLOAT = dynamicFactorType;
        DynamicFactorType dynamicFactorType2 = new DynamicFactorType("BOOLEAN", 1, BTCFeature.BTCFeatureKind.BOOLEAN);
        BOOLEAN = dynamicFactorType2;
        DynamicFactorType dynamicFactorType3 = new DynamicFactorType("STRING", 2, BTCFeature.BTCFeatureKind.STRING);
        STRING = dynamicFactorType3;
        DynamicFactorType dynamicFactorType4 = new DynamicFactorType("UNKNOWN", 3, BTCFeature.BTCFeatureKind.UNKNOWN);
        UNKNOWN = dynamicFactorType4;
        DynamicFactorType[] dynamicFactorTypeArr = {dynamicFactorType, dynamicFactorType2, dynamicFactorType3, dynamicFactorType4};
        $VALUES = dynamicFactorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicFactorTypeArr);
    }

    public static DynamicFactorType valueOf(String str) {
        return (DynamicFactorType) Enum.valueOf(DynamicFactorType.class, str);
    }

    public DynamicFactorType(String str, int i, BTCFeature.BTCFeatureKind bTCFeatureKind) {
        this.btcFeatureKind = bTCFeatureKind;
    }
}
