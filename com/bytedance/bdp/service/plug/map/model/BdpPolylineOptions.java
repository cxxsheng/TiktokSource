package com.bytedance.bdp.service.plug.map.model;

import android.graphics.Bitmap;
import androidx.core.view.ViewCompat;
import java.util.List;

/* loaded from: classes30.dex */
public class BdpPolylineOptions {
    public final Bitmap arrowIcon;
    public final boolean arrowLine;
    public BdpArrowOption arrowOption;
    public final int borderColor;
    public final double borderWidth;
    public final int color;
    public final List<Integer> colorList;
    public final boolean dottedLine;
    public final List<BdpLatLng> points;
    public final double width;

    public static final class Builder {
        public Bitmap arrowIcon;
        public boolean arrowLine;
        public BdpArrowOption arrowOption;
        public int borderColor = ViewCompat.MEASURED_STATE_MASK;
        public double borderWidth;
        public int color;
        public List<Integer> colorList;
        public boolean dottedLine;
        public List<BdpLatLng> points;
        public double width;

        public static Builder builder() {
            return new Builder();
        }

        public BdpPolylineOptions build() {
            return new BdpPolylineOptions(this.points, this.color, this.width, this.dottedLine, this.borderWidth, this.borderColor, this.colorList, this.arrowLine, this.arrowIcon, this.arrowOption);
        }

        public Builder arrowIcon(Bitmap bitmap) {
            this.arrowIcon = bitmap;
            return this;
        }

        public Builder arrowLine(boolean z) {
            this.arrowLine = z;
            return this;
        }

        public Builder arrowOption(BdpArrowOption bdpArrowOption) {
            this.arrowOption = bdpArrowOption;
            return this;
        }

        public Builder borderColor(int i) {
            this.borderColor = i;
            return this;
        }

        public Builder borderWidth(double d) {
            this.borderWidth = d;
            return this;
        }

        public Builder color(int i) {
            this.color = i;
            return this;
        }

        public Builder colorList(List<Integer> list) {
            this.colorList = list;
            return this;
        }

        public Builder dottedLine(boolean z) {
            this.dottedLine = z;
            return this;
        }

        public Builder points(List<BdpLatLng> list) {
            this.points = list;
            return this;
        }

        public Builder width(double d) {
            this.width = d;
            return this;
        }
    }

    public boolean hasColorList() {
        List<Integer> list = this.colorList;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public BdpPolylineOptions(List<BdpLatLng> list, int i, double d, boolean z, double d2, int i2, List<Integer> list2, boolean z2, Bitmap bitmap, BdpArrowOption bdpArrowOption) {
        this.points = list;
        this.color = i;
        this.width = d;
        this.dottedLine = z;
        this.borderWidth = d2;
        this.borderColor = i2;
        this.colorList = list2;
        this.arrowLine = z2;
        this.arrowIcon = bitmap;
        this.arrowOption = bdpArrowOption;
    }
}
