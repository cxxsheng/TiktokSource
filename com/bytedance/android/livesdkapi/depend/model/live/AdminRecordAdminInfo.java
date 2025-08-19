package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.AdminData")
/* loaded from: classes51.dex */
public class AdminRecordAdminInfo {

    @SerializedName("name")
    public String name;

    @SerializedName("open_id")
    public String openId;

    @SerializedName("uid")
    public long uid;

    public String getUidStr() {
        return UserIdCompat.CC.userId(Long.valueOf(this.uid), this.openId);
    }

    public void setUidStr(String str) {
        this.uid = UserIdCompat.CC.toAwemeUserId(str);
        this.openId = str;
    }
}
