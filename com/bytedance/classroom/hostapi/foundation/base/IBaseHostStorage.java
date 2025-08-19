package com.bytedance.classroom.hostapi.foundation.base;

/* loaded from: classes14.dex */
public interface IBaseHostStorage {
    boolean getBoolean(String str, String str2, boolean z);

    double getDouble(String str, String str2, double d);

    float getFloat(String str, String str2, float f);

    int getInt(String str, String str2, int i);

    long getLong(String str, String str2, long j);

    String getString(String str, String str2, String str3);

    void storeBoolean(String str, String str2, boolean z);

    void storeDouble(String str, String str2, double d);

    void storeFloat(String str, String str2, float f);

    void storeInt(String str, String str2, int i);

    void storeLong(String str, String str2, long j);

    void storeString(String str, String str2, String str3);
}
