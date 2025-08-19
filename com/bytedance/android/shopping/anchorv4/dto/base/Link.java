package com.bytedance.android.shopping.anchorv4.dto.base;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Link implements Serializable {

    @SerializedName("action")
    public final Integer action;

    @SerializedName("action_event_id")
    public final String actionEventId;

    @SerializedName("link_url")
    public final String linkUrl;

    public final Link copy(Integer num, String str, String str2) {
        return new Link(num, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Link)) {
            return false;
        }
        Link link = (Link) obj;
        return Intrinsics.areEqual(this.action, link.action) && Intrinsics.areEqual(this.linkUrl, link.linkUrl) && Intrinsics.areEqual(this.actionEventId, link.actionEventId);
    }

    public int hashCode() {
        Integer num = this.action;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.linkUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.actionEventId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Link(action=");
        sb.append(this.action);
        sb.append(", linkUrl=");
        sb.append(this.linkUrl);
        sb.append(", actionEventId=");
        sb.append(this.actionEventId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAction() {
        return this.action;
    }

    public final String getActionEventId() {
        return this.actionEventId;
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public Link() {
        this(null, null, null);
    }

    public Link(Integer num, String str, String str2) {
        this.action = num;
        this.linkUrl = str;
        this.actionEventId = str2;
    }
}
