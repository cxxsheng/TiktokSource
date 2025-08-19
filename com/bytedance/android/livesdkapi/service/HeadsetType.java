package com.bytedance.android.livesdkapi.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class HeadsetType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HeadsetType[] $VALUES;
    public static final HeadsetType BluetoothA2DP;
    public static final HeadsetType BluetoothSco;
    public static final HeadsetType Null;
    public static final HeadsetType UnKnow;
    public static final HeadsetType WiredHeadPhones;
    public static final HeadsetType WiredHeadSet;
    public final int typeValue;

    public static EnumEntries<HeadsetType> getEntries() {
        return $ENTRIES;
    }

    public final int getTypeValue() {
        return this.typeValue;
    }

    public static HeadsetType[] values() {
        return (HeadsetType[]) $VALUES.clone();
    }

    static {
        HeadsetType headsetType = new HeadsetType("Null", 0, -1);
        Null = headsetType;
        HeadsetType headsetType2 = new HeadsetType("UnKnow", 1, 0);
        UnKnow = headsetType2;
        HeadsetType headsetType3 = new HeadsetType("WiredHeadSet", 2, 1);
        WiredHeadSet = headsetType3;
        HeadsetType headsetType4 = new HeadsetType("WiredHeadPhones", 3, 2);
        WiredHeadPhones = headsetType4;
        HeadsetType headsetType5 = new HeadsetType("BluetoothSco", 4, 3);
        BluetoothSco = headsetType5;
        HeadsetType headsetType6 = new HeadsetType("BluetoothA2DP", 5, 4);
        BluetoothA2DP = headsetType6;
        HeadsetType[] headsetTypeArr = {headsetType, headsetType2, headsetType3, headsetType4, headsetType5, headsetType6};
        $VALUES = headsetTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(headsetTypeArr);
    }

    public static HeadsetType valueOf(String str) {
        return (HeadsetType) Enum.valueOf(HeadsetType.class, str);
    }

    public HeadsetType(String str, int i, int i2) {
        this.typeValue = i2;
    }
}
