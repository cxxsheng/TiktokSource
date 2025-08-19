package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes54.dex */
public class UCBaseSyncResp extends BaseResponse {

    @SerializedName("current_user_id")
    public String currentUserId;

    public final String getCurrentUserId() {
        return this.currentUserId;
    }

    public final void setCurrentUserId(String str) {
        this.currentUserId = str;
    }
}
