package com.ss.android.ugc.aweme.speedpredictor.cloudimpl;

import com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator;
import com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculatorConfig;
import com.ss.android.ugc.aweme.speedpredictor.api.ISpeedPredictorService;
import com.ss.android.ugc.aweme.speedpredictor.api.SpeedAlgorithm;
import com.ss.ttvideoengine.TTVideoEngine;

/* loaded from: classes36.dex */
public class CloudSpeedPredictorServiceImpl implements ISpeedPredictorService {
    @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedPredictorService
    public ISpeedCalculator build() {
        return new ISpeedCalculator() { // from class: X.13Cb
            @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
            public final void LIZ() {
            }

            @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
            public final void LIZJ(C13CU c13cu) {
            }

            @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
            public final int LJ() {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
            public final void LJFF(C13CL c13cl) {
            }

            @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
            public final double calculateSpeed() {
                return 0.0d;
            }

            @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
            public final double getSpeedInBitPerSec() {
                return TTVideoEngine.getNetworkSpeedFromPredictor();
            }

            @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
            public final int getSpeedInKBps() {
                double networkSpeedFromPredictor = TTVideoEngine.getNetworkSpeedFromPredictor();
                if (networkSpeedFromPredictor == -1.0d) {
                    return -1;
                }
                return (int) ((networkSpeedFromPredictor / 8.0d) / 1000.0d);
            }

            @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
            public final void LIZIZ(double d) {
                TTVideoEngine.setFloatValue(739, (float) d);
            }

            @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
            public final void setSpeedQueueSize(int i) {
                TTVideoEngine.setIntValue(676, i);
            }

            @Override // com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator
            public final void LIZLLL(ISpeedCalculatorConfig iSpeedCalculatorConfig) {
                if (iSpeedCalculatorConfig.getSpeedAlgorithmType() == SpeedAlgorithm.Type.INTELLIGENT) {
                    C20013113Cc c20013113Cc = new C20013113Cc(iSpeedCalculatorConfig.getIntelligentAlgoConfig());
                    TTVideoEngine.setSpeedPredictorMlConfig(c20013113Cc);
                    TTVideoEngine.setSpeedPredictorListener(c20013113Cc);
                    TTVideoEngine.startIESSpeedPredictor(5);
                    return;
                }
                TTVideoEngine.startIESSpeedPredictor(4);
            }
        };
    }
}
