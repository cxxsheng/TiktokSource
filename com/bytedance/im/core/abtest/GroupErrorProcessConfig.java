package com.bytedance.im.core.abtest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes53.dex */
public final class GroupErrorProcessConfig {

    @SerializedName("enable_group_check_user_info")
    public boolean LIZ;

    @SerializedName("group_error_process_num")
    public int LIZIZ = CameraPositionSearchWaitTime.DEFAULT;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupErrorProcessConfig(enableGroupCheckUserInfo=");
        sb.append(this.LIZ);
        sb.append(", groupErrorProcessNum=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
