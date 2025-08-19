package com.ss.android.ugc.aweme.profile.api;

import X.C19500911Bc;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ProfileTipsResponse extends BaseResponse {

    @SerializedName("push_time")
    public final long a;

    @SerializedName("tips")
    public final List<C19500911Bc> b;

    @SerializedName("exit_log")
    public final String c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileTipsResponse)) {
            return false;
        }
        ProfileTipsResponse profileTipsResponse = (ProfileTipsResponse) obj;
        return this.a == profileTipsResponse.a && Intrinsics.areEqual(this.b, profileTipsResponse.b) && Intrinsics.areEqual(this.c, profileTipsResponse.c);
    }

    public final int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<C19500911Bc> list = this.b;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.c;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileTipsResponse(pushTime=");
        sb.append(this.a);
        sb.append(", tips=");
        sb.append(this.b);
        sb.append(", exitLog=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.c;
    }

    public final long LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final List<C19500911Bc> LJJLIIJ() {
        return this.b;
    }

    public ProfileTipsResponse() {
        this(0L, null, null);
    }

    public ProfileTipsResponse(long j, List<C19500911Bc> list, String str) {
        this.a = j;
        this.b = list;
        this.c = str;
    }
}
