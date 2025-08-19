package com.ss.android.ugc.aweme.hamlet.impl.publisher;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class ProgressModel implements Serializable {
    public final int progress;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.progress)};
    }

    public final ProgressModel copy(int i) {
        return new ProgressModel(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProgressModel) {
            return CheckNpe.checkEqual(((ProgressModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ProgressModel:%s", LIZ());
    }

    public final int getProgress() {
        return this.progress;
    }

    public ProgressModel(int i) {
        this.progress = i;
    }
}
