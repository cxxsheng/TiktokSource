package com.ss.android.ugc.aweme.im.sdk.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class StrangerMessageSettingResponse extends BaseResponse {

    @SerializedName("open")
    public final int a;

    @SerializedName("protect_days")
    public final int b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StrangerMessageSettingResponse) {
            return CheckNpe.checkEqual(((StrangerMessageSettingResponse) obj).getObjects(), getObjects());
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
        return CheckNpe.toStringFormat("StrangerMessageSettingResponse:%s,%s", getObjects());
    }

    public StrangerMessageSettingResponse() {
        this(1, 0);
    }

    public StrangerMessageSettingResponse(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
