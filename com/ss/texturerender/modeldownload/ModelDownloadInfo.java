package com.ss.texturerender.modeldownload;

/* loaded from: classes4.dex */
public class ModelDownloadInfo {
    public float costTime;
    public int errorCode;
    public int successRate;

    public ModelDownloadInfo(int i, float f, int i2) {
        this.successRate = i;
        this.costTime = f;
        this.errorCode = i2;
    }
}
