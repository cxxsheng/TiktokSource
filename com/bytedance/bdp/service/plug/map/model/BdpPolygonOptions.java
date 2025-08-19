package com.bytedance.bdp.service.plug.map.model;

import java.util.List;

/* loaded from: classes30.dex */
public class BdpPolygonOptions {
    public int fillColor;
    public List<BdpLatLng> points;
    public int strokeColor;
    public float strokeWidth;
    public float zIndex;

    public static final class Builder {
        public int fillColor;
        public List<BdpLatLng> points;
        public int strokeColor;
        public float strokeWidth;
        public float zIndex;

        public static Builder builder() {
            return new Builder();
        }

        public BdpPolygonOptions build() {
            return new BdpPolygonOptions(this.points, this.strokeWidth, this.strokeColor, this.fillColor, this.zIndex);
        }

        public Builder fillColor(int i) {
            this.fillColor = i;
            return this;
        }

        public Builder points(List<BdpLatLng> list) {
            this.points = list;
            return this;
        }

        public Builder strokeColor(int i) {
            this.strokeColor = i;
            return this;
        }

        public Builder strokeWidth(float f) {
            this.strokeWidth = f;
            return this;
        }

        public Builder zIndex(float f) {
            this.zIndex = f;
            return this;
        }
    }

    public BdpPolygonOptions(List<BdpLatLng> list, float f, int i, int i2, float f2) {
        this.points = list;
        this.strokeWidth = f;
        this.strokeColor = i;
        this.fillColor = i2;
        this.zIndex = f2;
    }
}
