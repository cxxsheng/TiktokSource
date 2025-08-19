package com.bytedance.bdp.service.plug.map.model;

/* loaded from: classes30.dex */
public class BdpCameraPosition {
    public final float bearing;
    public final BdpLatLng latLng;
    public final BdpVisibleRegion region;
    public final float tilt;
    public final float zoom;

    /* loaded from: classes41.dex */
    public static final class Builder {
        public float bearing;
        public BdpLatLng latLng;
        public BdpVisibleRegion region;
        public float tilt;
        public float zoom;

        public static Builder builder() {
            return new Builder();
        }

        public BdpCameraPosition build() {
            return new BdpCameraPosition(this.latLng, this.zoom, this.tilt, this.bearing, this.region);
        }

        public Builder bearing(float f) {
            this.bearing = f;
            return this;
        }

        public Builder latLng(BdpLatLng bdpLatLng) {
            this.latLng = bdpLatLng;
            return this;
        }

        public Builder region(BdpVisibleRegion bdpVisibleRegion) {
            this.region = bdpVisibleRegion;
            return this;
        }

        public Builder tilt(float f) {
            this.tilt = f;
            return this;
        }

        public Builder zoom(float f) {
            this.zoom = f;
            return this;
        }
    }

    public BdpCameraPosition(BdpLatLng bdpLatLng, float f, float f2, float f3, BdpVisibleRegion bdpVisibleRegion) {
        this.latLng = bdpLatLng;
        this.zoom = f;
        this.tilt = f2;
        this.bearing = f3;
        this.region = bdpVisibleRegion;
    }
}
