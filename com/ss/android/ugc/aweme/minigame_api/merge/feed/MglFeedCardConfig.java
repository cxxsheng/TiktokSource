package com.ss.android.ugc.aweme.minigame_api.merge.feed;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MglFeedCardConfig {
    public final CardDislikeConfig disableConfig;
    public boolean enable;
    public final CardExpireTimeConfig expireTimeConfig;
    public boolean forceInsert;
    public boolean preload;
    public final CardShowConfig showConfig;
    public final CardSkipConfig skipConfig;
    public final CardStorageConfig storageConfig;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.preload), Boolean.valueOf(this.forceInsert), this.disableConfig, this.showConfig, this.skipConfig, this.expireTimeConfig, this.storageConfig};
    }

    public final MglFeedCardConfig copy(boolean z, boolean z2, boolean z3, CardDislikeConfig disableConfig, CardShowConfig showConfig, CardSkipConfig skipConfig, CardExpireTimeConfig expireTimeConfig, CardStorageConfig storageConfig) {
        Intrinsics.checkNotNullParameter(disableConfig, "disableConfig");
        Intrinsics.checkNotNullParameter(showConfig, "showConfig");
        Intrinsics.checkNotNullParameter(skipConfig, "skipConfig");
        Intrinsics.checkNotNullParameter(expireTimeConfig, "expireTimeConfig");
        Intrinsics.checkNotNullParameter(storageConfig, "storageConfig");
        return new MglFeedCardConfig(z, z2, z3, disableConfig, showConfig, skipConfig, expireTimeConfig, storageConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MglFeedCardConfig) {
            return CheckNpe.checkEqual(((MglFeedCardConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MglFeedCardConfig:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final CardDislikeConfig getDisableConfig() {
        return this.disableConfig;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final CardExpireTimeConfig getExpireTimeConfig() {
        return this.expireTimeConfig;
    }

    public final boolean getForceInsert() {
        return this.forceInsert;
    }

    public final boolean getPreload() {
        return this.preload;
    }

    public final CardShowConfig getShowConfig() {
        return this.showConfig;
    }

    public final CardSkipConfig getSkipConfig() {
        return this.skipConfig;
    }

    public final CardStorageConfig getStorageConfig() {
        return this.storageConfig;
    }

    public MglFeedCardConfig() {
        this(false, false, false, new CardDislikeConfig(true, 2, true, true, 3, true, 5), new CardShowConfig(3, 3, true, true), new CardSkipConfig(true, 2000L), new CardExpireTimeConfig(true, 0, 7), new CardStorageConfig(true));
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setForceInsert(boolean z) {
        this.forceInsert = z;
    }

    public final void setPreload(boolean z) {
        this.preload = z;
    }

    public MglFeedCardConfig(boolean z, boolean z2, boolean z3, CardDislikeConfig disableConfig, CardShowConfig showConfig, CardSkipConfig skipConfig, CardExpireTimeConfig expireTimeConfig, CardStorageConfig storageConfig) {
        Intrinsics.checkNotNullParameter(disableConfig, "disableConfig");
        Intrinsics.checkNotNullParameter(showConfig, "showConfig");
        Intrinsics.checkNotNullParameter(skipConfig, "skipConfig");
        Intrinsics.checkNotNullParameter(expireTimeConfig, "expireTimeConfig");
        Intrinsics.checkNotNullParameter(storageConfig, "storageConfig");
        this.enable = z;
        this.preload = z2;
        this.forceInsert = z3;
        this.disableConfig = disableConfig;
        this.showConfig = showConfig;
        this.skipConfig = skipConfig;
        this.expireTimeConfig = expireTimeConfig;
        this.storageConfig = storageConfig;
    }
}
