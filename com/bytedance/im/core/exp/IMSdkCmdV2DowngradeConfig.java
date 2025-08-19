package com.bytedance.im.core.exp;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class IMSdkCmdV2DowngradeConfig {

    @SerializedName("downgrade_to_v1_type")
    public final int LIZ;

    public static final class Companion {
    }

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IMSdkCmdV2DowngradeConfig) {
            return CheckNpe.checkEqual(((IMSdkCmdV2DowngradeConfig) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMSdkCmdV2DowngradeConfig:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    static {
        new Companion();
    }

    public IMSdkCmdV2DowngradeConfig() {
        this(1);
    }

    public IMSdkCmdV2DowngradeConfig(int i) {
        this.LIZ = i;
    }
}
