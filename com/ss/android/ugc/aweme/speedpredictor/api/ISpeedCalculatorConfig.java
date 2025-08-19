package com.ss.android.ugc.aweme.speedpredictor.api;

import X.C13CY;
import com.ss.android.ugc.aweme.speedpredictor.api.SpeedAlgorithm;

/* loaded from: classes36.dex */
public interface ISpeedCalculatorConfig {
    int getCalculatorType();

    SpeedAlgorithm getCustomSpeedAlgorithm();

    double getDefaultSpeedInBPS();

    C13CY getIntelligentAlgoConfig();

    SpeedAlgorithm.Type getSpeedAlgorithmType();

    String getSpeedCalculateConfig();

    int getSpeedQueueSize();
}
