package com.ss.android.ugc.aweme.speedpredictor.api;

import X.C13CL;
import X.C13CU;

/* loaded from: classes36.dex */
public interface ISpeedCalculator {
    void LIZ();

    void LIZIZ(double d);

    void LIZJ(C13CU c13cu);

    void LIZLLL(ISpeedCalculatorConfig iSpeedCalculatorConfig);

    int LJ();

    void LJFF(C13CL c13cl);

    double calculateSpeed();

    double getSpeedInBitPerSec();

    int getSpeedInKBps();

    void setSpeedQueueSize(int i);
}
