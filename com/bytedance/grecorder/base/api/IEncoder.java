package com.bytedance.grecorder.base.api;

import X.C1784390wQU;
import android.view.Surface;
import com.bytedance.grecorder.base.codec.AudioConfig;
import com.bytedance.grecorder.base.codec.VideoConfig;

/* loaded from: classes30.dex */
public interface IEncoder {
    void LIZ(String str);

    void LIZIZ(long j);

    void LIZJ(boolean z);

    void LIZLLL(long j, float[] fArr, int i, int i2);

    void LJ(C1784390wQU c1784390wQU);

    void LJFF(VideoConfig videoConfig);

    void LJI(AudioConfig audioConfig);

    void LJII(byte[] bArr, int i, long j);

    Surface createInputSurface();

    VideoConfig getVideoConfig();

    boolean isEnd();

    void start();
}
