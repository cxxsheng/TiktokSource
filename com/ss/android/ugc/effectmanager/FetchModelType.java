package com.ss.android.ugc.effectmanager;

/* loaded from: classes47.dex */
public enum FetchModelType {
    ORIGIN(0),
    ZIP(1);

    public int value;

    public int getValue() {
        return this.value;
    }

    public static FetchModelType fromValue(int i) {
        for (FetchModelType fetchModelType : values()) {
            if (fetchModelType.value == i) {
                return fetchModelType;
            }
        }
        return ORIGIN;
    }

    FetchModelType(int i) {
        this.value = i;
    }
}
