package com.ss.byteaudiokit.type.device;

/* loaded from: classes49.dex */
public class BAudioKitADMStats {
    public double capFrameRate;
    public double playFrameRate;

    public static BAudioKitADMStats create() {
        return new BAudioKitADMStats();
    }

    public void setCapFrameRate(double d) {
        this.capFrameRate = d;
    }

    public void setPlayFrameRate(double d) {
        this.playFrameRate = d;
    }
}
