package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LikeUserDetail")
/* loaded from: classes51.dex */
public class DoubleLikeUserDetail {

    @SerializedName("count")
    public int count;

    @SerializedName("user")
    public User user;
}
