package com.ss.android.ugc.aweme.teen.discovery.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class BallBlock implements Serializable {

    @SerializedName("cover")
    public final UrlModel cover;

    @SerializedName("resource_id")
    public final String resourceId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getTitle() {
        return this.title;
    }
}
