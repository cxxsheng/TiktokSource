package com.ss.android.ugc.asve.scanner;

import X.C21327718Rs;
import X.C698840RMp;
import android.hardware.SensorEvent;
import com.ss.android.medialib.qr.ScanSettings;
import com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEScanResult;
import java.util.List;

/* loaded from: classes30.dex */
public interface IScanController {

    /* loaded from: classes9.dex */
    public interface VEScanAlgorithmCallback {
        void onResult(List<? extends VEScanResult> list);
    }

    void LIZ(boolean z, long j);

    void LIZIZ(String str, ScanSettings scanSettings, long j);

    int LIZJ(float f, float f2, float f3, float f4);

    void LIZLLL(C21327718Rs c21327718Rs);

    int addAlgorithm(VEBaseAlgorithmParam vEBaseAlgorithmParam);

    int initScanAlgorithm(C698840RMp c698840RMp, VEBaseAlgorithmParam vEBaseAlgorithmParam);

    void onSensorChanged(SensorEvent sensorEvent);

    void pauseEffectAudio(boolean z);

    void processTouchEvent(float f, float f2);

    void release();

    int removeAlgorithm(VEBaseAlgorithmParam vEBaseAlgorithmParam, int i);

    void removeAlgorithmCallback();

    int removeTrackAlgorithm(int i);

    void resetQRDetectZoom(float f, boolean z);

    void setAlgorithmCallback(VEScanAlgorithmCallback vEScanAlgorithmCallback);

    void stop();

    void stopPicScan();

    void switchEffectWithTag(String str, int i, int i2, String str2);
}
