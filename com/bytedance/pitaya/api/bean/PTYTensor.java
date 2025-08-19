package com.bytedance.pitaya.api.bean;

import X.C601102Fy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PTYTensor extends PTYClass {
    public static final C601102Fy Companion = new Object() { // from class: X.02Fy
    };
    public final int dataFormat;
    public final int dataType;
    public final int[] dims;
    public final int fraction;
    public final String name;
    public final byte[] rawBytes;
    public final int rawDataType;
    public final float[] rawFloats;

    private final int dataTypeSize(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 4;
        }
        if (i == 20) {
            return 2;
        }
        if (i == 22) {
            return 8;
        }
        switch (i) {
            case 10:
                return 1;
            case 11:
                return 2;
            case 12:
                return 4;
            default:
                return 0;
        }
    }

    public static /* synthetic */ void getRawDataType$annotations() {
    }

    public final int getDataFormat() {
        return this.dataFormat;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public final int[] getDims() {
        return this.dims;
    }

    public final int getFraction() {
        return this.fraction;
    }

    public final String getName() {
        return this.name;
    }

    public final byte[] getRawBytes() {
        return this.rawBytes;
    }

    public final float[] getRawFloats() {
        return this.rawFloats;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PTYTensor(byte[] bArr, float[] fArr, int i, int i2, int[] iArr, int i3, String name) {
        int i4;
        super(0);
        Intrinsics.checkNotNullParameter(name, "name");
        this.rawBytes = bArr;
        this.rawFloats = fArr;
        this.dataType = i;
        this.dataFormat = i2;
        this.dims = iArr;
        this.fraction = i3;
        this.name = name;
        if (bArr != null) {
            i4 = 2;
        } else if (fArr != null) {
            i4 = 3;
        } else {
            throw new IllegalArgumentException("Tensor has no data!");
        }
        this.rawDataType = i4;
    }
}
