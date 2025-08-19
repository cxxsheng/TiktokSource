package com.ss.android.vesdk.algorithm;

import com.ss.android.ttve.nativePort.TEBundle;

/* loaded from: classes30.dex */
public class VEAudioAlgorithmParam extends VEBaseAlgorithmParam {
    public String modelPath;

    public VEAudioAlgorithmParam() {
    }

    public String getModelPath() {
        return this.modelPath;
    }

    @Override // com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
    public TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setString("modelPath", this.modelPath);
        return bundle;
    }

    public VEAudioAlgorithmParam(String str, String str2) {
        super(100, str, false);
        this.modelPath = str2;
    }
}
