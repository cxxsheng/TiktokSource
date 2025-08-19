package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum LocationType {
    kUnknown(0),
    kContinent(10),
    kCountry(20),
    kSubdivision(30),
    kCity(40),
    kDistrict(50),
    kTown(60),
    kPlace(70),
    kAOI(80);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static LocationType swigToEnum(int i) {
        LocationType[] locationTypeArr = (LocationType[]) LocationType.class.getEnumConstants();
        if (i < locationTypeArr.length && i >= 0) {
            LocationType locationType = locationTypeArr[i];
            if (locationType.swigValue == i) {
                return locationType;
            }
        }
        for (LocationType locationType2 : locationTypeArr) {
            if (locationType2.swigValue == i) {
                return locationType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(LocationType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    LocationType() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    LocationType(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    LocationType(LocationType locationType) {
        int i = locationType.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
