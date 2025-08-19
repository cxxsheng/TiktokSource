package com.bytedance.android.ug.expore.widget.aweme;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes17.dex */
public final class AwemeWidgetInfo implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<AwemeWidgetContent> content;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("refresh_interval")
    public final int refreshInterval = -1;

    @SerializedName("poll_interval")
    public final int pollInterval = -1;

    public final List<AwemeWidgetContent> getContent() {
        return this.content;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final int getPollInterval() {
        return this.pollInterval;
    }

    public final int getRefreshInterval() {
        return this.refreshInterval;
    }
}
