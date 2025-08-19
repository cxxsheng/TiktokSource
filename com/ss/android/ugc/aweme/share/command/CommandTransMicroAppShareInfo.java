package com.ss.android.ugc.aweme.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CommandTransMicroAppShareInfo implements Serializable {

    @SerializedName(Constants.APP_ID)
    public final String appId;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("host_id")
    public final String hostId;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("image_url")
    public final String imageUrl;

    @SerializedName("name")
    public final String name;

    @SerializedName("query")
    public final String query;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final CommandTransMicroAppShareInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return new CommandTransMicroAppShareInfo(str, str2, str3, str4, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommandTransMicroAppShareInfo)) {
            return false;
        }
        CommandTransMicroAppShareInfo commandTransMicroAppShareInfo = (CommandTransMicroAppShareInfo) obj;
        return Intrinsics.areEqual(this.hostId, commandTransMicroAppShareInfo.hostId) && Intrinsics.areEqual(this.appId, commandTransMicroAppShareInfo.appId) && Intrinsics.areEqual(this.name, commandTransMicroAppShareInfo.name) && Intrinsics.areEqual(this.query, commandTransMicroAppShareInfo.query) && Intrinsics.areEqual(this.title, commandTransMicroAppShareInfo.title) && Intrinsics.areEqual(this.imageUrl, commandTransMicroAppShareInfo.imageUrl) && Intrinsics.areEqual(this.desc, commandTransMicroAppShareInfo.desc) && Intrinsics.areEqual(this.icon, commandTransMicroAppShareInfo.icon);
    }

    public int hashCode() {
        String str = this.hostId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.appId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.query;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.imageUrl;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.desc;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.icon;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandTransMicroAppShareInfo(hostId=");
        sb.append(this.hostId);
        sb.append(", appId=");
        sb.append(this.appId);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", query=");
        sb.append(this.query);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", imageUrl=");
        sb.append(this.imageUrl);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getHostId() {
        return this.hostId;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getTitle() {
        return this.title;
    }

    public CommandTransMicroAppShareInfo() {
        this(null, null, null, null, null, null, null, null);
    }

    public CommandTransMicroAppShareInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.hostId = str;
        this.appId = str2;
        this.name = str3;
        this.query = str4;
        this.title = str5;
        this.imageUrl = str6;
        this.desc = str7;
        this.icon = str8;
    }
}
