package com.lynx.canvas;

import X.InterfaceC1793070weU;
import android.view.Surface;
import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public interface KryptonMediaRecorder {
    long LIZ();

    void LIZIZ(int i, int i2, int i3);

    void LIZJ(long[] jArr);

    void LIZLLL();

    void LJ();

    void LJFF(String str, int i, int i2, int i3, int i4, int i5);

    void LJI(InterfaceC1793070weU interfaceC1793070weU);

    void destroy(boolean z);

    void onAudioSample(ByteBuffer byteBuffer, int i);

    Surface startRecord();

    void stopRecord();
}
