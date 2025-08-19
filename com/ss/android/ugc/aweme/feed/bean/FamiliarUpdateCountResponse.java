package com.ss.android.ugc.aweme.feed.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes.dex */
public final class FamiliarUpdateCountResponse extends BaseResponse {

    @SerializedName("users")
    public List<? extends User> a;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String b;
}
