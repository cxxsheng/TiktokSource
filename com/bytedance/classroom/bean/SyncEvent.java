package com.bytedance.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SyncEvent implements Serializable {

    @SerializedName("event_type")
    public final int eventType;

    @SerializedName("user_login_payload")
    public final UserLoginPayload userLoginPayload;

    public final SyncEvent copy(int i, UserLoginPayload userLoginPayload) {
        return new SyncEvent(i, userLoginPayload);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SyncEvent)) {
            return false;
        }
        SyncEvent syncEvent = (SyncEvent) obj;
        return this.eventType == syncEvent.eventType && Intrinsics.areEqual(this.userLoginPayload, syncEvent.userLoginPayload);
    }

    public int hashCode() {
        int i = this.eventType * 31;
        UserLoginPayload userLoginPayload = this.userLoginPayload;
        return i + (userLoginPayload == null ? 0 : userLoginPayload.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SyncEvent(eventType=");
        sb.append(this.eventType);
        sb.append(", userLoginPayload=");
        sb.append(this.userLoginPayload);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getEventType() {
        return this.eventType;
    }

    public final UserLoginPayload getUserLoginPayload() {
        return this.userLoginPayload;
    }

    public SyncEvent() {
        this(0, null);
    }

    public SyncEvent(int i, UserLoginPayload userLoginPayload) {
        this.eventType = i;
        this.userLoginPayload = userLoginPayload;
    }
}
