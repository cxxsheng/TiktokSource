package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GetAlbumMediaListResponse extends BaseResponse implements Serializable {

    @SerializedName("activity_anchor")
    public final ActivityAnchorInfo activityAnchor;

    @SerializedName("activity_schema")
    public final String activitySchema;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("media_list")
    public final List<MediaInfo> mediaList;

    @SerializedName("offset")
    public final Long offset;

    @SerializedName("privilege")
    public final PrivilegeInfo privilege;

    @SerializedName("report_params")
    public final String reportParams;

    public final GetAlbumMediaListResponse copy(List<MediaInfo> list, boolean z, Long l, PrivilegeInfo privilegeInfo, ActivityAnchorInfo activityAnchorInfo, String str, String str2) {
        return new GetAlbumMediaListResponse(list, z, l, privilegeInfo, activityAnchorInfo, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetAlbumMediaListResponse)) {
            return false;
        }
        GetAlbumMediaListResponse getAlbumMediaListResponse = (GetAlbumMediaListResponse) obj;
        return Intrinsics.areEqual(this.mediaList, getAlbumMediaListResponse.mediaList) && this.hasMore == getAlbumMediaListResponse.hasMore && Intrinsics.areEqual(this.offset, getAlbumMediaListResponse.offset) && Intrinsics.areEqual(this.privilege, getAlbumMediaListResponse.privilege) && Intrinsics.areEqual(this.activityAnchor, getAlbumMediaListResponse.activityAnchor) && Intrinsics.areEqual(this.activitySchema, getAlbumMediaListResponse.activitySchema) && Intrinsics.areEqual(this.reportParams, getAlbumMediaListResponse.reportParams);
    }

    public int hashCode() {
        List<MediaInfo> list = this.mediaList;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + (this.hasMore ? 1231 : 1237)) * 31;
        Long l = this.offset;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        PrivilegeInfo privilegeInfo = this.privilege;
        int iHashCode3 = (iHashCode2 + (privilegeInfo == null ? 0 : privilegeInfo.hashCode())) * 31;
        ActivityAnchorInfo activityAnchorInfo = this.activityAnchor;
        int iHashCode4 = (iHashCode3 + (activityAnchorInfo == null ? 0 : activityAnchorInfo.hashCode())) * 31;
        String str = this.activitySchema;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.reportParams;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetAlbumMediaListResponse(mediaList=");
        sb.append(this.mediaList);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", privilege=");
        sb.append(this.privilege);
        sb.append(", activityAnchor=");
        sb.append(this.activityAnchor);
        sb.append(", activitySchema=");
        sb.append(this.activitySchema);
        sb.append(", reportParams=");
        sb.append(this.reportParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ActivityAnchorInfo getActivityAnchor() {
        return this.activityAnchor;
    }

    public final String getActivitySchema() {
        return this.activitySchema;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<MediaInfo> getMediaList() {
        return this.mediaList;
    }

    public final Long getOffset() {
        return this.offset;
    }

    public final PrivilegeInfo getPrivilege() {
        return this.privilege;
    }

    public final String getReportParams() {
        return this.reportParams;
    }

    public GetAlbumMediaListResponse() {
        this(null, false, null, null, null, null, null);
    }

    public GetAlbumMediaListResponse(List<MediaInfo> list, boolean z, Long l, PrivilegeInfo privilegeInfo, ActivityAnchorInfo activityAnchorInfo, String str, String str2) {
        this.mediaList = list;
        this.hasMore = z;
        this.offset = l;
        this.privilege = privilegeInfo;
        this.activityAnchor = activityAnchorInfo;
        this.activitySchema = str;
        this.reportParams = str2;
    }
}
