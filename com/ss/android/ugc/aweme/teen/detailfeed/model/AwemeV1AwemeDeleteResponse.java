package com.ss.android.ugc.aweme.teen.detailfeed.model;

import X.C0LS9;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class AwemeV1AwemeDeleteResponse extends BaseResponse implements C0LS9 {

    @SerializedName("log_pb")
    public LogPbBean a;

    @SerializedName("soft_delete_not_allow_reason")
    public String b;
    public JSONObject c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeV1AwemeDeleteResponse)) {
            return false;
        }
        AwemeV1AwemeDeleteResponse awemeV1AwemeDeleteResponse = (AwemeV1AwemeDeleteResponse) obj;
        return Intrinsics.areEqual(this.a, awemeV1AwemeDeleteResponse.a) && Intrinsics.areEqual(this.b, awemeV1AwemeDeleteResponse.b);
    }

    public final int hashCode() {
        LogPbBean logPbBean = this.a;
        int iHashCode = (logPbBean == null ? 0 : logPbBean.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeV1AwemeDeleteResponse(logPb=");
        sb.append(this.a);
        sb.append(", softDeleteNotAllowReason=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JSONObject LJJLIIIJLJLI() {
        return this.c;
    }

    public AwemeV1AwemeDeleteResponse() {
        this(null, null);
    }

    @Override // X.C0LS9
    public final JSONObject getExtraJson() {
        if (LJJLIIIJLJLI() == null) {
            LJJLIIIJLLLLLLLZ(new JSONObject());
        }
        return LJJLIIIJLJLI();
    }

    public final void LJJLIIIJLLLLLLLZ(JSONObject jSONObject) {
        this.c = jSONObject;
    }

    public AwemeV1AwemeDeleteResponse(LogPbBean logPbBean, String str) {
        this.a = logPbBean;
        this.b = str;
    }
}
