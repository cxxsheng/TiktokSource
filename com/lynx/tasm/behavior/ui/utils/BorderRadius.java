package com.lynx.tasm.behavior.ui.utils;

import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.behavior.shadow.MeasureUtils;
import com.lynx.tasm.utils.FloatUtils;
import java.util.Objects;

/* loaded from: classes46.dex */
public class BorderRadius {
    public float[] mCachedArray;
    public Corner[] mCornerRadii;
    public float mHeight;
    public float mWidth;

    /* loaded from: classes28.dex */
    public enum Location {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_RIGHT,
        BOTTOM_LEFT
    }

    public void clearCache() {
        this.mCachedArray = null;
    }

    public boolean hasArray() {
        if (this.mCachedArray != null) {
            return true;
        }
        return false;
    }

    public float[] getArray() {
        float[] fArr = this.mCachedArray;
        if (fArr != null) {
            return fArr;
        }
        this.mCachedArray = getBorderRadiusArrayOrDefaultTo();
        adjustBorderRadiusForBound();
        return this.mCachedArray;
    }

    private float[] getBorderRadiusArrayOrDefaultTo() {
        PlatformLength platformLength;
        float[] fArr = new float[8];
        int i = 0;
        if (this.mCornerRadii == null) {
            do {
                fArr[i] = 0.0f;
                i++;
            } while (i < 8);
            return fArr;
        }
        do {
            Corner corner = this.mCornerRadii[i];
            int i2 = i * 2;
            int i3 = i2 + 1;
            if (corner != null && (platformLength = corner.x) != null) {
                fArr[i2] = platformLength.getValue(this.mWidth);
                fArr[i3] = corner.y.getValue(this.mHeight);
            } else {
                fArr[i3] = 0.0f;
                fArr[i2] = 0.0f;
            }
            i++;
        } while (i < 4);
        return fArr;
    }

    public boolean hasRoundedBorders() {
        PlatformLength platformLength;
        Corner[] cornerArr = this.mCornerRadii;
        if (cornerArr != null) {
            for (Corner corner : cornerArr) {
                if (corner != null && (platformLength = corner.x) != null && (!platformLength.isZero() || !corner.y.isZero())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void adjustBorderRadiusForBound() {
        /*
            r8 = this;
            float r0 = r8.mWidth
            r1 = 0
            boolean r0 = com.lynx.tasm.utils.FloatUtils.floatsEqual(r0, r1)
            if (r0 != 0) goto L79
            float r0 = r8.mHeight
            boolean r0 = com.lynx.tasm.utils.FloatUtils.floatsEqual(r0, r1)
            if (r0 != 0) goto L79
            float[] r4 = r8.mCachedArray
            r3 = 0
            r2 = r4[r3]
            r0 = 2
            r1 = r4[r0]
            float r0 = r2 + r1
            float r5 = r8.mWidth
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            r7 = 1065353216(0x3f800000, float:1.0)
            if (r0 <= 0) goto L76
            float r2 = r2 + r1
            float r6 = r5 / r2
            int r0 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r0 >= 0) goto L76
        L2a:
            r0 = 4
            r2 = r4[r0]
            r0 = 6
            r1 = r4[r0]
            float r0 = r2 + r1
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto L3d
            float r2 = r2 + r1
            float r5 = r5 / r2
            int r0 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r0 >= 0) goto L3d
            r6 = r5
        L3d:
            r0 = 1
            r2 = r4[r0]
            r0 = 7
            r1 = r4[r0]
            float r0 = r2 + r1
            float r5 = r8.mHeight
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto L53
            float r2 = r2 + r1
            float r1 = r5 / r2
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 >= 0) goto L53
            r6 = r1
        L53:
            r0 = 3
            r2 = r4[r0]
            r0 = 5
            r1 = r4[r0]
            float r0 = r2 + r1
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto L66
            float r2 = r2 + r1
            float r5 = r5 / r2
            int r0 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r0 >= 0) goto L66
            r6 = r5
        L66:
            int r0 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r0 >= 0) goto L79
        L6a:
            r0 = r4[r3]
            float r0 = r0 * r6
            r4[r3] = r0
            int r3 = r3 + 1
            r0 = 8
            if (r3 >= r0) goto L79
            goto L6a
        L76:
            r6 = 1065353216(0x3f800000, float:1.0)
            goto L2a
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.utils.BorderRadius.adjustBorderRadiusForBound():void");
    }

    public static class Corner {
        public PlatformLength x;
        public PlatformLength y;

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            Corner corner = (Corner) obj;
            if (!Objects.equals(this.x, corner.x) || !Objects.equals(this.y, corner.y)) {
                return false;
            }
            return true;
        }

        public static Corner toCorner(ReadableArray readableArray, int i) {
            Corner corner = new Corner();
            corner.x = new PlatformLength(readableArray.getDynamic(i), readableArray.getInt(i + 1));
            corner.y = new PlatformLength(readableArray.getDynamic(i + 2), readableArray.getInt(i + 3));
            return corner;
        }
    }

    public boolean setCorner(int i, Corner corner) {
        if (i >= 0 && i < 4) {
            if (this.mCornerRadii == null) {
                this.mCornerRadii = new Corner[4];
            }
            if (corner == null) {
                corner = new Corner();
            }
            if (!corner.equals(this.mCornerRadii[i])) {
                this.mCornerRadii[i] = corner;
                return true;
            }
        }
        return false;
    }

    public boolean updateSize(float f, float f2) {
        if (f < 0.0f || MeasureUtils.isUndefined(f)) {
            f = 0.0f;
        }
        if (f2 < 0.0f || MeasureUtils.isUndefined(f2)) {
            f2 = 0.0f;
        }
        if (FloatUtils.floatsEqual(f, this.mWidth) && FloatUtils.floatsEqual(f2, this.mHeight)) {
            if (this.mCachedArray == null) {
                return true;
            }
            return false;
        }
        this.mWidth = f;
        this.mHeight = f2;
        this.mCachedArray = null;
        return true;
    }
}
