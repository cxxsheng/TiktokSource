package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LifeGovernNotice implements Serializable {

    @SerializedName("punishment_id")
    public final String id;

    @SerializedName("punish_end_time_utc")
    public final String punishEndTime;

    @SerializedName("punish_start_time_utc")
    public final String punishStartTime;

    @SerializedName("violation_detail_schema")
    public final String schema;

    @SerializedName("source")
    public final int source;

    @SerializedName("violation_reason")
    public final String violationReason;

    @SerializedName("violation_time_utc")
    public final String violationTime;

    public final LifeGovernNotice copy(String str, String str2, String str3, String str4, String str5, int i, String str6) {
        return new LifeGovernNotice(str, str2, str3, str4, str5, i, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeGovernNotice)) {
            return false;
        }
        LifeGovernNotice lifeGovernNotice = (LifeGovernNotice) obj;
        return Intrinsics.areEqual(this.violationTime, lifeGovernNotice.violationTime) && Intrinsics.areEqual(this.violationReason, lifeGovernNotice.violationReason) && Intrinsics.areEqual(this.punishStartTime, lifeGovernNotice.punishStartTime) && Intrinsics.areEqual(this.punishEndTime, lifeGovernNotice.punishEndTime) && Intrinsics.areEqual(this.id, lifeGovernNotice.id) && this.source == lifeGovernNotice.source && Intrinsics.areEqual(this.schema, lifeGovernNotice.schema);
    }

    public int hashCode() {
        String str = this.violationTime;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.violationReason;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.punishStartTime;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.punishEndTime;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.id;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.source) * 31;
        String str6 = this.schema;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeGovernNotice(violationTime=");
        sb.append(this.violationTime);
        sb.append(", violationReason=");
        sb.append(this.violationReason);
        sb.append(", punishStartTime=");
        sb.append(this.punishStartTime);
        sb.append(", punishEndTime=");
        sb.append(this.punishEndTime);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getPunishEndTime() {
        return this.punishEndTime;
    }

    public final String getPunishStartTime() {
        return this.punishStartTime;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getSource() {
        return this.source;
    }

    public final String getViolationReason() {
        return this.violationReason;
    }

    public final String getViolationTime() {
        return this.violationTime;
    }

    public LifeGovernNotice() {
        this("", "", "", "", "", -1, null);
    }

    public LifeGovernNotice(String str, String str2, String str3, String str4, String str5, int i, String str6) {
        this.violationTime = str;
        this.violationReason = str2;
        this.punishStartTime = str3;
        this.punishEndTime = str4;
        this.id = str5;
        this.source = i;
        this.schema = str6;
    }
}
