package com.ss.android.ugc.aweme.school.model;

import X.AnonymousClass0335;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.school.report.annotation.RequestType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@RequestType("3")
/* loaded from: classes2.dex */
public final class FeedSchoolResponse extends BaseResponse {

    @SerializedName("data")
    public List<AnonymousClass0335> a;

    @SerializedName("has_more")
    public int b;

    @SerializedName("cursor")
    public long c;

    @SerializedName("log_pb")
    public LogPbBean d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedSchoolResponse)) {
            return false;
        }
        FeedSchoolResponse feedSchoolResponse = (FeedSchoolResponse) obj;
        return Intrinsics.areEqual(this.a, feedSchoolResponse.a) && this.b == feedSchoolResponse.b && this.c == feedSchoolResponse.c && Intrinsics.areEqual(this.d, feedSchoolResponse.d);
    }

    public final int hashCode() {
        List<AnonymousClass0335> list = this.a;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.b) * 31;
        long j = this.c;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        LogPbBean logPbBean = this.d;
        return i + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedSchoolResponse(feedSchoolDataList=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", cursor=");
        sb.append(this.c);
        sb.append(", logPB=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<AnonymousClass0335> LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final long getCursor() {
        return this.c;
    }

    public final int getHasMore() {
        return this.b;
    }

    public final LogPbBean getLogPB() {
        return this.d;
    }

    public FeedSchoolResponse() {
        this(new ArrayList(), 0, 0L, null);
    }

    public final List<Aweme> LJJLIIIJLJLI() {
        List<AnonymousClass0335> list = this.a;
        if (list != null && !list.isEmpty()) {
            List<AnonymousClass0335> list2 = this.a;
            if (list2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (((AnonymousClass0335) obj).LIZ() != null) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Aweme awemeLIZ = ((AnonymousClass0335) it.next()).LIZ();
                    if (awemeLIZ != null) {
                        arrayList2.add(awemeLIZ);
                    }
                }
                return arrayList2;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return new ArrayList();
    }

    public final void setCursor(long j) {
        this.c = j;
    }

    public FeedSchoolResponse(List<AnonymousClass0335> list, int i, long j, LogPbBean logPbBean) {
        this.a = list;
        this.b = i;
        this.c = j;
        this.d = logPbBean;
    }
}
