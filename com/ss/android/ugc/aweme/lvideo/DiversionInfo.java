package com.ss.android.ugc.aweme.lvideo;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes23.dex */
public final class DiversionInfo implements Serializable {

    @SerializedName("icon_uri")
    public final String iconUri;

    @SerializedName("open_url")
    public final String openUrl;

    @SerializedName("is_show")
    public final boolean shouldShow;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final String getIconUri() {
        return this.iconUri;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final boolean getShouldShow() {
        return this.shouldShow;
    }

    public final String getTitle() {
        return this.title;
    }
}
