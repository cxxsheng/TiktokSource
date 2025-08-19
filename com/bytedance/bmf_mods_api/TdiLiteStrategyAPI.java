package com.bytedance.bmf_mods_api;

/* loaded from: classes8.dex */
public interface TdiLiteStrategyAPI {
    void Free();

    int GetResult(float[] fArr);

    int Init(int i, int i2, int i3, int i4, String str, String str2, String str3, int i5);

    int Process(double[] dArr, double[] dArr2, double[] dArr3, double[] dArr4, int i, int i2);
}
