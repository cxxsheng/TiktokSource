package com.ss.android.ugc.playerkit.simapicommon.model;

import X.C20039013Mb;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes36.dex */
public final class SimQualityEnhancement implements Serializable {
    public static final C20039013Mb Companion = new Object() { // from class: X.13Mb
    };
    public int sharpenCheckResult;
    public int srCheckResult;
    public int srScale = -1;
    public int srSharpness = -1;
    public int type;

    public final int getSharpenCheckResult() {
        return this.sharpenCheckResult;
    }

    public final int getSrCheckResult() {
        return this.srCheckResult;
    }

    public final int getSrScale() {
        return this.srScale;
    }

    public final int getSrSharpness() {
        return this.srSharpness;
    }

    public final int getType() {
        return this.type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimQualityEnhancement(type=");
        sb.append(this.type);
        sb.append(", srScale=");
        sb.append(this.srScale);
        sb.append(", srSharpness=");
        sb.append(this.srSharpness);
        sb.append(", srCheckResult=");
        sb.append(this.srCheckResult);
        sb.append(", sharpenCheckResult=");
        sb.append(this.sharpenCheckResult);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setSharpenCheckResult(int i) {
        this.sharpenCheckResult = i;
    }

    public final void setSrCheckResult(int i) {
        this.srCheckResult = i;
    }

    public final void setSrScale(int i) {
        this.srScale = i;
    }

    public final void setSrSharpness(int i) {
        this.srSharpness = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public SimQualityEnhancement(int i) {
        this.srCheckResult = i;
        this.sharpenCheckResult = i;
    }
}
