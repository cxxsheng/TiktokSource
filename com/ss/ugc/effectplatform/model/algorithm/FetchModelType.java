package com.ss.ugc.effectplatform.model.algorithm;

/* loaded from: classes47.dex */
public enum FetchModelType {
    ORIGIN,
    ZIP;

    public FetchModelType fromValue(int i) {
        FetchModelType[] fetchModelTypeArrValues = values();
        int length = fetchModelTypeArrValues.length;
        int i2 = 0;
        while (i2 < length) {
            FetchModelType fetchModelType = fetchModelTypeArrValues[i2];
            i2++;
            if (fetchModelType.ordinal() == i) {
                return fetchModelType;
            }
        }
        return ORIGIN;
    }
}
