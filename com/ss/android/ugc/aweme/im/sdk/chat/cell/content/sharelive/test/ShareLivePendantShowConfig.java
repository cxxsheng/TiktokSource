package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.test;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class ShareLivePendantShowConfig implements Serializable {

    @SerializedName("interval")
    public final int interval;

    @SerializedName("show")
    public final int show;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.show), Integer.valueOf(this.interval)};
    }

    public final ShareLivePendantShowConfig copy(int i, int i2) {
        return new ShareLivePendantShowConfig(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShareLivePendantShowConfig) {
            return CheckNpe.checkEqual(((ShareLivePendantShowConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShareLivePendantShowConfig:%s,%s", LIZ());
    }

    public final int getInterval() {
        return this.interval;
    }

    public final int getShow() {
        return this.show;
    }

    public ShareLivePendantShowConfig() {
        this(0, 60);
    }

    public ShareLivePendantShowConfig(int i, int i2) {
        this.show = i;
        this.interval = i2;
    }
}
