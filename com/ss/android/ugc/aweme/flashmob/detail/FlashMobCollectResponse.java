package com.ss.android.ugc.aweme.flashmob.detail;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes22.dex */
public final class FlashMobCollectResponse extends BaseResponse {

    @SerializedName("collect_status")
    public int collectStatus;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.collectStatus)};
    }

    public final FlashMobCollectResponse copy(int i) {
        return new FlashMobCollectResponse(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FlashMobCollectResponse) {
            return CheckNpe.checkEqual(((FlashMobCollectResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        return CheckNpe.toStringFormat("FlashMobCollectResponse:%s", getObjects());
    }

    public final int getCollectStatus() {
        return this.collectStatus;
    }

    public FlashMobCollectResponse() {
        this(FlashMobCollectStatus.DEFAULT.getStatus());
    }

    public final void setCollectStatus(int i) {
        this.collectStatus = i;
    }

    public FlashMobCollectResponse(int i) {
        this.collectStatus = i;
    }
}
