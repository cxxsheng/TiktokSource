package com.ss.android.ugc.aweme.visionsearch.model.data;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class PageModel implements Serializable {
    public final String awemeId;
    public final Integer cursor;
    public final boolean hasMore;
    public String pageFrom;
    public final double playTime;
    public String queryId;
    public List<Room> searchDataList;
    public String searchId;
    public final String sessionId;

    public final PageModel copy(List<Room> list, String str, String sessionId, String awemeId, Integer num, double d, boolean z, String searchId, String str2) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        return new PageModel(list, str, sessionId, awemeId, num, d, z, searchId, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageModel)) {
            return false;
        }
        PageModel pageModel = (PageModel) obj;
        return Intrinsics.areEqual(this.searchDataList, pageModel.searchDataList) && Intrinsics.areEqual(this.queryId, pageModel.queryId) && Intrinsics.areEqual(this.sessionId, pageModel.sessionId) && Intrinsics.areEqual(this.awemeId, pageModel.awemeId) && Intrinsics.areEqual(this.cursor, pageModel.cursor) && Double.compare(this.playTime, pageModel.playTime) == 0 && this.hasMore == pageModel.hasMore && Intrinsics.areEqual(this.searchId, pageModel.searchId) && Intrinsics.areEqual(this.pageFrom, pageModel.pageFrom);
    }

    public int hashCode() {
        List<Room> list = this.searchDataList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.queryId;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.sessionId.hashCode()) * 31) + this.awemeId.hashCode()) * 31;
        Integer num = this.cursor;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.playTime);
        int iHashCode4 = (((((iHashCode3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + (this.hasMore ? 1231 : 1237)) * 31) + this.searchId.hashCode()) * 31;
        String str2 = this.pageFrom;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageModel(searchDataList=");
        sb.append(this.searchDataList);
        sb.append(", queryId=");
        sb.append(this.queryId);
        sb.append(", sessionId=");
        sb.append(this.sessionId);
        sb.append(", awemeId=");
        sb.append(this.awemeId);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", playTime=");
        sb.append(this.playTime);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", searchId=");
        sb.append(this.searchId);
        sb.append(", pageFrom=");
        sb.append(this.pageFrom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final Integer getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getPageFrom() {
        return this.pageFrom;
    }

    public final double getPlayTime() {
        return this.playTime;
    }

    public final String getQueryId() {
        return this.queryId;
    }

    public final List<Room> getSearchDataList() {
        return this.searchDataList;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final void setPageFrom(String str) {
        this.pageFrom = str;
    }

    public final void setQueryId(String str) {
        this.queryId = str;
    }

    public final void setSearchDataList(List<Room> list) {
        this.searchDataList = list;
    }

    public final void setSearchId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchId = str;
    }

    public PageModel(List<Room> list, String str, String sessionId, String awemeId, Integer num, double d, boolean z, String searchId, String str2) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        this.searchDataList = list;
        this.queryId = str;
        this.sessionId = sessionId;
        this.awemeId = awemeId;
        this.cursor = num;
        this.playTime = d;
        this.hasMore = z;
        this.searchId = searchId;
        this.pageFrom = str2;
    }
}
