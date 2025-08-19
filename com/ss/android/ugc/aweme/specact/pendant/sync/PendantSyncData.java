package com.ss.android.ugc.aweme.specact.pendant.sync;

import X.C1150020fvJ;
import X.C1150030fvK;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.ActivityType;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes19.dex */
public final class PendantSyncData {
    public static final C1150020fvJ Companion = new Object() { // from class: X.0fvJ
    };
    public static long lastPushTime;

    @SerializedName("data_type")
    public int dataType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C1150030fvK extra;

    @SerializedName("msg_id")
    public String msgId;

    @SerializedName("not_pullback")
    public boolean notPullBack;

    @SerializedName("online_version")
    public Long onlineVersion;

    @SerializedName("resource_id")
    public long resourceId;

    @SerializedName("server_push_time")
    public Long serverPushTime;

    @SerializedName("resource_type")
    public Integer resourceType = 6;

    @SerializedName("activity_type")
    public int activityType = ActivityType.NORMAL.getType();

    public final int getActivityType() {
        return this.activityType;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public final C1150030fvK getExtra() {
        return this.extra;
    }

    public final String getMsgId() {
        return this.msgId;
    }

    public final boolean getNotPullBack() {
        return this.notPullBack;
    }

    public final Long getOnlineVersion() {
        return this.onlineVersion;
    }

    public final long getResourceId() {
        return this.resourceId;
    }

    public final Integer getResourceType() {
        return this.resourceType;
    }

    public final Long getServerPushTime() {
        return this.serverPushTime;
    }

    public final boolean isFeedPendant() {
        Integer num = this.resourceType;
        if (num != null && num.intValue() == 6) {
            return true;
        }
        return false;
    }

    public final boolean needSyncSettings() {
        if (isFeedPendant() && this.dataType == 1) {
            return true;
        }
        return false;
    }

    public final boolean needToClear() {
        if (this.dataType == 3 && isFeedPendant()) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resourceType = ");
        sb.append(this.resourceType);
        sb.append(", resourceId = ");
        sb.append(this.resourceId);
        sb.append(", dataType = ");
        sb.append(this.dataType);
        sb.append(", activityType = ");
        sb.append(this.activityType);
        sb.append(", onlineVersion = ");
        sb.append(this.onlineVersion);
        sb.append(", serverPushTime = ");
        sb.append(this.serverPushTime);
        sb.append(", extra = ");
        sb.append(this.extra);
        return StringBuilderCache.release(sb);
    }

    public final void setActivityType(int i) {
        this.activityType = i;
    }

    public final void setDataType(int i) {
        this.dataType = i;
    }

    public final void setExtra(C1150030fvK c1150030fvK) {
        this.extra = c1150030fvK;
    }

    public final void setMsgId(String str) {
        this.msgId = str;
    }

    public final void setNotPullBack(boolean z) {
        this.notPullBack = z;
    }

    public final void setOnlineVersion(Long l) {
        this.onlineVersion = l;
    }

    public final void setResourceId(long j) {
        this.resourceId = j;
    }

    public final void setResourceType(Integer num) {
        this.resourceType = num;
    }

    public final void setServerPushTime(Long l) {
        this.serverPushTime = l;
    }
}
