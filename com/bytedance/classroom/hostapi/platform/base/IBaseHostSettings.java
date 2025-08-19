package com.bytedance.classroom.hostapi.platform.base;

/* loaded from: classes.dex */
public interface IBaseHostSettings {
    boolean getBooleanValue(String str, boolean z, boolean z2);

    double getDoubleValue(String str, boolean z, double d);

    float getFloatValue(String str, boolean z, float f);

    int getIntValue(String str, boolean z, int i);

    long getLongValue(String str, boolean z, long j);

    String[] getStringArrayValue(String str, boolean z, String[] strArr);

    String getStringValue(String str, boolean z, String str2);

    <T> T getValue(String str, boolean z, T t2);
}
