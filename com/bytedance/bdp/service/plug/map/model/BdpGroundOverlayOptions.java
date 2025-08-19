package com.bytedance.bdp.service.plug.map.model;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpGroundOverlayOptions {
    public final BdpLatLngBounds bounds;
    public final String id;
    public final double opacity;
    public final Bitmap src;
    public final Set<Param> status;
    public final boolean visible;
    public final double zIndex;

    public enum Param {
        VISIBLE,
        Z_INDEX,
        OPACITY
    }

    public static final class Builder {
        public BdpLatLngBounds bounds;
        public String id;
        public double opacity;
        public Bitmap src;
        public final HashSet<Param> status;
        public boolean visible;
        public double zIndex;

        private Object[] getObjects() {
            return new Object[]{this.id, this.src, this.bounds, Boolean.valueOf(this.visible), Double.valueOf(this.zIndex), Double.valueOf(this.opacity)};
        }

        public final Builder copy(String id, Bitmap src, BdpLatLngBounds bounds, boolean z, double d, double d2) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(src, "src");
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            return new Builder(id, src, bounds, z, d, d2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Builder) {
                return CheckNpe.checkEqual(((Builder) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("BdpGroundOverlayOptions$Builder:%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final BdpLatLngBounds getBounds() {
            return this.bounds;
        }

        public final String getId() {
            return this.id;
        }

        public final double getOpacity() {
            return this.opacity;
        }

        public final Bitmap getSrc() {
            return this.src;
        }

        public final boolean getVisible() {
            return this.visible;
        }

        public final double getZIndex() {
            return this.zIndex;
        }

        public final BdpGroundOverlayOptions build() {
            return new BdpGroundOverlayOptions(this.id, this.src, this.bounds, this.visible, this.zIndex, this.opacity, this.status);
        }

        public final void setOpacity(double d) {
            this.opacity = d;
        }

        public final void setVisible(boolean z) {
            this.visible = z;
        }

        public final void setZIndex(double d) {
            this.zIndex = d;
        }

        public final Builder bounds(BdpLatLngBounds bounds) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.bounds = bounds;
            return this;
        }

        public final Builder id(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            return this;
        }

        public final void setBounds(BdpLatLngBounds bdpLatLngBounds) {
            Intrinsics.checkNotNullParameter(bdpLatLngBounds, "<set-?>");
            this.bounds = bdpLatLngBounds;
        }

        public final void setId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.id = str;
        }

        public final void setSrc(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
            this.src = bitmap;
        }

        public final Builder src(Bitmap src) {
            Intrinsics.checkNotNullParameter(src, "src");
            this.src = src;
            return this;
        }

        public final Builder opacity(double d) {
            this.opacity = d;
            this.status.add(Param.OPACITY);
            return this;
        }

        public final Builder visible(boolean z) {
            this.visible = z;
            this.status.add(Param.VISIBLE);
            return this;
        }

        public final Builder zIndex(double d) {
            this.zIndex = d;
            this.status.add(Param.Z_INDEX);
            return this;
        }

        public Builder(String id, Bitmap src, BdpLatLngBounds bounds, boolean z, double d, double d2) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(src, "src");
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.id = id;
            this.src = src;
            this.bounds = bounds;
            this.visible = z;
            this.zIndex = d;
            this.opacity = d2;
            this.status = new HashSet<>();
        }
    }

    public final BdpLatLngBounds getBounds() {
        return this.bounds;
    }

    public final String getId() {
        return this.id;
    }

    public final double getOpacity() {
        return this.opacity;
    }

    public final Bitmap getSrc() {
        return this.src;
    }

    public final Set<Param> getStatus() {
        return this.status;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final double getZIndex() {
        return this.zIndex;
    }

    public final boolean isUpdate(Param param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return this.status.contains(param);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BdpGroundOverlayOptions(String str, Bitmap bitmap, BdpLatLngBounds bdpLatLngBounds, boolean z, double d, double d2, Set<? extends Param> set) {
        this.id = str;
        this.src = bitmap;
        this.bounds = bdpLatLngBounds;
        this.visible = z;
        this.zIndex = d;
        this.opacity = d2;
        this.status = set;
    }
}
