package com.ss.android.ugc.aweme.im.service.model.mango;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class MangoHeaderInfo implements Serializable {

    @SerializedName("cover_url")
    public final String coverUrl;

    @SerializedName("subtitle")
    public final String subtitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }
}
