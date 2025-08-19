package com.bytedance.android.xr.xrsdk_api.model;

import X.C283650AxM;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MultiObserveRequest {
    public static final C283650AxM Companion = new Object() { // from class: X.0AxM
    };

    @SerializedName("observe")
    public final int observe;

    @SerializedName("room_ids")
    public final List<Long> roomIds;

    public final MultiObserveRequest copy(int i, List<Long> list) {
        return new MultiObserveRequest(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiObserveRequest)) {
            return false;
        }
        MultiObserveRequest multiObserveRequest = (MultiObserveRequest) obj;
        return this.observe == multiObserveRequest.observe && Intrinsics.areEqual(this.roomIds, multiObserveRequest.roomIds);
    }

    public int hashCode() {
        int i = this.observe * 31;
        List<Long> list = this.roomIds;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiObserveRequest(observe=");
        sb.append(this.observe);
        sb.append(", roomIds=");
        sb.append(this.roomIds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getObserve() {
        return this.observe;
    }

    public final List<Long> getRoomIds() {
        return this.roomIds;
    }

    public MultiObserveRequest(int i, List<Long> list) {
        this.observe = i;
        this.roomIds = list;
    }
}
