package com.bytedance.bdp.service.plug.map.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class BdpArrowOption {
    public int color;
    public boolean show;
    public int spaceWidth;
    public int width;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.show), Integer.valueOf(this.color), Integer.valueOf(this.width), Integer.valueOf(this.spaceWidth)};
    }

    public final BdpArrowOption copy(boolean z, int i, int i2, int i3) {
        return new BdpArrowOption(z, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BdpArrowOption) {
            return CheckNpe.checkEqual(((BdpArrowOption) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BdpArrowOption:%s,%s,%s,%s", getObjects());
    }

    public final int getColor() {
        return this.color;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final int getSpaceWidth() {
        return this.spaceWidth;
    }

    public final int getWidth() {
        return this.width;
    }

    public BdpArrowOption() {
        this(false, -1, 2, 40);
    }

    public final void setColor(int i) {
        this.color = i;
    }

    public final void setShow(boolean z) {
        this.show = z;
    }

    public final void setSpaceWidth(int i) {
        this.spaceWidth = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public BdpArrowOption(boolean z, int i, int i2, int i3) {
        this.show = z;
        this.color = i;
        this.width = i2;
        this.spaceWidth = i3;
    }
}
