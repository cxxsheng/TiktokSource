package com.bytedance.im.core.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class IMSdkCmdV2ArchOpConfig {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("cmd_message_chain_v2_index_integrity_suffix")
    public final String LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IMSdkCmdV2ArchOpConfig) {
            return CheckNpe.checkEqual(((IMSdkCmdV2ArchOpConfig) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMSdkCmdV2ArchOpConfig:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public IMSdkCmdV2ArchOpConfig() {
        this(false, ProfileManager.VERSION);
    }

    public IMSdkCmdV2ArchOpConfig(boolean z, String cmdMessageChainV2IndexIntegritySuffix) {
        Intrinsics.checkNotNullParameter(cmdMessageChainV2IndexIntegritySuffix, "cmdMessageChainV2IndexIntegritySuffix");
        this.LIZ = z;
        this.LIZIZ = cmdMessageChainV2IndexIntegritySuffix;
    }
}
