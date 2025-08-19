package com.ss.android.ugc.aweme.plugin.xground.player.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CloudGameCollectEvent {
    public final CloudGameInfo cloudGameInfo;
    public final boolean collected;

    private Object[] getObjects() {
        return new Object[]{this.cloudGameInfo, Boolean.valueOf(this.collected)};
    }

    public final CloudGameCollectEvent copy(CloudGameInfo cloudGameInfo, boolean z) {
        Intrinsics.checkNotNullParameter(cloudGameInfo, "cloudGameInfo");
        return new CloudGameCollectEvent(cloudGameInfo, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CloudGameCollectEvent) {
            return CheckNpe.checkEqual(((CloudGameCollectEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CloudGameCollectEvent:%s,%s", getObjects());
    }

    public final CloudGameInfo getCloudGameInfo() {
        return this.cloudGameInfo;
    }

    public final boolean getCollected() {
        return this.collected;
    }

    public CloudGameCollectEvent(CloudGameInfo cloudGameInfo, boolean z) {
        Intrinsics.checkNotNullParameter(cloudGameInfo, "cloudGameInfo");
        this.cloudGameInfo = cloudGameInfo;
        this.collected = z;
    }
}
