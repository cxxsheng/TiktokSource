package com.ss.android.ugc.aweme.live.distribute;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ReplayDistributePlayerPaidConfig {
    public final boolean enable;
    public final String scene;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), this.scene};
    }

    public final ReplayDistributePlayerPaidConfig copy(boolean z, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new ReplayDistributePlayerPaidConfig(z, scene);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ReplayDistributePlayerPaidConfig) {
            return CheckNpe.checkEqual(((ReplayDistributePlayerPaidConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ReplayDistributePlayerPaidConfig:%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getScene() {
        return this.scene;
    }

    public ReplayDistributePlayerPaidConfig(boolean z, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.enable = z;
        this.scene = scene;
    }
}
