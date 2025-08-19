package com.bytedance.bdp.serviceapi.hostimpl.ui.modal;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class BdpAvailableWindowSize {
    public int height;
    public int width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height)};
    }

    public final BdpAvailableWindowSize copy(int i, int i2) {
        return new BdpAvailableWindowSize(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BdpAvailableWindowSize) {
            return CheckNpe.checkEqual(((BdpAvailableWindowSize) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BdpAvailableWindowSize:%s,%s", getObjects());
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public BdpAvailableWindowSize(int i, int i2) {
        this.width = i;
        this.height = i2;
    }
}
