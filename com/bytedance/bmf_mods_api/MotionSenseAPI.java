package com.bytedance.bmf_mods_api;

/* loaded from: classes8.dex */
public interface MotionSenseAPI {
    void Free();

    float[] GetResult();

    int Init(int i, int i2, int i3, int i4, String str, int i5, int i6);

    int Process(float f, int i, float[] fArr, float[] fArr2, float[] fArr3, int[] iArr, boolean z, boolean z2);
}
