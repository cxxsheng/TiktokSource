package com.bytedance.ies.bullet.kit.resourceloader.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class RLChannelBundleModel {
    public String bundlePath;
    public String channel;
    public boolean valid;

    private Object[] getObjects() {
        return new Object[]{this.channel, this.bundlePath, Boolean.valueOf(this.valid)};
    }

    public final RLChannelBundleModel copy(String channel, String bundlePath, boolean z) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundlePath, "bundlePath");
        return new RLChannelBundleModel(channel, bundlePath, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RLChannelBundleModel) {
            return CheckNpe.checkEqual(((RLChannelBundleModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RLChannelBundleModel:%s,%s,%s", getObjects());
    }

    public final String getBundlePath() {
        return this.bundlePath;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final boolean getValid() {
        return this.valid;
    }

    public final String provideChannel() {
        if (this.valid) {
            return this.channel;
        }
        return null;
    }

    public final String providerBundlePath() {
        if (this.valid) {
            return this.bundlePath;
        }
        return null;
    }

    public final void setValid(boolean z) {
        this.valid = z;
    }

    public final void setBundlePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bundlePath = str;
    }

    public final void setChannel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channel = str;
    }

    public RLChannelBundleModel(String channel, String bundlePath, boolean z) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundlePath, "bundlePath");
        this.channel = channel;
        this.bundlePath = bundlePath;
        this.valid = z;
    }
}
