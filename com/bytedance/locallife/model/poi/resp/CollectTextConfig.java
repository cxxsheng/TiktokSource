package com.bytedance.locallife.model.poi.resp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CollectTextConfig implements Serializable {

    @SerializedName("after_collect_text")
    public final String after;

    @SerializedName("guide_text")
    public final String afterGuide;

    @SerializedName("before_collect_text")
    public final String before;

    @SerializedName("guide_component_title")
    public final String guideComponentTitle;

    @SerializedName("guide_schema")
    public final String schema;

    public final CollectTextConfig copy(String str, String str2, String str3, String str4, String str5) {
        return new CollectTextConfig(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectTextConfig)) {
            return false;
        }
        CollectTextConfig collectTextConfig = (CollectTextConfig) obj;
        return Intrinsics.areEqual(this.before, collectTextConfig.before) && Intrinsics.areEqual(this.after, collectTextConfig.after) && Intrinsics.areEqual(this.afterGuide, collectTextConfig.afterGuide) && Intrinsics.areEqual(this.guideComponentTitle, collectTextConfig.guideComponentTitle) && Intrinsics.areEqual(this.schema, collectTextConfig.schema);
    }

    public int hashCode() {
        String str = this.before;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.after;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.afterGuide;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.guideComponentTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.schema;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectTextConfig(before=");
        sb.append(this.before);
        sb.append(", after=");
        sb.append(this.after);
        sb.append(", afterGuide=");
        sb.append(this.afterGuide);
        sb.append(", guideComponentTitle=");
        sb.append(this.guideComponentTitle);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAfter() {
        return this.after;
    }

    public final String getAfterGuide() {
        return this.afterGuide;
    }

    public final String getBefore() {
        return this.before;
    }

    public final String getGuideComponentTitle() {
        return this.guideComponentTitle;
    }

    public final String getSchema() {
        return this.schema;
    }

    public CollectTextConfig() {
        this(null, null, null, null, null);
    }

    public CollectTextConfig(String str, String str2, String str3, String str4, String str5) {
        this.before = str;
        this.after = str2;
        this.afterGuide = str3;
        this.guideComponentTitle = str4;
        this.schema = str5;
    }
}
