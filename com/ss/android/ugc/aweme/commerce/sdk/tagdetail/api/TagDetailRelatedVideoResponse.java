package com.ss.android.ugc.aweme.commerce.sdk.tagdetail.api;

import X.C0EQB;
import X.C20631915ha;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.api.LogPbData;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes38.dex */
public final class TagDetailRelatedVideoResponse extends CommerceBaseResponse {

    @SerializedName("cursor")
    public final Integer cursor;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C0EQB extra;

    @SerializedName("has_more")
    public final Integer hasMoreCompat;

    @SerializedName("log_pb")
    public final LogPbData logPB;

    @SerializedName("data")
    public final List<C20631915ha> relatedVideos;

    public final Integer getCursor() {
        return this.cursor;
    }

    public final C0EQB getExtra() {
        return this.extra;
    }

    public final Integer getHasMoreCompat() {
        return this.hasMoreCompat;
    }

    public final LogPbData getLogPB() {
        return this.logPB;
    }

    public final List<C20631915ha> getRelatedVideos() {
        return this.relatedVideos;
    }

    public final boolean getHasMore() {
        Integer num = this.hasMoreCompat;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }
}
