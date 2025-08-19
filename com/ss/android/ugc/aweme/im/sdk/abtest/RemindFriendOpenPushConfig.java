package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class RemindFriendOpenPushConfig {

    @SerializedName("last_msg_belong_me")
    public final int lastMsgBelongMe;

    @SerializedName("relation")
    public final int relation;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.relation), Integer.valueOf(this.lastMsgBelongMe)};
    }

    public final RemindFriendOpenPushConfig copy(int i, int i2) {
        return new RemindFriendOpenPushConfig(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RemindFriendOpenPushConfig) {
            return CheckNpe.checkEqual(((RemindFriendOpenPushConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RemindFriendOpenPushConfig:%s,%s", getObjects());
    }

    public final int getLastMsgBelongMe() {
        return this.lastMsgBelongMe;
    }

    public final int getRelation() {
        return this.relation;
    }

    public RemindFriendOpenPushConfig() {
        this(0, 0);
    }

    public RemindFriendOpenPushConfig(int i, int i2) {
        this.relation = i;
        this.lastMsgBelongMe = i2;
    }
}
