package com.ss.android.ugc.aweme.usercenter.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class FriendIdlModel extends BaseIdlModel {

    @SerializedName("affinity_idx")
    public int affinityIndex;

    @SerializedName("close_time")
    public long closeTime;

    @SerializedName("is_cf")
    public int isCloseFriend;

    @SerializedName("rev_close_time")
    public long revCloseTime;

    @SerializedName("create_time_idx")
    public int timeIndex;

    @SerializedName("uid")
    public String uid;

    public final int getAffinityIndex() {
        return this.affinityIndex;
    }

    public final long getCloseTime() {
        return this.closeTime;
    }

    public final long getRevCloseTime() {
        return this.revCloseTime;
    }

    public final int getTimeIndex() {
        return this.timeIndex;
    }

    public final String getUid() {
        return this.uid;
    }

    public final int isCloseFriend() {
        return this.isCloseFriend;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel
    public String getPrimaryKey() {
        String str = this.uid;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void setAffinityIndex(int i) {
        this.affinityIndex = i;
    }

    public final void setCloseFriend(int i) {
        this.isCloseFriend = i;
    }

    public final void setCloseTime(long j) {
        this.closeTime = j;
    }

    public final void setRevCloseTime(long j) {
        this.revCloseTime = j;
    }

    public final void setTimeIndex(int i) {
        this.timeIndex = i;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void copyFrom(FriendIdlModel from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String str = from.uid;
        if (str == null) {
            str = "";
        }
        this.uid = str;
        this.timeIndex = from.timeIndex;
        this.affinityIndex = from.affinityIndex;
        this.isCloseFriend = from.isCloseFriend;
        this.closeTime = from.closeTime;
        this.revCloseTime = from.revCloseTime;
    }
}
