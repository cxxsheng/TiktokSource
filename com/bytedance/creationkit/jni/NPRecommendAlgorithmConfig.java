package com.bytedance.creationkit.jni;

import java.util.ArrayList;

/* loaded from: classes13.dex */
public class NPRecommendAlgorithmConfig {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public NPRecommendAlgorithmConfig() {
        this(NLEPresetJNI.new_NPRecommendAlgorithmConfig(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPRecommendAlgorithmConfig(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NPRecommendAlgorithmConfig nPRecommendAlgorithmConfig) {
        if (nPRecommendAlgorithmConfig == null) {
            return 0L;
        }
        return nPRecommendAlgorithmConfig.swigCPtr;
    }

    public static ArrayList<String> defaultModelNamesForScene(NPRecommendScene nPRecommendScene) {
        return NLEPresetJNI.NPRecommendAlgorithmConfig_defaultModelNamesForScene(nPRecommendScene.swigValue());
    }

    public NPRecommendAlgorithmConfig(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
