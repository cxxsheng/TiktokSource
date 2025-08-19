package com.ss.android.ugc.aweme.usercenter.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class CloseFriendIdlModel extends BaseIdlModel {

    @SerializedName("close_friend_type")
    public int closeFriendType;

    @SerializedName("close_time")
    public long closeTime;

    @SerializedName("rev_close_time")
    public long reverseCloseTime;

    @SerializedName("uid")
    public String uid;

    public final int getCloseFriendType() {
        return this.closeFriendType;
    }

    public final long getCloseTime() {
        return this.closeTime;
    }

    public final long getReverseCloseTime() {
        return this.reverseCloseTime;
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

    public final void setCloseFriendType(int i) {
        this.closeFriendType = i;
    }

    public final void setCloseTime(long j) {
        this.closeTime = j;
    }

    public final void setReverseCloseTime(long j) {
        this.reverseCloseTime = j;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void copyFrom(CloseFriendIdlModel from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.uid = from.uid;
        this.closeFriendType = from.closeFriendType;
        this.closeTime = from.closeTime;
        this.reverseCloseTime = from.reverseCloseTime;
    }
}
