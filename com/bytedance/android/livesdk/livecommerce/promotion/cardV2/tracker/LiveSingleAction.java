package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.tracker;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class LiveSingleAction implements Serializable {

    @SerializedName("action_name")
    public final String actionName;

    @SerializedName("error")
    public final String error;

    @SerializedName("info")
    public final Map<String, Object> info;

    @SerializedName("request_id")
    public final String requestId;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("success")
    public final boolean success;

    public final LiveSingleAction copy(String actionName, Map<String, ? extends Object> map, boolean z, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        return new LiveSingleAction(actionName, map, z, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveSingleAction)) {
            return false;
        }
        LiveSingleAction liveSingleAction = (LiveSingleAction) obj;
        return Intrinsics.areEqual(this.actionName, liveSingleAction.actionName) && Intrinsics.areEqual(this.info, liveSingleAction.info) && this.success == liveSingleAction.success && Intrinsics.areEqual(this.error, liveSingleAction.error) && Intrinsics.areEqual(this.requestId, liveSingleAction.requestId) && Intrinsics.areEqual(this.schema, liveSingleAction.schema);
    }

    public int hashCode() {
        int iHashCode = this.actionName.hashCode() * 31;
        Map<String, Object> map = this.info;
        int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + (this.success ? 1231 : 1237)) * 31;
        String str = this.error;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.requestId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schema;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSingleAction(actionName=");
        sb.append(this.actionName);
        sb.append(", info=");
        sb.append(this.info);
        sb.append(", success=");
        sb.append(this.success);
        sb.append(", error=");
        sb.append(this.error);
        sb.append(", requestId=");
        sb.append(this.requestId);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActionName() {
        return this.actionName;
    }

    public final String getError() {
        return this.error;
    }

    public final Map<String, Object> getInfo() {
        return this.info;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public LiveSingleAction(String actionName, Map<String, ? extends Object> map, boolean z, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        this.actionName = actionName;
        this.info = map;
        this.success = z;
        this.error = str;
        this.requestId = str2;
        this.schema = str3;
    }
}
