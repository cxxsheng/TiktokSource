package com.ss.android.ugc.aweme.promote;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.Required;

/* loaded from: classes13.dex */
public class PromoteProgramResponse extends BaseResponse {

    @Required
    public Boolean confirmed = Boolean.FALSE;

    public boolean isConfirmedSuccess() {
        Boolean bool = this.confirmed;
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        return false;
    }
}
