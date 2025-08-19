package com.ss.android.ugc.aweme.feed.model.longvideo;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes.dex */
public final class LVideoMetaBlockInfo {

    @SerializedName("style")
    public final Integer style;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;
}
