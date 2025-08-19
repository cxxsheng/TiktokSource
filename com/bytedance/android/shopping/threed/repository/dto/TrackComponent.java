package com.bytedance.android.shopping.threed.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TrackComponent extends CommerceBaseResponse {

    @SerializedName("group_id")
    public final String groupId;

    @SerializedName("log_extra")
    public final String logExtra;

    public final TrackComponent copy(String str, String str2) {
        return new TrackComponent(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackComponent)) {
            return false;
        }
        TrackComponent trackComponent = (TrackComponent) obj;
        return Intrinsics.areEqual(this.logExtra, trackComponent.logExtra) && Intrinsics.areEqual(this.groupId, trackComponent.groupId);
    }

    public int hashCode() {
        String str = this.logExtra;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.groupId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrackComponent(logExtra=");
        sb.append(this.logExtra);
        sb.append(", groupId=");
        sb.append(this.groupId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public TrackComponent() {
        this(null, null);
    }

    public TrackComponent(String str, String str2) {
        this.logExtra = str;
        this.groupId = str2;
    }
}
