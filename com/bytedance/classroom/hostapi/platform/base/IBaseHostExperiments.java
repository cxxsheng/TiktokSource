package com.bytedance.classroom.hostapi.platform.base;

/* loaded from: classes.dex */
public interface IBaseHostExperiments {
    boolean getBooleanValue(String str, boolean z, boolean z2, boolean z3);

    double getDoubleValue(String str, boolean z, boolean z2, double d);

    float getFloatValue(String str, boolean z, boolean z2, float f);

    int getIntValue(String str, boolean z, boolean z2, int i);

    long getLongValue(String str, boolean z, boolean z2, long j);

    String[] getStringArrayValue(String str, boolean z, boolean z2, String[] strArr);

    String getStringValue(String str, boolean z, boolean z2, String str2);

    <T> T getValue(String str, boolean z, boolean z2, T t2);
}
