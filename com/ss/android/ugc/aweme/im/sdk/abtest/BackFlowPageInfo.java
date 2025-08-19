package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class BackFlowPageInfo implements Serializable {

    @SerializedName("confirm")
    public final String config;

    @SerializedName("direct_open_schema")
    public final Boolean directOpenSchema;

    @SerializedName("sub_title")
    public final String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("title_url")
    public final String titleUrl;

    public final BackFlowPageInfo copy(String str, String str2, String str3, String str4, Boolean bool) {
        return new BackFlowPageInfo(str, str2, str3, str4, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackFlowPageInfo)) {
            return false;
        }
        BackFlowPageInfo backFlowPageInfo = (BackFlowPageInfo) obj;
        return Intrinsics.areEqual(this.titleUrl, backFlowPageInfo.titleUrl) && Intrinsics.areEqual(this.title, backFlowPageInfo.title) && Intrinsics.areEqual(this.subTitle, backFlowPageInfo.subTitle) && Intrinsics.areEqual(this.config, backFlowPageInfo.config) && Intrinsics.areEqual(this.directOpenSchema, backFlowPageInfo.directOpenSchema);
    }

    public int hashCode() {
        String str = this.titleUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.config;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.directOpenSchema;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackFlowPageInfo(titleUrl=");
        sb.append(this.titleUrl);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", config=");
        sb.append(this.config);
        sb.append(", directOpenSchema=");
        sb.append(this.directOpenSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getConfig() {
        return this.config;
    }

    public final Boolean getDirectOpenSchema() {
        return this.directOpenSchema;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleUrl() {
        return this.titleUrl;
    }

    public BackFlowPageInfo() {
        this(null, null, null, null, null);
    }

    public BackFlowPageInfo(String str, String str2, String str3, String str4, Boolean bool) {
        this.titleUrl = str;
        this.title = str2;
        this.subTitle = str3;
        this.config = str4;
        this.directOpenSchema = bool;
    }
}
