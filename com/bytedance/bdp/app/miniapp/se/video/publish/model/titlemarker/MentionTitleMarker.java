package com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker;

import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class MentionTitleMarker extends TitleMarker {

    @Expose(deserialize = false, serialize = false)
    public int followStatus;

    @SerializedName("openId")
    public String openId;

    @Expose(deserialize = false, serialize = false)
    public String userId = "";

    @Expose(deserialize = false, serialize = false)
    public String secUserId = "";

    @Expose(deserialize = false, serialize = false)
    public String nickname = "";

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getOpenId() {
        return this.openId;
    }

    public final String getSecUserId() {
        return this.secUserId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public final void setOpenId(String str) {
        this.openId = str;
    }

    public final void setNickname(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickname = str;
    }

    public final void setSecUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secUserId = str;
    }

    public final void setUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userId = str;
    }

    @Override // com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker.TitleMarker
    public boolean checkValid(int i) {
        if (!TextUtils.isEmpty(this.openId) && super.checkValid(i)) {
            return true;
        }
        return false;
    }
}
