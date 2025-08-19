package com.ss.android.ugc.aweme.shortvideo.duet;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* loaded from: classes2.dex */
public final class CheckDuetReactPermissionResponse extends BaseResponse {

    @SerializedName("origin")
    public Aweme c;

    @SerializedName("allow_current")
    public boolean a = true;

    @SerializedName("allow_origin")
    public boolean b = true;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String d = "";
}
