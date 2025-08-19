package com.bytedance.sdk.openadsdk;

/* loaded from: classes3.dex */
public class TTLocation implements LocationProvider {
    public double fo;
    public double yv;

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLatitude() {
        return this.yv;
    }

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLongitude() {
        return this.fo;
    }

    public void setLatitude(double d) {
        this.yv = d;
    }

    public void setLongitude(double d) {
        this.fo = d;
    }

    public TTLocation(double d, double d2) {
        this.yv = d;
        this.fo = d2;
    }
}
