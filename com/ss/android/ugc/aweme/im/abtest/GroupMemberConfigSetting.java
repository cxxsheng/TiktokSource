package com.ss.android.ugc.aweme.im.abtest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class GroupMemberConfigSetting implements Serializable {

    @SerializedName("real_time_update_user")
    public int realTimeUpdateUser;

    @SerializedName("return_list_opt")
    public int returnListOpt;

    public final int getRealTimeUpdateUser() {
        return this.realTimeUpdateUser;
    }

    public final int getReturnListOpt() {
        return this.returnListOpt;
    }

    public final void setRealTimeUpdateUser(int i) {
        this.realTimeUpdateUser = i;
    }

    public final void setReturnListOpt(int i) {
        this.returnListOpt = i;
    }
}
