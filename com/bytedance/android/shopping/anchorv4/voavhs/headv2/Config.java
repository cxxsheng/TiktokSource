package com.bytedance.android.shopping.anchorv4.voavhs.headv2;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class Config implements Serializable {

    @SerializedName("enable_media_async_scroll")
    public final boolean enableMediaAsyncScroll;

    @SerializedName("enable_slice_async_scroll")
    public final boolean enableSliceAsyncScroll;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.enableMediaAsyncScroll), Boolean.valueOf(this.enableSliceAsyncScroll)};
    }

    public final Config copy(boolean z, boolean z2) {
        return new Config(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Config) {
            return CheckNpe.checkEqual(((Config) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Config:%s,%s", LIZ());
    }

    public final boolean getEnableMediaAsyncScroll() {
        return this.enableMediaAsyncScroll;
    }

    public final boolean getEnableSliceAsyncScroll() {
        return this.enableSliceAsyncScroll;
    }

    public Config() {
        this(false, false);
    }

    public Config(boolean z, boolean z2) {
        this.enableMediaAsyncScroll = z;
        this.enableSliceAsyncScroll = z2;
    }
}
