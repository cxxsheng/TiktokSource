package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.data.CommentaryRoomInfo")
/* loaded from: classes51.dex */
public class CommentaryRoomInfo {

    @SerializedName("avatar")
    public IImageModel avatar;

    @SerializedName("nickname")
    public String nickName;

    @SerializedName("open_id")
    public String openID;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("user_id")
    public String userId;

    public UserIdCompat getUserIdCompat() {
        return UserIdCompat.CC.userIdCompat(this.userId, this.openID);
    }

    public String getUserIdStr() {
        return UserIdCompat.CC.userId(this.userId, this.openID);
    }

    public void setUserIdStr(String str) {
        this.userId = str;
        this.openID = str;
    }
}
