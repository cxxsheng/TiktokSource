package com.ss.android.ugc.aweme.enterprise.shop.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ShopBackgroundInfo implements Serializable {

    @SerializedName("background_list")
    public final ArrayList<BackgroundInfo> backgroundList;

    @SerializedName("background_type")
    public final int backgroundType;

    @SerializedName("event_traking")
    public final String eventParams;

    @SerializedName("source")
    public final int source;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final ShopBackgroundInfo copy(int i, String str, int i2, String str2, String str3, int i3, ArrayList<BackgroundInfo> arrayList) {
        return new ShopBackgroundInfo(i, str, i2, str2, str3, i3, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShopBackgroundInfo)) {
            return false;
        }
        ShopBackgroundInfo shopBackgroundInfo = (ShopBackgroundInfo) obj;
        return this.statusCode == shopBackgroundInfo.statusCode && Intrinsics.areEqual(this.statusMsg, shopBackgroundInfo.statusMsg) && this.source == shopBackgroundInfo.source && Intrinsics.areEqual(this.title, shopBackgroundInfo.title) && Intrinsics.areEqual(this.eventParams, shopBackgroundInfo.eventParams) && this.backgroundType == shopBackgroundInfo.backgroundType && Intrinsics.areEqual(this.backgroundList, shopBackgroundInfo.backgroundList);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.source) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eventParams;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.backgroundType) * 31;
        ArrayList<BackgroundInfo> arrayList = this.backgroundList;
        return iHashCode3 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopBackgroundInfo(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", eventParams=");
        sb.append(this.eventParams);
        sb.append(", backgroundType=");
        sb.append(this.backgroundType);
        sb.append(", backgroundList=");
        sb.append(this.backgroundList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<BackgroundInfo> getBackgroundList() {
        return this.backgroundList;
    }

    public final int getBackgroundType() {
        return this.backgroundType;
    }

    public final String getEventParams() {
        return this.eventParams;
    }

    public final int getSource() {
        return this.source;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final String getTitle() {
        return this.title;
    }

    public ShopBackgroundInfo() {
        this(0, null, 0, null, null, 0, new ArrayList());
    }

    public ShopBackgroundInfo(int i, String str, int i2, String str2, String str3, int i3, ArrayList<BackgroundInfo> arrayList) {
        this.statusCode = i;
        this.statusMsg = str;
        this.source = i2;
        this.title = str2;
        this.eventParams = str3;
        this.backgroundType = i3;
        this.backgroundList = arrayList;
    }
}
