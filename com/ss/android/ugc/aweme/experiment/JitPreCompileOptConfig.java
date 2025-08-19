package com.ss.android.ugc.aweme.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class JitPreCompileOptConfig {

    @SerializedName("clazzs")
    public String[] clazzs;

    @SerializedName("enable")
    public boolean enable;

    public final JitPreCompileOptConfig copy(boolean z, String[] strArr) {
        return new JitPreCompileOptConfig(z, strArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JitPreCompileOptConfig)) {
            return false;
        }
        JitPreCompileOptConfig jitPreCompileOptConfig = (JitPreCompileOptConfig) obj;
        return this.enable == jitPreCompileOptConfig.enable && Intrinsics.areEqual(this.clazzs, jitPreCompileOptConfig.clazzs);
    }

    public int hashCode() {
        int i = (this.enable ? 1231 : 1237) * 31;
        String[] strArr = this.clazzs;
        return i + (strArr == null ? 0 : Arrays.hashCode(strArr));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JitPreCompileOptConfig(enable=");
        sb.append(this.enable);
        sb.append(", clazzs=");
        sb.append(Arrays.toString(this.clazzs));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] getClazzs() {
        return this.clazzs;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public JitPreCompileOptConfig() {
        this(false, null);
    }

    public final void setClazzs(String[] strArr) {
        this.clazzs = strArr;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public JitPreCompileOptConfig(boolean z, String[] strArr) {
        this.enable = z;
        this.clazzs = strArr;
    }
}
