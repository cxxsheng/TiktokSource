package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class ImSdkDeleteConversationOptConfig {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("msg_count_limit")
    public final int LIZIZ;

    @SerializedName("delete_page_size")
    public final int LIZJ;

    @SerializedName("interval")
    public final long LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImSdkDeleteConversationOptConfig) {
            return CheckNpe.checkEqual(((ImSdkDeleteConversationOptConfig) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImSdkDeleteConversationOptConfig:%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public ImSdkDeleteConversationOptConfig() {
        this(false, 0, 0, 0L);
    }

    public ImSdkDeleteConversationOptConfig(boolean z, int i, int i2, long j) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
    }
}
