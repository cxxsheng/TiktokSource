package com.ss.android.ugc.aweme.videoquality.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes5.dex */
public final class CompileConfigResolution {
    public int height;
    public final int width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height)};
    }

    public final CompileConfigResolution copy(int i, int i2) {
        return new CompileConfigResolution(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CompileConfigResolution) {
            return CheckNpe.checkEqual(((CompileConfigResolution) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CompileConfigResolution:%s,%s", getObjects());
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public CompileConfigResolution() {
        this(576, 1024);
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public CompileConfigResolution(int i, int i2) {
        this.width = i;
        this.height = i2;
    }
}
