package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes36.dex */
public final class SendMsgZTAuthCacheConfig {

    @SerializedName("control_group")
    public final boolean LIZ;

    @SerializedName("test_group")
    public final boolean LIZIZ;

    @SerializedName("init_delay")
    public final long LIZJ;

    @SerializedName("expire")
    public final long LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SendMsgZTAuthCacheConfig) {
            return CheckNpe.checkEqual(((SendMsgZTAuthCacheConfig) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SendMsgZTAuthCacheConfig:%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public SendMsgZTAuthCacheConfig() {
        this(false, false, Long.MAX_VALUE, Long.MIN_VALUE);
    }

    public SendMsgZTAuthCacheConfig(boolean z, boolean z2, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
