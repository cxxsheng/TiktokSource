package com.bytedance.ies.ugc.aweme.cube.api.model;

import com.bytedance.ies.ugc.aweme.cube.api.config.CubeCreateThreadStrategy;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use CubeConfig instead")
/* loaded from: classes26.dex */
public final class CubeCreateThreadConfig {
    public CubeCreateThreadStrategy createThreadStrategy;
    public CubeCreateThreadStrategy loadThreadStrategy;

    private Object[] getObjects() {
        return new Object[]{this.createThreadStrategy, this.loadThreadStrategy};
    }

    public final CubeCreateThreadConfig copy(CubeCreateThreadStrategy createThreadStrategy, CubeCreateThreadStrategy loadThreadStrategy) {
        Intrinsics.checkNotNullParameter(createThreadStrategy, "createThreadStrategy");
        Intrinsics.checkNotNullParameter(loadThreadStrategy, "loadThreadStrategy");
        return new CubeCreateThreadConfig(createThreadStrategy, loadThreadStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CubeCreateThreadConfig) {
            return CheckNpe.checkEqual(((CubeCreateThreadConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CubeCreateThreadConfig:%s,%s", getObjects());
    }

    public final CubeCreateThreadStrategy getCreateThreadStrategy() {
        return this.createThreadStrategy;
    }

    public final CubeCreateThreadStrategy getLoadThreadStrategy() {
        return this.loadThreadStrategy;
    }

    public CubeCreateThreadConfig() {
        this(CubeCreateThreadStrategy.ON_CALLER_THREAD, CubeCreateThreadStrategy.ON_CALLER_THREAD);
    }

    public final void setCreateThreadStrategy(CubeCreateThreadStrategy cubeCreateThreadStrategy) {
        Intrinsics.checkNotNullParameter(cubeCreateThreadStrategy, "<set-?>");
        this.createThreadStrategy = cubeCreateThreadStrategy;
    }

    public final void setLoadThreadStrategy(CubeCreateThreadStrategy cubeCreateThreadStrategy) {
        Intrinsics.checkNotNullParameter(cubeCreateThreadStrategy, "<set-?>");
        this.loadThreadStrategy = cubeCreateThreadStrategy;
    }

    public CubeCreateThreadConfig(CubeCreateThreadStrategy createThreadStrategy, CubeCreateThreadStrategy loadThreadStrategy) {
        Intrinsics.checkNotNullParameter(createThreadStrategy, "createThreadStrategy");
        Intrinsics.checkNotNullParameter(loadThreadStrategy, "loadThreadStrategy");
        this.createThreadStrategy = createThreadStrategy;
        this.loadThreadStrategy = loadThreadStrategy;
    }
}
