package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MoreRelatedInfo implements Serializable {

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("joint_tag")
    public String tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final MoreRelatedInfo copy(UrlModel urlModel, String str, String str2, String str3) {
        return new MoreRelatedInfo(urlModel, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MoreRelatedInfo)) {
            return false;
        }
        MoreRelatedInfo moreRelatedInfo = (MoreRelatedInfo) obj;
        return Intrinsics.areEqual(this.icon, moreRelatedInfo.icon) && Intrinsics.areEqual(this.title, moreRelatedInfo.title) && Intrinsics.areEqual(this.tag, moreRelatedInfo.tag) && Intrinsics.areEqual(this.schema, moreRelatedInfo.schema);
    }

    public int hashCode() {
        UrlModel urlModel = this.icon;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tag;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schema;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MoreRelatedInfo(icon=");
        sb.append(this.icon);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public MoreRelatedInfo() {
        this(null, null, null, null);
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public MoreRelatedInfo(UrlModel urlModel, String str, String str2, String str3) {
        this.icon = urlModel;
        this.title = str;
        this.tag = str2;
        this.schema = str3;
    }
}
