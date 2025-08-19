package com.ss.android.ugc.aweme.live.distribute;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes16.dex */
public final class LiveDistributePlayerPaidConfig {
    public final boolean enable;
    public final int scene;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.scene)};
    }

    public final LiveDistributePlayerPaidConfig copy(boolean z, int i) {
        return new LiveDistributePlayerPaidConfig(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveDistributePlayerPaidConfig) {
            return CheckNpe.checkEqual(((LiveDistributePlayerPaidConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveDistributePlayerPaidConfig:%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getScene() {
        return this.scene;
    }

    public LiveDistributePlayerPaidConfig(boolean z, int i) {
        this.enable = z;
        this.scene = i;
    }
}
