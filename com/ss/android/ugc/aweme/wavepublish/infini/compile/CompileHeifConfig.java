package com.ss.android.ugc.aweme.wavepublish.infini.compile;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CompileHeifConfig implements Serializable {

    @SerializedName("compile_quality")
    public final int compileQuality;

    @SerializedName("resize_quality")
    public final int resizeQuality;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.resizeQuality), Integer.valueOf(this.compileQuality)};
    }

    public final CompileHeifConfig copy(int i, int i2) {
        return new CompileHeifConfig(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CompileHeifConfig) {
            return CheckNpe.checkEqual(((CompileHeifConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CompileHeifConfig:%s,%s", LIZ());
    }

    public final int getCompileQuality() {
        return this.compileQuality;
    }

    public final int getResizeQuality() {
        return this.resizeQuality;
    }

    public CompileHeifConfig() {
        this(16, 11);
    }

    public CompileHeifConfig(int i, int i2) {
        this.resizeQuality = i;
        this.compileQuality = i2;
    }
}
