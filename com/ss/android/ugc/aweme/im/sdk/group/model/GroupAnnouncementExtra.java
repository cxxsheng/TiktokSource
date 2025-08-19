package com.ss.android.ugc.aweme.im.sdk.group.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupAnnouncementExtra implements Serializable {

    @SerializedName("cancel_top_time")
    public long cancelTopTime;

    @SerializedName("update_time")
    public long updateTime = -1;

    @SerializedName("update_im_user_id")
    public String updateUserId = "";

    @SerializedName("cancel_top_user_id")
    public String cancelTopUid = "";

    public final long getCancelTopTime() {
        return this.cancelTopTime;
    }

    public final String getCancelTopUid() {
        return this.cancelTopUid;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final String getUpdateUserId() {
        return this.updateUserId;
    }

    public final boolean isValid() {
        if (this.updateTime > 0 && !TextUtils.isEmpty(this.updateUserId)) {
            return true;
        }
        return false;
    }

    public final void setCancelTopTime(long j) {
        this.cancelTopTime = j;
    }

    public final void setCancelTopUid(String str) {
        this.cancelTopUid = str;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public final void setUpdateUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.updateUserId = str;
    }
}
