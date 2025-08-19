package com.ss.android.ugc.aweme.comment.experiment;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class ScreenshotGuideConfig implements Serializable {

    @SerializedName("delay_time_in_comment_list")
    public final long delayedShowTimeInCommentList = 1;

    @SerializedName("avaliable_interval")
    public final long availableIntervalTime = 30;

    @SerializedName("dismiss_time")
    public final long dismissTime = 3;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title = "点击添加图片";

    public final long getAvailableIntervalTime() {
        return this.availableIntervalTime;
    }

    public final long getDelayedShowTimeInCommentList() {
        return this.delayedShowTimeInCommentList;
    }

    public final long getDismissTime() {
        return this.dismissTime;
    }

    public final String getTitle() {
        return this.title;
    }
}
