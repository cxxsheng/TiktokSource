package com.bytedance.classroom.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class UserLoginPayload implements Serializable {

    @SerializedName("device_id")
    public final long deviceId;

    @SerializedName("ep_user_id")
    public final long epUserId;

    @SerializedName("user_id")
    public final long userId;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.userId), Long.valueOf(this.epUserId), Long.valueOf(this.deviceId)};
    }

    public final UserLoginPayload copy(long j, long j2, long j3) {
        return new UserLoginPayload(j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserLoginPayload) {
            return CheckNpe.checkEqual(((UserLoginPayload) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UserLoginPayload:%s,%s,%s", getObjects());
    }

    public final long getDeviceId() {
        return this.deviceId;
    }

    public final long getEpUserId() {
        return this.epUserId;
    }

    public final long getUserId() {
        return this.userId;
    }

    public UserLoginPayload() {
        this(0L, 0L, 0L);
    }

    public UserLoginPayload(long j, long j2, long j3) {
        this.userId = j;
        this.epUserId = j2;
        this.deviceId = j3;
    }
}
