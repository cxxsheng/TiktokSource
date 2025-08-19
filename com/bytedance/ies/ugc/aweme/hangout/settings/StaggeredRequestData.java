package com.bytedance.ies.ugc.aweme.hangout.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes33.dex */
public final class StaggeredRequestData {

    @SerializedName("first_request_count")
    public final int firstReqCnt;

    @SerializedName("loadmore_request_count")
    public final int loadMoreReqCnt;

    @SerializedName("page_size")
    public final int pageSize;

    @SerializedName("prefetch_distance")
    public final int prefetchDistance;

    @SerializedName("refresh_request_count")
    public final int refreshReqCnt;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.firstReqCnt), Integer.valueOf(this.refreshReqCnt), Integer.valueOf(this.loadMoreReqCnt), Integer.valueOf(this.pageSize), Integer.valueOf(this.prefetchDistance)};
    }

    public final StaggeredRequestData copy(int i, int i2, int i3, int i4, int i5) {
        return new StaggeredRequestData(i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StaggeredRequestData) {
            return CheckNpe.checkEqual(((StaggeredRequestData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StaggeredRequestData:%s,%s,%s,%s,%s", getObjects());
    }

    public final int getFirstReqCnt() {
        return this.firstReqCnt;
    }

    public final int getLoadMoreReqCnt() {
        return this.loadMoreReqCnt;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final int getPrefetchDistance() {
        return this.prefetchDistance;
    }

    public final int getRefreshReqCnt() {
        return this.refreshReqCnt;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StaggeredRequestData() {
        int i;
        if (IPadCommonServiceDelegate.INSTANCE.LJII()) {
            i = 12;
        } else {
            i = 6;
        }
        this(i, 12, 12, 12, 6);
    }

    public StaggeredRequestData(int i, int i2, int i3, int i4, int i5) {
        this.firstReqCnt = i;
        this.refreshReqCnt = i2;
        this.loadMoreReqCnt = i3;
        this.pageSize = i4;
        this.prefetchDistance = i5;
    }
}
