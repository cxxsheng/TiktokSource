package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrMsgModel {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("identifier")
    public final String identifier;

    @SerializedName("monitor_info")
    public String monitor_info;

    @SerializedName("type")
    public final Integer type;

    public final XrMsgModel copy(String str, Integer num, String str2, String str3) {
        return new XrMsgModel(str, num, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XrMsgModel)) {
            return false;
        }
        XrMsgModel xrMsgModel = (XrMsgModel) obj;
        return Intrinsics.areEqual(this.identifier, xrMsgModel.identifier) && Intrinsics.areEqual(this.type, xrMsgModel.type) && Intrinsics.areEqual(this.content, xrMsgModel.content) && Intrinsics.areEqual(this.monitor_info, xrMsgModel.monitor_info);
    }

    public int hashCode() {
        String str = this.identifier;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.type;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.content;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.monitor_info;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrMsgModel(identifier=");
        sb.append(this.identifier);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", monitor_info=");
        sb.append(this.monitor_info);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final String getMonitor_info() {
        return this.monitor_info;
    }

    public final Integer getType() {
        return this.type;
    }

    public XrMsgModel() {
        this(null, Integer.valueOf(XrMsgType.NONE.getValue()), null, null);
    }

    public final void setMonitor_info(String str) {
        this.monitor_info = str;
    }

    public XrMsgModel(String str, Integer num, String str2, String str3) {
        this.identifier = str;
        this.type = num;
        this.content = str2;
        this.monitor_info = str3;
    }
}
