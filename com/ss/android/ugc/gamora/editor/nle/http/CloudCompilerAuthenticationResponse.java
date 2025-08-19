package com.ss.android.ugc.gamora.editor.nle.http;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes40.dex */
public final class CloudCompilerAuthenticationResponse extends BaseResponse {

    @SerializedName("authorization")
    public CloudCompilerTokenBean authenticationInfo;

    public final CloudCompilerTokenBean getAuthenticationInfo() {
        return this.authenticationInfo;
    }

    public final void setAuthenticationInfo(CloudCompilerTokenBean cloudCompilerTokenBean) {
        this.authenticationInfo = cloudCompilerTokenBean;
    }
}
