package com.ss.android.ugc.aweme.im.group.api.exp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class GroupMemberTagLocalConfig implements Serializable {

    @SerializedName("local_time")
    public boolean local_time;

    public final boolean getLocal_time() {
        return this.local_time;
    }

    public final void setLocal_time(boolean z) {
        this.local_time = z;
    }
}
