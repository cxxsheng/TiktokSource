package com.bytedance.ies.ugc.aweme.cube.api.model;

import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;

@Deprecated(message = "use CubeConfig instead")
/* loaded from: classes38.dex */
public final class LynxAsyncLayoutParam {
    public boolean presetSafePoint;
    public int threadStrategy;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.presetSafePoint), Integer.valueOf(this.threadStrategy)};
    }

    public final LynxAsyncLayoutParam copy(boolean z, int i) {
        return new LynxAsyncLayoutParam(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LynxAsyncLayoutParam) {
            return CheckNpe.checkEqual(((LynxAsyncLayoutParam) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LynxAsyncLayoutParam:%s,%s", getObjects());
    }

    public final boolean getPresetSafePoint() {
        return this.presetSafePoint;
    }

    public final int getThreadStrategy() {
        return this.threadStrategy;
    }

    public LynxAsyncLayoutParam() {
        this(true, ThreadStrategyForRendering.MULTI_THREADS.id());
    }

    public final void setPresetSafePoint(boolean z) {
        this.presetSafePoint = z;
    }

    public final void setThreadStrategy(int i) {
        this.threadStrategy = i;
    }

    public LynxAsyncLayoutParam(boolean z, int i) {
        this.presetSafePoint = z;
        this.threadStrategy = i;
    }
}
