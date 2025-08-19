package com.bytedance.android.shopping.anchorv4.perf.preload;

import X.C335500Cyn;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes53.dex */
public final class PreloadMultiDataDTO extends CommerceBaseResponse {

    @SerializedName("product_list")
    public final List<C335500Cyn> data;

    public final List<C335500Cyn> getData() {
        return this.data;
    }
}
