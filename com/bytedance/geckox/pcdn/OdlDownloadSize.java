package com.bytedance.geckox.pcdn;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class OdlDownloadSize {

    @SerializedName("cdn_size")
    public final long cdnSize;

    @SerializedName("p2p_size")
    public final long p2pSize;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.p2pSize), Long.valueOf(this.cdnSize)};
    }

    public final OdlDownloadSize copy(long j, long j2) {
        return new OdlDownloadSize(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OdlDownloadSize) {
            return CheckNpe.checkEqual(((OdlDownloadSize) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OdlDownloadSize:%s,%s", getObjects());
    }

    public final long getCdnSize() {
        return this.cdnSize;
    }

    public final long getP2pSize() {
        return this.p2pSize;
    }

    public OdlDownloadSize(long j, long j2) {
        this.p2pSize = j;
        this.cdnSize = j2;
    }
}
