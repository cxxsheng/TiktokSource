package com.ss.android.ugc.aweme.im.sdk.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public final class AIDoubleTopicResponse extends BaseResponse implements Serializable {

    @SerializedName(Constants.EXTRA_KEY_TOPICS)
    public List<AIDoubleTopic> topics;

    public final List<AIDoubleTopic> getTopics() {
        return this.topics;
    }

    public final void setTopics(List<AIDoubleTopic> list) {
        this.topics = list;
    }
}
