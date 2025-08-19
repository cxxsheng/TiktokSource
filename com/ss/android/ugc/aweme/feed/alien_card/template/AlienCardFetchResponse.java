package com.ss.android.ugc.aweme.feed.alien_card.template;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AlienCardFetchResponse extends BaseResponse {

    @SerializedName("aweme_list")
    public List<? extends Aweme> a;

    @SerializedName("business_extra")
    public final String b;

    @SerializedName("business_id")
    public final String c;

    @SerializedName("log_pb")
    public final LogPbBean d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlienCardFetchResponse)) {
            return false;
        }
        AlienCardFetchResponse alienCardFetchResponse = (AlienCardFetchResponse) obj;
        return Intrinsics.areEqual(this.a, alienCardFetchResponse.a) && Intrinsics.areEqual(this.b, alienCardFetchResponse.b) && Intrinsics.areEqual(this.c, alienCardFetchResponse.c) && Intrinsics.areEqual(this.d, alienCardFetchResponse.d);
    }

    public final int hashCode() {
        List<? extends Aweme> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LogPbBean logPbBean = this.d;
        return iHashCode3 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlienCardFetchResponse(awemeList=");
        sb.append(this.a);
        sb.append(", businessExtra=");
        sb.append(this.b);
        sb.append(", businessId=");
        sb.append(this.c);
        sb.append(", logPb=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.c;
    }

    public final List<Aweme> getAwemeList() {
        return this.a;
    }

    public final String getBusinessExtra() {
        return this.b;
    }

    public final LogPbBean getLogPb() {
        return this.d;
    }

    public AlienCardFetchResponse() {
        this(null, null, null, null);
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.a = list;
    }

    public AlienCardFetchResponse(List<? extends Aweme> list, String str, String str2, LogPbBean logPbBean) {
        this.a = list;
        this.b = str;
        this.c = str2;
        this.d = logPbBean;
    }
}
