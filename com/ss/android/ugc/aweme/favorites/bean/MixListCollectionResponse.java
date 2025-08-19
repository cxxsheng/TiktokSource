package com.ss.android.ugc.aweme.favorites.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MixListCollectionResponse extends BaseResponse {

    @SerializedName("mix_infos")
    public final List<MixStruct> a;

    @SerializedName("cursor")
    public final long b;

    @SerializedName("has_more")
    public final int c;

    @SerializedName("log_pb")
    public final LogPbBean d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MixListCollectionResponse)) {
            return false;
        }
        MixListCollectionResponse mixListCollectionResponse = (MixListCollectionResponse) obj;
        return Intrinsics.areEqual(this.a, mixListCollectionResponse.a) && this.b == mixListCollectionResponse.b && this.c == mixListCollectionResponse.c && Intrinsics.areEqual(this.d, mixListCollectionResponse.d);
    }

    public final int hashCode() {
        List<MixStruct> list = this.a;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.b;
        int i = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.c) * 31;
        LogPbBean logPbBean = this.d;
        return i + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MixListCollectionResponse(mixInfos=");
        sb.append(this.a);
        sb.append(", cursor=");
        sb.append(this.b);
        sb.append(", hasMore=");
        sb.append(this.c);
        sb.append(", logPb=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<MixStruct> LJJLIIIJLJLI() {
        return this.a;
    }

    public final long getCursor() {
        return this.b;
    }

    public final int getHasMore() {
        return this.c;
    }

    public final LogPbBean getLogPb() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MixListCollectionResponse(List<? extends MixStruct> list, long j, int i, LogPbBean logPbBean) {
        this.a = list;
        this.b = j;
        this.c = i;
        this.d = logPbBean;
    }
}
