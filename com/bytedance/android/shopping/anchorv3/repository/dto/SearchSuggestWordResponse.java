package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class SearchSuggestWordResponse implements Serializable {

    @SerializedName("data")
    public final List<PromotionSearchSuggestWord> data;

    @SerializedName("errno")
    public final String errno;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final SearchSuggestWordExtra extra;

    @SerializedName("log_id")
    public final String logId;

    @SerializedName("msg")
    public final String msg;

    public final List<PromotionSearchSuggestWord> getData() {
        return this.data;
    }

    public final String getErrno() {
        return this.errno;
    }

    public final SearchSuggestWordExtra getExtra() {
        return this.extra;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final String getMsg() {
        return this.msg;
    }
}
