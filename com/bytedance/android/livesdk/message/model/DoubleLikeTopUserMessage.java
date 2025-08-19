package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.DoubleLikeTopUserMessage")
/* loaded from: classes51.dex */
public class DoubleLikeTopUserMessage extends BaseLiveMessage {

    @SerializedName("like_user_list")
    public List<DoubleLikeUserDetail> likeUserList;
}
