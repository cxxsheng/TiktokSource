package com.ss.android.ugc.aweme.commercialize.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes12.dex */
public class DouplusToastStruct implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("content_id")
    public long contentId;

    @SerializedName("id")
    public long id;

    @SerializedName("redirect_url")
    public String redirectUrl;

    @SerializedName("toast")
    public int type;
}
