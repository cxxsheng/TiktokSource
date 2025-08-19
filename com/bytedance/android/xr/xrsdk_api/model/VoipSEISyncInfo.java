package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class VoipSEISyncInfo {

    @SerializedName("data")
    public final String data;

    @SerializedName("type")
    public final int type;

    @SerializedName("sync_info")
    public final XrFeedShareSyncInfo voipFeedShareSEIModel;

    public final VoipSEISyncInfo copy(int i, XrFeedShareSyncInfo xrFeedShareSyncInfo, String str) {
        return new VoipSEISyncInfo(i, xrFeedShareSyncInfo, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoipSEISyncInfo)) {
            return false;
        }
        VoipSEISyncInfo voipSEISyncInfo = (VoipSEISyncInfo) obj;
        return this.type == voipSEISyncInfo.type && Intrinsics.areEqual(this.voipFeedShareSEIModel, voipSEISyncInfo.voipFeedShareSEIModel) && Intrinsics.areEqual(this.data, voipSEISyncInfo.data);
    }

    public int hashCode() {
        int i = this.type * 31;
        XrFeedShareSyncInfo xrFeedShareSyncInfo = this.voipFeedShareSEIModel;
        int iHashCode = (i + (xrFeedShareSyncInfo == null ? 0 : xrFeedShareSyncInfo.hashCode())) * 31;
        String str = this.data;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoipSEISyncInfo(type=");
        sb.append(this.type);
        sb.append(", voipFeedShareSEIModel=");
        sb.append(this.voipFeedShareSEIModel);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.data;
    }

    public final int getType() {
        return this.type;
    }

    public final XrFeedShareSyncInfo getVoipFeedShareSEIModel() {
        return this.voipFeedShareSEIModel;
    }

    public VoipSEISyncInfo() {
        this(SEIType.FEED_SHARE.getValue(), new XrFeedShareSyncInfo("", -1L, -1L, -1, 1, 0, null, null, null, null, null, null), null);
    }

    public VoipSEISyncInfo(int i, XrFeedShareSyncInfo xrFeedShareSyncInfo, String str) {
        this.type = i;
        this.voipFeedShareSEIModel = xrFeedShareSyncInfo;
        this.data = str;
    }
}
