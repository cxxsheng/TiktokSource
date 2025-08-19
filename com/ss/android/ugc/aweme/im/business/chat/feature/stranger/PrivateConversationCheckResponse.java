package com.ss.android.ugc.aweme.im.business.chat.feature.stranger;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;

/* loaded from: classes.dex */
public final class PrivateConversationCheckResponse extends BaseResponse {

    @SerializedName("check_res")
    public final Map<Long, Boolean> a;
}
