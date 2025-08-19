package com.ss.android.ugc.aweme.services.external.ui;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes5.dex */
public final class BlackAreaDetectResultWrapper {
    public final int frameHeight;
    public final int frameWidth;
    public final boolean valid;
    public final float x1;
    public final float x2;
    public final float y1;
    public final float y2;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.valid), Float.valueOf(this.x1), Float.valueOf(this.y1), Float.valueOf(this.x2), Float.valueOf(this.y2), Integer.valueOf(this.frameWidth), Integer.valueOf(this.frameHeight)};
    }

    public final BlackAreaDetectResultWrapper copy(boolean z, float f, float f2, float f3, float f4, int i, int i2) {
        return new BlackAreaDetectResultWrapper(z, f, f2, f3, f4, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BlackAreaDetectResultWrapper) {
            return CheckNpe.checkEqual(((BlackAreaDetectResultWrapper) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BlackAreaDetectResultWrapper:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getFrameHeight() {
        return this.frameHeight;
    }

    public final int getFrameWidth() {
        return this.frameWidth;
    }

    public final boolean getValid() {
        return this.valid;
    }

    public final float getX1() {
        return this.x1;
    }

    public final float getX2() {
        return this.x2;
    }

    public final float getY1() {
        return this.y1;
    }

    public final float getY2() {
        return this.y2;
    }

    public BlackAreaDetectResultWrapper() {
        this(false, -2.0f, -2.0f, -2.0f, -2.0f, 0, 0);
    }

    public BlackAreaDetectResultWrapper(boolean z, float f, float f2, float f3, float f4, int i, int i2) {
        this.valid = z;
        this.x1 = f;
        this.y1 = f2;
        this.x2 = f3;
        this.y2 = f4;
        this.frameWidth = i;
        this.frameHeight = i2;
    }
}
