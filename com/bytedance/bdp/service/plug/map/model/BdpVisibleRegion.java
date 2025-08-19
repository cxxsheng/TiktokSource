package com.bytedance.bdp.service.plug.map.model;

/* loaded from: classes30.dex */
public class BdpVisibleRegion {
    public BdpLatLng leftBottom;
    public final BdpLatLng leftTop;
    public final BdpLatLng rightBottom;
    public final BdpLatLng rightTop;

    /* loaded from: classes41.dex */
    public static final class Builder {
        public BdpLatLng leftBottom;
        public BdpLatLng leftTop;
        public BdpLatLng rightBottom;
        public BdpLatLng rightTop;

        public static Builder builder() {
            return new Builder();
        }

        public BdpVisibleRegion build() {
            return new BdpVisibleRegion(this.leftTop, this.rightTop, this.rightBottom, this.leftBottom);
        }

        public Builder leftBottom(BdpLatLng bdpLatLng) {
            if (bdpLatLng != null) {
                this.leftBottom = bdpLatLng;
                return this;
            }
            throw null;
        }

        public Builder leftTop(BdpLatLng bdpLatLng) {
            if (bdpLatLng != null) {
                this.leftTop = bdpLatLng;
                return this;
            }
            throw null;
        }

        public Builder rightBottom(BdpLatLng bdpLatLng) {
            if (bdpLatLng != null) {
                this.rightBottom = bdpLatLng;
                return this;
            }
            throw null;
        }

        public Builder rightTop(BdpLatLng bdpLatLng) {
            if (bdpLatLng != null) {
                this.rightTop = bdpLatLng;
                return this;
            }
            throw null;
        }
    }

    public BdpVisibleRegion(BdpLatLng bdpLatLng, BdpLatLng bdpLatLng2, BdpLatLng bdpLatLng3, BdpLatLng bdpLatLng4) {
        this.leftTop = bdpLatLng;
        this.rightTop = bdpLatLng2;
        this.rightBottom = bdpLatLng3;
        this.leftBottom = bdpLatLng4;
    }
}
