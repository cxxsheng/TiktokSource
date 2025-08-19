package com.bytedance.vcloud.iesnetworkpredictnative;

import X.C13A0;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictorMLConfig;

/* loaded from: classes36.dex */
public class IntelligentSpeedMLModelConfigImp implements C13A0 {
    public ISpeedPredictorMLConfig model;

    @Override // X.C13A0
    public String getModelType() {
        return this.model.getModelType();
    }

    @Override // X.C13A0
    public boolean enable() {
        ISpeedPredictorMLConfig iSpeedPredictorMLConfig = this.model;
        if (iSpeedPredictorMLConfig == null) {
            return false;
        }
        return iSpeedPredictorMLConfig.enable();
    }

    @Override // X.C13A0
    public String getModelDirName() {
        ISpeedPredictorMLConfig iSpeedPredictorMLConfig = this.model;
        if (iSpeedPredictorMLConfig == null) {
            return null;
        }
        return iSpeedPredictorMLConfig.getModelDirName();
    }

    @Override // X.C13A0
    public String modelUrl() {
        ISpeedPredictorMLConfig iSpeedPredictorMLConfig = this.model;
        if (iSpeedPredictorMLConfig == null) {
            return null;
        }
        return iSpeedPredictorMLConfig.modelUrl();
    }

    public IntelligentSpeedMLModelConfigImp(ISpeedPredictorMLConfig iSpeedPredictorMLConfig) {
        this.model = iSpeedPredictorMLConfig;
    }
}
