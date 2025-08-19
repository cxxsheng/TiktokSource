package com.ss.android.ugc.aweme.feed.cocreate.panel.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes.dex */
public final class VerifyModel extends BaseResponse implements Serializable {

    @SerializedName("user_verifications")
    public final Map<String, RolePermInfo> verifyMap;

    public final Map<String, RolePermInfo> getVerifyMap() {
        return this.verifyMap;
    }
}
