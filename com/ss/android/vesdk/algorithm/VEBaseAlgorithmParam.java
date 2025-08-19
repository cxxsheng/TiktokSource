package com.ss.android.vesdk.algorithm;

import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.algorithm.IVEAlgorithmParam;

/* loaded from: classes30.dex */
public class VEBaseAlgorithmParam implements IVEAlgorithmParam {
    public String mAlgorithmName;
    public int mAlgorithmType;
    public boolean mForInit;

    public VEBaseAlgorithmParam() {
    }

    public String getAlgorithmName() {
        return this.mAlgorithmName;
    }

    public int getAlgorithmType() {
        return this.mAlgorithmType;
    }

    public boolean getForInit() {
        return this.mForInit;
    }

    @Override // com.ss.android.vesdk.algorithm.IVEAlgorithmParam
    public IVEAlgorithmParam.Usage getUsage() {
        return IVEAlgorithmParam.Usage.DEFAULT;
    }

    public TEBundle getBundle() {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("AlgorithmType", this.mAlgorithmType);
        tEBundleObtain.setString("AlgorithmName", this.mAlgorithmName);
        tEBundleObtain.setBool("ForInit", this.mForInit);
        tEBundleObtain.setBool("for init", this.mForInit);
        return tEBundleObtain;
    }

    public void setAlgorithmName(String str) {
        this.mAlgorithmName = str;
    }

    public void setAlgorithmType(int i) {
        this.mAlgorithmType = i;
    }

    public void setForInit(boolean z) {
        this.mForInit = z;
    }

    public VEBaseAlgorithmParam(int i, String str, boolean z) {
        this.mAlgorithmType = i;
        this.mAlgorithmName = str;
        this.mForInit = z;
    }
}
