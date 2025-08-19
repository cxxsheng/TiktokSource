package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class UGCLoraTimeConsuming {

    @SerializedName("image")
    public final long imageConsuming;

    @SerializedName("livephoto")
    public final long livePhotoConsuming;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.imageConsuming), Long.valueOf(this.livePhotoConsuming)};
    }

    public final UGCLoraTimeConsuming copy(long j, long j2) {
        return new UGCLoraTimeConsuming(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UGCLoraTimeConsuming) {
            return CheckNpe.checkEqual(((UGCLoraTimeConsuming) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UGCLoraTimeConsuming:%s,%s", getObjects());
    }

    public final long getImageConsuming() {
        return this.imageConsuming;
    }

    public final long getLivePhotoConsuming() {
        return this.livePhotoConsuming;
    }

    public UGCLoraTimeConsuming() {
        this(24000L, 45000L);
    }

    public UGCLoraTimeConsuming(long j, long j2) {
        this.imageConsuming = j;
        this.livePhotoConsuming = j2;
    }
}
