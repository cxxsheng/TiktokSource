package com.ss.android.ugc.aweme.text;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes24.dex */
public final class NativeTextResponse extends BaseResponse {

    @SerializedName("gen_image_info_list")
    public List<NativeTextTemplateModel> a;

    public final List<NativeTextTemplateModel> LJJLIIIJLJLI() {
        return this.a;
    }
}
