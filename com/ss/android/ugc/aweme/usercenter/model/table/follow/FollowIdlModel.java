package com.ss.android.ugc.aweme.usercenter.model.table.follow;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class FollowIdlModel extends BaseIdlModel {

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("follow_type")
    public int followType;

    @SerializedName("forward_time")
    public long forwardTime;

    @SerializedName("reverse_time")
    public long reverseTime;

    @SerializedName("uid")
    public String uid;

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final int getFollowType() {
        return this.followType;
    }

    public final long getForwardTime() {
        return this.forwardTime;
    }

    public final long getReverseTime() {
        return this.reverseTime;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel
    public String getPrimaryKey() {
        String str = this.uid;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public final void setFollowType(int i) {
        this.followType = i;
    }

    public final void setForwardTime(long j) {
        this.forwardTime = j;
    }

    public final void setReverseTime(long j) {
        this.reverseTime = j;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void copyFrom(FollowIdlModel from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String str = from.uid;
        if (str == null) {
            str = "";
        }
        this.uid = str;
        this.followStatus = from.followStatus;
        this.followType = from.followType;
        this.forwardTime = from.forwardTime;
        this.reverseTime = from.reverseTime;
    }
}
