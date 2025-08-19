package com.ss.android.ugc.aweme.compliance.api.interfaces;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PendantSettings {

    @SerializedName("activity_id")
    public final String activityId;

    @SerializedName("format")
    public final Integer format;

    @SerializedName("resource_urls")
    public final PendantImages resourceUrls;

    @SerializedName("schema")
    public final String schema;

    public final PendantSettings copy(String str, Integer num, String str2, PendantImages pendantImages) {
        return new PendantSettings(str, num, str2, pendantImages);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PendantSettings)) {
            return false;
        }
        PendantSettings pendantSettings = (PendantSettings) obj;
        return Intrinsics.areEqual(this.activityId, pendantSettings.activityId) && Intrinsics.areEqual(this.format, pendantSettings.format) && Intrinsics.areEqual(this.schema, pendantSettings.schema) && Intrinsics.areEqual(this.resourceUrls, pendantSettings.resourceUrls);
    }

    public int hashCode() {
        String str = this.activityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.format;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.schema;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PendantImages pendantImages = this.resourceUrls;
        return iHashCode3 + (pendantImages != null ? pendantImages.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantSettings(activityId=");
        sb.append(this.activityId);
        sb.append(", format=");
        sb.append(this.format);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", resourceUrls=");
        sb.append(this.resourceUrls);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final Integer getFormat() {
        return this.format;
    }

    public final PendantImages getResourceUrls() {
        return this.resourceUrls;
    }

    public final String getSchema() {
        return this.schema;
    }

    public PendantSettings() {
        this(null, 0, null, null);
    }

    public PendantSettings(String str, Integer num, String str2, PendantImages pendantImages) {
        this.activityId = str;
        this.format = num;
        this.schema = str2;
        this.resourceUrls = pendantImages;
    }
}
