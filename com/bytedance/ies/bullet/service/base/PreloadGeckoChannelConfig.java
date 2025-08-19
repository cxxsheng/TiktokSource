package com.bytedance.ies.bullet.service.base;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PreloadGeckoChannelConfig extends PreloadBaseConfig {
    public final String channel;
    public final int priority;
    public final boolean serial;

    private Object[] getObjects() {
        return new Object[]{this.channel, Integer.valueOf(this.priority), Boolean.valueOf(this.serial)};
    }

    public final PreloadGeckoChannelConfig copy(String channel, int i, boolean z) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return new PreloadGeckoChannelConfig(channel, i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreloadGeckoChannelConfig) {
            return CheckNpe.checkEqual(((PreloadGeckoChannelConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PreloadGeckoChannelConfig:%s,%s,%s", getObjects());
    }

    public final String getChannel() {
        return this.channel;
    }

    @Override // com.bytedance.ies.bullet.service.base.PreloadBaseConfig
    public int getPriority() {
        return this.priority;
    }

    public final boolean getSerial() {
        return this.serial;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadGeckoChannelConfig(String channel, int i, boolean z) {
        super(i);
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.channel = channel;
        this.priority = i;
        this.serial = z;
    }
}
