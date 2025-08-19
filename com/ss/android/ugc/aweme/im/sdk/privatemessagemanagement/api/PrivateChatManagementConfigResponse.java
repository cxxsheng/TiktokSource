package com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.PrivateMessageManagementFunction;
import java.util.List;

/* loaded from: classes18.dex */
public final class PrivateChatManagementConfigResponse extends BaseResponse {

    @SerializedName("function_list")
    public final List<PrivateMessageManagementFunction> a;

    public final List<PrivateMessageManagementFunction> LJJLIIIJLJLI() {
        return this.a;
    }
}
