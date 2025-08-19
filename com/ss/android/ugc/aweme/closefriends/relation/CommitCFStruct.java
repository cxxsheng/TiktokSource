package com.ss.android.ugc.aweme.closefriends.relation;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CommitCFStruct implements Serializable {

    @SerializedName("cf_status")
    public final int cfStatus;

    @SerializedName("close_friend_type")
    public final int closeFriendType;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("uid")
    public final String uid;

    public final CommitCFStruct copy(String str, int i, int i2, int i3) {
        return new CommitCFStruct(str, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommitCFStruct)) {
            return false;
        }
        CommitCFStruct commitCFStruct = (CommitCFStruct) obj;
        return Intrinsics.areEqual(this.uid, commitCFStruct.uid) && this.cfStatus == commitCFStruct.cfStatus && this.closeFriendType == commitCFStruct.closeFriendType && this.statusCode == commitCFStruct.statusCode;
    }

    public int hashCode() {
        String str = this.uid;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.cfStatus) * 31) + this.closeFriendType) * 31) + this.statusCode;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommitCFStruct(uid=");
        sb.append(this.uid);
        sb.append(", cfStatus=");
        sb.append(this.cfStatus);
        sb.append(", closeFriendType=");
        sb.append(this.closeFriendType);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCfStatus() {
        return this.cfStatus;
    }

    public final int getCloseFriendType() {
        return this.closeFriendType;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getUid() {
        return this.uid;
    }

    public CommitCFStruct() {
        this("", 0, 0, 0);
    }

    public CommitCFStruct(String str, int i, int i2, int i3) {
        this.uid = str;
        this.cfStatus = i;
        this.closeFriendType = i2;
        this.statusCode = i3;
    }
}
