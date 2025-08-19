package com.ss.android.ugc.aweme.socialrelation.relation.mate.operate;

import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.MateRelationStructData;

/* loaded from: classes33.dex */
public final class AddMateResponse extends OperateMateResponse {

    @SerializedName("follow_status")
    public final Integer followStatus;

    @SerializedName("follower_request_status")
    public final Integer followerRequestStatus;

    @SerializedName("follower_status")
    public final Integer followerStatus;

    @SerializedName("mate_info")
    public final MateRelationStructData mateInfo;

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final Integer getFollowerRequestStatus() {
        return this.followerRequestStatus;
    }

    public final Integer getFollowerStatus() {
        return this.followerStatus;
    }

    public final MateRelationStructData getMateInfo() {
        return this.mateInfo;
    }
}
