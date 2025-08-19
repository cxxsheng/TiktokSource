package com.ss.android.ugc.aweme.journey;

import X.C360101Lg;
import X.C361301Ls;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class JourneyResponse extends BaseResponse {

    @SerializedName("new_user_interest_page")
    public final C361301Ls a;

    @SerializedName("new_user_content_language_page")
    public final C360101Lg b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JourneyResponse)) {
            return false;
        }
        JourneyResponse journeyResponse = (JourneyResponse) obj;
        return Intrinsics.areEqual(this.a, journeyResponse.a) && Intrinsics.areEqual(this.b, journeyResponse.b);
    }

    public final int hashCode() {
        C361301Ls c361301Ls = this.a;
        int iHashCode = (c361301Ls == null ? 0 : c361301Ls.hashCode()) * 31;
        C360101Lg c360101Lg = this.b;
        return iHashCode + (c360101Lg != null ? c360101Lg.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JourneyResponse(new_user_interest_page=");
        sb.append(this.a);
        sb.append(", new_user_content_language_page=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public JourneyResponse(C361301Ls c361301Ls, C360101Lg c360101Lg) {
        this.a = c361301Ls;
        this.b = c360101Lg;
    }
}
