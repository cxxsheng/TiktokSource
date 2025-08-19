package com.bytedance.cloudplay.common.render;

/* loaded from: classes12.dex */
public final class SuperResolution extends ProcessorType {
    public final int algTYpe;
    public final int backend;
    public final int scaleType;

    public final SuperResolution copy(int i, int i2, int i3) {
        return new SuperResolution(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuperResolution)) {
            return false;
        }
        SuperResolution superResolution = (SuperResolution) obj;
        return this.algTYpe == superResolution.algTYpe && this.backend == superResolution.backend && this.scaleType == superResolution.scaleType;
    }

    public int hashCode() {
        return (((this.algTYpe * 31) + this.backend) * 31) + this.scaleType;
    }

    public String toString() {
        return "BmfSuperResolution";
    }

    public final int getAlgTYpe() {
        return this.algTYpe;
    }

    public final int getBackend() {
        return this.backend;
    }

    public final int getScaleType() {
        return this.scaleType;
    }

    public SuperResolution() {
        this(3, 2, 0);
    }

    public SuperResolution(int i, int i2, int i3) {
        this.algTYpe = i;
        this.backend = i2;
        this.scaleType = i3;
    }
}
