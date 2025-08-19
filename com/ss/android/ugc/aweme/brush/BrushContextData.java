package com.ss.android.ugc.aweme.brush;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class BrushContextData {
    public final String brushContext_cache_path;

    private Object[] getObjects() {
        return new Object[]{this.brushContext_cache_path};
    }

    public final BrushContextData copy(String brushContext_cache_path) {
        Intrinsics.checkNotNullParameter(brushContext_cache_path, "brushContext_cache_path");
        return new BrushContextData(brushContext_cache_path);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BrushContextData) {
            return CheckNpe.checkEqual(((BrushContextData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BrushContextData:%s", getObjects());
    }

    public final String getBrushContext_cache_path() {
        return this.brushContext_cache_path;
    }

    public BrushContextData(String brushContext_cache_path) {
        Intrinsics.checkNotNullParameter(brushContext_cache_path, "brushContext_cache_path");
        this.brushContext_cache_path = brushContext_cache_path;
    }
}
