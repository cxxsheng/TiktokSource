package com.ss.byteaudiokit.type;

/* loaded from: classes48.dex */
public class BAudioKitAudioProperty {
    public UnionData data = new UnionData();
    public int dataSize;
    public BAudioKitAudioPropertyType dataType;

    public static class UnionData {
        public boolean boolValue;
        public String cstringValue;
        public double doubleValue;
        public float floatValue;
        public long int64Value;
        public int intValue;
    }

    public int getDataSize() {
        return this.dataSize;
    }

    public boolean getBoolData() {
        return this.data.boolValue;
    }

    public int getDataType() {
        return this.dataType.value();
    }

    public double getDoubleData() {
        return this.data.doubleValue;
    }

    public float getFloatData() {
        return this.data.floatValue;
    }

    public int getIntData() {
        return this.data.intValue;
    }

    public long getLongData() {
        return this.data.int64Value;
    }

    public String getStringData() {
        return this.data.cstringValue;
    }

    public static BAudioKitAudioProperty createNullValue() {
        BAudioKitAudioProperty bAudioKitAudioProperty = new BAudioKitAudioProperty();
        bAudioKitAudioProperty.dataType = BAudioKitAudioPropertyType.NULL;
        return bAudioKitAudioProperty;
    }

    public static BAudioKitAudioProperty createBoolValue(boolean z) {
        BAudioKitAudioProperty bAudioKitAudioProperty = new BAudioKitAudioProperty();
        bAudioKitAudioProperty.dataType = BAudioKitAudioPropertyType.BOOL;
        bAudioKitAudioProperty.data.boolValue = z;
        return bAudioKitAudioProperty;
    }

    public static BAudioKitAudioProperty createDoubleValue(double d) {
        BAudioKitAudioProperty bAudioKitAudioProperty = new BAudioKitAudioProperty();
        bAudioKitAudioProperty.dataType = BAudioKitAudioPropertyType.DOUBLE;
        bAudioKitAudioProperty.data.doubleValue = d;
        return bAudioKitAudioProperty;
    }

    public static BAudioKitAudioProperty createFloatValue(float f) {
        BAudioKitAudioProperty bAudioKitAudioProperty = new BAudioKitAudioProperty();
        bAudioKitAudioProperty.dataType = BAudioKitAudioPropertyType.FLOAT;
        bAudioKitAudioProperty.data.floatValue = f;
        return bAudioKitAudioProperty;
    }

    public static BAudioKitAudioProperty createInt64Value(long j) {
        BAudioKitAudioProperty bAudioKitAudioProperty = new BAudioKitAudioProperty();
        bAudioKitAudioProperty.dataType = BAudioKitAudioPropertyType.INT64;
        bAudioKitAudioProperty.data.int64Value = j;
        return bAudioKitAudioProperty;
    }

    public static BAudioKitAudioProperty createIntValue(int i) {
        BAudioKitAudioProperty bAudioKitAudioProperty = new BAudioKitAudioProperty();
        bAudioKitAudioProperty.dataType = BAudioKitAudioPropertyType.INT;
        bAudioKitAudioProperty.data.intValue = i;
        return bAudioKitAudioProperty;
    }

    public static BAudioKitAudioProperty createStringValue(String str, int i) {
        BAudioKitAudioProperty bAudioKitAudioProperty = new BAudioKitAudioProperty();
        bAudioKitAudioProperty.dataType = BAudioKitAudioPropertyType.CSTRING;
        bAudioKitAudioProperty.dataSize = i;
        bAudioKitAudioProperty.data.cstringValue = str;
        return bAudioKitAudioProperty;
    }
}
