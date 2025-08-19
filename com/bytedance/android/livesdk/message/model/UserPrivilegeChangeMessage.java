package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.UserPrivilegeChangeMessage")
/* loaded from: classes51.dex */
public final class UserPrivilegeChangeMessage extends BaseLiveMessage {

    @SerializedName("user_privilege_type")
    public int a;

    @SerializedName("user_id")
    public long b;

    @SerializedName("user_open_id")
    public String c;

    @SerializedName("avatar_border")
    public ImageModel d;

    @SerializedName("thumb_avatar_border")
    public ImageModel e;

    public UserPrivilegeChangeMessage() {
        setType(MessageType.USER_PRIVILEGE_CHANGE);
    }

    public final String getUserIdStr() {
        return UserIdCompat.CC.userId(Long.valueOf(this.b), this.c);
    }

    public enum UserPrivilegeType {
        Unknown(0),
        AvatarBorder(1);

        public final int value;

        UserPrivilegeType(int i) {
            this.value = i;
        }
    }
}
