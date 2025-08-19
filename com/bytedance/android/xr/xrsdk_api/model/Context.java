package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class Context {

    @SerializedName("data")
    public PushData data;

    @SerializedName("event_type")
    public int event_type;

    @SerializedName("im_user_id")
    public long im_user_id;

    @SerializedName("toast_body")
    public ToastBody toast_body;

    public final Context copy(int i, long j, PushData pushData, ToastBody toastBody) {
        return new Context(i, j, pushData, toastBody);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Context)) {
            return false;
        }
        Context context = (Context) obj;
        return this.event_type == context.event_type && this.im_user_id == context.im_user_id && Intrinsics.areEqual(this.data, context.data) && Intrinsics.areEqual(this.toast_body, context.toast_body);
    }

    public int hashCode() {
        int i = this.event_type * 31;
        long j = this.im_user_id;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        PushData pushData = this.data;
        int iHashCode = (i2 + (pushData == null ? 0 : pushData.hashCode())) * 31;
        ToastBody toastBody = this.toast_body;
        return iHashCode + (toastBody != null ? toastBody.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Context(event_type=");
        sb.append(this.event_type);
        sb.append(", im_user_id=");
        sb.append(this.im_user_id);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", toast_body=");
        sb.append(this.toast_body);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PushData getData() {
        return this.data;
    }

    public final int getEvent_type() {
        return this.event_type;
    }

    public final long getIm_user_id() {
        return this.im_user_id;
    }

    public final ToastBody getToast_body() {
        return this.toast_body;
    }

    public Context() {
        this(0, 0L, null, null);
    }

    public final void setData(PushData pushData) {
        this.data = pushData;
    }

    public final void setEvent_type(int i) {
        this.event_type = i;
    }

    public final void setIm_user_id(long j) {
        this.im_user_id = j;
    }

    public final void setToast_body(ToastBody toastBody) {
        this.toast_body = toastBody;
    }

    public Context(int i, long j, PushData pushData, ToastBody toastBody) {
        this.event_type = i;
        this.im_user_id = j;
        this.data = pushData;
        this.toast_body = toastBody;
    }
}
