package com.ss.android.ugc.aweme.school.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class GetSettingResponse extends BaseResponse {

    @SerializedName("data")
    public final int a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GetSettingResponse) {
            return CheckNpe.checkEqual(((GetSettingResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.a)};
    }

    public final int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        return CheckNpe.toStringFormat("GetSettingResponse:%s", getObjects());
    }

    public final int LJJLIIIJLJLI() {
        return this.a;
    }

    public GetSettingResponse(int i) {
        this.a = i;
    }
}
