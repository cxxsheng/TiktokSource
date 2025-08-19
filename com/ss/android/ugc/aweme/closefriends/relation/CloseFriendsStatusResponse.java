package com.ss.android.ugc.aweme.closefriends.relation;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CloseFriendsStatusResponse extends BaseResponse {

    @SerializedName("cf_status_list")
    public final List<CommitCFStruct> cfStatusList;

    @SerializedName("close_friend_type")
    public final int closeFriendType;

    @SerializedName("follow_request")
    public final int followRequest;

    @SerializedName("sk2_onboard")
    public final Long sk2Onboard;

    @SerializedName("cf_status")
    public final int status;

    public final CloseFriendsStatusResponse copy(int i, int i2, List<CommitCFStruct> list, int i3, Long l) {
        return new CloseFriendsStatusResponse(i, i2, list, i3, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloseFriendsStatusResponse)) {
            return false;
        }
        CloseFriendsStatusResponse closeFriendsStatusResponse = (CloseFriendsStatusResponse) obj;
        return this.status == closeFriendsStatusResponse.status && this.followRequest == closeFriendsStatusResponse.followRequest && Intrinsics.areEqual(this.cfStatusList, closeFriendsStatusResponse.cfStatusList) && this.closeFriendType == closeFriendsStatusResponse.closeFriendType && Intrinsics.areEqual(this.sk2Onboard, closeFriendsStatusResponse.sk2Onboard);
    }

    public int hashCode() {
        int i = ((this.status * 31) + this.followRequest) * 31;
        List<CommitCFStruct> list = this.cfStatusList;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + this.closeFriendType) * 31;
        Long l = this.sk2Onboard;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseFriendsStatusResponse(status=");
        sb.append(this.status);
        sb.append(", followRequest=");
        sb.append(this.followRequest);
        sb.append(", cfStatusList=");
        sb.append(this.cfStatusList);
        sb.append(", closeFriendType=");
        sb.append(this.closeFriendType);
        sb.append(", sk2Onboard=");
        sb.append(this.sk2Onboard);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<CommitCFStruct> getCfStatusList() {
        return this.cfStatusList;
    }

    public final int getCloseFriendType() {
        return this.closeFriendType;
    }

    public final int getFollowRequest() {
        return this.followRequest;
    }

    public final Long getSk2Onboard() {
        return this.sk2Onboard;
    }

    public final int getStatus() {
        return this.status;
    }

    public CloseFriendsStatusResponse() {
        this(0, 0, null, 0, null);
    }

    public CloseFriendsStatusResponse(int i, int i2, List<CommitCFStruct> list, int i3, Long l) {
        this.status = i;
        this.followRequest = i2;
        this.cfStatusList = list;
        this.closeFriendType = i3;
        this.sk2Onboard = l;
    }
}
