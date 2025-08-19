package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class KeepAliveRequest {
    public final long call_id;
    public final int camera_off;
    public final int mic_off;
    public final int[] status_list;

    public final KeepAliveRequest copy(long j, int[] status_list, int i, int i2) {
        Intrinsics.checkNotNullParameter(status_list, "status_list");
        return new KeepAliveRequest(j, status_list, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeepAliveRequest)) {
            return false;
        }
        KeepAliveRequest keepAliveRequest = (KeepAliveRequest) obj;
        return this.call_id == keepAliveRequest.call_id && Intrinsics.areEqual(this.status_list, keepAliveRequest.status_list) && this.camera_off == keepAliveRequest.camera_off && this.mic_off == keepAliveRequest.mic_off;
    }

    public int hashCode() {
        long j = this.call_id;
        return (((((((int) (j ^ (j >>> 32))) * 31) + Arrays.hashCode(this.status_list)) * 31) + this.camera_off) * 31) + this.mic_off;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeepAliveRequest(call_id=");
        sb.append(this.call_id);
        sb.append(", status_list=");
        sb.append(Arrays.toString(this.status_list));
        sb.append(", camera_off=");
        sb.append(this.camera_off);
        sb.append(", mic_off=");
        sb.append(this.mic_off);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCall_id() {
        return this.call_id;
    }

    public final int getCamera_off() {
        return this.camera_off;
    }

    public final int getMic_off() {
        return this.mic_off;
    }

    public final int[] getStatus_list() {
        return this.status_list;
    }

    public KeepAliveRequest(long j, int[] status_list, int i, int i2) {
        Intrinsics.checkNotNullParameter(status_list, "status_list");
        this.call_id = j;
        this.status_list = status_list;
        this.camera_off = i;
        this.mic_off = i2;
    }
}
