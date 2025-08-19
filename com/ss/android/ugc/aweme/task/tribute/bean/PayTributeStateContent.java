package com.ss.android.ugc.aweme.task.tribute.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PayTributeStateContent {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("icon_url")
    public final String iconUrl;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("state")
    public final String state;

    @SerializedName("state_desc")
    public final String stateDesc;

    public final PayTributeStateContent copy(String str, String str2, String str3, String str4, String str5) {
        return new PayTributeStateContent(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayTributeStateContent)) {
            return false;
        }
        PayTributeStateContent payTributeStateContent = (PayTributeStateContent) obj;
        return Intrinsics.areEqual(this.state, payTributeStateContent.state) && Intrinsics.areEqual(this.stateDesc, payTributeStateContent.stateDesc) && Intrinsics.areEqual(this.schema, payTributeStateContent.schema) && Intrinsics.areEqual(this.iconUrl, payTributeStateContent.iconUrl) && Intrinsics.areEqual(this.extra, payTributeStateContent.extra);
    }

    public int hashCode() {
        String str = this.state;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.stateDesc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schema;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.iconUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.extra;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PayTributeStateContent(state=");
        sb.append(this.state);
        sb.append(", stateDesc=");
        sb.append(this.stateDesc);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getState() {
        return this.state;
    }

    public final String getStateDesc() {
        return this.stateDesc;
    }

    public PayTributeStateContent() {
        this(null, null, null, null, null);
    }

    public PayTributeStateContent(String str, String str2, String str3, String str4, String str5) {
        this.state = str;
        this.stateDesc = str2;
        this.schema = str3;
        this.iconUrl = str4;
        this.extra = str5;
    }
}
