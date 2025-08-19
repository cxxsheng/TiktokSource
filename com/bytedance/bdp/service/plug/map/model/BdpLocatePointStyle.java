package com.bytedance.bdp.service.plug.map.model;

import android.graphics.Bitmap;
import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes30.dex */
public class BdpLocatePointStyle {
    public Bitmap locationIcon;
    public int radiusFillColor;
    public boolean showMyLocation;
    public int strokeColor;
    public float strokeWidth;
    public HashSet<Param> updateSet;

    public enum Param {
        ICON,
        STROKE_COLOR,
        STROKE_WIDTH,
        RADIUS_FILL_COLOR,
        SHOW_LOCATION
    }

    public int getRadiusFillColor() {
        return this.radiusFillColor;
    }

    public int getStrokeColor() {
        return this.strokeColor;
    }

    public float getStrokeWidth() {
        return this.strokeWidth;
    }

    public Bitmap getlocationIcon() {
        return this.locationIcon;
    }

    public boolean isShowMyLocation() {
        return this.showMyLocation;
    }

    public BdpLocatePointStyle() {
        this.updateSet = new HashSet<>();
    }

    public boolean isUpdate(Param param) {
        return this.updateSet.contains(param);
    }

    public BdpLocatePointStyle locationIcon(Bitmap bitmap) {
        this.locationIcon = bitmap;
        this.updateSet.add(Param.ICON);
        return this;
    }

    public BdpLocatePointStyle radiusFillColor(int i) {
        this.radiusFillColor = i;
        this.updateSet.add(Param.RADIUS_FILL_COLOR);
        return this;
    }

    public BdpLocatePointStyle showMyLocation(boolean z) {
        this.showMyLocation = z;
        this.updateSet.add(Param.SHOW_LOCATION);
        return this;
    }

    public BdpLocatePointStyle strokeColor(int i) {
        this.strokeColor = i;
        this.updateSet.add(Param.STROKE_COLOR);
        return this;
    }

    public BdpLocatePointStyle strokeWidth(float f) {
        this.strokeWidth = f;
        this.updateSet.add(Param.STROKE_WIDTH);
        return this;
    }

    public BdpLocatePointStyle(Bitmap bitmap, int i, float f, int i2, boolean z) {
        HashSet<Param> hashSet = new HashSet<>();
        this.updateSet = hashSet;
        this.locationIcon = bitmap;
        this.strokeColor = i;
        this.strokeWidth = f;
        this.radiusFillColor = i2;
        this.showMyLocation = z;
        hashSet.addAll(Arrays.asList(Param.values()));
    }
}
