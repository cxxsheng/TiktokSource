package com.bytedance.bdp.bdpbase.core;

/* loaded from: classes4.dex */
public class BdpSDKInfo {
    public final String LIZ;
    public final int LIZIZ;

    public String getBdpSDKVersion() {
        return this.LIZ;
    }

    public int getBdpSDKVersionCode() {
        return this.LIZIZ;
    }

    public BdpSDKInfo() {
        this.LIZ = "16.0.2.1";
        this.LIZIZ = 16000201;
    }

    public BdpSDKInfo(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
