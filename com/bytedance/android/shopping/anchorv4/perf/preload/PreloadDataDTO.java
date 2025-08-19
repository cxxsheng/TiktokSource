package com.bytedance.android.shopping.anchorv4.perf.preload;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class PreloadDataDTO extends CommerceBaseResponse {

    @SerializedName("promotion_v3")
    public final PackParsedDTO data;

    public final PackParsedDTO getData() {
        return this.data;
    }
}
