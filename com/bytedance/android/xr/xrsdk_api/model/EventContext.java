package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class EventContext {

    @SerializedName("data")
    public Data data;

    @SerializedName("event_type")
    public int event_type;

    @SerializedName("im_user_id")
    public long im_user_id;

    public final EventContext copy(int i, long j, Data data) {
        return new EventContext(i, j, data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventContext)) {
            return false;
        }
        EventContext eventContext = (EventContext) obj;
        return this.event_type == eventContext.event_type && this.im_user_id == eventContext.im_user_id && Intrinsics.areEqual(this.data, eventContext.data);
    }

    public int hashCode() {
        int i = this.event_type * 31;
        long j = this.im_user_id;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        Data data = this.data;
        return i2 + (data == null ? 0 : data.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventContext(event_type=");
        sb.append(this.event_type);
        sb.append(", im_user_id=");
        sb.append(this.im_user_id);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Data getData() {
        return this.data;
    }

    public final int getEvent_type() {
        return this.event_type;
    }

    public final long getIm_user_id() {
        return this.im_user_id;
    }

    public EventContext() {
        this(0, 0L, null);
    }

    public final void setData(Data data) {
        this.data = data;
    }

    public final void setEvent_type(int i) {
        this.event_type = i;
    }

    public final void setIm_user_id(long j) {
        this.im_user_id = j;
    }

    public EventContext(int i, long j, Data data) {
        this.event_type = i;
        this.im_user_id = j;
        this.data = data;
    }
}
