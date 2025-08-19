package com.bytedance.ies.bullet.service.base;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "Only for LuckyCat plugin")
/* loaded from: classes17.dex */
public final class ChannelBundleModel {
    public String bundlePath;
    public String channel;
    public boolean valid;

    private Object[] getObjects() {
        return new Object[]{this.channel, this.bundlePath, Boolean.valueOf(this.valid)};
    }

    public final ChannelBundleModel copy(String channel, String bundlePath, boolean z) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundlePath, "bundlePath");
        return new ChannelBundleModel(channel, bundlePath, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChannelBundleModel) {
            return CheckNpe.checkEqual(((ChannelBundleModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ChannelBundleModel:%s,%s,%s", getObjects());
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

    public ChannelBundleModel(String channel, String bundlePath, boolean z) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundlePath, "bundlePath");
        this.channel = channel;
        this.bundlePath = bundlePath;
        this.valid = z;
    }
}
