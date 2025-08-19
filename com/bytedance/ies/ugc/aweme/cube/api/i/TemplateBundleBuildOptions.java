package com.bytedance.ies.ugc.aweme.cube.api.i;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes26.dex */
public final class TemplateBundleBuildOptions {
    public final boolean enableAutoFill;
    public final int lepusNGVMPoolSize;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.lepusNGVMPoolSize), Boolean.valueOf(this.enableAutoFill)};
    }

    public final TemplateBundleBuildOptions copy(int i, boolean z) {
        return new TemplateBundleBuildOptions(i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TemplateBundleBuildOptions) {
            return CheckNpe.checkEqual(((TemplateBundleBuildOptions) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TemplateBundleBuildOptions:%s,%s", getObjects());
    }

    public final boolean getEnableAutoFill() {
        return this.enableAutoFill;
    }

    public final int getLepusNGVMPoolSize() {
        return this.lepusNGVMPoolSize;
    }

    public TemplateBundleBuildOptions(int i, boolean z) {
        this.lepusNGVMPoolSize = i;
        this.enableAutoFill = z;
    }
}
