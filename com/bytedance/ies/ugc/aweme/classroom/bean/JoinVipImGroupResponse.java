package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class JoinVipImGroupResponse implements Serializable {

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public final String reason;

    @SerializedName("schema")
    public final String schema;

    public final JoinVipImGroupResponse copy(String str, String str2) {
        return new JoinVipImGroupResponse(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JoinVipImGroupResponse)) {
            return false;
        }
        JoinVipImGroupResponse joinVipImGroupResponse = (JoinVipImGroupResponse) obj;
        return Intrinsics.areEqual(this.schema, joinVipImGroupResponse.schema) && Intrinsics.areEqual(this.reason, joinVipImGroupResponse.reason);
    }

    public int hashCode() {
        String str = this.schema;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.reason;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JoinVipImGroupResponse(schema=");
        sb.append(this.schema);
        sb.append(", reason=");
        sb.append(this.reason);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getSchema() {
        return this.schema;
    }

    public JoinVipImGroupResponse() {
        this("", "");
    }

    public JoinVipImGroupResponse(String str, String str2) {
        this.schema = str;
        this.reason = str2;
    }
}
