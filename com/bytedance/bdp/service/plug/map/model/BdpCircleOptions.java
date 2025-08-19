package com.bytedance.bdp.service.plug.map.model;

/* loaded from: classes30.dex */
public class BdpCircleOptions {
    public BdpLatLng center;
    public int fillColor;
    public double radius;
    public int strokeColor;
    public double strokeWidth;

    public BdpLatLng getCenter() {
        return this.center;
    }

    public BdpCircleOptions center(BdpLatLng bdpLatLng) {
        this.center = bdpLatLng;
        return this;
    }

    public BdpCircleOptions fillColor(int i) {
        this.fillColor = i;
        return this;
    }

    public BdpCircleOptions radius(double d) {
        this.radius = d;
        return this;
    }

    public BdpCircleOptions strokeColor(int i) {
        this.strokeColor = i;
        return this;
    }

    public BdpCircleOptions strokeWidth(double d) {
        this.strokeWidth = d;
        return this;
    }
}
