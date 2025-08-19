package com.ss.android.ugc.aweme.im.business.sharemergepage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MergeMsgInfo;
import java.util.List;

/* loaded from: classes5.dex */
public final class MergeMsgCardResponse extends BaseResponse {

    @SerializedName("info")
    public List<MergeMsgInfo> a;

    @SerializedName("use_hist")
    public final boolean b;

    public final List<MergeMsgInfo> LJJLIIIJLJLI() {
        return this.a;
    }

    public final boolean LJJLIIIJLLLLLLLZ() {
        return this.b;
    }
}
