package com.ss.android.ugc.aweme.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class FollowBellPushResp extends BaseResponse {

    @SerializedName("post_push_status")
    public final int a;

    @SerializedName("live_push_status")
    public final int b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FollowBellPushResp) {
            return CheckNpe.checkEqual(((FollowBellPushResp) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b)};
    }

    public final int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        return CheckNpe.toStringFormat("FollowBellPushResp:%s,%s", getObjects());
    }

    public final int LJJLIIIJLJLI() {
        return this.b;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public FollowBellPushResp() {
        this(2, 2);
    }

    public FollowBellPushResp(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
