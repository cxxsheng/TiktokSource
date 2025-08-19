package com.ss.android.ugc.aweme.video.simkit;

import X.C13CY;
import X.C20059413Tx;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.simkit.config.speed.DefaultSpeedConfig;
import com.ss.android.ugc.aweme.speedpredictor.api.ISpeedPredictorService;
import com.ss.android.ugc.aweme.speedpredictor.api.SpeedAlgorithm;

/* loaded from: classes36.dex */
public class SpeedConfigImpl extends DefaultSpeedConfig {
    public final SpeedAlgorithm.Type algorithmType = SpeedAlgorithm.Type.DEFAULT;
    public final int calculatorType;

    @Override // com.ss.android.ugc.aweme.simkit.config.speed.DefaultSpeedConfig, com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculatorConfig
    public C13CY getIntelligentAlgoConfig() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.speed.DefaultSpeedConfig, com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculatorConfig
    public int getCalculatorType() {
        return this.calculatorType;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.speed.DefaultSpeedConfig, com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculatorConfig
    public SpeedAlgorithm.Type getSpeedAlgorithmType() {
        return this.algorithmType;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.speed.DefaultSpeedConfig, com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculatorConfig
    public int getSpeedQueueSize() {
        return ABManager.getInstance().getIntValue(true, "video_speed_queue_size", 31744, 25);
    }

    public SpeedConfigImpl() {
        int i;
        int i2 = 1;
        if (ABManager.getInstance().getIntValue(true, "speed_monitor_sink", 31744, 0) != 1) {
            i = 1;
        } else {
            i = 2;
        }
        if (ISpeedPredictorService.CC.get(i) == null && i != 1) {
            if (C20059413Tx.LIZIZ().isDebug()) {
                throw new RuntimeException("no runtime cloud type speed predict module");
            }
        } else {
            i2 = i;
        }
        this.calculatorType = i2;
    }
}
