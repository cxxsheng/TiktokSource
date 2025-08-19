package com.ss.android.ugc.aweme.friends.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes44.dex */
public final class SugFriendsResponse {

    @SerializedName("data")
    public final List<SugTypeWords> data;

    @SerializedName("errno")
    public final int errno;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final SugFriendsExtraInfo extra;

    @SerializedName("log_id")
    public final String logId;

    @SerializedName("msg")
    public final String msg;

    public final List<SugTypeWords> LIZ() {
        return this.data;
    }

    public final String LIZIZ() {
        return this.logId;
    }
}
