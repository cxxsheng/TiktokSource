package com.lynx.tasm.behavior.ui.utils;

import android.renderscript.Matrix4f;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.LLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes46.dex */
public class TransformRaw {
    public final float p0;
    public final int p0Unit;
    public final float p1;
    public final int p1Unit;
    public final float p2;
    public final int p2Unit;
    public final PlatformLength platformLengthP0;
    public final PlatformLength platformLengthP1;
    public final PlatformLength platformLengthP2;
    public final float[] transformRawData;
    public final int transformType;

    public float getP0() {
        return this.p0;
    }

    public float getP1() {
        return this.p1;
    }

    public float getP2() {
        return this.p2;
    }

    public PlatformLength getPlatformLengthP0() {
        return this.platformLengthP0;
    }

    public PlatformLength getPlatformLengthP1() {
        return this.platformLengthP1;
    }

    public PlatformLength getPlatformLengthP2() {
        return this.platformLengthP2;
    }

    public float[] getTransformRawData() {
        return this.transformRawData;
    }

    public int getTransformType() {
        return this.transformType;
    }

    public boolean isP0Percent() {
        if (this.p0Unit == 1) {
            return true;
        }
        return false;
    }

    public boolean isP1Percent() {
        if (this.p1Unit == 1) {
            return true;
        }
        return false;
    }

    public boolean isP2Percent() {
        if (this.p2Unit == 1) {
            return true;
        }
        return false;
    }

    public boolean hasPercent() {
        if (!isP0Percent() && !isP1Percent() && !isP2Percent()) {
            return false;
        }
        return true;
    }

    public static boolean hasPercent(List<TransformRaw> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<TransformRaw> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().hasPercent()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static float hasXValue(List<TransformRaw> list) {
        float fAsNumber = 0.0f;
        if (list != null && !list.isEmpty()) {
            for (TransformRaw transformRaw : list) {
                int i = transformRaw.transformType;
                if (i == 2 || i == 16) {
                    fAsNumber = transformRaw.platformLengthP0.asNumber();
                }
            }
        }
        return fAsNumber;
    }

    public static float hasYValue(List<TransformRaw> list) {
        float fAsNumber = 0.0f;
        if (list != null && !list.isEmpty()) {
            for (TransformRaw transformRaw : list) {
                int i = transformRaw.transformType;
                if (i != 4) {
                    if (i == 16) {
                        fAsNumber = transformRaw.platformLengthP1.asNumber();
                    }
                } else {
                    fAsNumber = transformRaw.platformLengthP0.asNumber();
                }
            }
        }
        return fAsNumber;
    }

    public static float hasZValue(List<TransformRaw> list) {
        float fAsNumber = 0.0f;
        if (list != null && !list.isEmpty()) {
            for (TransformRaw transformRaw : list) {
                int i = transformRaw.transformType;
                if (i != 8) {
                    if (i == 16) {
                        fAsNumber = transformRaw.platformLengthP2.asNumber();
                    }
                } else {
                    fAsNumber = transformRaw.platformLengthP0.asNumber();
                }
            }
        }
        return fAsNumber;
    }

    public static List<TransformRaw> toTransformRaw(ReadableArray readableArray) {
        if (readableArray != null && readableArray.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < readableArray.size(); i++) {
                ReadableArray array = readableArray.getArray(i);
                if (array.size() < 7) {
                    LLog.DTHROW(new IllegalArgumentException("transform params is error."));
                } else {
                    int i2 = array.getInt(0);
                    if (i2 != 32768 && i2 != 65536) {
                        int i3 = array.getInt(2);
                        int i4 = array.getInt(4);
                        int i5 = array.getInt(6);
                        if (i2 != 1 && i2 != 2 && i2 != 4 && i2 != 8 && i2 != 16) {
                            arrayList.add(new TransformRaw(i2, (float) array.getDouble(1), i3, (float) array.getDouble(3), i4, (float) array.getDouble(5), i5));
                        } else {
                            arrayList.add(new TransformRaw(i2, new PlatformLength(array.getDynamic(1), i3), i3, new PlatformLength(array.getDynamic(3), i4), i4, new PlatformLength(array.getDynamic(5), i5), i5));
                        }
                    } else {
                        float[] fArr = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.1f, 0.0f, 0.0f, 0.0f, 0.0f, 0.1f, 0.0f, 0.0f, 0.0f, 0.0f, 0.1f};
                        int i6 = 0;
                        do {
                            int i7 = i6 + 1;
                            fArr[i6] = (float) array.getDouble(i7);
                            i6 = i7;
                        } while (i6 < 16);
                        arrayList.add(new TransformRaw(i2, fArr));
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    public TransformRaw(int i, float[] fArr) {
        this.transformType = i;
        this.platformLengthP0 = new PlatformLength(0.0f, 0);
        this.p0 = 0.0f;
        this.p0Unit = 0;
        this.platformLengthP1 = new PlatformLength(0.0f, 0);
        this.p1 = 0.0f;
        this.p1Unit = 0;
        this.platformLengthP2 = new PlatformLength(0.0f, 0);
        this.p2 = 0.0f;
        this.p2Unit = 0;
        this.transformRawData = fArr;
    }

    public static TransformRaw createTransformRaw(int i, float f, int i2, float f2, int i3, float f3, int i4) {
        return new TransformRaw(i, f, i2, f2, i3, f3, i4);
    }

    public static TransformRaw createTransformRaw(int i, PlatformLength platformLength, int i2, PlatformLength platformLength2, int i3, PlatformLength platformLength3, int i4) {
        return new TransformRaw(i, platformLength, i2, platformLength2, i3, platformLength3, i4);
    }

    public TransformRaw(int i, PlatformLength platformLength, int i2, PlatformLength platformLength2, int i3, PlatformLength platformLength3, int i4) {
        this.transformType = i;
        this.platformLengthP0 = platformLength;
        this.p0Unit = i2;
        this.platformLengthP1 = platformLength2;
        this.p1Unit = i3;
        this.platformLengthP2 = platformLength3;
        this.p2Unit = i4;
        this.transformRawData = new Matrix4f().getArray();
    }

    public TransformRaw(int i, float f, int i2, float f2, int i3, float f3, int i4) {
        this.transformType = i;
        this.platformLengthP0 = new PlatformLength(0.0f, 0);
        this.p0 = f;
        this.p0Unit = i2;
        this.platformLengthP1 = new PlatformLength(0.0f, 0);
        this.p1 = f2;
        this.p1Unit = i3;
        this.platformLengthP2 = new PlatformLength(0.0f, 0);
        this.p2 = f3;
        this.p2Unit = i4;
        this.transformRawData = new Matrix4f().getArray();
    }
}
