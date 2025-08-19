package com.ss.android.ugc.aweme.miniluna.idl.share;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniluna.share.ShareInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GetShareInfoResponse extends BaseResponse {

    @SerializedName("share_info")
    public final ShareInfo a;

    public final ShareInfo LJJLIIIJLJLI() {
        return this.a;
    }

    public GetShareInfoResponse(ShareInfo shareInfo) {
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        this.a = shareInfo;
    }
}
