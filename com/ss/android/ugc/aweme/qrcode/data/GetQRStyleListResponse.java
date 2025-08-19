package com.ss.android.ugc.aweme.qrcode.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* loaded from: classes6.dex */
public final class GetQRStyleListResponse extends BaseResponse {

    @SerializedName("aigc_code_list")
    public List<AiQRCodeStruct> a;

    @SerializedName("douyin_code")
    public UrlModel b;

    @SerializedName("avatar_thumb")
    public UrlModel c;

    @SerializedName("selected_index")
    public int d = -1;

    public final UrlModel LJJLIIIJLJLI() {
        return this.c;
    }

    public final List<AiQRCodeStruct> LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final UrlModel LJJLIIJ() {
        return this.b;
    }

    public final int LJJLJ() {
        return this.d;
    }
}
