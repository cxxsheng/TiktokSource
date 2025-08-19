package com.ss.android.ugc.aweme.newfollow.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes51.dex */
public class Article extends ModelChecker {

    @SerializedName("image_url")
    public UrlModel a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String b;

    @SerializedName("group_id")
    public String c;

    @SerializedName("source")
    public String d;

    @SerializedName("read_count")
    public int e;

    @SerializedName("display_url")
    public String f;
}
