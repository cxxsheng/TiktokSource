package com.ss.android.ugc.aweme.commerce.sdk.verify.dto;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class VerifyStatusDTO extends CommerceBaseResponse implements Serializable {

    @SerializedName("data")
    public UserProfileDTO data;

    public final UserProfileDTO getData() {
        return this.data;
    }

    public final void setData(UserProfileDTO userProfileDTO) {
        this.data = userProfileDTO;
    }
}
