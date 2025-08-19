package com.ss.android.ugc.aweme.challenge.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BiColAwemeListResponse extends BaseResponse {

    @SerializedName("cursor")
    public final int a;

    @SerializedName("has_more")
    public final boolean b;

    @SerializedName("rid")
    public final String c;

    @SerializedName("aweme_list")
    public final List<Aweme> d;

    @SerializedName("log_pb")
    public final LogPbBean e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BiColAwemeListResponse)) {
            return false;
        }
        BiColAwemeListResponse biColAwemeListResponse = (BiColAwemeListResponse) obj;
        return this.a == biColAwemeListResponse.a && this.b == biColAwemeListResponse.b && Intrinsics.areEqual(this.c, biColAwemeListResponse.c) && Intrinsics.areEqual(this.d, biColAwemeListResponse.d) && Intrinsics.areEqual(this.e, biColAwemeListResponse.e);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + (this.b ? 1231 : 1237)) * 31;
        String str = this.c;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<Aweme> list = this.d;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        LogPbBean logPbBean = this.e;
        return iHashCode2 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BiColAwemeListResponse(cursor=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", rid=");
        sb.append(this.c);
        sb.append(", awemeList=");
        sb.append(this.d);
        sb.append(", logPb=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public BiColAwemeListResponse() {
        this(0, false, "", new ArrayList(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BiColAwemeListResponse(int i, boolean z, String str, List<? extends Aweme> list, LogPbBean logPbBean) {
        this.a = i;
        this.b = z;
        this.c = str;
        this.d = list;
        this.e = logPbBean;
    }
}
