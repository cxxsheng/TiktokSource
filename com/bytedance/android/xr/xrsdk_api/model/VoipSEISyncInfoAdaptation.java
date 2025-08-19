package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class VoipSEISyncInfoAdaptation {

    @SerializedName("sync_info")
    public final XrFeedShareSyncInfo voipFeedShareSEIModel;

    public final VoipSEISyncInfoAdaptation copy(XrFeedShareSyncInfo xrFeedShareSyncInfo) {
        return new VoipSEISyncInfoAdaptation(xrFeedShareSyncInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VoipSEISyncInfoAdaptation) && Intrinsics.areEqual(this.voipFeedShareSEIModel, ((VoipSEISyncInfoAdaptation) obj).voipFeedShareSEIModel);
    }

    public int hashCode() {
        XrFeedShareSyncInfo xrFeedShareSyncInfo = this.voipFeedShareSEIModel;
        if (xrFeedShareSyncInfo == null) {
            return 0;
        }
        return xrFeedShareSyncInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoipSEISyncInfoAdaptation(voipFeedShareSEIModel=");
        sb.append(this.voipFeedShareSEIModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final XrFeedShareSyncInfo getVoipFeedShareSEIModel() {
        return this.voipFeedShareSEIModel;
    }

    public VoipSEISyncInfoAdaptation() {
        this(new XrFeedShareSyncInfo("", -1L, -1L, -1, 1, 0, null, null, null, null, null, null));
    }

    public VoipSEISyncInfoAdaptation(XrFeedShareSyncInfo xrFeedShareSyncInfo) {
        this.voipFeedShareSEIModel = xrFeedShareSyncInfo;
    }
}
