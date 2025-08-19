package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes23.dex */
public final class IMFollowWsPayload implements Serializable {

    @SerializedName("action")
    public final int action;

    @SerializedName("from_user_id")
    public final long fromUserId;

    @SerializedName("to_user_id")
    public final long toUserId;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.action), Long.valueOf(this.fromUserId), Long.valueOf(this.toUserId)};
    }

    public final IMFollowWsPayload copy(int i, long j, long j2) {
        return new IMFollowWsPayload(i, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IMFollowWsPayload) {
            return CheckNpe.checkEqual(((IMFollowWsPayload) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("IMFollowWsPayload:%s,%s,%s", LIZ());
    }

    public final int getAction() {
        return this.action;
    }

    public final long getFromUserId() {
        return this.fromUserId;
    }

    public final long getToUserId() {
        return this.toUserId;
    }

    public IMFollowWsPayload() {
        this(0, 0L, 0L);
    }

    public IMFollowWsPayload(int i, long j, long j2) {
        this.action = i;
        this.fromUserId = j;
        this.toUserId = j2;
    }
}
