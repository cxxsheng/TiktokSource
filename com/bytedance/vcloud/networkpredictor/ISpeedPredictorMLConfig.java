package com.bytedance.vcloud.networkpredictor;

/* loaded from: classes36.dex */
public interface ISpeedPredictorMLConfig {
    boolean enable();

    String getModelDirName();

    String getModelType();

    String modelUrl();
}
