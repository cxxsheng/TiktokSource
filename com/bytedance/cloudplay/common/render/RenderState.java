package com.bytedance.cloudplay.common.render;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class RenderState {
    public final int frameContentType;
    public final int pureColor;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.frameContentType), Integer.valueOf(this.pureColor)};
    }

    public final RenderState copy(int i, int i2) {
        return new RenderState(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RenderState) {
            return CheckNpe.checkEqual(((RenderState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RenderState:%s,%s", getObjects());
    }

    public final int getFrameContentType() {
        return this.frameContentType;
    }

    public final int getPureColor() {
        return this.pureColor;
    }

    public RenderState(int i, int i2) {
        this.frameContentType = i;
        this.pureColor = i2;
    }
}
